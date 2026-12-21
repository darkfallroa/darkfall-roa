// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kgs
extends lxm
implements hbm {
    private int bu = -1;
    private SFGUID Uk = null;
    private int gcv = -1;

    kgs() {
        super(18727);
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

    public int caA() {
        return this.gcv;
    }

    public void Hh(int n2) {
        this.gcv = n2;
    }
}

