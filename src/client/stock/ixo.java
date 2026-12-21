// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ixo
extends ixp {
    public final hze asot;
    private final lfp cfpy;
    private boolean cutb = false;
    private static final int cfpz = 24;
    private static final int cutc = 12;

    public ixo(hze hze2) {
        super(hze2.apfn.apde, null, SFPoint.ZERO, new SFSize(0, hze2.apfn.apde.cwfj.baox), hze2.apfn.apde.cwfj, true, true);
        this.asot = hze2;
        this.cfpy = new lfp((kbr)hze2.apfn.apde, null, SFPoint.ZERO, new SFSize(24, hze2.apfn.apde.axco.asom.baox), SFControlButton$Mode.Click, hze2.apfn.apde.awyx, "+");
        this.cfpy.pti().aaa(true, new qlm(this));
        this.aal(this.cfpy);
    }

    @Override
    protected int yiy() {
        return 12;
    }

    public void aad(hzc hzc2) {
        hjs hjs2 = this.aah(hzc2);
        hjs2.aaa(hzc2.mtc());
    }

    public void aaj(hzc hzc2) {
        hjs hjs2 = this.aah(hzc2);
        if (hjs2 == null) {
            return;
        }
        hjs2.vec();
        this.pqj();
        this.vbg();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void mwp() {
        int n;
        hzc hzc2;
        int n2;
        boolean bl = this.cutb;
        this.cutb = true;
        try {
            for (n2 = 0; n2 < this.asot.mtm(); ++n2) {
                hzc2 = this.asot.cyc(n2);
                n = this.aaf(hzc2);
                if (n == n2) continue;
                if (n > n2) {
                    this.aae(hzc2);
                    this.aaa((kag)hzc2, n2);
                    continue;
                }
                if (n == -1) {
                    this.aaa((kag)hzc2, n2);
                    continue;
                }
                assert (false);
            }
            n2 = this.asot.mtm();
            while (n2 < this.pqi()) {
                this.aae(((lfl)this.baoo.get((int)n2)).bbtp);
            }
        }
        finally {
            this.cutb = bl;
        }
        if (this.cutb) {
            return;
        }
        n2 = this.asot.mtl();
        if (n2 == -1 && this.pqi() > 0) {
            int n3 = n2 = this.pqf() >= 0 && this.pqf() < this.pqi() ? this.pqf() : 0;
        }
        if (this.pqf() != n2) {
            this.abp(-1, false);
            this.abp(n2, true);
        }
        if ((hzc2 = (hzc)this.pqg()) != null && !hzc2.aper.equals(this.asot.mtk())) {
            hzc2.hum();
        }
        for (n = 0; n < this.asot.mtm(); ++n) {
            this.aad(this.asot.cyc(n));
        }
        this.vbg();
    }

    private void vbg() {
        int n = 0;
        if (!this.baoo.isEmpty()) {
            lfl lfl2 = (lfl)this.baoo.get(this.baoo.size() - 1);
            n = lfl2.ovm().X + lfl2.ovt();
        }
        this.cfpy.ahl(n, 0);
        this.cfpy.ovx();
        this.aaj(this.ovm().X, this.ovm().Y, n + 24, this.ovu());
    }

    public void aav(hzc hzc2) {
        hjs hjs2 = this.aah(hzc2);
        if (hjs2 != null) {
            hjs2.xrs();
        }
    }

    private hjs aah(hzc hzc2) {
        for (int i = 0; i < this.baoo.size(); ++i) {
            if (((lfl)this.baoo.get((int)i)).bbtp != hzc2) continue;
            return (hjs)this.baoo.get(i);
        }
        return null;
    }

    public int aau(SFPoint sFPoint) {
        SFComponent sFComponent = this.aaa(sFPoint, SFControlButton.class);
        if (this.baoo.isEmpty()) {
            return 0;
        }
        for (int i = 0; i < this.baoo.size(); ++i) {
            if (this.baoo.get(i) != sFComponent) continue;
            if (sFPoint.X >= sFComponent.ovm().X + sFComponent.ovt() / 2) {
                ++i;
            }
            return i;
        }
        return this.baoo.size();
    }

    @Override
    protected lfl aaa(kag kag2, String string) {
        hzc hzc2 = (hzc)kag2;
        return new hjs(hzc2, this.baon.baoz);
    }

    @Override
    protected void nop() {
        super.nop();
        this.vbg();
        if (this.cutb) {
            return;
        }
        hzc hzc2 = (hzc)this.pqg();
        if (hzc2 == null) {
            if (this.pqi() == 0) {
                this.asot.aag(null);
            }
        } else {
            hzc2.hum();
        }
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        return 25;
    }
}

