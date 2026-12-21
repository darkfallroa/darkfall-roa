// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bfg
extends hiq
implements djv {
    private final alc coo;
    private final gh cop;
    private final gh coq;
    private final gh cor;
    private final hka cos;
    private final gh cot;
    private final bk cou;
    private final iiv bd = new iiv(null);
    private final iaz cov;
    private final hcz cow = new icv(this);
    private final hcz cox = new icy(this);
    private final hcz coy = new ida(this);
    private final hcz coz = new ibh(this);
    private boolean Initialized;
    private boolean coA;

    public bfg(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, float f2, iey iey2, bk bk2) {
        super(bcs2, string, sFPoint, sFSize, new icq(bcs2, (String)null, f2, iey2));
        this.cou = bk2;
        this.coo = new alc(bcs2, null, new SFPoint(10, 10), SFSize.llm);
        this.c(this.coo);
        this.cov = new iaz(bcs2.JP, this.bd, 5.0f, 5.0f);
        int n2 = 0;
        int n3 = 0;
        this.cop = new jat(bcs2, null, new SFPoint(n3, n2), null, SFControlButton$Mode.Click, bcs2.Tm, bcs2.byg.kiC);
        this.coo.c(this.cop);
        this.coq = new jat(bcs2, null, new SFPoint(n3, n2 += this.cop.getHeight()), null, SFControlButton$Mode.Toggle, bcs2.Tm, bcs2.byg.kiD);
        this.coo.c(this.coq);
        this.cor = new jat(bcs2, null, new SFPoint(n3, n2 += this.coq.getHeight()), null, SFControlButton$Mode.Keyboard, bcs2.Tm, bcs2.byg.kiE);
        this.coo.c(this.cor);
        this.cos = new gxf(bcs2, null, new SFPoint(n3, n2 += this.cor.getHeight()), bcs2.byg.kiH.ang, bcs2.bzB, this.cou, true);
        this.coo.c(this.cos);
        this.cot = new jat(bcs2, null, new SFPoint(n3, n2 += this.cos.getHeight()), null, SFControlButton$Mode.Keyboard, bcs2.Tm, bcs2.byg.kiF);
        this.coo.c(this.cot);
        this.coo.aJ(bcs2.byg.kiC.ang.W, n2 += this.cot.getHeight());
        this.Ll();
        this.Lf();
        this.Lg();
        this.Lh();
        this.Lo();
        this.refresh();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        boolean bl2 = false;
        SFPoint sFPoint = this.Se().getCenterPoint();
        SFVector2 sFVector2 = this.B(sFPoint);
        SFVector2 sFVector22 = new SFVector2(sFVector2);
        sFVector22.x = sFPersistence.persist("PositionX", sFVector22.x);
        sFVector22.y = sFPersistence.persist("PositionY", sFVector22.y);
        bl2 |= !sFVector22.equals(sFVector2);
        boolean bl3 = sFPersistence.persist("FollowPlayer", this.coA);
        boolean bl4 = bl3 != this.coA;
        this.coA = bl3;
        if (bl2 |= bl4) {
            this.a(sFVector22, sFPoint);
            this.refresh();
        }
        return bl2;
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
    protected SFSize b(SFSize sFSize) {
        int n2 = (sFSize.W + sFSize.H) / 2;
        return new SFSize(n2, n2);
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.Lj();
    }

    @Override
    protected boolean ar(int n2) {
        this.cM().bAj.G(n2, true);
        return true;
    }

    @Override
    protected void KZ() {
        assert (this.Initialized);
        super.KZ();
        if (this.coA) {
            this.Ll();
        }
        this.Lf();
    }

    @Override
    protected void La() {
        assert (this.Initialized);
        super.La();
        this.Lg();
    }

    @Override
    protected void Lb() {
        assert (this.Initialized);
        super.Lb();
        this.Lh();
    }

    @Override
    protected boolean Lc() {
        return true;
    }

    @Override
    protected void Ld() {
        super.Ld();
        this.Le();
    }

    @Override
    protected void di() {
        assert (this.Initialized);
        super.di();
        this.Lo();
    }

    @Override
    protected void dj() {
        assert (this.Initialized);
        super.dj();
        this.Lo();
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        if (this.coo.aGp()) {
            return this.coo.aGj();
        }
        return super.eF();
    }

    private void refresh() {
        this.coq.p(this.coA);
        this.Lj();
    }

    private void Le() {
        this.Lj();
    }

    private void Lf() {
        this.Lj();
    }

    private void Lg() {
    }

    private void Lh() {
        this.Lk();
    }

    private SFVector2 Li() {
        SFVector3 sFVector3 = this.cN().aHN.getPosition();
        SFVector2 sFVector2 = new SFVector2(sFVector3.x, sFVector3.z);
        return sFVector2;
    }

    private void Lj() {
        boolean bl2 = false;
        if (this.coA) {
            bl2 = true;
        } else {
            SFPoint sFPoint = this.e(this.Li());
            int n2 = this.Se().getCenterPoint().distanceLengthSquared(sFPoint);
            bl2 = (float)n2 < this.cM().byg.kiL;
        }
        this.cop.pv(bl2);
    }

    private void Lk() {
        this.cor.pv(this.cou.at());
        this.cot.pv(this.cou.au());
    }

    private void Ll() {
        SFPoint sFPoint = this.Se().getCenterPoint();
        this.a(this.Li(), sFPoint);
    }

    private void Lm() {
        this.cM().bAj.G(1, false);
    }

    private void Ln() {
        this.cM().bAj.G(-1, false);
    }

    private void Lo() {
        boolean bl2 = this.Lp();
        this.cov.lL(bl2);
    }

    private boolean Lp() {
        if (!this.Initialized) {
            return false;
        }
        if (this.aGp()) {
            return true;
        }
        eqi eqi2 = this.fvt.bth();
        return eqi2 != null && this.h(eqi2);
    }

    private void d(boolean bl2) {
        this.coo.b(bl2, this.bd);
        this.cop.eB().a(bl2, this.cow);
        this.coq.eB().a(bl2, this.coz);
        this.cor.eB().a(bl2, this.cox);
        this.cot.eB().a(bl2, this.coy);
    }

    static /* synthetic */ void a(bfg bfg2) {
        bfg2.Ll();
    }

    static /* synthetic */ void b(bfg bfg2) {
        bfg2.Lm();
    }

    static /* synthetic */ void c(bfg bfg2) {
        bfg2.Ln();
    }

    static /* synthetic */ boolean a(bfg bfg2, boolean bl2) {
        bfg2.coA = bl2;
        return bfg2.coA;
    }

    static /* synthetic */ boolean d(bfg bfg2) {
        return bfg2.coA;
    }

    static /* synthetic */ void e(bfg bfg2) {
        bfg2.refresh();
    }
}

