// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.util.SFGUID;

public class mfk
extends SFRenderResponseBase {
    private SFGUID dhk;
    private int bjtn;
    private int bjto;
    private int bjtp;
    private int bjtq;
    private boolean bjtr;

    public mfk() {
        this.ago = 2;
    }

    public final int qzb() {
        return this.bjto;
    }

    public final void dnu(int n) {
        this.bjto = n;
    }

    public final int qzc() {
        return this.bjtp;
    }

    public final void dnv(int n) {
        this.bjtp = n;
    }

    public final int qzd() {
        return this.bjtq;
    }

    public final void dnw(int n) {
        this.bjtq = n;
    }

    public final int qze() {
        return this.bjtn;
    }

    public final void dnx(int n) {
        this.bjtn = n;
    }

    public final boolean qzf() {
        return this.bjtr;
    }

    public final void blr(boolean bl) {
        this.bjtr = bl;
    }

    public final SFGUID qzg() {
        return this.dhk;
    }

    public final void blv(SFGUID sFGUID) {
        this.dhk = sFGUID;
    }
}

