// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bbj
extends fda
implements hbm {
    public static final int bvb = 1;
    public static final int bvc = 2;
    public static final int bvd = 4;
    public static final int bve = 8;
    public int bu = -1;
    public int bvf;

    @Deprecated
    private bbj() {
        super(0);
    }

    protected bbj(int n2) {
        super(n2);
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

