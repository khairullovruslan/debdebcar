package ru.itis.khairullovruslan.config.schedule;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import ru.itis.khairullovruslan.dto.admin.JobType;

import java.util.Map;

@Component
@Getter
@Setter
@ConfigurationProperties(prefix = "schedule")
public class ScheduleConfig {

    private Map<JobType, JobSchedule> jobs;

    @Getter
    @Setter
    public static class JobSchedule {
        private boolean enabled;
    }
}