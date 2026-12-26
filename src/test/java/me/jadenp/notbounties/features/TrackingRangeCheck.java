package me.jadenp.notbounties.features;

import java.nio.file.Files;
import java.nio.file.Path;

// Standalone contract check with Bukkit on the classpath. No running server required.
public final class TrackingRangeCheck {
    public static void main(String[] args) throws Exception {
        Path dir = Files.createTempDirectory("tracking-range");
        Path config = dir.resolve("spigot.yml");
        try {
            check(config, 48);
            Files.writeString(config, "world-settings: {}\n");
            check(config, 48);
            Files.writeString(config, "world-settings:\n  default:\n    entity-tracking-range:\n      players: 96\n");
            check(config, 96);
            Files.writeString(config, "world-settings.default.entity-tracking-range.players: 0\n");
            check(config, 0);
        } finally {
            Files.deleteIfExists(config);
            Files.deleteIfExists(dir);
        }
    }

    private static void check(Path config, int expected) {
        int actual = ConfigOptions.readPlayerTrackingRange(config.toFile());
        if (actual != expected) throw new AssertionError(expected + " != " + actual);
    }
}
