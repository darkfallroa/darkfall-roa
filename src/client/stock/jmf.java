// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

public class jmf
implements ndf {
    static final /* synthetic */ boolean auwb;
    final /* synthetic */ SFManagerForCitybuilding auwc;

    public jmf(SFManagerForCitybuilding sFManagerForCitybuilding) {
        this.auwc = sFManagerForCitybuilding;
    }

    public void aaa(eye eye2) {
        if (!auwb && !nfe.ahn(eye2)) {
            throw new AssertionError();
        }
        if (this.auwc.auvw == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            return;
        }
        if (!auwb && this.auwc.auvv == null) {
            throw new AssertionError();
        }
        this.auwc.auvw = SFManagerForCitybuilding$SESSIONSTATE.INACTIVE;
        this.auwc.auvg.say();
        this.auwc.auvv = null;
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((eye)object);
    }

    static {
        auwb = !SFManagerForCitybuilding.class.desiredAssertionStatus();
    }
}

