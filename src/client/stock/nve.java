// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class nve {
    private Thread bvzd;

    nve(Thread thread) {
        this.bvzd = thread;
    }

    synchronized Thread syk() {
        return this.bvzd;
    }

    synchronized void clear() {
        this.bvzd = null;
    }
}

