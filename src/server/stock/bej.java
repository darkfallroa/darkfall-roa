// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bej
extends lxm
implements hbm {
    private int bu = -1;
    public SFGUID cml = null;
    public int cmm = -1;
    public boolean cmn = false;

    bej() {
        super(18711);
    }

    public SFGUID Kp() {
        return this.cml;
    }

    public void cK(SFGUID sFGUID) {
        this.cml = sFGUID;
    }

    public int Kq() {
        return this.cmm;
    }

    public void hk(int n2) {
        this.cmm = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

