// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

public class jmg
implements ndf {
    static final /* synthetic */ boolean auwd;
    final /* synthetic */ SFManagerForCitybuilding auwe;

    public jmg(SFManagerForCitybuilding sFManagerForCitybuilding) {
        this.auwe = sFManagerForCitybuilding;
    }

    public void aaa(eyb eyb2) {
        if (!auwd && !nfe.ahn(eyb2)) {
            throw new AssertionError();
        }
        if (!auwd && this.auwe.auvw == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!auwd && this.auwe.auvv == null) {
            throw new AssertionError();
        }
        if (this.auwe.auvv != eyb2.aej()) {
            return;
        }
        if (eyb2.agld != this.auwe.auvx.almk.Type) {
            return;
        }
        this.auwe.aaa(eyb2.agkz, eyb2.agla, eyb2.aglb, eyb2.aglc);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eyb)object);
    }

    static {
        auwd = !SFManagerForCitybuilding.class.desiredAssertionStatus();
    }
}

