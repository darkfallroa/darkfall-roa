// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class mbk
extends mbb {
    public SFGUID lms = null;
    public SFGUID ngk;
    public String ngj = null;
    public bml aggw = null;
    public SFGUID kzm = null;
    public float kzu = 0.0f;
    public float kzv = 0.0f;
    public SFGUID fid;
    public int afsf = SFRaceAlliance.UNKNOWN.ordinal();
    public long kzc = -1L;

    public boolean qsf() {
        return this.ngk != null;
    }

    public boolean qsg() {
        return this.afsf != SFRaceAlliance.UNKNOWN.ordinal();
    }
}

