// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class lcl {
    public static final int kUH = 1;
    public static final int kUI = 2;
    public static final int kUJ = 4;
    public static final int kUK = 8;
    public static final int kUL = 16;
    public static final int kUM = 32;
    public static final int kUN = 64;
    public static final int dyW = 128;
    public static final int kUO = 256;
    public static final int kUP = 512;
    public final SFGUID kUQ;
    public final SFGUID GUID;
    public final float drE;
    public final int drF;
    private double kUR;

    public lcl(SFGUID sFGUID, SFGUID sFGUID2, int n2, float f2) {
        this.kUQ = sFGUID;
        this.GUID = sFGUID2;
        this.drF = n2;
        this.drE = f2;
        this.kUR = 0.0;
    }

    public boolean ad(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime >= this.kUR + (double)this.drE) {
            this.kUR = sFGameTime.TotalTime;
            return true;
        }
        return false;
    }
}

