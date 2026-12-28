package ru.yandex.practicum.sleeptracker;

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

        LocalDateTime firstStart = sessions.get(0).getStart();
        LocalDateTime lastEnd = sessions.get(sessions.size() - 1).getEnd();

        LocalDate firstNight = firstStart.toLocalDate();
        if (firstStart.toLocalTime().isAfter(LocalTime.of(12, 0))) {
            firstNight = firstNight.plusDays(1);
        }
        LocalDate lastNight = lastEnd.toLocalDate();

        int totalNights = Period.between(firstNight, lastNight).getDays();

        long nightsWithSleep = sessions.stream()
                .filter(SleeplessNightsAnalyzer::crossesNight)
                .map(s -> s.getStart().toLocalDate())
                .distinct()
                .count();

        long sleepless = totalNights - nightsWithSleep;
        return new SleepAnalysisResult("Бессонных ночей", Math.max(sleepless, 0));
    }

     static boolean crossesNight(SleepingSession s) {
        LocalDateTime start = s.getStart();
        LocalDateTime end = s.getEnd();

        if (!start.toLocalDate().equals(end.toLocalDate())) {
            return true;
        }
        return !start.toLocalTime().isAfter(LocalTime.of(6, 0))
                || (start.toLocalTime().isAfter(LocalTime.of(12, 0))
                && !end.toLocalTime().isAfter(LocalTime.of(6, 0)));
    }
}
