// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dda
extends ddg {
    private boolean tre = false;
    public static final boolean trf = false;
    public static final float trg = 10.0f;
    public static final float trh = 0.0f;
    public static final float tri = 10.0f;
    private float trj = 10.0f;
    public static final float trk = 0.1f;
    public static final float trl = 0.0f;
    public static final float trm = 1.0f;
    private float trn = 0.1f;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.iam().sse() != this.ict()) {
            this.aqd(dbk2.iam().sse());
        }
        if (dbk2.ian().sta() != this.icr()) {
            this.aju(dbk2.ian().sta());
        }
        if (dbk2.iao().sta() != this.ics()) {
            this.ajv(dbk2.iao().sta());
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iam().bqe(this.ict());
        dbk2.ian().ayr(this.icr());
        dbk2.iao().ayr(this.ics());
    }

    public float icr() {
        return this.trj;
    }

    public float aju(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 10.0f) {
            f = 10.0f;
        }
        this.trj = f;
        return this.trj;
    }

    public float ics() {
        return this.trn;
    }

    public float ajv(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        this.trn = f;
        return this.trn;
    }

    public boolean ict() {
        return this.tre;
    }

    public void aqd(boolean bl) {
        this.tre = bl;
    }
}

