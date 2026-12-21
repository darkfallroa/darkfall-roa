// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eqf
extends hbe {
    private final String fvr;
    private final hbe[] aKO;

    protected eqf() {
        this.fvr = null;
        this.aKO = null;
    }

    public eqf(String string, hbe[] hbeArray) {
        for (int i2 = 0; i2 < hbeArray.length; ++i2) {
            assert (hbeArray[i2] != null);
        }
        this.fvr = string;
        this.aKO = hbeArray;
    }

    @Override
    public String h() {
        String[] stringArray = new String[this.aKO.length];
        for (int i2 = 0; i2 < this.aKO.length; ++i2) {
            stringArray[i2] = this.aKO[i2].h();
        }
        return cux.eaA.a(this.fvr, stringArray);
    }

    public boolean a(eqf eqf2) {
        if (!this.fvr.equals(eqf2.fvr)) {
            return false;
        }
        if (this.aKO.length != eqf2.aKO.length) {
            return false;
        }
        for (int i2 = 0; i2 < this.aKO.length; ++i2) {
            if (this.aKO[i2].k(eqf2.aKO[i2])) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof eqf) {
            return this.a((eqf)object);
        }
        return super.equals(object);
    }
}

