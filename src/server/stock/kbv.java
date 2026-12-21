// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class kbv
extends fse {
    private final hrk jYR = new kfb(this);
    private final fyy jYS = new kff(this);

    public kbv(inx inx2) {
        this(inx2, inx2.bqe());
    }

    private kbv(inx inx2, ArrayList arrayList) {
        super(inx2, (List)arrayList);
        this.aD(true);
    }

    public kbv(kbv kbv2) {
        this(kbv2.bWy());
        this.i(kbv2);
    }

    public final inx bWy() {
        assert (this.isConstructed());
        return (inx)this.bLE();
    }

    public final void d(int n2, iya iya2) {
        assert (this.isConstructed());
        assert (((gxg)this.bWy().iv().get((int)n2)).bkK.a(iya2.bLE()));
        if (this.c(n2, iya2)) {
            this.bLH();
        }
    }

    public final void b(String string, iya iya2) {
        assert (this.isConstructed());
        assert (this.bWy().ae(string) != -1);
        int n2 = this.bWy().ae(string);
        this.d(n2, iya2);
    }

    public final void c(String string, iya iya2) {
        int n2 = this.bWy().a(string, iya2);
        this.d(n2, iya2);
    }

    @Override
    protected void ah() {
        this.aD(false);
    }

    private void aD(boolean bl2) {
        this.bWy().bHJ().a(bl2, this.jYR);
        this.bWy().bHK().a(bl2, this.jYS);
    }
}

