// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class mdd
extends mcz {
    protected nsf agw = nsf.sum();
    protected static final int bjhi = 5000;
    private int fnb = 0;
    protected Object[] bjhj;

    public void aak(Object object) {
        if (!this.yug) {
            this.bjhj[this.fnb++] = object;
            if (this.fnb == 5000) {
                nhv.aav(4, this.getClass().getSimpleName(), "addObject() : Flushing now, list full");
                this.qti();
            }
        }
    }

    public boolean qti() {
        if (this.fnb > 0) {
            this.agw.send(this.bjhj, this.fnb);
        }
        this.fnb = 0;
        return true;
    }

    @Override
    public int qtc() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return this.fnb == 0;
    }

    public int qtj() {
        return this.fnb;
    }
}

