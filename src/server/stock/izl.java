// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;

public class izl
extends enm {
    public SFSpecialEffectConfig jqx = null;

    public izl() {
        super(14);
    }

    @Override
    public Object dK() {
        return this.jqx;
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        izl izl2 = (izl)enm2;
        izl2.jqx = this.jqx;
    }
}

