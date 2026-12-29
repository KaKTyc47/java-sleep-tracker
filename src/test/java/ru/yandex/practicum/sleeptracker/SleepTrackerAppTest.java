package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SleepTrackerAppTest {

    private static final String BAD_LINE = "01.10.25 22:15;02.10.25 08:00;GOD";

    @Test
    void emptyFileGivesEmptyList() throws IOException {
        Path empty = Path.of("empty.log");
        java.nio.file.Files.writeString(empty, "");
        try {
            List<SleepingSession> sessions = SleepTrackerApp.loadSessions(empty);
            assertEquals(0, sessions.size());
        } finally {
            java.nio.file.Files.deleteIfExists(empty);
        }
    }

    @Test
    void badQualityWordThrowsIllegalArgument() {
        Path bad = Path.of("bad.log");
        try {
            java.nio.file.Files.writeString(bad, BAD_LINE);
            assertThrows(IllegalArgumentException.class,
                    () -> SleepTrackerApp.loadSessions(bad));
        } catch (IOException e) {
            fail("запись файла не должна падать");
        } finally {
            try {
                java.nio.file.Files.deleteIfExists(bad);
            } catch (IOException ignored) {
            }
        }
    }

    @Test
    void missingFileThrowsIOException() {
        assertThrows(IOException.class,
                () -> SleepTrackerApp.loadSessions(Path.of("no_such_file_12345.log")));
    }
}