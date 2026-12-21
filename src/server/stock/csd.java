// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class csd
extends cwg {
    public int bsq = 0;

    csd() {
        super(12290);
    }

    public static csd b(sf sf2, SFGUID sFGUID, int n2) {
        csd csd2 = (csd)sf2.bR(12290);
        csd2.hD(sFGUID);
        csd2.bsq = n2;
        return csd2;
    }
}

