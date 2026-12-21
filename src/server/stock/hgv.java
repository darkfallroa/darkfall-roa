// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hgv
extends lnv
implements hbm {
    public static final int hXh = 0;
    public static final int hXi = 1;
    public int bu = -1;
    public SFGUID cT = null;
    public SFGUID hXj = null;
    public int hXk = -1;

    hgv() {
        super(11109);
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

