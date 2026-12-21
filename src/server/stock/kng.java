// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kng
implements ebl {
    private final ebl kBD;
    private final int X;
    private final int Y;
    private final int hFm;
    private final int bE;

    public kng(int n2, int n3, int n4, int n5, ebl ebl2) {
        assert (n2 >= 0);
        assert (n3 >= 0);
        assert (n4 >= 0);
        assert (n5 >= 0);
        assert (n2 + n4 <= ebl2.getWidth());
        assert (n3 + n5 <= ebl2.getHeight());
        this.kBD = ebl2;
        this.X = n2;
        this.Y = n3;
        this.hFm = n4;
        this.bE = n5;
    }

    @Override
    public final int getWidth() {
        return this.hFm;
    }

    @Override
    public final int getHeight() {
        return this.bE;
    }

    @Override
    public boolean aA(int n2, int n3) {
        assert (n2 >= 0 && n2 < this.hFm);
        assert (n3 >= 0 && n3 < this.bE);
        return this.kBD.aA(this.X + n2, this.Y + n3);
    }
}

