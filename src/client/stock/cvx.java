// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class cvx {
    private SFGUID mvx;
    private String dqz;
    private String dra;
    private boolean rzg;

    public static final int bkj(int n) {
        int n2 = 0;
        if (n == SFResourceConstants.vdz) {
            n2 = 4;
        } else if (n == SFResourceConstants.vea) {
            n2 = 9;
        } else assert (false);
        return n2;
    }

    public final SFGUID hjv() {
        return this.mvx;
    }

    public final void axm(SFGUID sFGUID) {
        this.mvx = sFGUID;
    }

    public final String hjw() {
        return this.dqz;
    }

    public final void aow(String string) {
        this.dqz = string;
    }

    public final String hjx() {
        return this.dra;
    }

    public final void aox(String string) {
        this.dra = string;
    }

    public nlg hjy() {
        return new nmc(this.dqz + " " + this.dra);
    }

    public final boolean hjz() {
        return this.rzg;
    }

    public final void apg(boolean bl) {
        this.rzg = bl;
    }
}

