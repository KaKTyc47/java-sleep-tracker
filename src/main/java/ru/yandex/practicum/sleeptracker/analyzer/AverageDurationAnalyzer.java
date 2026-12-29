package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepAnalyzer;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;

public class AverageDurationAnalyzer implements SleepAnalyzer {
    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sessions) {
        double avg = sessions.stream()
                .mapToLong(SleepingSession::durationMinutes)
                .average().orElse(0.0);
        return new SleepAnalysisResult("Средняя продолжительность сессии (мин)", Math.round(avg * 10) / 10.0);
    }
}
