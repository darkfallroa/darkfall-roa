// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dhz
extends dhs {
    private float wzk = 0.0f;

    public float irc() {
        return this.wzk;
    }

    public void ali(float f) {
        this.wzk = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 2: {
                return this.wzk;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dhz dhz2 = (dhz)dhf2;
        dhz2.ali(this.wzk);
    }
}

