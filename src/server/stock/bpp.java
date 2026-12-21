// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.hid.gui.event.SFGUIEventType;
import spenefett.hid.gui.util.SFGUIHitTestResult;

public class bpp
extends ify {
    private float cKC = 0.0f;
    private float cKD = 0.0f;
    private float cKE = 0.0f;
    private float cKF = 0.0f;
    private List cKG;

    @Override
    public final float dg(float f2) {
        if (this.bDo() == null) {
            return f2 + this.cKC;
        }
        return this.bDo().dg(f2 + this.cKC + this.getX());
    }

    @Override
    public final float dh(float f2) {
        if (this.bDo() == null) {
            return f2 + this.cKD;
        }
        return this.bDo().dh(f2 + this.cKD + this.getY());
    }

    public final float UC() {
        return this.bCS() - this.cKC - this.cKE;
    }

    public final float UD() {
        return this.bCT() - this.cKD - this.cKF;
    }

    public final float UE() {
        return this.cKC;
    }

    public final float UF() {
        return this.cKD;
    }

    public final float UG() {
        return this.cKE;
    }

    public final float UH() {
        return this.cKF;
    }

    public final void a(float f2, float f3, float f4, float f5) {
        if (koz.C(f2, this.cKC, fmw.csL) && koz.C(f4, this.cKE, fmw.csL) && koz.C(f3, this.cKD, fmw.csL) && koz.C(f5, this.cKF, fmw.csL)) {
            return;
        }
        this.cKC = f2;
        this.cKD = f3;
        this.cKE = f4;
        this.cKF = f5;
        this.UN();
    }

    @Override
    public SFGUIHitTestResult j(float f2, float f3) {
        if (f2 >= 0.0f && f2 < this.UC() && f3 > 0.0f && f3 < this.UD()) {
            return SFGUIHitTestResult.HT_CLIENT;
        }
        if (f2 >= -this.cKC && f2 < this.UC() + this.cKE && f3 >= -this.cKD && f3 < this.UD() + this.cKF) {
            return SFGUIHitTestResult.HT_NONCLIENT;
        }
        return SFGUIHitTestResult.HT_NONE;
    }

    public final void b(ify ify2) {
        if (this.cKG == null) {
            this.cKG = kvs.cgy();
        }
        if (ify2.bDo() == this) {
            return;
        }
        if (ify2.bDo() != null) {
            ify2.bDo().c(ify2);
        }
        this.cKG.add(ify2);
        ify2.a(this, this.cKG.size() - 1);
    }

    public final void c(ify ify2) {
        this.iN(this.d(ify2));
    }

    public final int d(ify ify2) {
        if (this.cKG == null) {
            return -1;
        }
        return this.cKG.indexOf(ify2);
    }

    public final void iN(int n2) {
        if (this.cKG == null || n2 < 0 || n2 >= this.cKG.size()) {
            dkh.c(5, "SFGUIComponentParent", "removeChild(): Index " + n2 + " out of range");
            assert (false);
            return;
        }
        ify ify2 = (ify)this.cKG.remove(n2);
        ify2.a(null, -1);
        while (n2 < this.cKG.size()) {
            ((ify)this.cKG.get(n2)).BW(n2);
            ++n2;
        }
    }

    public final ify k(float f2, float f3) {
        SFGUIHitTestResult sFGUIHitTestResult = this.j(f2, f3);
        if (sFGUIHitTestResult == SFGUIHitTestResult.HT_NONE) {
            return null;
        }
        if (this.cKG != null && !this.cKG.isEmpty()) {
            for (ify ify2 : this.cKG) {
                float f4;
                float f5;
                if (ify2.j(f5 = ify2.hS(f2), f4 = ify2.hT(f3)) == SFGUIHitTestResult.HT_NONE) continue;
                if (ify2 instanceof bpp) {
                    return ((bpp)ify2).k(f5, f4);
                }
                return ify2;
            }
        }
        return this;
    }

    @Override
    public int iO(int n2) {
        if (this.cKG != null && !this.cKG.isEmpty()) {
            for (ify ify2 : this.cKG) {
                n2 = ify2.iO(n2);
            }
        }
        return n2;
    }

    @Override
    protected void UI() {
        super.UI();
        this.UN();
    }

    @Override
    protected void UJ() {
        super.UJ();
        if (this.cKG == null || this.cKG.isEmpty()) {
            return;
        }
        for (ify ify2 : this.cKG) {
            ify2.bDc();
        }
    }

    @Override
    protected void UK() {
        super.UK();
        if (this.cKG == null || this.cKG.isEmpty()) {
            return;
        }
        for (ify ify2 : this.cKG) {
            ify2.aGC();
        }
    }

    @Override
    protected void UL() {
        super.UL();
        if (this.cKG == null || this.cKG.isEmpty()) {
            return;
        }
        for (ify ify2 : this.cKG) {
            ify2.UL();
        }
    }

    @Override
    protected void UM() {
        super.UM();
        if (this.cKG == null || this.cKG.isEmpty()) {
            return;
        }
        for (ify ify2 : this.cKG) {
            ify2.UM();
        }
    }

    protected void UN() {
        if (this.a(SFGUIEventType.EVENT_CLIENTSIZE_CHANGED)) {
            dpz dpz2 = new dpz(this, this.UC(), this.UD());
            this.b(dpz2);
        }
        if (this.cKG == null || this.cKG.isEmpty()) {
            return;
        }
        for (ify ify2 : this.cKG) {
            ify2.UL();
        }
    }
}

