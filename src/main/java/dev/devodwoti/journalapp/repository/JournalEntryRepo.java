package dev.devodwoti.journalapp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import dev.devodwoti.journalapp.entity.JournalEntry;

public interface JournalEntryRepo extends MongoRepository<JournalEntry , ObjectId> {
    
}
