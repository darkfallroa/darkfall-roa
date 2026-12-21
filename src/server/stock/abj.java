// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class abj {
    public int bu = -1;
    public int ri = 0;
    public SFGUID ada = null;
    public SFGUID rj = null;
    public boolean adb = false;

    public boolean aL(SFGUID sFGUID) {
        assert (this.rj != null);
        assert (sFGUID != null);
        return this.rj.equals(sFGUID);
    }

    public boolean equals(Object object) {
        if (object instanceof abj) {
            abj abj2 = (abj)object;
            if (this.ada.equals(abj2.ada) && this.rj.equals(abj2.rj)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectStatusObserver: RequestingObjectGUID=");
        stringBuilder.append(this.ada);
        stringBuilder.append(" ObservationType=");
        stringBuilder.append(this.ri);
        stringBuilder.append(" ObjectToObserveGUID=");
        stringBuilder.append(this.rj);
        return stringBuilder.toString();
    }
}

