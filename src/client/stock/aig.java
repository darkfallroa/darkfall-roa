// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class aig {
    public SFGUID dgi = null;
    public SFGUID del = null;
    public SFGUID dny = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMonsterSessionInfo: SessionObjectGUID=");
        stringBuilder.append(this.dgi);
        stringBuilder.append(" SystemOSGUID=");
        stringBuilder.append(this.del);
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dny);
        return stringBuilder.toString();
    }
}

