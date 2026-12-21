// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.ThreadFactory;

class qkk
implements ThreadFactory {
    qkk(aku aku2) {
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "SFVoiceTick");
        thread.setDaemon(true);
        thread.setPriority(10);
        return thread;
    }
}

