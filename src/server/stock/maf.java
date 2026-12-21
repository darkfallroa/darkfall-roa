// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class maf
extends ayp {
    public static final int lEK = 1;
    public static final int lEL = 2;
    public int lEM = 0;
    public boolean lEN;
    public SFColorRGBA lEO = new SFColorRGBA(SFColorRGBA.BRIGHT_WHITE);

    public maf() {
        this.ia = 12;
    }

    public int cuK() {
        return this.lEM;
    }

    public void Mq(int n2) {
        this.lEM = n2;
    }

    public boolean cuL() {
        return this.lEN;
    }

    public void pQ(boolean bl2) {
        this.lEN = bl2;
    }

    public SFColorRGBA cuM() {
        return this.lEO;
    }

    public void ad(SFColorRGBA sFColorRGBA) {
        this.lEO = sFColorRGBA;
    }
}

