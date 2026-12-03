package com.example.notificationservice.Controllers;

import com.example.notificationservice.models.ChannelPreference;
import com.example.notificationservice.Services.ChannelPreferenceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/preferences")
@RequiredArgsConstructor
public class ChannelPreferenceController {

    private final ChannelPreferenceService service;

    @PostMapping
    public ResponseEntity<ChannelPreference> create(@Valid @RequestBody ChannelPreference incoming) {
        return ResponseEntity.ok(service.create(incoming));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ChannelPreference> find(@PathVariable Long userId) {
        return ResponseEntity.ok(service.findByUserId(userId));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ChannelPreference> update(
            @PathVariable Long userId,
            @RequestBody ChannelPreference incoming) {
        return ResponseEntity.ok(service.update(userId, incoming));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> delete(@PathVariable Long userId) {
        service.delete(userId);
        return ResponseEntity.noContent().build();
    }
}