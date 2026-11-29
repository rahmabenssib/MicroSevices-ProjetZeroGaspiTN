
package tn.esprit.reservationservice.Service;

import tn.esprit.reservationservice.Entity.NoShowRecord;
import tn.esprit.reservationservice.Repository.NoShowRecordRepository;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class NoShowRecordService {

    private final NoShowRecordRepository noShowRecordRepository;

    public NoShowRecordService(NoShowRecordRepository noShowRecordRepository) {
        this.noShowRecordRepository = noShowRecordRepository;
    }

    public NoShowRecord createNoShow(NoShowRecord record) {
        record.setRecordedAt(Instant.now());
        record.setPenaltyApplied(false);
        return noShowRecordRepository.save(record);
    }

    public List<NoShowRecord> getAllNoShows() {
        return noShowRecordRepository.findAll();
    }

    public Optional<NoShowRecord> getNoShowById(UUID id) {
        return noShowRecordRepository.findById(id);
    }

    public NoShowRecord updateNoShow(NoShowRecord record) {
        return noShowRecordRepository.save(record);
    }

    public void deleteNoShow(UUID id) {
        noShowRecordRepository.deleteById(id);
    }

    public NoShowRecord applyPenalty(UUID id) {
        NoShowRecord record = noShowRecordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("NoShow introuvable"));

        record.setPenaltyApplied(true);
        return noShowRecordRepository.save(record);
    }
}
