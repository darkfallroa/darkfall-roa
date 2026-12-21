// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class mbl
extends mbb {
    public SFGUID lms;
    public SFGUID ngk;
    public String ngj;
    public mbp bjbp;
    public SFGUID kzm;
    public float kzu = 0.0f;
    public float kzv = 0.0f;
    public int afsf = SFRaceAlliance.UNKNOWN.ordinal();
    public long kzc = -1L;

    private mbl() {
    }

    public mbl(mbk mbk2) {
        this.aae(mbk2);
    }

    public mbk qsh() {
        mbk mbk2 = new mbk();
        mbk2.lms = this.lms;
        mbk2.ngk = this.ngk;
        mbk2.aggw = this.bjbp.qsk();
        mbk2.ngj = this.ngj;
        mbk2.kzm = this.kzm;
        mbk2.afsf = this.afsf;
        mbk2.kzc = this.kzc;
        mbk2.kzu = this.kzu;
        mbk2.kzv = this.kzv;
        return mbk2;
    }

    private void aae(mbk mbk2) {
        this.lms = mbk2.lms;
        this.ngk = mbk2.ngk;
        this.ngj = mbk2.ngj;
        this.bjbp = new mbp(mbk2.aggw);
        this.kzm = mbk2.kzm;
        this.afsf = mbk2.afsf;
        this.kzc = mbk2.kzc;
        this.kzu = mbk2.kzu;
        this.kzv = mbk2.kzv;
    }
}

