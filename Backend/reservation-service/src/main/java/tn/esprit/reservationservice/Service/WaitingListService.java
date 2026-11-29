
package tn.esprit.reservationservice.Service;

import tn.esprit.reservationservice.Entity.WaitingList;
import tn.esprit.reservationservice.Repository.WaitingListRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class WaitingListService {

    private final WaitingListRepository waitingListRepository;

    public WaitingListService(WaitingListRepository waitingListRepository) {
        this.waitingListRepository = waitingListRepository;
    }

    public WaitingList createWaitingList(WaitingList waitingList) {
        waitingList.setCreatedAt(java.time.Instant.now());
        waitingList.setActive(true);
        return waitingListRepository.save(waitingList);
    }

    public List<WaitingList> getAllWaitingLists() {
        return waitingListRepository.findAll();
    }

    public Optional<WaitingList> getWaitingListById(UUID id) {
        return waitingListRepository.findById(id);
    }

    public WaitingList updateWaitingList(WaitingList waitingList) {
        return waitingListRepository.save(waitingList);
    }

    public void deleteWaitingList(UUID id) {
        waitingListRepository.deleteById(id);
    }
}
