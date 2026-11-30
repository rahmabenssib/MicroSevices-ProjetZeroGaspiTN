package com.example.notificationservice.Repositories;

import com.example.notificationservice.models.ChannelPreference;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChannelPreferenceRepository extends JpaRepository<ChannelPreference, Long> {
}