// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.ThreadFactory;

class akv
implements ThreadFactory {
    akv(aku aku2) {
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "SFVoiceInitRetry");
        thread.setDaemon(true);
        return thread;
    }
}

