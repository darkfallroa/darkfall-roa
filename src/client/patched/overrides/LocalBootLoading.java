// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;

public final class LocalBootLoading {
    private static final long PERIOD_NS = 3000000000L;
    private static final long START = System.nanoTime();
    private static boolean signalled;

    static boolean cityScene(String string, String string2) {
        return string != null && !string.isBlank() && !string.equalsIgnoreCase("RECONNECTING") && string2 != null && string2.startsWith("loading_screen_") && string2.endsWith(".dds");
    }

    public static void ready(String string, String string2) {
        if (signalled || !LocalBootLoading.cityScene(string, string2)) {
            return;
        }
        signalled = true;
        LocalFirstUseWarmup.loading();
        String string3 = System.getenv("ROA_BOOT_LOADING");
        if (string3 == null) {
            return;
        }
        try {
            Files.createFile(Path.of(string3, "game-screen"), new FileAttribute[0]);
            System.out.println("Blood Seal: named location loading scene ready: " + string);
        }
        catch (IOException | IllegalArgumentException exception) {
            System.err.println("Startup cover handoff: " + exception.getMessage());
        }
    }

    public static float rotation() {
        return (float)(Math.PI * -2 * (double)((System.nanoTime() - START) % 3000000000L) / 3.0E9);
    }

    private LocalBootLoading() {
    }
}

