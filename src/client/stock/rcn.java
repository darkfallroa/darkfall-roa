// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public final class rcn {
    private rcn() {
    }

    public static boolean aaa(ExecutorService executorService, long l) {
        if (executorService == null) {
            return true;
        }
        executorService.shutdownNow();
        try {
            return executorService.awaitTermination(l, TimeUnit.MILLISECONDS);
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            return false;
        }
    }
}

