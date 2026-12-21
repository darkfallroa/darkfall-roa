// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class khd
extends mab {
    public String krl;
    public String bni;

    public static khd a(sf sf2, SFGUID sFGUID, String string, String string2, String string3) {
        khd khd2 = (khd)sf2.bR(2308);
        khd2.vj = sFGUID;
        khd2.krl = string;
        khd2.bni = string2;
        khd2.bmb = string3;
        return khd2;
    }

    khd() {
        super(2308);
    }
}

