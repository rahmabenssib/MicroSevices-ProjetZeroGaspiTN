package com.example.notificationservice.Services;

import com.example.notificationservice.models.ChannelPreference;
import com.example.notificationservice.Repositories.ChannelPreferenceRepository;
import com.example.notificationservice.exception.ConflictException;
import com.example.notificationservice.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChannelPreferenceService {

    private final ChannelPreferenceRepository repo;

    public ChannelPreference create(ChannelPreference incoming) {
        if (repo.existsById(incoming.getUserId())) {
            throw new ConflictException("Preferences already exist for this user");
        }
        incoming.setPush(isEnabled(incoming.getPush()));
        incoming.setSms(isEnabled(incoming.getSms()));
        incoming.setEmail(isEnabled(incoming.getEmail()));
        return repo.save(incoming);
    }

    public ChannelPreference findByUserId(Long userId) {
        return repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("Preferences not found"));
    }

    public ChannelPreference update(Long userId, ChannelPreference incoming) {
        ChannelPreference existing = repo.findById(userId)
                .orElseThrow(() -> new NotFoundException("Preferences not found"));
        existing.setPush(isEnabled(incoming.getPush()));
        existing.setSms(isEnabled(incoming.getSms()));
        existing.setEmail(isEnabled(incoming.getEmail()));
        existing.setLanguage(incoming.getLanguage());
        existing.setQuietStart(incoming.getQuietStart());
        existing.setQuietEnd(incoming.getQuietEnd());
        return repo.save(existing);
    }

    public void delete(Long userId) {
        if (!repo.existsById(userId)) {
            throw new NotFoundException("Preferences not found");
        }
        repo.deleteById(userId);
    }

    // Missing (null) channel flag means the channel is disabled
    private static boolean isEnabled(Boolean flag) {
        return Boolean.TRUE.equals(flag);
    }
}
