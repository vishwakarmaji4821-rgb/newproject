package com.newspringproject.newproject.service;

import com.newspringproject.newproject.entity.JournalEntry;
import com.newspringproject.newproject.entity.User;
import com.newspringproject.newproject.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository repository;

    @Autowired
    private UserService userService;


    public void saveEntry(JournalEntry entry, String userName) {
        try {
            User user = userService.findByUserName(userName);
            entry.setDate(LocalDateTime.now());
            JournalEntry saved = repository.save(entry);
            user.getJournalEntries().add(saved);
            userService.saveUser(user);
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("An error occurred while saving the entry completed.", e);
        }
    }

    public JournalEntry saveEntry(JournalEntry myEntry) {
        repository.save(myEntry);
        return myEntry;
    }


    public List<JournalEntry> getAllEntries() {

        return repository.findAll();
    }


    public JournalEntry getEntryById(String id) {

        return repository.findById(String.valueOf(id)).orElse(null);
    }


    public void deleteEntry(ObjectId id) {

        repository.deleteById(String.valueOf(id));
    }



    public JournalEntry findById(String id) {

        return repository.findById(id).orElse(null);
    }
}
