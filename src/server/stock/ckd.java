// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ckd
extends enm {
    public mq dHj = null;

    public ckd() {
        super(28);
    }

    public ckd(mq mq2) {
        super(28);
        this.dHj = mq2;
    }

    @Override
    public Object dK() {
        return this.dHj;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        ckd ckd2 = (ckd)enm2;
        if (this.dHj != null) {
            ckd2.dHj = this.dHj;
        }
    }
}

