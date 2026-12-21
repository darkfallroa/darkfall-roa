// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class lia {
    private Thread thread;

    lia(Thread thread) {
        this.thread = thread;
    }

    synchronized Thread clP() {
        return this.thread;
    }

    synchronized void clear() {
        this.thread = null;
    }
}

