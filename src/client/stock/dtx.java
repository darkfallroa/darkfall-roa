// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dtx {
    private final double zfx;
    private final double zfy;
    private final SFGUID zfz;
    private final boolean zga;
    private dty zgb;

    public dtx(double d, double d2, SFGUID sFGUID, boolean bl) {
        this.zfx = d;
        this.zfy = d2;
        this.zfz = sFGUID;
        this.zga = bl;
    }

    public void aah(dty dty2) {
        if (this.zgb != null) {
            nhv.acz("SFTimedPlayerDamageEvent", "Attempted to set player info after it was already set");
            return;
        }
        if (!dty2.boo().equals(this.zfz)) {
            return;
        }
        this.zgb = dty2;
    }

    public double jny() {
        return this.zfx;
    }

    public dty jnz() {
        return this.zgb;
    }

    public double gam() {
        return this.zfy;
    }

    public boolean joa() {
        return this.zga;
    }

    public boolean job() {
        return this.zgb != null;
    }

    public SFGUID boo() {
        return this.zfz;
    }

    public String toString() {
        return "SFTimedPlayerDamageEvent{Magnitude=" + this.zfx + ", Timestamp=" + this.zfy + ", PSOGUID=" + String.valueOf(this.zfz) + ", LastHit=" + this.zga + ", PlayerInfo=" + String.valueOf(this.zgb) + "}";
    }
}

