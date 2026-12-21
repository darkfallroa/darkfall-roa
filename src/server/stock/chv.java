// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class chv
extends dbm
implements hbm {
    private int bu = -1;
    private SFGUID aNd = null;
    private SFGUID mD = null;
    private SFGUID Uk = null;

    chv() {
        super(19969);
    }

    public SFGUID AY() {
        return this.aNd;
    }

    public void bB(SFGUID sFGUID) {
        this.aNd = sFGUID;
    }

    public SFGUID SE() {
        return this.mD;
    }

    public void dt(SFGUID sFGUID) {
        this.mD = sFGUID;
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID oy() {
        return this.Uk;
    }

    public void as(SFGUID sFGUID) {
        this.Uk = sFGUID;
    }
}

