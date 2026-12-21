// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.ThreadFactory;

class smy
implements ThreadFactory {
    smy() {
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "SFMidiInput");
        thread.setDaemon(true);
        return thread;
    }
}

