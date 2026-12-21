// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import spenefett.util.SFPersistence;
import spenefett.util.SFSize;

public class lxf
implements djv {
    public static final SFSize lAu = new SFSize(10, 10);
    private static final xr bK = xr.Xf;
    private final kwk aHN;
    private final esj gN;
    private final iei[] lAv;
    private final fij[] lAw;
    private final fic[][] lAx;
    private final eys lAy;
    public final ksx lAz;
    public final dfq lAA;
    public final ksx lAB;
    public final dfq lAC;
    private final aum lAD;
    private final fak lAE;
    private final fak lAF;
    private final aum lAG;
    private final fak lAH;
    private final fak lAI;
    private final hcz ox;
    private boolean Initialized;

    public lxf(kwk kwk2, esj esj2) {
        int n2;
        this.lAv = new iei[lxf.lAu.W];
        this.lAw = new fij[lxf.lAu.H];
        this.lAx = new fic[lxf.lAu.H][lxf.lAu.W];
        this.lAy = new eys();
        this.lAz = new ksx(0, lxf.lAu.W - 1);
        this.lAA = this.lAz.cfY();
        this.lAB = new ksx(0, lxf.lAu.H - 1);
        this.lAC = this.lAB.cfY();
        this.lAD = new cav(this);
        this.lAE = new caw(this);
        this.lAF = new cao(this);
        this.lAG = new cap(this);
        this.lAH = new caq(this);
        this.lAI = new cas(this);
        this.ox = new caz(this);
        this.aHN = kwk2;
        this.gN = esj2;
        for (n2 = 0; n2 < lxf.lAu.H; ++n2) {
            for (int i2 = 0; i2 < lxf.lAu.W; ++i2) {
                this.lAx[n2][i2] = new fic(this, n2, i2);
            }
        }
        for (n2 = 0; n2 < lxf.lAu.W; ++n2) {
            this.lAv[n2] = new iei(this, n2);
        }
        for (n2 = 0; n2 < lxf.lAu.H; ++n2) {
            this.lAw[n2] = new fij(this, n2);
        }
        this.d(true);
        this.Initialized = true;
    }

    public void dispose() {
        int n2;
        assert (this.Initialized);
        assert (this.lAy.isEmpty());
        this.d(false);
        for (n2 = 0; n2 < lxf.lAu.W; ++n2) {
            this.lAv[n2] = null;
        }
        for (n2 = 0; n2 < lxf.lAu.H; ++n2) {
            this.lAw[n2] = null;
        }
        for (n2 = 0; n2 < lxf.lAu.H; ++n2) {
            for (int i2 = 0; i2 < lxf.lAu.W; ++i2) {
                this.lAx[n2][i2].dispose();
                this.lAx[n2][i2] = null;
            }
        }
        this.Initialized = false;
    }

    public final hbe LV(int n2) {
        assert (this.Initialized);
        int n3 = n2 + 1;
        if (n3 == 10) {
            n3 = 0;
        }
        return new lns(Integer.toString(n3));
    }

    public final String LW(int n2) {
        assert (this.Initialized);
        int n3 = n2 + 1;
        if (n3 == 10) {
            n3 = 0;
        }
        return Integer.toString(n3);
    }

    public final gve crO() {
        return this.lAy;
    }

    public final boolean cs(int n2, int n3) {
        assert (this.Initialized);
        assert (n2 >= 0 && n2 < lxf.lAu.H);
        assert (n3 >= 0 && n3 < lxf.lAu.W);
        if (this.lAx[n2][n3].aOV()) {
            this.crR();
        }
        return true;
    }

    public final inm ct(int n2, int n3) {
        assert (this.Initialized);
        return this.lAx[n2][n3].aOX();
    }

    public final lqj cu(int n2, int n3) {
        assert (this.Initialized);
        return this.lAx[n2][n3].aOW();
    }

    public final void a(int n2, int n3, lqj lqj2) {
        assert (this.Initialized);
        if (this.lAx[n2][n3].h(lqj2)) {
            this.crR();
        }
    }

    public final void crP() {
        assert (this.Initialized);
        int n2 = this.lAC.getValue();
        int n3 = this.lAA.getValue();
        this.cv(n3, n2);
    }

    public final void cv(int n2, int n3) {
        assert (this.Initialized);
        lqj lqj2 = this.lAx[n3][n2].aOW();
        if (lqj2 != null && lqj2.isConstructed() && lqj2.isEnabled()) {
            this.aHN.m(lqj2);
        }
    }

    public final void cw(int n2, int n3) {
        this.lAC.l(n2);
        this.lAA.l(n3);
    }

    public final void p(int n2, int n3, int n4, int n5) {
        if (this.lAx[n2][n3].a(this.lAx[n4][n5])) {
            this.crR();
        }
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl2 = false;
        bl2 |= sFPersistence.persist("ColumnSelector", this.lAA);
        bl2 |= this.o(sFPersistence.newScope("Items"));
        if (sFPersistence.isReading()) {
            bl2 |= this.crQ();
        }
        if (bl2) {
            this.crR();
        }
        return bl2;
    }

    private boolean o(SFPersistence sFPersistence) {
        boolean bl2 = false;
        for (int i2 = 0; i2 < lxf.lAu.W; ++i2) {
            bl2 |= this.a(i2, sFPersistence.newScope("Col" + (i2 + 1)));
        }
        return bl2;
    }

    private boolean a(int n2, SFPersistence sFPersistence) {
        boolean bl2 = false;
        for (int i2 = 0; i2 < lxf.lAu.H; ++i2) {
            bl2 |= sFPersistence.persist("Row" + (i2 + 1), this.lAx[i2][n2]);
        }
        return bl2;
    }

    private boolean crQ() {
        boolean bl2 = false;
        for (int i2 = 0; i2 < lxf.lAu.W; ++i2) {
            for (int i3 = 0; i3 < lxf.lAu.H; ++i3) {
                lqj lqj2;
                fic fic2 = this.lAx[i3][i2];
                if (fic2.aOX() == null || (lqj2 = fic2.aOW()) != null && this.aHN.kNU.d(lqj2) || (lqj2 = this.a(fic2.aOX(), fic2.getAttributes())) == fic2.aOW()) continue;
                fic2.h(lqj2);
                bl2 = true;
            }
        }
        return bl2;
    }

    private void LX(int n2) {
        lqj lqj2;
        assert (n2 == 1 || n2 == -1);
        int n3 = this.lAC.getValue() + n2;
        if (n3 < 0) {
            n3 = lxf.lAu.H - 1;
        } else if (n3 >= lxf.lAu.H) {
            n3 = 0;
        }
        int n4 = n3;
        while ((lqj2 = this.cu(n3, this.lAA.getValue())) == null || !lqj2.isConstructed() || !lqj2.isEnabled()) {
            if ((n3 += n2) < 0) {
                n3 = lxf.lAu.H - 1;
            } else if (n3 >= lxf.lAu.H) {
                n3 = 0;
            }
            if (n3 != n4) continue;
            return;
        }
        this.lAC.l(n3);
        this.crP();
    }

    private void LY(int n2) {
        assert (n2 == 1 || n2 == -1);
        int n3 = this.lAA.getValue() + n2;
        if (n3 < 0) {
            n3 = lxf.lAu.W - 1;
        } else if (n3 >= lxf.lAu.W) {
            n3 = 0;
        }
        this.lAA.l(n3);
    }

    private void chT() {
        if (this.crQ()) {
            this.crR();
        }
    }

    private void crR() {
        this.lAy.aKM();
    }

    private lqj a(inm inm2, List list) {
        if (inm2 instanceof bie) {
            Collection collection = lxw.a(this.aHN.kNU.arS(), inm2);
            Iterator iterator = collection.iterator();
            if (iterator.hasNext()) {
                return (lqj)iterator.next();
            }
        } else {
            assert (inm2 instanceof aur);
            Collection collection = lxw.a(this.aHN.kNU.arS(), inm2);
            Iterator iterator = collection.iterator();
            if (iterator.hasNext()) {
                return (lqj)iterator.next();
            }
        }
        return null;
    }

    private void d(boolean bl2) {
        int n2;
        this.aHN.kNU.aDr().a(bl2, this.ox);
        this.gN.a(bl2, fti.gSp, this.lAG);
        this.gN.a(bl2, fti.gSo, this.lAD);
        this.gN.a(bl2, fti.gSq, this.lAE);
        this.gN.a(bl2, fti.gSr, this.lAF);
        this.gN.a(bl2, fti.gSs, this.lAH);
        this.gN.a(bl2, fti.gSt, this.lAI);
        for (n2 = 0; n2 < lxf.lAu.W; ++n2) {
            this.gN.a(bl2, fti.gSu[n2], this.lAv[n2]);
        }
        for (n2 = 0; n2 < lxf.lAu.H; ++n2) {
            this.gN.a(bl2, fti.gSv[n2], this.lAw[n2]);
        }
        for (n2 = 0; n2 < lxf.lAu.W; ++n2) {
            for (int i2 = 0; i2 < lxf.lAu.H; ++i2) {
                this.gN.a(bl2, fti.gSw[n2][i2], this.lAx[i2][n2]);
            }
        }
    }

    static /* synthetic */ void a(lxf lxf2, int n2) {
        lxf2.LY(n2);
    }

    static /* synthetic */ void b(lxf lxf2, int n2) {
        lxf2.LX(n2);
    }

    static /* synthetic */ void a(lxf lxf2) {
        lxf2.chT();
    }
}

