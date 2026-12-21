// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class mep
extends mez {
    public static final int bjhn = 1;
    public static final int bjho = 2;
    public int bjhp = 0;
    public boolean bjhq;
    public SFColorRGBA bjhr = new SFColorRGBA(SFColorRGBA.BRIGHT_WHITE);

    public mep() {
        this.aft = 12;
    }

    public int qtv() {
        return this.bjhp;
    }

    public void dmo(int n) {
        this.bjhp = n;
    }

    public boolean qtw() {
        return this.bjhq;
    }

    public void bjl(boolean bl) {
        this.bjhq = bl;
    }

    public SFColorRGBA qtx() {
        return this.bjhr;
    }

    public void ach(SFColorRGBA sFColorRGBA) {
        this.bjhr = sFColorRGBA;
    }
}

