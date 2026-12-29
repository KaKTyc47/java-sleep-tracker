package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.MinDurationAnalyzer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MinDurationAnalyzerTest {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private SleepingSession s(String start, String end, SleepQuality q) {
        return new SleepingSession(LocalDateTime.parse(start, FMT), LocalDateTime.parse(end, FMT), q);
    }

    @Test
    void emptyLogGivesZero() {
        assertEquals(0L, new MinDurationAnalyzer().analyze(List.of()).getValue());
    }

    @Test
    void singleSessionMinEqualsItsDuration() {
        assertEquals(45L, new MinDurationAnalyzer().analyze(List.of(
                s("05.10.25 13:30", "05.10.25 14:15", SleepQuality.NORMAL))).getValue());
    }

    @Test
    void equalDurationsMinEqualsThatValue() {
        List<SleepingSession> log = List.of(
                s("01.10.25 22:00", "01.10.25 23:00", SleepQuality.GOOD),
                s("02.10.25 22:00", "02.10.25 23:00", SleepQuality.GOOD));
        assertEquals(60L, new MinDurationAnalyzer().analyze(log).getValue());
    }
}
