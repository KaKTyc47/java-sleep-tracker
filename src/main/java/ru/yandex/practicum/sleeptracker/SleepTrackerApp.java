package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.analyzer.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SleepTrackerApp {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private final List<SleepAnalyzer> analyzers = new ArrayList<>();

    public void addAnalyzer(SleepAnalyzer analyzer) {
        analyzers.add(analyzer);
    }

    public static List<SleepingSession> loadSessions(Path path) throws IOException {
        try (Stream<String> lines = Files.lines(path)) {
            return lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .map(line -> {
                        String[] parts = line.split(";");
                        LocalDateTime start = LocalDateTime.parse(parts[0], FORMATTER);
                        LocalDateTime end   = LocalDateTime.parse(parts[1], FORMATTER);
                        SleepQuality q = SleepQuality.valueOf(parts[2]);
                        return new SleepingSession(start, end, q);
                    })
                    .collect(Collectors.toList());
        }
    }

    public static void main(String[] args) throws IOException {
        if (args.length == 0) {
            System.out.println("Укажите путь к файлу с логом сна.");
            return;
        }

        List<SleepingSession> sessions = loadSessions(Path.of(args[0]));

        SleepTrackerApp app = new SleepTrackerApp();
        app.addAnalyzer(new TotalSessionsAnalyzer());
        app.addAnalyzer(new MinDurationAnalyzer());
        app.addAnalyzer(new MaxDurationAnalyzer());
        app.addAnalyzer(new AverageDurationAnalyzer());
        app.addAnalyzer(new BadQualityCountAnalyzer());
        app.addAnalyzer(new SleeplessNightsAnalyzer());
        app.addAnalyzer(new ChronotypeAnalyzer());

        app.analyzers.stream()
                .map(a -> a.analyze(sessions))
                .forEach(r -> System.out.println(r.getDescription() + ": " + r.getValue()));
    }
}