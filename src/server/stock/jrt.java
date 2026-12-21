// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jrt
extends enm {
    public keb jOK = null;

    public jrt() {
        super(9);
    }

    @Override
    public Object dK() {
        if (this.jOK != null) {
            return this.jOK.bXL();
        }
        return null;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        jrt jrt2 = (jrt)enm2;
        if (this.jOK != null) {
            jrt2.jOK = this.jOK.bXL();
        }
    }
}

