// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;

class rnx
implements Comparator {
    final /* synthetic */ SFSlayerConfig coyb;
    final /* synthetic */ String coyc;

    rnx(SFSlayerConfig sFSlayerConfig, String string) {
        this.coyb = sFSlayerConfig;
        this.coyc = string;
    }

    public int aaa(rof rof2, rof rof3) {
        return Float.compare(this.coyb.getCampDistance(this.coyc, rof2.jrv), this.coyb.getCampDistance(this.coyc, rof3.jrv));
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((rof)object, (rof)object2);
    }
}

