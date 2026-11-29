
package tn.esprit.reservationservice.Service;

import tn.esprit.reservationservice.Entity.WaitingEntry;
import tn.esprit.reservationservice.Repository.WaitingEntryRepository;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WaitingEntryService {

    private final WaitingEntryRepository waitingEntryRepository;

    public WaitingEntryService(WaitingEntryRepository waitingEntryRepository) {
        this.waitingEntryRepository = waitingEntryRepository;
    }

    public WaitingEntry addEntry(WaitingEntry entry) {
        entry.setJoinedAt(Instant.now());
        entry.setNotified(false);
        return waitingEntryRepository.save(entry);
    }

    public List<WaitingEntry> getAllEntries() {
        return waitingEntryRepository.findAll();
    }

    public Optional<WaitingEntry> getEntryById(UUID id) {
        return waitingEntryRepository.findById(id);
    }

    public WaitingEntry updateEntry(WaitingEntry entry) {
        return waitingEntryRepository.save(entry);
    }

    public void deleteEntry(UUID id) {
        waitingEntryRepository.deleteById(id);
    }
}
