// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dmg
extends dmd {
    private int glg = 0;

    @Override
    public int gmb() {
        return this.glg;
    }

    public void cbi(int n) {
        this.glg = n;
    }

    @Override
    protected void aad(dmd dmd2) {
        super.aad(dmd2);
        dmg dmg2 = (dmg)dmd2;
        dmg2.cbi(this.glg);
    }
}

