
package tn.esprit.reservationservice.Controller;

import tn.esprit.reservationservice.Entity.NoShowRecord;
import tn.esprit.reservationservice.Service.NoShowRecordService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/no-shows")
public class NoShowRecordController {

    private final NoShowRecordService noShowRecordService;

    public NoShowRecordController(NoShowRecordService noShowRecordService) {
        this.noShowRecordService = noShowRecordService;
    }

    @PostMapping
    public NoShowRecord createNoShow(@RequestBody NoShowRecord record) {
        return noShowRecordService.createNoShow(record);
    }

    @GetMapping
    public List<NoShowRecord> getAllNoShows() {
        return noShowRecordService.getAllNoShows();
    }

    @GetMapping("/{id}")
    public Optional<NoShowRecord> getNoShowById(@PathVariable UUID id) {
        return noShowRecordService.getNoShowById(id);
    }

    @PutMapping
    public NoShowRecord updateNoShow(@RequestBody NoShowRecord record) {
        return noShowRecordService.updateNoShow(record);
    }

    @DeleteMapping("/{id}")
    public void deleteNoShow(@PathVariable UUID id) {
        noShowRecordService.deleteNoShow(id);
    }

    @PutMapping("/{id}/penalty")
    public NoShowRecord applyPenalty(@PathVariable UUID id) {
        return noShowRecordService.applyPenalty(id);
    }
}
