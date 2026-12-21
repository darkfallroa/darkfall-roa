// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class dxo {
    public int nhn = -1;
    public int aake = 0;
    public SFGUID afs = null;
    public SFGUID aakf = null;
    public boolean aakg = false;

    public boolean ber(SFGUID sFGUID) {
        assert (this.aakf != null);
        assert (sFGUID != null);
        return this.aakf.equals(sFGUID);
    }

    public boolean equals(Object object) {
        if (object instanceof dxo) {
            dxo dxo2 = (dxo)object;
            if (this.afs.equals(dxo2.afs) && this.aakf.equals(dxo2.aakf)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObjectStatusObserver: RequestingObjectGUID=");
        stringBuilder.append(this.afs);
        stringBuilder.append(" ObservationType=");
        stringBuilder.append(this.aake);
        stringBuilder.append(" ObjectToObserveGUID=");
        stringBuilder.append(this.aakf);
        return stringBuilder.toString();
    }
}

