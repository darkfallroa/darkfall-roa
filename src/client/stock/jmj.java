// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

public class jmj
implements ndf {
    static final /* synthetic */ boolean auwj;
    final /* synthetic */ SFManagerForCitybuilding auwk;

    public jmj(SFManagerForCitybuilding sFManagerForCitybuilding) {
        this.auwk = sFManagerForCitybuilding;
    }

    public void aaa(eyj eyj2) {
        if (!auwj && this.auwk.auvw != SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!auwj && eyj2.aej() == null) {
            throw new AssertionError();
        }
        this.auwk.auvv = eyj2.aej();
        this.auwk.auvw = SFManagerForCitybuilding$SESSIONSTATE.MAINTENANCE;
        this.auwk.auvg.say();
        this.auwk.aaa(eyj2.kxr, eyj2.kxq);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eyj)object);
    }

    static {
        auwj = !SFManagerForCitybuilding.class.desiredAssertionStatus();
    }
}

