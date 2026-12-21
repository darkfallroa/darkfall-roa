// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dxa {
    private static final boolean aade = false;
    public SFGUID dny = null;
    public gwx aadf = null;
    public SFGUID dgi = null;
    public SFGUID dpj = null;
    public SFGUID ejf = null;
    public SFGUID dho = null;
    public SFGUID aadg = null;
    public SFGUID odg = null;
    public int aadh = 0;
    public boolean aadi = false;
    public boolean aadj = false;
    public boolean aadk = false;
    public boolean aadl = false;
    public boolean aadm = false;
    public boolean aadn = false;
    public boolean aado = false;
    public boolean aadp = false;
    public int aadq = 0;

    public boolean kai() {
        if (!this.aadi) {
            return false;
        }
        if (!this.aadj) {
            return false;
        }
        if (!this.aadk) {
            return false;
        }
        if (!this.aadl) {
            return false;
        }
        if (!this.aadm) {
            return false;
        }
        if (this.aadq < this.aadh) {
            return false;
        }
        if (!this.aadn) {
            return false;
        }
        if (!this.aado) {
            return false;
        }
        return this.aadp;
    }

    public void reset() {
        this.aadi = false;
        this.aadj = false;
        this.aadk = false;
        this.aadl = false;
        this.aadm = false;
        this.aadn = false;
        this.aado = false;
        this.aadp = false;
        this.aadq = 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCharacterObjectInfo: CreatureObjectGUID=");
        stringBuilder.append(this.ejf);
        stringBuilder.append(" MeshObjectGUID=");
        stringBuilder.append(this.dho);
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dny);
        return stringBuilder.toString();
    }
}

