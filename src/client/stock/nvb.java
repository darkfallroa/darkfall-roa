// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class nvb {
    private Object bvzc;
    private Thread bvzd;
    nve bvze;

    protected synchronized Object anl() {
        return this.bvzc;
    }

    synchronized void aae(Object object) {
        this.bvzc = object;
    }

    public abstract Object cqc();

    public void cqd() {
    }

    public void syj() {
        Thread thread = this.bvze.syk();
        if (thread != null) {
            thread.interrupt();
        }
        this.bvze.clear();
    }

    public Object dwt() {
        Thread thread;
        while ((thread = this.bvze.syk()) != null) {
            try {
                thread.join();
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        return this.anl();
    }

    public nvb() {
        nvc nvc2 = new nvc(this);
        nvd nvd2 = new nvd(this, nvc2);
        Thread thread = new Thread(nvd2);
        this.bvze = new nve(thread);
    }

    public void bmb() {
        Thread thread = this.bvze.syk();
        if (thread != null) {
            thread.start();
        }
    }
}

