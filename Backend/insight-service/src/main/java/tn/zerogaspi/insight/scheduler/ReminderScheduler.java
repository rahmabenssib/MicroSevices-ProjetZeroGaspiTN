package tn.zerogaspi.insight.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tn.zerogaspi.insight.service.ReminderService;

@Component
public class ReminderScheduler {

    private final ReminderService reminders;

    public ReminderScheduler(ReminderService reminders) {
        this.reminders = reminders;
    }

    @Scheduled(cron = "${insight.reminder.cron}", zone = "${insight.zone}")
    void run() {
        reminders.sendDueReminders();
    }
}
