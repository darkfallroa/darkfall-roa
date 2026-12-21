// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;

public class fj
extends lxm {
    public static final int iv = 0;
    public static final int iw = 1;
    public static final int ix = 2;
    public static final int iy = 3;
    public static final int iz = 4;
    public static final int iA = 5;
    public static final int iB = 6;
    public static final int iC = 7;
    public static final int iD = 8;
    public int iE = 0;
    public int ResourceType = -1;
    public int iF = SFCityType.Unknown.ordinal();

    fj() {
        super(18713);
    }

    public int dx() {
        return this.iE;
    }

    public void R(int n2) {
        this.iE = n2;
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }
}

