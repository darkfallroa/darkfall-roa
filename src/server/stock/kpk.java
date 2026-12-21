// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kpk
extends lxm
implements hbm {
    public static final int kGm = 0;
    public static final int kGn = 1;
    public static final int kGo = 2;
    private int bu = -1;
    public int ia = -1;
    public SFGUID kT = null;

    kpk() {
        super(18720);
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

