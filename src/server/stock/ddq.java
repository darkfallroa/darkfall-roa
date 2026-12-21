// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ddq
extends enm {
    public SFGUID[] eoO = null;

    public ddq() {
        super(20);
    }

    @Override
    public Object dK() {
        if (this.eoO != null) {
            return this.aoM();
        }
        return null;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        ddq ddq2 = (ddq)enm2;
        if (this.eoO != null) {
            ddq2.eoO = this.aoM();
        }
    }

    private SFGUID[] aoM() {
        SFGUID[] sFGUIDArray = new SFGUID[this.eoO.length];
        int n2 = this.eoO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            sFGUIDArray[i2] = (SFGUID)this.eoO[i2].clone();
        }
        return sFGUIDArray;
    }
}

