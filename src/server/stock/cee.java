// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class cee
extends SFMessageBase {
    public sk dAn;
    public int bu;

    public static final cee a(sf sf2, sk sk2) {
        assert (sk2 != null);
        assert (sk2.NS != null);
        cee cee2 = (cee)sf2.bR(18181);
        cee2.hD(bvd.cXc);
        cee2.dAn = sk2;
        return cee2;
    }

    public cee() {
        super(18181);
    }
}

