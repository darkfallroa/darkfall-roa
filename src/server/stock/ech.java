// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ech
extends SFMessageBase {
    public lni[] fei;

    public static final ech a(hql hql2, SFGUID sFGUID, lni[] lniArray) {
        ech ech2 = (ech)hql2.bV(18178);
        ech2.a(sFGUID, lniArray);
        return ech2;
    }

    public ech() {
        super(18178);
    }

    protected void a(SFGUID sFGUID, lni[] lniArray) {
        this.fei = lniArray;
        this.l(bvd.cXc);
        this.hD(sFGUID);
    }
}

