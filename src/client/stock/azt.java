// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class azt
extends azr {
    private int hig = 0;

    public azt() {
        this.Type = 5;
    }

    public int chz() {
        return this.hig;
    }

    public void aor(int n) {
        this.hig = n;
    }

    public String cia() {
        return SFGamelogicInfo.sbw().dww(this.hig);
    }

    @Override
    public String toString() {
        return super.toString() + " '" + this.cia() + "'";
    }

    @Override
    protected void aaa(azr azr2) {
        assert (this.hig > 0);
        super.aaa(azr2);
        azt azt2 = (azt)azr2;
        azt2.aor(this.hig);
    }
}

