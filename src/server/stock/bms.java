// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bms
extends jnc
implements hbm {
    private int bu = -1;
    private boolean cET = false;
    private int cEU = -1;
    private SFGUID[] kd = null;
    private int[] cEV = null;

    bms() {
        super(13905);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public boolean SH() {
        return this.cET;
    }

    public void dm(boolean bl2) {
        this.cET = bl2;
    }

    public int SI() {
        return this.cEU;
    }

    public void iy(int n2) {
        this.cEU = n2;
    }

    public SFGUID[] eh() {
        return this.kd;
    }

    public void b(SFGUID[] sFGUIDArray) {
        this.kd = sFGUIDArray;
    }

    public int[] SJ() {
        return this.cEV;
    }

    public void m(int[] nArray) {
        this.cEV = nArray;
    }
}

