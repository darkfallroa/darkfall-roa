// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dhu
extends dhs {
    private float wze = 0.0f;
    private float wzf = 0.0f;

    public float irc() {
        return this.wze;
    }

    public void ali(float f) {
        this.wze = f;
    }

    public float ird() {
        return this.wzf;
    }

    public void alj(float f) {
        this.wzf = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 2: {
                return this.wze;
            }
            case 10: {
                return this.wzf;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dhu dhu2 = (dhu)dhf2;
        dhu2.ali(this.wze);
        dhu2.alj(this.wzf);
    }
}

