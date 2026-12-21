// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;

public class exs
extends ewy {
    public static final int agkl = 0;
    public static final int agkm = 1;
    public static final int agkn = 2;
    public static final int agko = 3;
    public static final int agkp = 4;
    public static final int agkq = 5;
    public static final int agkr = 6;
    public static final int agks = 7;
    public static final int agkt = 8;
    public int aftq = 0;
    public int ResourceType = -1;
    public int kxq = SFCityType.Unknown.ordinal();

    exs() {
        super(18713);
    }

    public int krk() {
        return this.aftq;
    }

    public void cjk(int n) {
        this.aftq = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }
}

