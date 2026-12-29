package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.ChronotypeAnalyzer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChronotypeAnalyzerTest {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private SleepingSession s(String start, String end, SleepQuality q) {
        return new SleepingSession(LocalDateTime.parse(start, FMT), LocalDateTime.parse(end, FMT), q);
    }

    @Test
    void owlNightClassifiesAsOwl() {
        assertEquals(Chronotype.OWL,
                new ChronotypeAnalyzer().analyze(List.of(s("01.10.25 23:30", "02.10.25 09:30", SleepQuality.GOOD))).getValue());
    }

    @Test
    void daytimeSessionIgnoredNotCountedAsPigeon() {
        List<SleepingSession> nights = List.of(
                s("01.10.25 23:30", "02.10.25 09:30", SleepQuality.GOOD),
                s("03.10.25 14:10", "03.10.25 15:00", SleepQuality.NORMAL));
        assertEquals(Chronotype.OWL, new ChronotypeAnalyzer().analyze(nights).getValue());
    }

    @Test
    void tieFallsBackToPigeon() {
        List<SleepingSession> nights = List.of(
                s("01.10.25 23:30", "02.10.25 09:30", SleepQuality.GOOD),
                s("02.10.25 21:00", "02.10.25 06:00", SleepQuality.GOOD));
        assertEquals(Chronotype.PIGEON, new ChronotypeAnalyzer().analyze(nights).getValue());
    }

    @Test
    void emptyLogFallsBackToPigeon() {
        assertEquals(Chronotype.PIGEON, new ChronotypeAnalyzer().analyze(List.of()).getValue());
    }
}
