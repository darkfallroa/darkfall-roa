// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class ail {
    public SFGUID GUID = null;
    public SFGUID dph = null;
    public amm dpi = null;

    public ail() {
    }

    public ail(SFGUID sFGUID, SFGUID sFGUID2, amm amm2) {
        this.GUID = sFGUID;
        this.dph = sFGUID2;
        this.dpi = amm2;
    }

    public String toString() {
        if (this.GUID == null || this.dph == null || this.dpi == null) {
            return "Malformed Sensor!!!";
        }
        return "SFObjectInfoManagerSensor{GUID: " + this.GUID.toString() + ", ResponseGUID: " + this.dph.toString() + ", Key: " + this.dpi.toString() + "}";
    }
}

