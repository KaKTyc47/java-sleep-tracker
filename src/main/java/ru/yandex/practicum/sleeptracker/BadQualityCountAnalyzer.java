package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class BadQualityCountAnalyzer implements SleepAnalyzer {
    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sessions) {
        long bad = sessions.stream()
                .filter(s -> s.getQuality() == SleepQuality.BAD)
                .count();
        return new SleepAnalysisResult("Сессий с плохим качеством сна", bad);
    }
}
