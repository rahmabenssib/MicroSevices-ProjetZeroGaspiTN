
package tn.esprit.reservationservice.Controller;

import tn.esprit.reservationservice.Entity.WaitingEntry;
import tn.esprit.reservationservice.Service.WaitingEntryService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/waiting-entries")
public class WaitingEntryController {

    private final WaitingEntryService waitingEntryService;

    public WaitingEntryController(WaitingEntryService waitingEntryService) {
        this.waitingEntryService = waitingEntryService;
    }

    @PostMapping
    public WaitingEntry addEntry(@RequestBody WaitingEntry entry) {
        return waitingEntryService.addEntry(entry);
    }

    @GetMapping
    public List<WaitingEntry> getAllEntries() {
        return waitingEntryService.getAllEntries();
    }

    @GetMapping("/{id}")
    public Optional<WaitingEntry> getEntryById(@PathVariable UUID id) {
        return waitingEntryService.getEntryById(id);
    }

    @PutMapping
    public WaitingEntry updateEntry(@RequestBody WaitingEntry entry) {
        return waitingEntryService.updateEntry(entry);
    }

    @DeleteMapping("/{id}")
    public void deleteEntry(@PathVariable UUID id) {
        waitingEntryService.deleteEntry(id);
    }
}
