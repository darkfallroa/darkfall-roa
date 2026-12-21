// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class cxy {
    private int skm;
    private String skn;
    private int sko;

    public final int hpi() {
        return this.skm;
    }

    public final String hpj() {
        return SFGamelogicInfo.sby().dww(this.skm);
    }

    public final void blo(int n) {
        this.skm = n;
    }

    public final String hpk() {
        return this.skn;
    }

    public final void apd(String string) {
        this.skn = string;
    }

    public final int hpl() {
        return this.sko;
    }

    public final void blp(int n) {
        this.sko = n;
    }
}

