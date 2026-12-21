// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class ise
extends irm {
    private final nkm artu;
    private final kvo artv;
    private final ndk artw = new isf(this);
    private boolean Initialized;

    public ise(SFGuiDarkfall sFGuiDarkfall, String string, float f, ndc ndc2) {
        super(sFGuiDarkfall, string, new SFVector2(SFDarkfallConfig.bpki.x, SFDarkfallConfig.bpki.z), new SFVector2(SFDarkfallConfig.bpkj.x, SFDarkfallConfig.bpkj.z), f, ndc2, true, sFGuiDarkfall.anvb.mcx(), true);
        this.artu = new nkm(sFGuiDarkfall.axkj);
        this.artv = new kvo(this.axfv, null, SFPoint.ZERO, null, sFGuiDarkfall.annr.amud);
        this.aal(this.artv);
        this.nkl();
        this.yge();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        if (this.artu.ski()) {
            this.artu.skk();
        }
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void mpr() {
        super.mpr();
        if (this.nkg()) {
            this.nkl();
        }
    }

    @Override
    protected void nhq() {
        super.nhq();
        if (this.nkg()) {
            this.nkl();
        }
    }

    @Override
    protected void njn() {
        super.njn();
        this.nkl();
    }

    @Override
    protected int aaa(SFDimension sFDimension, SFDirection1D sFDirection1D, int n) {
        assert (this.Initialized);
        if (sFDirection1D == SFDirection1D.NONE) {
            return n;
        }
        return super.aaa(sFDimension, sFDirection1D, n);
    }

    @Override
    protected int aaa(SFDimension sFDimension) {
        return 16;
    }

    @Override
    protected void nho() {
        this.nkl();
    }

    @Override
    protected void nhp() {
        this.yge();
    }

    private void nkl() {
        SFVector3 sFVector3 = this.njp().aofz.obb();
        SFVector2 sFVector2 = new SFVector2(sFVector3.x, sFVector3.z);
        SFPoint sFPoint = this.aak(sFVector2);
        this.artv.ahl(sFPoint.X, sFPoint.Y);
        this.artv.ovx();
    }

    private void yge() {
        float f = this.njp().aofz.obc().getY() + (float)Math.PI;
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        this.artv.ats(f);
    }

    void nkm() {
        if (this.njp().aofn.mct().sse()) {
            return;
        }
        double d = this.artu.skn();
        Objects.requireNonNull(this.njo().annr);
        double d2 = d * 5.0;
        d2 = Math.sin(d2);
        d2 = Math.abs(d2);
        float f = (float)d2;
        f = Math.min(f * 1.5f, 1.0f);
        assert (f >= 0.0f && f <= 1.0f);
        this.artv.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, f));
    }

    private void bal(boolean bl) {
        this.artu.skh().aaa(bl, this.artw);
    }
}

