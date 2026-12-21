// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class ccs {
    public final SFGUID ohk;
    public float ohl = 0.0f;

    public ccs(SFGUID sFGUID) {
        this.ohk = sFGUID;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFDurabilityReportCache: ItemGUID");
        stringBuilder.append(this.ohk);
        stringBuilder.append(" LastReportedDurability=");
        stringBuilder.append(this.ohl);
        return stringBuilder.toString();
    }
}

