// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class DfSlayerRNX
implements Comparator {
    final DfSlayerConfig coyb;
    final String coyc;

    DfSlayerRNX(DfSlayerConfig dfSlayerConfig, String string) {
        this.coyb = dfSlayerConfig;
        this.coyc = string;
    }

    public int aaa(DfSlayerROF dfSlayerROF, DfSlayerROF dfSlayerROF2) {
        return Float.compare(this.coyb.getCampDistance(this.coyc, dfSlayerROF.jrv), this.coyb.getCampDistance(this.coyc, dfSlayerROF2.jrv));
    }

    public int compare(Object object, Object object2) {
        return this.aaa((DfSlayerROF)object, (DfSlayerROF)object2);
    }
}

