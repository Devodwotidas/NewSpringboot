package dev.devodwoti.journalapp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import dev.devodwoti.journalapp.entity.JournalEntry;
import dev.devodwoti.journalapp.entity.User;
import dev.devodwoti.journalapp.repository.JournalEntryRepo;

@Component 
public class JournalEntryService {

    @Autowired
    private UserService userService;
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

    @Transactional
    public void saveEntry(JournalEntry journalEntry , String userName) {
        try {
            User user = userService.findByUserName(userName);
            journalEntry.setDate(LocalDateTime.now());
            JournalEntry saved = journalEntryRepo.save(journalEntry);
            user.getJournalEntries().add(saved);
            user.setUserName(null);
            userService.saveEntry(user);
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
