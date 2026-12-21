// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class eds {
    public final SFGUID Mb;
    public float fgd = 0.0f;

    public eds(SFGUID sFGUID) {
        this.Mb = sFGUID;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFDurabilityReportCache: ItemGUID");
        stringBuilder.append(this.Mb);
        stringBuilder.append(" LastReportedDurability=");
        stringBuilder.append(this.fgd);
        return stringBuilder.toString();
    }
}

