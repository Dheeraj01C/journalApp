package net.dheeraj.journalApp.repository;


import net.dheeraj.journalApp.Entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Objects;
import java.util.jar.JarEntry;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {

}
