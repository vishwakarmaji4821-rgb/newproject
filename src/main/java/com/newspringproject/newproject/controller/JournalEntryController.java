package com.newspringproject.newproject.controller;

import com.newspringproject.newproject.entity.JournalEntry;
import com.newspringproject.newproject.entity.User;
import com.newspringproject.newproject.service.JournalEntryService;

import com.newspringproject.newproject.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/journal")
public class JournalEntryController {


    @Autowired
    private JournalEntryService service;



    @Autowired
    private UserService userService;

    @GetMapping
    public List<JournalEntry> getAllEntries() {

        return service.getAllEntries();
    }



    //HTTP Status return using ResponseEntity.
    @GetMapping("{userName}")
    public ResponseEntity<?> getAllJournalEntriesOfUser(@PathVariable String userName){
        User user = userService.findByUserName(userName);
        List<JournalEntry> all = user.getJournalEntries();
        if(all != null && !all.isEmpty()){
            return new ResponseEntity<>(all, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



    //HTTP Status return using ResponseEntity.
    @PostMapping("/{userName}")
    public ResponseEntity<JournalEntry> createEntry(
            @RequestBody JournalEntry myEntry,
            @PathVariable String userName) {

        try {
            service.saveEntry(myEntry, userName);
            return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }



    //HTTP Status Return Using ResponseEntity.
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEntry(@PathVariable String id,
                                         @RequestBody JournalEntry newEntry) {

        JournalEntry old = service.getEntryById(id);

        if(old != null) {
            old.setTitle(newEntry.getTitle());
            old.setContent(newEntry.getContent());
            service.saveEntry(old);
            return new ResponseEntity<>(old,HttpStatus.OK);
        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }



    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEntry(@PathVariable ObjectId id) {
        service.deleteEntry(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}


