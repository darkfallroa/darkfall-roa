// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public class att
extends ifs {
    private boolean Initialized;
    private lzk hO;
    private float Rotation;
    private final SFVector2 auR;
    private final ebl bhp;

    public att(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lzk lzk2) {
        this(hnf2, string, sFPoint, sFSize, lzk2, null);
    }

    public att(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lzk lzk2, ebl ebl2) {
        super(hnf2, string, sFPoint, sFSize != null ? sFSize : lzk2.ang, hnf2.bsX());
        this.hO = lzk2;
        this.auR = new SFVector2(1.0f, 1.0f);
        this.Rotation = 0.0f;
        this.bhp = ebl2;
        this.Eh();
        this.Ee().b(this.hO);
        this.Ee().a(this.auR);
        this.Ee().setRotation(this.Rotation);
    }

    public final avs Ee() {
        return (avs)this.eu();
    }

    public final lzk kS() {
        return this.hO;
    }

    public final void b(lzk lzk2) {
        if (lzk2.f(this.hO)) {
            return;
        }
        this.hO = lzk2;
        this.Eg();
    }

    public final SFVector2 Ef() {
        return new SFVector2(this.auR);
    }

    public final void d(float f2, float f3) {
        if (koz.E(f2, this.auR.x) && koz.E(f3, this.auR.y)) {
            return;
        }
        this.auR.x = f2;
        this.auR.y = f3;
        this.Ee().a(this.auR);
    }

    public final void a(SFVector2 sFVector2) {
        this.d(sFVector2.x, sFVector2.y);
    }

    public final float getRotation() {
        return this.Rotation;
    }

    public final void setRotation(float f2) {
        if (koz.E(f2, this.Rotation)) {
            return;
        }
        this.Rotation = f2;
        this.Ee().setRotation(this.Rotation);
    }

    protected void Eg() {
        this.Ee().b(this.hO);
        this.Eh();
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
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void C(List list) {
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    protected void cL() {
        super.cL();
        this.Eh();
    }

    @Override
    protected boolean e(int n2, int n3) {
        if (!super.e(n2, n3)) {
            return false;
        }
        if (this.bhp != null) {
            int n4 = this.hO.lEo ? (int)((float)n2 * this.auR.x) : n2 % this.hO.ang.W;
            int n5 = this.hO.lEp ? (int)((float)n3 * this.auR.y) : n3 % this.hO.ang.H;
            return !this.bhp.aA(n4, n5);
        }
        return true;
    }

    private void Eh() {
        float f2 = this.hO.lEo ? (float)this.getWidth() / (float)this.hO.ang.W : 1.0f;
        float f3 = this.hO.lEp ? (float)this.getHeight() / (float)this.hO.ang.H : 1.0f;
        this.d(f2, f3);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

