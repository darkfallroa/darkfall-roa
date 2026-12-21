// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

class dhq {
    public final int wym;
    public final int wyn;

    public dhq(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        this.wym = n;
        this.wyn = n2;
    }

    public String iqt() {
        assert (this.wym > 0);
        return SFGamelogicInfo.sby().dww(this.wym);
    }

    public String iqu() {
        assert (this.wyn > 0);
        return SFGamelogicInfo.sbz().dww(this.wyn);
    }
}

