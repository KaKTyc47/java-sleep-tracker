package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepAnalyzer;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.List;

public class SleeplessNightsAnalyzer implements SleepAnalyzer {

    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Бессонных ночей", 0);
        }

        LocalDateTime firstStart = sessions.getFirst().getStart();
        LocalDateTime lastEnd = sessions.getLast().getEnd();

        LocalDate firstNight = firstStart.toLocalDate();
        LocalDate lastNight = lastEnd.toLocalDate();

        int totalNights = firstNight.equals(lastNight)
                ? 1
                : Period.between(firstNight, lastNight).getDays();

        long nightsWithSleep = sessions.stream()
                .filter(SleeplessNightsAnalyzer::crossesNight)
                .map(s -> s.getStart().toLocalDate())
                .distinct()
                .count();

        long sleepless = totalNights - nightsWithSleep;
        return new SleepAnalysisResult("Бессонных ночей", (long) Math.max(sleepless, 0));
    }

    static boolean crossesNight(SleepingSession s) {
        LocalDateTime start = s.getStart();
        LocalDateTime end = s.getEnd();

        if (!start.toLocalDate().equals(end.toLocalDate())) {
            return true;
        }
        return !start.toLocalTime().isAfter(NIGHT_END)
                || (start.toLocalTime().isAfter(LocalTime.of(12, 0))
                && !end.toLocalTime().isAfter(NIGHT_END));
    }
}
