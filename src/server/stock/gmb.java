// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gmb
extends gcc {
    public static final int hsw = 1;
    public static final int hsx = 2;
    public static final int hsy = 4;
    public static final int hsz = 8;
    public static final int hsA = 16;
    private int hsB = 0;
    private hud[] hsC = null;
    private SFGUID[] hsD = null;

    gmb() {
        this.cd(2823);
    }

    public int bfE() {
        return this.hsB;
    }

    public void wz(int n2) {
        this.hsB = n2;
    }

    public hud[] bfF() {
        return this.hsC;
    }

    public void a(hud[] hudArray) {
        this.hsC = hudArray;
    }

    public SFGUID[] bfG() {
        return this.hsD;
    }

    public void k(SFGUID[] sFGUIDArray) {
        this.hsD = sFGUIDArray;
    }
}

