// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

public class jme
implements ndf {
    static final /* synthetic */ boolean auvz;
    final /* synthetic */ SFManagerForCitybuilding auwa;

    public jme(SFManagerForCitybuilding sFManagerForCitybuilding) {
        this.auwa = sFManagerForCitybuilding;
    }

    public void aaa(eyd eyd2) {
        if (!auvz && this.auwa.auvw != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!auvz && eyd2.aej() == null) {
            throw new AssertionError();
        }
        this.auwa.auvv = eyd2.aej();
        this.auwa.auvm.clear();
        this.auwa.auvw = SFManagerForCitybuilding$SESSIONSTATE.CATEGORIES;
        this.auwa.auvg.say();
        this.auwa.ack(eyd2.agkx);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eyd)object);
    }

    static {
        auvz = !SFManagerForCitybuilding.class.desiredAssertionStatus();
    }
}

