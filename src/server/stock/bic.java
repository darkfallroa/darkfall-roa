// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bic
extends SFMessageBase {
    public boolean aeo;

    public static final bic b(sf sf2, SFGUID sFGUID, boolean bl2) {
        bic bic2 = (bic)sf2.bR(18177);
        bic2.h(sFGUID, bl2);
        return bic2;
    }

    public bic() {
        super(18177);
    }

    private void h(SFGUID sFGUID, boolean bl2) {
        this.aeo = bl2;
        this.l(sFGUID);
        this.hD(bvd.cXc);
    }
}

