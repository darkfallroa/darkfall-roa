// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ahe {
    private Object value;
    private Thread thread;
    private lia axg;

    protected synchronized Object getValue() {
        return this.value;
    }

    private synchronized void setValue(Object object) {
        this.value = object;
    }

    public abstract Object a();

    public void finished() {
    }

    public void interrupt() {
        Thread thread = this.axg.clP();
        if (thread != null) {
            thread.interrupt();
        }
        this.axg.clear();
    }

    public Object get() {
        Thread thread;
        while ((thread = this.axg.clP()) != null) {
            try {
                thread.join();
            }
            catch (InterruptedException interruptedException) {
                Thread.currentThread().interrupt();
                return null;
            }
        }
        return this.getValue();
    }

    public ahe() {
        jji jji2 = new jji(this);
        jjm jjm2 = new jjm(this, jji2);
        Thread thread = new Thread(jjm2);
        this.axg = new lia(thread);
    }

    public void start() {
        Thread thread = this.axg.clP();
        if (thread != null) {
            thread.start();
        }
    }

    static /* synthetic */ void a(ahe ahe2, Object object) {
        ahe2.setValue(object);
    }

    static /* synthetic */ lia a(ahe ahe2) {
        return ahe2.axg;
    }
}

