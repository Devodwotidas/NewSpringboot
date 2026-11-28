package dev.devodwoti.journalapp.service;

import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import dev.devodwoti.journalapp.entity.JournalEntry;
import dev.devodwoti.journalapp.repository.JournalEntryRepo;

@Component 
public class JournalEntryService {


    @Autowired 
    private JournalEntryRepo journalEntryRepo;

    public void saveEntry(JournalEntry journalEntry) {
        journalEntryRepo.save(journalEntry);
    }

    public List<JournalEntry> getAll() {
        return journalEntryRepo.findAll();
    }

    public Optional<JournalEntry> findbyId(ObjectId id) {
        return journalEntryRepo.findById(id);
    }
    public void deleteById(ObjectId id) {
        journalEntryRepo.deleteById(id);
    }
}
