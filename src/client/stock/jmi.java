// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

public class jmi
implements ndf {
    static final /* synthetic */ boolean auwh;
    final /* synthetic */ SFManagerForCitybuilding auwi;

    public jmi(SFManagerForCitybuilding sFManagerForCitybuilding) {
        this.auwi = sFManagerForCitybuilding;
    }

    public void aaa(eya eya2) {
        if (!auwh && this.auwi.auvw == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!auwh && this.auwi.auvv == null) {
            throw new AssertionError();
        }
        if (this.auwi.auvv != eya2.aej()) {
            return;
        }
        if (eya2.agld != this.auwi.auvx.almk.Type) {
            return;
        }
        this.auwi.auvk.clear();
        this.auwi.auvw = SFManagerForCitybuilding$SESSIONSTATE.ITEMS;
        this.auwi.auvg.say();
        this.auwi.aaa(eya2.agkz, eya2.agla, eya2.aglb, eya2.aglc);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eya)object);
    }

    static {
        auwh = !SFManagerForCitybuilding.class.desiredAssertionStatus();
    }
}

