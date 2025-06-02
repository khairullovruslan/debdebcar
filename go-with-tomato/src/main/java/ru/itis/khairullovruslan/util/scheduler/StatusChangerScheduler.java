package ru.itis.khairullovruslan.util.scheduler;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import ru.itis.khairullovruslan.config.schedule.ScheduleConfig;
import ru.itis.khairullovruslan.service.TripService;

import static ru.itis.khairullovruslan.dto.admin.JobType.TRIP_STATUS_CHANGER;

@Service
@RequiredArgsConstructor
public class StatusChangerScheduler {
    private static final Logger log = LoggerFactory.getLogger(StatusChangerScheduler.class);

    private final ScheduleConfig scheduleConfig;
    private final TripService tripService;

    @Scheduled(cron = "0 0 * * * *") // раз в час
    public void statusChanger() {
        log.info("start {} scheduler", TRIP_STATUS_CHANGER);
        ScheduleConfig.JobSchedule job = scheduleConfig.getJobs().get(TRIP_STATUS_CHANGER);
        if (!job.isEnabled()) {
            log.warn("Job {} is disabled.", TRIP_STATUS_CHANGER);
            return;
        }
        tripService.checkTripsStatus();
    }
}
