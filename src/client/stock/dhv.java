// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dhv
extends dhs {
    private float wze = 0.0f;
    private float wzg = 0.0f;
    private float wzh = 0.0f;

    public float irc() {
        return this.wze;
    }

    public void ali(float f) {
        this.wze = f;
    }

    public float ire() {
        return this.wzg;
    }

    public void alk(float f) {
        this.wzg = f;
    }

    public float irf() {
        return this.wzh;
    }

    public void all(float f) {
        this.wzh = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 2: {
                return this.wze;
            }
            case 23: {
                return this.wzg;
            }
            case 13: {
                return this.wzh;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dhv dhv2 = (dhv)dhf2;
        dhv2.ali(this.wze);
        dhv2.alk(this.wzg);
        dhv2.all(this.wzh);
    }
}

