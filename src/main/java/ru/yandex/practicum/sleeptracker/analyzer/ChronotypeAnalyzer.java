package ru.yandex.practicum.sleeptracker.analyzer;

import ru.yandex.practicum.sleeptracker.Chronotype;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepAnalyzer;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ChronotypeAnalyzer implements SleepAnalyzer {

    private static final LocalTime OWL_BED_AFTER = LocalTime.of(23, 0);
    private static final LocalTime OWL_WAKE_AFTER = LocalTime.of(9, 0);
    private static final LocalTime LARK_BED_BEFORE = LocalTime.of(22, 0);
    private static final LocalTime LARK_WAKE_BEFORE = LocalTime.of(7, 0);

    @Override
    public SleepAnalysisResult analyze(List<SleepingSession> sessions) {
        Map<Chronotype, Long> counts = sessions.stream()
                .filter(SleeplessNightsAnalyzer::crossesNight)
                .map(this::classifyNight)
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()));

        long owl = counts.getOrDefault(Chronotype.OWL, 0L);
        long lark = counts.getOrDefault(Chronotype.LARK, 0L);
        long pigeon = counts.getOrDefault(Chronotype.PIGEON, 0L);

        Chronotype result;
        if (owl > lark && owl > pigeon) {
            result = Chronotype.OWL;
        } else if (lark > owl && lark > pigeon) {
            result = Chronotype.LARK;
        } else {
            result = Chronotype.PIGEON;
        }
        return new SleepAnalysisResult("Хронотип пользователя", result);
    }

    private Chronotype classifyNight(SleepingSession s) {
        boolean owl = s.getStart().toLocalTime().isAfter(OWL_BED_AFTER)
                && s.getEnd().toLocalTime().isAfter(OWL_WAKE_AFTER);
        boolean lark = s.getStart().toLocalTime().isBefore(LARK_BED_BEFORE)
                && s.getEnd().toLocalTime().isBefore(LARK_WAKE_BEFORE);
        if (owl) return Chronotype.OWL;
        if (lark) return Chronotype.LARK;
        return Chronotype.PIGEON;
    }
}
