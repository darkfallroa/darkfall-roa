// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gry {
    private static final boolean bX = false;
    public SFGUID dD = null;
    public cvq hCr = null;
    public SFGUID acH = null;
    public SFGUID UG = null;
    public SFGUID egU = null;
    public SFGUID bp = null;
    public SFGUID hCs = null;
    public SFGUID aNO = null;
    public int eqa = 0;
    public boolean hCt = false;
    public boolean hCu = false;
    public boolean eai = false;
    public boolean hCv = false;
    public boolean hCw = false;
    public boolean hCx = false;
    public boolean hCy = false;
    public boolean hCz = false;
    public int hCA = 0;

    public boolean bjb() {
        if (!this.hCt) {
            return false;
        }
        if (!this.hCu) {
            return false;
        }
        if (!this.eai) {
            return false;
        }
        if (!this.hCv) {
            return false;
        }
        if (!this.hCw) {
            return false;
        }
        if (this.hCA < this.eqa) {
            return false;
        }
        if (!this.hCx) {
            return false;
        }
        if (!this.hCy) {
            return false;
        }
        return this.hCz;
    }

    public void reset() {
        this.hCt = false;
        this.hCu = false;
        this.eai = false;
        this.hCv = false;
        this.hCw = false;
        this.hCx = false;
        this.hCy = false;
        this.hCz = false;
        this.hCA = 0;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCharacterObjectInfo: CreatureObjectGUID=");
        stringBuilder.append(this.egU);
        stringBuilder.append(" MeshObjectGUID=");
        stringBuilder.append(this.bp);
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dD);
        return stringBuilder.toString();
    }
}

