package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.SleeplessNightsAnalyzer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SleeplessNightsAnalyzerTest {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private SleepingSession s(String start, String end, SleepQuality q) {
        return new SleepingSession(LocalDateTime.parse(start, FMT), LocalDateTime.parse(end, FMT), q);
    }

    @Test
    void emptyLogGivesZero() {
        assertEquals(0, new SleeplessNightsAnalyzer().analyze(List.of()).getValue());
    }

    @Test
    void crossesMidnightNotSleepless() {
        assertEquals(0L, new SleeplessNightsAnalyzer().analyze(List.of(
                s("01.10.25 23:00", "02.10.25 03:00", SleepQuality.GOOD))).getValue());
    }

    @Test
    void daytimeOnlyCountsAsSleepless() {
        assertEquals(1L, new SleeplessNightsAnalyzer().analyze(List.of(
                s("03.10.25 07:00", "03.10.25 11:00", SleepQuality.NORMAL))).getValue());
    }

    @Test
    void afterNoonStartShiftsFirstNight() {
        assertEquals(1L, new SleeplessNightsAnalyzer().analyze(List.of(
                s("03.10.25 14:30", "03.10.25 15:20", SleepQuality.NORMAL))).getValue());
    }

    @Test
    void monthBoundaryDoesNotCrash() {
        assertEquals(0L, new SleeplessNightsAnalyzer().analyze(List.of(
                s("30.09.25 23:50", "01.10.25 06:30", SleepQuality.GOOD),
                s("01.10.25 23:00", "02.10.25 08:00", SleepQuality.GOOD))).getValue());
    }
}
