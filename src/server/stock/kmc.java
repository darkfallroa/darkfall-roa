// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class kmc {
    public evc kAa = null;
    public SFGUID dE = null;
    public SFGUID ab = null;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFSensorData: SensorType='");
        stringBuilder.append((Object)this.kAa.ba());
        stringBuilder.append("' ObjectToSenseGUID=");
        stringBuilder.append(this.dE);
        stringBuilder.append(" SensorGUID=");
        stringBuilder.append(this.ab);
        return stringBuilder.toString();
    }
}

