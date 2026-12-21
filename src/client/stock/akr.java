// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class akr {
    public static final int emj = 1;
    public static final int emk = 2;
    public static final int eml = 4;
    public static final int emm = 8;
    public static final int emn = 16;
    public static final int emo = 32;
    public static final int emp = 64;
    public static final int emq = 128;
    public static final int emr = 256;
    public static final int ems = 512;
    public final SFGUID emt;
    public final SFGUID emu;
    public final float emv;
    public final int emw;
    private double emx;

    public akr(SFGUID sFGUID, SFGUID sFGUID2, int n, float f) {
        this.emt = sFGUID;
        this.emu = sFGUID2;
        this.emw = n;
        this.emv = f;
        this.emx = 0.0;
    }

    public boolean aar(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.emx + (double)this.emv) {
            this.emx = sFGameTime.TotalTime;
            return true;
        }
        return false;
    }
}

