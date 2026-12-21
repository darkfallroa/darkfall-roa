// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ijt
extends gwf {
    private static final boolean dQf = false;
    private static final SFSize boY = new SFSize(4, 4);
    private static final SFSize VW = new SFSize(64, 28);
    private static final int boZ = 450;
    private final gzy iUm;
    private final bie buv;
    private final ge dro = new ge();
    private final cvv oz;
    private final elp iUn;
    private final bua iUo;
    private final bua dQl;
    private final bua dQm;
    private final bua dQn;
    private final hcz iUp = new dyf(this);
    private final hcz dQq = new dyh(this);
    private final hcz dQr = new dyg(this);
    private final hcz dQs = new dya(this);
    private final kii bjK = new dxy(this);
    private final hcz bpi = new dye(this);
    private final hcz bpk = new dyc(this);
    private final hcz ox = new dxv(this);
    private final hcz drl = new dxw(this);
    private boolean Initialized;

    public ijt(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, gzy gzy2, bie bie2) {
        super(bcs2, string, sFPoint, sFSize, gzy2.aLF, false, false, false, false, null, null);
        assert (bie2 != null);
        this.iUm = gzy2;
        this.buv = bie2;
        int n2 = ijt.boY.W;
        int n3 = ijt.boY.H;
        this.dQn = null;
        this.dQm = null;
        this.dQl = null;
        this.iUo = null;
        this.oz = new cvv(this.fvt, (String)null, new SFPoint(n2, n3), SFSize.llm, this.iUm.Tq);
        this.c(this.oz);
        n3 += this.oz.getHeight();
        n3 += ijt.boY.H;
        this.iUn = new elp(this.cM(), (String)null, SFPoint.ZERO, SFSize.llm, this.iUm.hPI, false, this.dro);
        this.oz.akR().bPe().a(this.iUn);
        this.cN().aHN.chK();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.layout();
        this.ZZ();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.layout();
    }

    @Override
    protected void nh() {
        super.nh();
        this.iUn.refresh();
    }

    @Override
    protected boolean aHU() {
        return false;
    }

    @Override
    protected void cK() {
        bie bie2 = (bie)this.iUn.Ah();
        if (bie2 == null) {
            return;
        }
        if (hsj.bvK().isDescendant(bie2.Type, arc.aSL)) {
            Object object;
            boolean bl2 = false;
            fcv fcv2 = hsj.bvK().pi(bie2.Type);
            if (fcv2 instanceof big) {
                object = (big)fcv2;
                bl2 = ((big)object).kT();
            }
            if (bl2) {
                object = new bus(this.fvt, "test tooltip", this.aFW(), new SFSize(256, 145), ((bcs)this.fvt).bzC, bie2.kS(), bie2);
                this.fvt.a(bie2.kS(), (eqi)object);
                return;
            }
        }
        super.cK();
    }

    private void layout() {
        int n2 = this.getHeight() - ijt.boY.H * 2;
        this.oz.aJ(this.getWidth() - ijt.boY.W * 2, n2);
        int n3 = this.oz.akR().bPe().aHM().W;
        if (n3 < 450) {
            n3 = 450;
        }
        this.iUn.qF(n3);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void ZZ() {
        this.dro.clear();
        for (bie bie2 = this.buv.Nm(); bie2 != null; bie2 = bie2.Nn()) {
            this.a(null, bie2);
        }
        this.dro.a((Object)null, bie.biK, true);
        this.iUn.fqY.notifyChanged();
    }

    private int a(bie bie2, bie bie3) {
        this.dro.a((Object)bie3, (Object)bie2, null);
        int n2 = 0;
        if (bie3.bHi() != null) {
            bie bie4;
            for (bie4 = bie3.Nm(); bie4 != null; bie4 = bie4.Nn()) {
                n2 += this.a(bie3, bie4);
            }
            for (bie4 = (bie)bie3.bHi(); bie4 != null; bie4 = (bie)bie4.bHj()) {
                n2 += this.b(bie3, bie4);
            }
        } else {
            for (bie bie5 = (bie)bie3.bHi(); bie5 != null; bie5 = (bie)bie5.bHj()) {
                n2 += this.b(bie3, bie5);
            }
        }
        return n2;
    }

    private int b(bie bie2, bie bie3) {
        if (bie3.No()) {
            return 0;
        }
        int n2 = this.c(bie2, bie3);
        for (bie bie4 = (bie)bie3.bHi(); bie4 != null; bie4 = (bie)bie4.bHj()) {
            n2 += this.b(bie2, bie4);
        }
        return n2;
    }

    private int c(bie bie2, bie bie3) {
        if (bie3.Nl() && this.cN().aHN.d(bie3) != null) {
            this.dro.a((Object)bie3, (Object)bie2, null);
            return 1;
        }
        return 0;
    }

    private void d(boolean bl2) {
        this.a(bl2, this.bjK, 27, SFKeyModifier.SetOfNone);
        this.iUn.aFQ().a(bl2, this.bpi);
        this.oz.akR().bPe().aHN().a(bl2, this.bpk);
        this.cN().aHN.kNU.aDr().a(bl2, this.ox);
        this.cN().aHN.chP().a(bl2, this.drl);
    }

    static /* synthetic */ void a(ijt ijt2) {
        ijt2.layout();
    }

    static /* synthetic */ void b(ijt ijt2) {
        ijt2.ZZ();
    }
}

