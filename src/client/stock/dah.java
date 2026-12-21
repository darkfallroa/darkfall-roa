// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.city.SFTimeRangeConfig;

class dah
implements Comparator {
    dah() {
    }

    public int aaa(SFTimeRangeConfig sFTimeRangeConfig, SFTimeRangeConfig sFTimeRangeConfig2) {
        return dag.aaa(sFTimeRangeConfig) - dag.aaa(sFTimeRangeConfig2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFTimeRangeConfig)object, (SFTimeRangeConfig)object2);
    }
}

