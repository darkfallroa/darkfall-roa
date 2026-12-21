// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class iks {
    public SFGUID GUID = null;
    public SFGUID erA = null;
    public fxo dzq = null;

    public iks() {
    }

    public iks(SFGUID sFGUID, SFGUID sFGUID2, fxo fxo2) {
        this.GUID = sFGUID;
        this.erA = sFGUID2;
        this.dzq = fxo2;
    }

    public String toString() {
        if (this.GUID == null || this.erA == null || this.dzq == null) {
            return "Malformed Sensor!!!";
        }
        return "SFObjectInfoManagerSensor{GUID: " + this.GUID.toString() + ", ResponseGUID: " + this.erA.toString() + ", Key: " + this.dzq.toString() + "}";
    }
}

