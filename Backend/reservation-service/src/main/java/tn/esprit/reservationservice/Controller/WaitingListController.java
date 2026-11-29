
package tn.esprit.reservationservice.Controller;

import tn.esprit.reservationservice.Entity.WaitingList;
import tn.esprit.reservationservice.Service.WaitingListService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/waiting-lists")
public class WaitingListController {

    private final WaitingListService waitingListService;

    public WaitingListController(WaitingListService waitingListService) {
        this.waitingListService = waitingListService;
    }

    @PostMapping
    public WaitingList createWaitingList(@RequestBody WaitingList waitingList) {
        return waitingListService.createWaitingList(waitingList);
    }

    @GetMapping
    public List<WaitingList> getAllWaitingLists() {
        return waitingListService.getAllWaitingLists();
    }

    @GetMapping("/{id}")
    public Optional<WaitingList> getWaitingListById(@PathVariable UUID id) {
        return waitingListService.getWaitingListById(id);
    }

    @PutMapping
    public WaitingList updateWaitingList(@RequestBody WaitingList waitingList) {
        return waitingListService.updateWaitingList(waitingList);
    }

    @DeleteMapping("/{id}")
    public void deleteWaitingList(@PathVariable UUID id) {
        waitingListService.deleteWaitingList(id);
    }
}
