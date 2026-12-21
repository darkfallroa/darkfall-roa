// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class dzi
extends dzf {
    private int hig = 0;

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
        return "SFEnchantingUseFunction:" + super.toString() + " FunctionType=" + this.hig + " FunctionName='" + this.cia() + "'";
    }

    @Override
    protected void aaa(dzj dzj2) {
        super.aaa(dzj2);
        dzi dzi2 = (dzi)dzj2;
        dzi2.aor(this.hig);
    }
}

