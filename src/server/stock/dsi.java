// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dsi {
    public SFGUID NP = null;
    public int iW = 0;
    public int eCG = -1;

    public boolean fE(SFGUID sFGUID) {
        return this.NP.equals(sFGUID);
    }

    public boolean equals(Object object) {
        if (object instanceof dsi) {
            dsi dsi2 = (dsi)object;
            return this.fE(dsi2.NP);
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMessageEventSink: EventListenerGUID=");
        stringBuilder.append(this.NP);
        stringBuilder.append(" EventID=");
        stringBuilder.append(this.iW);
        return stringBuilder.toString();
    }
}

