package com.newspringproject.newproject.repository;

import com.newspringproject.newproject.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;


public interface UserRepository extends MongoRepository<User, ObjectId> {

    User findByUsername(String username);

}

