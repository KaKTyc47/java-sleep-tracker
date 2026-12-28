package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class MinDurationAnalyzer implements SleepAnalyzer {
    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sessions) {
        long min = sessions.stream()
                .mapToLong(SleepingSession::durationMinutes)
                .min().orElse(0);
        return new SleepAnalysisResult("Минимальная продолжительность сессии (мин)", min);
    }
}
