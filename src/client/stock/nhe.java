// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class nhe {
    public SFGUID ahsc = null;
    public int pnz = 0;
    public int bthu = -1;

    public boolean bng(SFGUID sFGUID) {
        return this.ahsc.equals(sFGUID);
    }

    public boolean equals(Object object) {
        if (object instanceof nhe) {
            nhe nhe2 = (nhe)object;
            return this.bng(nhe2.ahsc);
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMessageEventSink: EventListenerGUID=");
        stringBuilder.append(this.ahsc);
        stringBuilder.append(" EventID=");
        stringBuilder.append(this.pnz);
        return stringBuilder.toString();
    }
}

