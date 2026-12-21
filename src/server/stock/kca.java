// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kca
extends an {
    private final lnm jZa;
    public final SFSize hU;
    public final SFSize hV;
    public final kkb lg;
    private final eys jZb = new eys();
    protected final hcz hVJ;
    private final hcz jZc = new fml(this);
    private final hcz jZd = new fmh(this);
    private boolean Initialized;
    private int alU;
    private boolean jZe;
    private eqi jOv;
    private int jZf;

    public kca(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lnm lnm2, yh ... yhArray) {
        this(hnf2, string, sFPoint, sFSize, lnm2, true, new ArrayList<yh>(Arrays.asList(yhArray)));
    }

    private kca(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lnm lnm2, boolean bl2, List list) {
        this(hnf2, string, sFPoint, sFSize, lnm2, list);
        assert (kax.nt(bl2));
        assert (list.size() == 0);
    }

    public kca(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lnm lnm2, List list) {
        super(hnf2, string, sFPoint, sFSize);
        SFSize sFSize2 = null;
        SFSize sFSize3 = null;
        hcz hcz2 = null;
        kkb kkb2 = null;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            yh yh2 = (yh)iterator.next();
            if (yh2 instanceof et) {
                et et2 = (et)yh2;
                sFSize2 = et2.hU;
                sFSize3 = et2.hV;
            } else if (yh2 instanceof coz) {
                hcz2 = ((coz)yh2).buG;
            } else {
                if (!(yh2 instanceof go)) continue;
                kkb2 = ((go)yh2).lg;
            }
            iterator.remove();
        }
        if (sFSize2 == null) {
            sFSize2 = new SFSize(0, 0);
        }
        assert (lnm2 != null);
        assert (sFSize2 == null || sFSize.W >= sFSize2.W);
        assert (sFSize2 == null || sFSize.H >= sFSize2.H);
        assert (sFSize3 == null || sFSize.W <= sFSize3.W);
        assert (sFSize3 == null || sFSize.H <= sFSize3.H);
        this.jZa = lnm2;
        this.hU = sFSize2;
        this.hV = sFSize3;
        this.hVJ = hcz2;
        if (kkb2 == null) {
            kkb2 = new kkb(hnf2, null, SFPoint.ZERO, sFSize, lnm2.Tl);
        }
        this.lg = kkb2;
        this.c(this.lg);
        this.lg.a(new iye(this));
    }

    public final void bWz() {
        this.hVJ.w();
    }

    public gve bWA() {
        return this.jZb;
    }

    public boolean abX() {
        return this.lg.adO().abX();
    }

    public final void y(eqi eqi2) {
        assert (!this.Initialized);
        assert (eqi2 != null);
        assert (this.jOv == null);
        this.jOv = eqi2;
    }

    public final eqi bTL() {
        return this.jOv;
    }

    public final int getClientX() {
        return this.jZa.Tl.bIu();
    }

    public final int getClientY() {
        return this.jZa.Tl.bIv();
    }

    public final SFRectangle getClientRect() {
        int n2 = this.jZa.Tl.bIu();
        int n3 = this.jZa.Tl.bIv();
        int n4 = this.jZa.Tl.bIw();
        int n5 = this.jZa.Tl.bIx();
        int n6 = Math.max(0, this.getWidth() - (n2 + n4));
        int n7 = Math.max(0, this.getHeight() - (n3 + n5));
        return new SFRectangle(n2, n3, n6, n7);
    }

    public final SFPoint bWB() {
        int n2 = this.jZa.Tl.bIu();
        int n3 = this.jZa.Tl.bIv();
        return new SFPoint(n2, n3);
    }

    public final SFSize bWC() {
        int n2 = this.jZa.Tl.bIu();
        int n3 = this.jZa.Tl.bIv();
        int n4 = this.jZa.Tl.bIw();
        int n5 = this.jZa.Tl.bIx();
        return new SFSize(this.getWidth() - (n2 + n4), this.getHeight() - (n3 + n5));
    }

    public final lnm bWD() {
        return this.jZa;
    }

    public final void bWE() {
        if (this.jZf > 0) {
            return;
        }
        ++this.jZf;
        SFSize sFSize = this.jOv.getSize();
        sFSize = sFSize.h(this.jZa.Tl.bIy());
        this.e(sFSize);
        --this.jZf;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        assert (this.jOv != null);
        super.A();
        this.Initialized = true;
        this.jOv.j(this.getClientRect());
        this.c(this.jOv);
        this.bWE();
        this.k(true);
        this.hF();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.hF();
    }

    @Override
    protected SFSize b(SFSize sFSize) {
        if (this.hU != null) {
            sFSize = SFSize.b(sFSize, this.hU);
        }
        sFSize = SFSize.b(sFSize, this.jZa.Tl.bIB());
        if (this.hV != null) {
            sFSize = SFSize.a(sFSize, this.hV);
        }
        sFSize = SFSize.a(sFSize, this.fvt.iqK.getSize());
        SFSize sFSize2 = this.jZa.Tl.bIy();
        sFSize = sFSize.i(sFSize2);
        sFSize = this.jOv.b(sFSize);
        sFSize = sFSize.h(sFSize2);
        return sFSize;
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        if (!this.Initialized) {
            return;
        }
        if (this.isFocusOwner()) {
            this.jOv.aGt();
        }
    }

    protected void bWF() {
    }

    protected void aCa() {
        SFRectangle sFRectangle = this.Se();
        this.lg.j(sFRectangle);
        sFRectangle = this.getClientRect();
        sFRectangle = this.lg.a((eqi)this, sFRectangle);
        this.jOv.j(sFRectangle);
    }

    protected void aCb() {
    }

    @Override
    protected boolean e(int n2, int n3) {
        if (!super.e(n2, n3)) {
            return false;
        }
        for (eqi eqi2 : this.yk()) {
            int n4;
            int n5;
            if (!eqi2.contains(n5 = eqi2.a(this, SFDimension.HORIZONTAL, n2), n4 = eqi2.a(this, SFDimension.VERTICAL, n3))) continue;
            return true;
        }
        return false;
    }

    private void hF() {
        if (this.alU > 0) {
            this.jZe = true;
            return;
        }
        ++this.alU;
        this.aCa();
        --this.alU;
        if (this.alU == 0 && this.jZe) {
            this.jZe = false;
            this.hF();
        }
    }

    private void bWG() {
        if (this.jZf < 10) {
            ++this.jZf;
            this.e(this.lg.getSize());
            --this.jZf;
        } else assert (false);
    }

    private static final SFRectangle a(SFRectangle sFRectangle, SFPoint sFPoint, SFSize sFSize, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        int n2;
        assert (!bl2 || !bl3);
        assert (!bl4 || !bl5);
        int n3 = sFRectangle.X;
        int n4 = sFRectangle.Y;
        int n5 = sFRectangle.X + sFRectangle.W;
        int n6 = sFRectangle.Y + sFRectangle.H;
        if (bl2) {
            n2 = -sFPoint.Y;
            if ((n4 -= n2) < 0) {
                n4 = 0;
            }
        } else if (bl3 && (n6 += (n2 = sFPoint.Y)) > sFSize.H) {
            n6 = sFSize.H;
        }
        if (bl5) {
            n2 = -sFPoint.X;
            if ((n3 -= n2) < 0) {
                n3 = 0;
            }
        } else if (bl4 && (n5 += (n2 = sFPoint.X)) > sFSize.W) {
            n5 = sFSize.W;
        }
        return new SFRectangle(n3, n4, n5 - n3, n6 - n4);
    }

    private static final SFRectangle a(SFRectangle sFRectangle, SFSize sFSize, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        assert (!bl2 || !bl3);
        assert (!bl4 || !bl5);
        int n2 = sFRectangle.X;
        int n3 = sFRectangle.Y;
        int n4 = sFRectangle.X + sFRectangle.W;
        int n5 = sFRectangle.Y + sFRectangle.H;
        if (bl2) {
            n3 = n5 - sFSize.H;
        } else if (bl3) {
            n5 = n3 + sFSize.H;
        }
        if (bl5) {
            n2 = n4 - sFSize.W;
        } else if (bl4) {
            n4 = n2 + sFSize.W;
        }
        SFRectangle sFRectangle2 = new SFRectangle(n2, n3, n4 - n2, n5 - n3);
        assert (sFRectangle2.W == sFSize.W);
        assert (sFRectangle2.H == sFSize.H);
        return sFRectangle2;
    }

    private void k(boolean bl2) {
        this.lg.aFQ().a(bl2, this.jZc);
        this.jOv.aFQ().a(bl2, this.jZd);
    }

    static /* synthetic */ eys a(kca kca2) {
        return kca2.jZb;
    }

    static /* synthetic */ SFRectangle b(SFRectangle sFRectangle, SFPoint sFPoint, SFSize sFSize, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return kca.a(sFRectangle, sFPoint, sFSize, bl2, bl3, bl4, bl5);
    }

    static /* synthetic */ SFRectangle b(SFRectangle sFRectangle, SFSize sFSize, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return kca.a(sFRectangle, sFSize, bl2, bl3, bl4, bl5);
    }

    static /* synthetic */ void b(kca kca2) {
        kca2.bWG();
    }
}

