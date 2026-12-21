// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;

public class joy
extends ddt
implements avs {
    private boolean Initialized;
    private lzk hO;
    private final SFVector2 auR;
    private float Rotation;
    private agg jNa;
    private SFPoint jNb = SFPoint.ZERO;
    private SFRectangle jNc = new SFRectangle();

    public joy(grc grc2) {
        super(grc2);
        this.hO = lzk.lEn;
        this.auR = new SFVector2(1.0f, 1.0f);
    }

    @Override
    public final eue eu() {
        return this;
    }

    @Override
    public final void b(lzk lzk2) {
        if (lzk2.f(this.hO)) {
            return;
        }
        this.hO = lzk2;
        if (this.Initialized) {
            this.Eg();
        }
    }

    @Override
    public final void a(SFVector2 sFVector2) {
        if (sFVector2.equals(this.auR)) {
            return;
        }
        this.auR.copyFrom(sFVector2);
        if (this.Initialized) {
            this.Lb();
        }
    }

    @Override
    public void setRotation(float f2) {
        if (koz.E(f2, this.Rotation)) {
            return;
        }
        this.Rotation = f2;
        if (this.Initialized) {
            this.bTg();
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.bTj();
        this.bTk();
        this.bxB();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.jNa != null) {
            this.jNa.cleanup();
            this.jNa = null;
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void ajw() {
        this.bTj();
    }

    @Override
    protected void ajx() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.jNa.setSize(this.getSize());
        }
    }

    @Override
    protected void yo() {
        this.bTk();
    }

    @Override
    protected void ajy() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.jNa.aR(!this.aoQ());
        }
    }

    @Override
    protected void K() {
        assert (this.Initialized);
        if (this.jNa != null) {
            this.jNa.b(this.F());
        }
    }

    @Override
    protected void yp() {
        assert (this.Initialized);
        if (this.jNa != null) {
            this.jNa.aO(this.aoR());
        }
    }

    @Override
    protected void aoO() {
        if (this.jNa != null) {
            this.jNa.dF(this.afY());
        }
    }

    @Override
    protected void C(List list) {
        super.C(list);
        list.add(new ccx("Effective Position Absolute", this.jNb.toString()));
        list.add(new ccx("Effective Cliprect Local", this.jNc.toString()));
    }

    public String toString() {
        return super.toString();
    }

    protected void Lb() {
        assert (this.Initialized);
        if (this.jNa != null) {
            this.jNa.a(this.auR);
        }
    }

    protected void bTg() {
        assert (this.Initialized);
        if (this.jNa != null) {
            this.jNa.setRotation(this.Rotation);
        }
    }

    protected void Eg() {
        assert (this.Initialized);
        this.bTj();
        this.bTk();
        if (this.bxB()) {
            this.jNa.setTextureName(this.hO.Name);
        }
    }

    protected void bTh() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.jNa.c(this.jNb);
        }
    }

    protected final void bTi() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.jNa.b(this.jNc);
        }
    }

    private void bTj() {
        SFPoint sFPoint = this.aoP();
        sFPoint = new SFPoint(sFPoint.X - this.hO.anf.X, sFPoint.Y - this.hO.anf.Y);
        this.J(sFPoint);
    }

    private void J(SFPoint sFPoint) {
        if (sFPoint.equals(this.jNb)) {
            return;
        }
        this.jNb = sFPoint;
        if (this.Initialized) {
            this.bTh();
        }
    }

    private void bTk() {
        SFRectangle sFRectangle = this.aoS();
        sFRectangle.X += this.hO.anf.X;
        sFRectangle.Y += this.hO.anf.Y;
        this.o(sFRectangle);
    }

    private void o(SFRectangle sFRectangle) {
        if (sFRectangle.equals(this.jNc)) {
            return;
        }
        this.jNc = sFRectangle;
        if (this.Initialized) {
            this.bTi();
        }
    }

    private boolean bxB() {
        assert (this.Initialized);
        boolean bl2 = this.bxC();
        if (bl2 == (this.jNa != null)) {
            return bl2;
        }
        if (!bl2) {
            this.jNa.cleanup();
            this.jNa = null;
            return false;
        }
        this.jNa = new agg(this.eoR.aHz, null);
        this.jNa.setTextureName(this.hO.Name);
        this.jNa.a(this.auR);
        this.jNa.b(this.F());
        this.jNa.setRotation(this.Rotation);
        this.jNa.c(this.jNb);
        this.jNa.setSize(this.getSize());
        this.jNa.aR(!this.aoQ());
        this.jNa.aO(this.aoR());
        this.jNa.b(this.jNc);
        return true;
    }

    private boolean bxC() {
        return this.hO != lzk.lEn;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

