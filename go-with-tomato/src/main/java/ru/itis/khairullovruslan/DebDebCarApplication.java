package ru.itis.khairullovruslan;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class DebDebCarApplication {

    public static void main(String[] args) {
        SpringApplication.run(DebDebCarApplication.class, args);
    }
}
