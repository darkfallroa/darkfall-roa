// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cbl
extends fhc {
    public int bta = 0;

    cbl() {
        super(12817);
    }

    public static cbl a(sf sf2, SFGUID sFGUID, int n2) {
        cbl cbl2 = (cbl)sf2.bR(12817);
        cbl2.hD(sFGUID);
        cbl2.bta = n2;
        return cbl2;
    }
}

