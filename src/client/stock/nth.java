// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.concurrent.ThreadFactory;

class nth
implements ThreadFactory {
    nth() {
    }

    @Override
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, "SFMongoAsyncWriter");
        thread.setDaemon(true);
        return thread;
    }
}

