package net.dheeraj.journalApp.repository;


import net.dheeraj.journalApp.Entity.JournalEntry;
import net.dheeraj.journalApp.Entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName(String userName);
    void deleteByUserName(String username);

}
