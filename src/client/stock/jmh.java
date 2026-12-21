// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding;
import spenefett.gui.darkfall.managers.SFManagerForCitybuilding$SESSIONSTATE;

public class jmh
implements ndf {
    static final /* synthetic */ boolean auwf;
    final /* synthetic */ SFManagerForCitybuilding auwg;

    public jmh(SFManagerForCitybuilding sFManagerForCitybuilding) {
        this.auwg = sFManagerForCitybuilding;
    }

    public void aaa(exy exy2) {
        if (!auwf && !nfe.ahn(exy2)) {
            throw new AssertionError();
        }
        if (!auwf && this.auwg.auvw == SFManagerForCitybuilding$SESSIONSTATE.INACTIVE) {
            throw new AssertionError();
        }
        if (!auwf && this.auwg.auvv == null) {
            throw new AssertionError();
        }
        this.auwg.ack(exy2.agkx);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((exy)object);
    }

    static {
        auwf = !SFManagerForCitybuilding.class.desiredAssertionStatus();
    }
}

