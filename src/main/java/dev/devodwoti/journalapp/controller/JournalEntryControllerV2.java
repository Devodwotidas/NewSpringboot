package dev.devodwoti.journalapp.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.devodwoti.journalapp.entity.JournalEntry;
import dev.devodwoti.journalapp.service.JournalEntryService;


@RestController 
@RequestMapping("/journal")
public class JournalEntryControllerV2 {


    @Autowired 
    private JournalEntryService journalEntryService;

    @GetMapping
    public List<JournalEntry> getAll() {
        return journalEntryService.getAll();
    }

    @PostMapping
    public JournalEntry createEntry(@RequestBody JournalEntry myEntry) {
        myEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(myEntry);
        return myEntry;
    }
    
    @GetMapping("id/{id}")
    public JournalEntry getJournalEntryBymyId(@PathVariable ("id") ObjectId myId) {
        return journalEntryService.findbyId(myId).orElse(null);
    }

    @DeleteMapping("id/{id}")
    public boolean deleteJournalEntryById(@PathVariable ("id") ObjectId myId) {
        journalEntryService.deleteById(myId);
        return true;
    }

    @PutMapping("id/{id}") 
    public JournalEntry updateJournalById(@PathVariable ObjectId id , @RequestBody JournalEntry newEntry) {
        JournalEntry old = journalEntryService.findbyId(id).orElse(null);
        if(old != null) {
            old.setTitle(newEntry.getTitle() != null && !newEntry.getTitle().equals(" ") ? newEntry.getTitle() : old.getTitle());
            old.setContent(newEntry.getContent() != null && !newEntry.getContent().equals(" ") ? newEntry.getContent() : old.getContent());
            journalEntryService.saveEntry(old);
            return old;
        }
        return null;
    }
}

