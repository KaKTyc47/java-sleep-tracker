package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.BadQualityCountAnalyzer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BadQualityCountAnalyzerTest {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private SleepingSession s(String start, String end, SleepQuality q) {
        return new SleepingSession(LocalDateTime.parse(start, FMT), LocalDateTime.parse(end, FMT), q);
    }

    @Test
    void emptyLogGivesZero() {
        assertEquals(0L, new BadQualityCountAnalyzer().analyze(List.of()).getValue());
    }

    @Test
    void allGoodGivesZero() {
        List<SleepingSession> log = List.of(
                s("01.10.25 22:15", "02.10.25 08:00", SleepQuality.GOOD),
                s("02.10.25 23:00", "03.10.25 08:00", SleepQuality.GOOD));
        assertEquals(0L, new BadQualityCountAnalyzer().analyze(log).getValue());
    }

    @Test
    void allBadGivesCount() {
        List<SleepingSession> log = List.of(
                s("01.10.25 22:15", "02.10.25 08:00", SleepQuality.BAD),
                s("02.10.25 23:00", "03.10.25 08:00", SleepQuality.BAD),
                s("03.10.25 23:40", "04.10.25 08:00", SleepQuality.BAD));
        assertEquals(3L, new BadQualityCountAnalyzer().analyze(log).getValue());
    }
}
