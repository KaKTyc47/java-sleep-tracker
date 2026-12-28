package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class SleepTrackerAppTest {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    // хелпер: строка → сессия. Один на весь класс, не на каждый тест.
    private SleepingSession s(String start, String end, SleepQuality q) {
        return new SleepingSession(
                LocalDateTime.parse(start, FMT),
                LocalDateTime.parse(end, FMT), q);
    }

    // 1. Ночь-«сова»: засыпание ПОСЛЕ 23:00 И пробуждение ПОСЛЕ 9:00 → OWL
    @Test
    void owlNightClassifiesAsOwl() {
        List<SleepingSession> nights = List.of(
                s("01.10.25 23:30", "02.10.25 09:30", SleepQuality.GOOD));
        assertEquals(Chronotype.OWL,
                new ChronotypeAnalyzer().analyze(nights).getValue());
    }

    // 2. Дневная сессия (14:10–15:00 — НЕ ночь вовсе) — игнорируется,
    //    не засчитывается «голубем» и не сдвигает счётчик.
    @Test
    void daytimeSessionIgnoredNotCountedAsPigeon() {
        List<SleepingSession> nights = List.of(
                s("01.10.25 23:30", "02.10.25 09:30", SleepQuality.GOOD), // сова
                s("03.10.25 14:10", "03.10.25 15:00", SleepQuality.NORMAL)); // день
        assertEquals(Chronotype.OWL,
                new ChronotypeAnalyzer().analyze(nights).getValue());
    }

    // 3. Ничья: сова 1 + жаворонок 1 → по условию → голубь
    @Test
    void tieBetweenOwlAndLarkFallsBackToPigeon() {
        List<SleepingSession> nights = List.of(
                s("01.10.25 23:30", "02.10.25 09:30", SleepQuality.GOOD), // сова
                s("02.10.25 21:00", "02.10.25 06:00", SleepQuality.GOOD)); // жаворонок
        assertEquals(Chronotype.PIGEON,
                new ChronotypeAnalyzer().analyze(nights).getValue());
    }
}