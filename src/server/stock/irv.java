// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class irv
extends jac
implements hbm {
    public SFGUID fip = null;
    public SFGUID eKK = null;
    public int fiq = 0;
    public String qo = null;
    public int bu = -1;

    irv() {
        super(17428);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public final SFGUID aBJ() {
        return this.fip;
    }

    public final void gb(SFGUID sFGUID) {
        this.fip = sFGUID;
    }

    public final SFGUID aBI() {
        return this.eKK;
    }

    public final void ga(SFGUID sFGUID) {
        this.eKK = sFGUID;
    }

    public final int aBH() {
        return this.fiq;
    }

    public final void qf(int n2) {
        this.fiq = n2;
    }

    public final String wC() {
        return this.qo;
    }

    public final void ca(String string) {
        this.qo = string;
    }
}

