package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analyzer.TotalSessionsAnalyzer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TotalSessionsAnalyzerTest {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private SleepingSession s(String start, String end, SleepQuality q) {
        return new SleepingSession(LocalDateTime.parse(start, FMT), LocalDateTime.parse(end, FMT), q);
    }

    @Test
    void emptyLogGivesZero() {
        assertEquals(0, new TotalSessionsAnalyzer().analyze(List.of()).getValue());
    }

    @Test
    void thirteenSessionsGiveThirteen() {
        List<SleepingSession> log = List.of(
                s("01.10.25 23:15", "02.10.25 07:30", SleepQuality.GOOD),
                s("02.10.25 23:50", "03.10.25 06:40", SleepQuality.NORMAL),
                s("03.10.25 14:10", "03.10.25 15:00", SleepQuality.NORMAL),
                s("03.10.25 23:40", "04.10.25 08:00", SleepQuality.BAD),
                s("05.10.25 00:10", "05.10.25 06:20", SleepQuality.GOOD),
                s("05.10.25 13:30", "05.10.25 14:15", SleepQuality.NORMAL),
                s("06.10.25 22:30", "07.10.25 05:50", SleepQuality.GOOD),
                s("07.10.25 23:45", "08.10.25 06:30", SleepQuality.GOOD),
                s("08.10.25 23:50", "09.10.25 07:10", SleepQuality.GOOD),
                s("10.10.25 13:00", "10.10.25 14:30", SleepQuality.NORMAL),
                s("10.10.25 23:55", "11.10.25 06:10", SleepQuality.GOOD),
                s("11.10.25 23:10", "12.10.25 07:00", SleepQuality.BAD),
                s("30.10.25 23:50", "31.10.25 06:30", SleepQuality.GOOD));
        assertEquals(13, new TotalSessionsAnalyzer().analyze(log).getValue());
    }
}
