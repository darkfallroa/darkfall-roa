// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ffp
extends fbc {
    public static final String gaY = "gui/quest_tab/questtab_icon_";
    public static final String gaZ = "gui/quest_tab/questtab_heading_";
    private final hcz bpj = new axm(this);
    public final gzh gba;
    private boolean Initialized;
    private final x gbb;
    private ikz[] gbc = new ikz[0];
    private int[] gbd;
    private int gbe;

    private lzk a(ffu ffu2, String string) {
        if (!hsj.bvJ().isDescendant(ffu2.aOz(), lft.lbr)) {
            return lzk.lEn;
        }
        String string2 = ffu2.kS().Name;
        if (string2 == null) {
            return lzk.lEn;
        }
        string2 = string + kqo.qR(string2) + ".dds";
        return new lzk(64, 64, string2);
    }

    protected ffp(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, x x2, ge ge2) {
        this(bcs2, string, sFPoint, sFSize, x2, new hkh(ge2, 2));
    }

    protected ffp(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, x x2, gzh gzh2) {
        super((hnf)bcs2, string, sFPoint, sFSize, x2.aj, gzh2, new int[]{300, 150});
        this.gbb = x2;
        this.gba = gzh2;
        this.ke(false);
    }

    public final void qF(int n2) {
        int n3 = this.aJL.aEJ();
        int n4 = this.aJL.yw(0);
        int n5 = n3 - n4;
        n4 = n2 - n5;
        n4 = Math.max(n4, this.aJH.kLs.eeJ);
        this.aJL.bt(0, n4);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        for (int i2 = 0; i2 < this.gbc.length; ++i2) {
            if (this.gbc[i2] == null) continue;
            this.gbc[i2].dispose();
            this.gbc[i2] = null;
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void a(int n2, int n3, int n4, int n5) {
        assert (this.Initialized);
        assert (n3 >= 0 && n3 <= n5);
        assert (n2 >= 0 && n2 <= n4);
        int n6 = n4 - n2 + 1;
        int n7 = this.gbc.length;
        if (n6 != n7) {
            for (int i2 = n6; i2 < n7; ++i2) {
                this.gbc[i2].dispose();
                this.gbc[i2] = null;
            }
            ikz[] ikzArray = new ikz[n6];
            System.arraycopy(this.gbc, 0, ikzArray, 0, Math.min(n7, n6));
            this.gbc = ikzArray;
        }
        int n8 = this.aJJ.getFieldCount();
        this.gbd = new int[n8];
        this.gbe = 0;
        for (int i3 = 1; i3 < this.gbd.length; ++i3) {
            int n9;
            this.gbd[i3] = n9 = this.a(SFDimension.HORIZONTAL, i3);
            this.gbe += n9;
        }
        super.a(n2, n3, n4, n5);
    }

    @Override
    protected void c(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        assert (this.Initialized);
        assert (kax.Gm(n3 + n5));
        int n10 = n4 - n2;
        ffu ffu2 = (ffu)this.et(n2 + n10);
        assert (ffu2 != null);
        if (this.gbc[n10] == null || !this.b(ffu2).isAssignableFrom(this.gbc[n10].getClass())) {
            if (this.gbc[n10] != null) {
                this.gbc[n10].dispose();
            }
            ikz ikz2 = this.c(ffu2) ? new maq(this, n10) : new asg(this, n10);
            this.gbc[n10] = ikz2;
        }
        this.gbd[0] = n8 - this.gbe;
        this.gbc[n10].a(ffu2, n2 + n10, n6, n7, this.gbd, n8, n9);
    }

    private Class b(ffu ffu2) {
        return this.c(ffu2) ? maq.class : asg.class;
    }

    protected int a(int n2, ffu ffu2) {
        assert (kax.Gm(n2));
        return this.c(ffu2) ? 80 : 37;
    }

    protected final boolean c(ffu ffu2) {
        return this.gba.eHq.c(ffu2);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        this.Ag().a(bl2, this.bpj);
    }

    static /* synthetic */ x a(ffp ffp2) {
        return ffp2.gbb;
    }

    static /* synthetic */ lzk a(ffp ffp2, ffu ffu2, String string) {
        return ffp2.a(ffu2, string);
    }

    static /* synthetic */ boolean b(ffp ffp2) {
        return ffp2.Initialized;
    }
}

