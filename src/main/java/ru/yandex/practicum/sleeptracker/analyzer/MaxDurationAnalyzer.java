package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepAnalyzer;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

public class MaxDurationAnalyzer implements SleepAnalyzer {
    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sessions) {
        long max = sessions.stream()
                .mapToLong(SleepingSession::durationMinutes)
                .max().orElse(0);
        return new SleepAnalysisResult("Максимальная продолжительность сессии (мин)", max);
    }
}
