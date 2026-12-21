// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ljd
extends kot {
    protected cze axp = cze.ams();
    protected static final int llt = 5000;
    private int bkR = 0;
    protected Object[] llu;

    public void ac(Object object) {
        if (!this.bhw) {
            this.llu[this.bkR++] = object;
            if (this.bkR == 5000) {
                dkh.c(4, this.getClass().getSimpleName(), "addObject() : Flushing now, list full");
                this.cmA();
            }
        }
    }

    public boolean cmA() {
        if (this.bkR > 0) {
            this.axp.send(this.llu, this.bkR);
        }
        this.bkR = 0;
        return true;
    }

    @Override
    public int fa() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return this.bkR == 0;
    }

    public int cmB() {
        return this.bkR;
    }
}

