// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class ius {
    public SFGUID acH = null;
    public SFGUID HV = null;
    public SFGUID dD = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMonsterSessionInfo: SessionObjectGUID=");
        stringBuilder.append(this.acH);
        stringBuilder.append(" SystemOSGUID=");
        stringBuilder.append(this.HV);
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dD);
        return stringBuilder.toString();
    }
}

