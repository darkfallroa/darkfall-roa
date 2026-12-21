// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class efj
extends jnc
implements hbm {
    public SFGUID fip = null;
    public SFGUID eKK = null;
    public int fiq = 0;
    public int bu = -1;

    efj() {
        super(13859);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public int aBH() {
        return this.fiq;
    }

    public void qf(int n2) {
        this.fiq = n2;
    }

    public SFGUID aBI() {
        return this.eKK;
    }

    public void ga(SFGUID sFGUID) {
        this.eKK = sFGUID;
    }

    public SFGUID aBJ() {
        return this.fip;
    }

    public void gb(SFGUID sFGUID) {
        this.fip = sFGUID;
    }
}

