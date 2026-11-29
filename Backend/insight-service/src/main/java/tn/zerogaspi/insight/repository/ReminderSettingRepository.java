package tn.zerogaspi.insight.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.zerogaspi.insight.domain.ReminderSetting;

public interface ReminderSettingRepository extends JpaRepository<ReminderSetting, UUID> {

    List<ReminderSetting> findByEnabledTrue();
}
