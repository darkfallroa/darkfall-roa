// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class guw
extends bjg {
    private static final SFSize boY = new SFSize(0, 4);
    private static final int boZ = 450;
    private final hcz drd = new byz(this);
    private static final ljj bbT = new ljj(eab.eRi);
    private static final ljj bbU = new ljj(eab.eRj, true);
    private static final ljj drf = new ljj(eab.eRk);
    private final SFGUID dri;
    private final ids hJI;
    private List hJJ;
    private final List hJK;
    private hwq hJL;
    private final hcz drj = new bzc(this);
    private final hcz bpi = new bzb(this);
    private final hcz bpk = new byy(this);
    private final hcz drk = new byw(this);
    private boolean Initialized;
    private kca drn;
    private final cvv oz;
    private final gto hJM;
    private final jwa hJN;
    private final ge bbj = new ge();

    @Override
    protected boolean ar(int n2) {
        this.oz.rm(n2);
        return true;
    }

    private void eV(String string) {
        this.cM().a(string, null, new ljj[]{drf}, null, drf, drf, this.drd);
    }

    public guw(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super(bcs2, string, sFPoint, sFSize, new SFSize(1, 2), SFPoint.ZERO);
        assert (sFGUID != null);
        this.dri = sFGUID;
        this.a(SFDimension.HORIZONTAL, 0, 360);
        this.a(SFDimension.VERTICAL, 0, 300);
        this.a(SFDimension.VERTICAL, 1, bcs2.byg.kcr);
        int n2 = guw.boY.W;
        int n3 = guw.boY.H;
        bbn bbn2 = new bbn(bcs2.kEN, 16, bcs2.kDk, bcs2.kDk, bcs2.kDe, bcs2.kDk, agd.atA);
        this.hJN = new jwa(bcs2.aLF, bcs2.Tq, bbn2, bcs2.kDZ);
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(n2, n3), SFSize.llm, this.hJN.Tq);
        n3 += this.oz.getHeight();
        n3 += guw.boY.H;
        this.hJM = new gto(this.cM(), (String)null, SFPoint.ZERO, SFSize.llm, this.hJN.aLG, this.bbj);
        this.oz.akR().bPe().a(this.hJM);
        this.b(0, 0, this.oz);
        this.i(this.oz);
        this.hJI = new ids(bcs2, null, SFPoint.ZERO, SFSize.llm, bcs2.kEy);
        this.b(1, 0, this.hJI);
        this.hJK = kvs.cgy();
        this.bkJ();
        int n4 = 4;
        int n5 = 64;
        int n6 = 64;
        int n7 = 50;
        int n8 = 86;
        gbq gbq2 = new gbq(bcs2.kDY, bcs2.kCZ.aqU);
        for (int i2 = 0; i2 < 3; ++i2) {
            int n9 = n8 + (n5 + n7) * i2;
            int n10 = -1;
            String string2 = eab.eRV.h();
            lzk lzk2 = lzk.lEn;
            if (i2 < this.hJJ.size()) {
                lzk2 = ((clk)this.hJJ.get((int)i2)).hWb.kS();
                n10 = ((clk)this.hJJ.get((int)i2)).hWb.Type;
                string2 = eab.eRU.h();
            }
            hwq hwq2 = new hwq(this, null);
            aac aac2 = new aac(this, hwq2);
            abe abe2 = new abe(this, bcs2, null, new SFPoint(n9, n4), new SFSize(n5, n6), SFControlButton$Mode.Click, gbq2, lzk2);
            abe2.eB().a(true, aac2);
            abe2.pv(false);
            abe2.ResourceType = n10;
            this.hJI.c(abe2);
            dck dck2 = new dck(bcs2, "jalla", new SFPoint(n9, n4 + n6 + 2), new SFSize(64, 12), this.cM().kDK, string2);
            this.hJI.c(dck2);
            hwq2.iDz = abe2;
            hwq2.ResourceType = n10;
            hwq2.iDA = dck2;
            this.hJK.add(hwq2);
        }
    }

    private void bkI() {
        Object object;
        assert (this.hJK != null);
        ArrayList arrayList = new ArrayList(this.hJK);
        ArrayList arrayList2 = new ArrayList(this.hJJ);
        Iterator iterator = arrayList.iterator();
        block0: while (iterator.hasNext()) {
            hwq hwq2 = (hwq)iterator.next();
            object = arrayList2.iterator();
            while (object.hasNext()) {
                clk clk2 = (clk)object.next();
                if (hwq2.ResourceType != clk2.hWb.Type) continue;
                iterator.remove();
                object.remove();
                continue block0;
            }
        }
        int n2 = arrayList.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            object = (hwq)arrayList.get(i2);
            int n3 = -1;
            lzk lzk2 = lzk.lEn;
            String string = eab.eRV.h();
            if (i2 < arrayList2.size()) {
                lzk2 = ((clk)arrayList2.get((int)i2)).hWb.kS();
                n3 = ((clk)arrayList2.get((int)i2)).hWb.Type;
                string = eab.eRU.h();
            }
            ((hwq)object).iDz.a(lzk2);
            ((hwq)object).ResourceType = n3;
            ((hwq)object).iDz.ResourceType = n3;
            ((hwq)object).iDA.D(string);
        }
    }

    private void bkJ() {
        this.hJJ = kvs.cgy();
        Collection collection = this.cN().aHN.kNU.arS();
        for (lqj lqj2 : collection) {
            if (!(lqj2 instanceof clk)) continue;
            clk clk2 = (clk)lqj2;
            if (!lft.Kg(clk2.agc().Type)) continue;
            this.hJJ.add(clk2);
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.layout();
        this.bkL();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.drn != null) {
            this.ZY();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        super.cL();
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        aur aur2 = (aur)this.hJM.Ah();
        if (aur2 != null) {
            clk clk2 = this.g(aur2);
            this.a(clk2);
        }
        super.cK();
    }

    private void a(lqj lqj2) {
        if (lqj2 != null) {
            LinkedList linkedList = new LinkedList();
            this.Xm().a(lqj2, lqj2.hWb, linkedList);
            this.fvt.a(lqj2.hWb.kS(), linkedList);
            return;
        }
    }

    private clk bkK() {
        aur aur2 = (aur)this.hJM.getSelectedItem();
        if (aur2 == null) {
            return null;
        }
        if (!this.bbj.c(aur2)) {
            return null;
        }
        clk clk2 = this.g(aur2);
        if (clk2 == null) {
            return null;
        }
        return clk2;
    }

    private final clk g(aur aur2) {
        fcv fcv2 = hsj.bvJ().pi(aur2.Type);
        if (fcv2 == null) {
            return null;
        }
        clk clk2 = (clk)aur2.a(null, SFGUID.DUMMY_GUID);
        jzy jzy2 = (jzy)lft.lhu.get(aur2.Type);
        if (jzy2 != null) {
            clk2.a(jzy2);
        }
        return clk2;
    }

    private void layout() {
        int n2 = this.getHeight() - this.cM().byg.kcr;
        this.oz.aJ(this.getWidth(), n2);
        int n3 = this.oz.akR().bPe().aHM().W;
        if (n3 < 450) {
            n3 = 450;
        }
        this.hJM.qF(n3);
    }

    private bcs Xm() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.Xm().cN();
    }

    private void l(clk clk2) {
        Object object2;
        if (this.hJL == null) {
            return;
        }
        for (Object object2 : this.hJK) {
            if (((hwq)object2).ResourceType != clk2.hWb.Type) continue;
            this.eV(eab.eWZ.h());
            return;
        }
        int n2 = this.hJL.ResourceType;
        if (n2 == -1) {
            object2 = clk2.aDl();
            float f2 = 0.0f;
            switch (this.hJJ.size()) {
                case 1: {
                    f2 = 100.0f;
                    break;
                }
                case 2: {
                    f2 = 1000.0f;
                    break;
                }
                default: {
                    return;
                }
            }
            kep kep2 = new kep(f2);
            if (f2 > this.cN().aHN.kNU.cfE()) {
                this.eV(eab.eWY.a(kep2).h());
                return;
            }
            this.drn = this.cM().a(eab.eWV.a(new hbe[]{object2, kep2}).h(), null, new ljj[]{bbT, bbU}, new eee(clk2), bbT, bbU, this.drj);
        } else {
            object2 = clk2.aDl();
            hbe hbe2 = lft.Jo(n2);
            if (clk2.hWb.Type == n2) {
                return;
            }
            assert (object2 != null);
            float f3 = 20.0f;
            kep kep3 = new kep(f3);
            if (f3 > this.cN().aHN.kNU.cfE()) {
                this.eV(eab.eWY.a(kep3).h());
                return;
            }
            for (clk clk3 : this.hJJ) {
                if (clk3.hWb.Type != n2) continue;
                if (!clk3.Xa()) break;
                this.eV(eab.eWX.h());
                return;
            }
            this.drn = this.cM().a(eab.eWU.a(new hbe[]{object2, hbe2, kep3}).h(), null, new ljj[]{bbT, bbU}, new eee(clk2), bbT, bbU, this.drj);
        }
    }

    private void i(lqj lqj2) {
        if (this.hJL == null) {
            return;
        }
        int n2 = 0;
        int n3 = this.hJL.ResourceType;
        int n4 = lqj2.hWb.Type;
        this.hJL = null;
        if (n4 == n3) {
            return;
        }
        for (hwq hwq2 : this.hJK) {
            if (hwq2.ResourceType != n4) continue;
            return;
        }
        if (n3 == -1) {
            n2 = this.hJJ.size() + 1;
            this.cN().aHN.k(this.dri, n2, n4);
        } else {
            this.cN().aHN.c(this.dri, n2, n3, n4);
        }
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    private void ZY() {
        assert (this.Initialized);
        assert (this.drn != null);
        this.fvt.v(this.drn);
        assert (this.drn == null);
    }

    private void bkL() {
        this.bbj.clear();
        Collection collection = lft.lhu.values();
        dux dux2 = hsj.bvJ();
        aur aur2 = aur.biP;
        this.bbj.a((Object)aur2, (Object)null, (Object)null);
        Object object = collection.iterator();
        while (object.hasNext()) {
            jzy jzy2 = (jzy)object.next();
            fcv fcv2 = dux2.pi(jzy2.br());
            aur aur3 = aur.gb(fcv2.getType());
            this.bbj.a((Object)aur3, (Object)aur2, null);
        }
        this.bbj.a((Object)null, aur.biK, true);
        for (object = (inm)this.hJM.aJJ.S(null); object != null; object = ((inm)object).bHj()) {
            if (!this.hJM.aJJ.R((aur)object)) continue;
            this.hJM.a((aur)object, true, false);
        }
        this.hJM.refresh();
    }

    private void d(boolean bl2) {
        this.hJM.aFQ().a(bl2, this.bpi);
        this.oz.akR().bPe().aHN().a(bl2, this.bpk);
        this.cN().aHN.kNU.aDr().a(bl2, this.drk);
    }

    static /* synthetic */ List a(guw guw2) {
        return guw2.hJJ;
    }

    static /* synthetic */ void a(guw guw2, lqj lqj2) {
        guw2.a(lqj2);
    }

    static /* synthetic */ boolean b(guw guw2) {
        return guw2.Initialized;
    }

    static /* synthetic */ clk c(guw guw2) {
        return guw2.bkK();
    }

    static /* synthetic */ void a(guw guw2, String string) {
        guw2.eV(string);
    }

    static /* synthetic */ hwq a(guw guw2, hwq hwq2) {
        guw2.hJL = hwq2;
        return guw2.hJL;
    }

    static /* synthetic */ void a(guw guw2, clk clk2) {
        guw2.l(clk2);
    }

    static /* synthetic */ kca d(guw guw2) {
        return guw2.drn;
    }

    static /* synthetic */ kca a(guw guw2, kca kca2) {
        guw2.drn = kca2;
        return guw2.drn;
    }

    static /* synthetic */ ljj bkM() {
        return bbT;
    }

    static /* synthetic */ void b(guw guw2, lqj lqj2) {
        guw2.i(lqj2);
    }

    static /* synthetic */ void e(guw guw2) {
        guw2.layout();
    }

    static /* synthetic */ void f(guw guw2) {
        guw2.bkJ();
    }

    static /* synthetic */ void g(guw guw2) {
        guw2.bkI();
    }
}

