package com.example.notificationservice.Services;

import com.example.notificationservice.models.ChannelPreference;
import com.example.notificationservice.Repositories.ChannelPreferenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChannelPreferenceService {

    private final ChannelPreferenceRepository repo;

    public ChannelPreference create(ChannelPreference incoming) {
        if (repo.existsById(incoming.getUserId())) {
            throw new RuntimeException("Preferences already exist for this user");
        }
        return repo.save(incoming);
    }

    public ChannelPreference findByUserId(Long userId) {
        return repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Preferences not found"));
    }

    public ChannelPreference update(Long userId, ChannelPreference incoming) {
        ChannelPreference existing = repo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Preferences not found"));
        existing.setPush(incoming.isPush());
        existing.setSms(incoming.isSms());
        existing.setEmail(incoming.isEmail());
        existing.setLanguage(incoming.getLanguage());
        existing.setQuietStart(incoming.getQuietStart());
        existing.setQuietEnd(incoming.getQuietEnd());
        return repo.save(existing);
    }

    public void delete(Long userId) {
        if (!repo.existsById(userId)) {
            throw new RuntimeException("Preferences not found");
        }
        repo.deleteById(userId);
    }
}