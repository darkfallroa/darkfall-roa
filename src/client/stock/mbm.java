// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mbm
extends mbb {
    private int esi = -1;

    private mbm() {
    }

    public mbm(bmj bmj2) {
        this.aac(bmj2);
    }

    public bmj qsi() {
        if (this.esi == -1) {
            return null;
        }
        bmj bmj2 = new bmj();
        bmj2.atx(this.esi);
        return bmj2;
    }

    private void aac(bmj bmj2) {
        this.esi = bmj2.dyr();
    }
}

