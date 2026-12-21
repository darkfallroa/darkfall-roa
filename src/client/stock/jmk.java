// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

public class jmk
implements ndf {
    static final /* synthetic */ boolean auwl;
    final /* synthetic */ SFManagerForCitybuilding auwm;

    public jmk(SFManagerForCitybuilding sFManagerForCitybuilding) {
        this.auwm = sFManagerForCitybuilding;
    }

    public void aaa(eyk eyk2) {
        if (!auwl && !nfe.ahn(eyk2)) {
            throw new AssertionError();
        }
        if (this.auwm.auvw == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            return;
        }
        if (!auwl && this.auwm.auvv == null) {
            throw new AssertionError();
        }
        this.auwm.auvw = SFManagerForCitybuilding$SESSIONSTATE.INACTIVE;
        this.auwm.auvg.say();
        this.auwm.auvv = null;
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eyk)object);
    }

    static {
        auwl = !SFManagerForCitybuilding.class.desiredAssertionStatus();
    }
}

