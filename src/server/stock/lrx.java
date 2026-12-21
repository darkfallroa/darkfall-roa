// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

public class lrx {
    public int iIq = SFClanPoliticsTypes.NEUTRAL.ordinal();
    public double brE = -1.0;

    public lrx() {
    }

    public lrx(azo azo2) {
        this.iIq = azo2.brD.ordinal();
        this.brE = azo2.brE;
    }

    public azo cqC() {
        azo azo2 = new azo();
        azo2.brD = SFClanPoliticsTypes.getValueByOrdinal(this.iIq);
        azo2.brE = this.brE;
        return azo2;
    }
}

