// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cif
extends eio {
    private final Map dFD = new HashMap();
    private boolean Initialized;

    public cif(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2, eis eis2) {
        super(bcs2, string, sFPoint, sFSize, bsp2, eis2, null);
        for (hse hse2 : bcs2.bzD) {
            faq faq2 = new faq(bcs2, null, hse2);
            this.c(faq2);
            assert (!this.dFD.containsKey(hse2));
            this.dFD.put(hse2, faq2);
        }
    }

    public final void b(clk clk2) {
        if (!clk2.agc().zt()) {
            return;
        }
        assert (clk2.zr() != null);
        hse hse2 = this.b(clk2, SFPoint.ZERO);
        if (hse2 == null) {
            return;
        }
        faq faq2 = (faq)this.dFD.get(hse2);
        if (faq2 == null) {
            return;
        }
        gwy gwy2 = new gwy(this.fvt.JP);
        gwy2.a(faq2, 1, 1.0, 1.0f, 1.5f);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected SFPoint c(clk clk2) {
        hse hse2 = this.f(clk2);
        if (hse2 == null) {
            return new SFPoint(0, 0);
        }
        return hse2.m(clk2);
    }

    @Override
    protected boolean a(fzj fzj2, boolean bl2, boolean bl3, int n2) {
        assert (n2 == -1);
        clk clk2 = fzj2.aZr();
        if (!clk2.agc().zt()) {
            return false;
        }
        assert (clk2.zr() != null);
        hse hse2 = this.b(clk2, this.aFW());
        if (hse2 == null) {
            return false;
        }
        if (!super.a(fzj2, bl2, bl3, hse2.cRt)) {
            return false;
        }
        if (!bl2 && fzj2.isInitialized()) {
            SFPoint sFPoint = hse2.m(clk2);
            fzj2.a(sFPoint, (float)this.fvt.bta());
        }
        return true;
    }

    @Override
    protected void a(clk clk2, int n2, int n3, SFPoint sFPoint, int n4) {
        hse hse2 = this.b(clk2, this.aFW());
        if (hse2 == null) {
            return;
        }
        clk clk3 = this.a(hse2);
        if (clk3 == null) {
            this.cN().a(clk2, n2, this, n3, sFPoint, n4);
        } else {
            this.cN().a(clk2, n2, clk3, n3);
        }
    }

    @Override
    protected void eu(boolean bl2) {
        super.eu(bl2);
        for (hse hse2 : this.cM().bzD) {
            clk clk2 = this.a(hse2);
            faq faq2 = (faq)this.dFD.get(hse2);
            faq2.ib(clk2 != null);
            if (clk2 == null) continue;
            fzj fzj2 = this.j(clk2);
            SFPoint sFPoint = hse2.m(clk2);
            fzj2.a(sFPoint, bl2 ? (float)this.fvt.bta() : 0.0f);
        }
    }

    @Override
    protected boolean g(SFPersistence sFPersistence) {
        assert (kax.bz(sFPersistence));
        return false;
    }

    @Override
    protected boolean a(clk clk2, SFPoint sFPoint) {
        return false;
    }

    private hse a(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n2) {
        assert (n2 >= 0);
        for (hse hse2 : this.cM().bzD) {
            if (sFPaperdollConstants$LayerTypes != hse2.br || n2 != hse2.cRt) continue;
            return hse2;
        }
        return null;
    }

    private hse f(clk clk2) {
        assert (clk2.agc().zt());
        if (!clk2.Xa()) {
            return null;
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = clk2.agc().zr();
        int n2 = clk2.WS();
        assert (n2 >= 0);
        return this.a(sFPaperdollConstants$LayerTypes, n2);
    }

    private clk a(hse hse2) {
        for (clk clk2 : eoq.a(this.fhC.arS(), clk.class)) {
            if (!clk2.Xa() || clk2.zr() != hse2.br || clk2.WS() != hse2.cRt) continue;
            return clk2;
        }
        return null;
    }

    private hse b(clk clk2, SFPoint sFPoint) {
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = clk2.zr();
        hse hse2 = this.a(sFPaperdollConstants$LayerTypes, sFPoint, true);
        if (hse2 != null) {
            return hse2;
        }
        return this.a(sFPaperdollConstants$LayerTypes, sFPoint, false);
    }

    private hse a(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, SFPoint sFPoint, boolean bl2) {
        hse hse2 = null;
        int n2 = 0;
        for (hse hse3 : this.cM().bzD) {
            if (sFPaperdollConstants$LayerTypes != hse3.br || bl2 && this.a(hse3) != null) continue;
            SFPoint sFPoint2 = hse3.getCenterPoint();
            int n3 = sFPoint.distanceSq(sFPoint2);
            if (hse2 != null && n3 >= n2) continue;
            hse2 = hse3;
            n2 = n3;
        }
        return hse2;
    }

    private void d(boolean bl2) {
        kax.nt(bl2);
    }
}

