// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lrv
extends fhc {
    public boolean aeo = false;
    public SFGUID lsS = null;

    lrv() {
        super(12807);
    }

    public static lrv c(sf sf2, SFGUID sFGUID, boolean bl2) {
        lrv lrv2 = (lrv)sf2.bR(12807);
        lrv2.aeo = bl2;
        lrv2.lsS = lrv2.cC();
        lrv2.hD(sFGUID);
        return lrv2;
    }
}

