// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class knp
extends jac
implements hbm {
    public SFGUID fip = null;
    public SFGUID eKK = null;
    public int fiq = 0;
    public int bu = -1;

    knp() {
        super(17424);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID aBJ() {
        return this.fip;
    }

    public void gb(SFGUID sFGUID) {
        this.fip = sFGUID;
    }

    public SFGUID aBI() {
        return this.eKK;
    }

    public void ga(SFGUID sFGUID) {
        this.eKK = sFGUID;
    }

    public int aBH() {
        return this.fiq;
    }

    public void qf(int n2) {
        this.fiq = n2;
    }
}

