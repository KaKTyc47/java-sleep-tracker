package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.MaxDurationAnalyzer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MaxDurationAnalyzerTest {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private SleepingSession s(String start, String end, SleepQuality q) {
        return new SleepingSession(LocalDateTime.parse(start, FMT), LocalDateTime.parse(end, FMT), q);
    }

    @Test
    void emptyLogGivesZero() {
        assertEquals(0L, new MaxDurationAnalyzer().analyze(List.of()).getValue());
    }

    @Test
    void singleSessionMaxEqualsItsDuration() {
        assertEquals(585L, new MaxDurationAnalyzer().analyze(List.of(
                s("01.10.25 22:15", "02.10.25 08:00", SleepQuality.GOOD))).getValue());
    }

    @Test
    void mixedDurationsMaxIsLongest() {
        List<SleepingSession> log = List.of(
                s("01.10.25 22:15", "02.10.25 08:00", SleepQuality.GOOD),   // 585
                s("03.10.25 14:30", "03.10.25 15:20", SleepQuality.NORMAL)); // 50
        assertEquals(585L, new MaxDurationAnalyzer().analyze(log).getValue());
    }
}
