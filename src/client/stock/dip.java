// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class dip {
    public diq xbm = null;
    public SFGUID vpn = null;
    public SFGUID dhk = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSensorData: SensorType='");
        stringBuilder.append((Object)this.xbm.cgn());
        stringBuilder.append("' ObjectToSenseGUID=");
        stringBuilder.append(this.vpn);
        stringBuilder.append(" SensorGUID=");
        stringBuilder.append(this.dhk);
        return stringBuilder.toString();
    }
}

