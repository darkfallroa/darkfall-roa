// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;

public class bpn {
    public int max = SFClanPoliticsTypes.NEUTRAL.ordinal();
    public double azy = -1.0;

    public bpn() {
    }

    public bpn(bpm bpm2) {
        this.max = bpm2.maw.ordinal();
        this.azy = bpm2.azy;
    }

    public bpm erp() {
        bpm bpm2 = new bpm();
        bpm2.maw = SFClanPoliticsTypes.getValueByOrdinal(this.max);
        bpm2.azy = this.azy;
        return bpm2;
    }
}

