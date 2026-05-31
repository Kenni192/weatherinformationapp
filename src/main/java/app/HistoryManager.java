package app;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HistoryManager {
    private static final Path FILE = Paths.get("weather_history.txt");
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void saveSearch(String city) {
        String line = city + " - " + LocalDateTime.now().format(FORMATTER);
        try {
            Files.write(FILE, (line + System.lineSeparator()).getBytes(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException ignored) {
        }
    }

    public static List<String> loadHistory() {
        if (!Files.exists(FILE)) return new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(FILE);
            Collections.reverse(lines);
            return lines;
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }
}