// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.framework.SFComponent$ClipToParentEnum;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.jni.SFJNIUtils;

public class kyu
extends alc {
    private static final SFColorRGBA kQb = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.7f);
    private final iqm kQc;
    private final att aEX;
    private final fow kQd;
    private final hcz kQe = new cpv(this);
    private final hcz kQf = new cpu(this);
    private boolean Initialized;
    private int kQg;
    private int kQh;

    public kyu(bcs bcs2, String string, iqm iqm2, boolean bl2) {
        super(bcs2, string, SFPoint.ZERO, SFSize.llm);
        this.kQc = iqm2;
        this.aEX = new att((hnf)bcs2, (String)null, SFPoint.ZERO, SFSize.llm, this.kQc.fqV.kS());
        this.c(this.aEX);
        this.aEX.b(kQb);
        this.kQd = new fow(bcs2, null, SFPoint.ZERO, SFSize.llm, this.ciG(), "");
        this.kQd.a(bl2 ? SFComponent$ClipToParentEnum.INHERIT : SFComponent$ClipToParentEnum.OFF);
        this.c(this.kQd);
        this.kQd.a(kQb, kQb);
    }

    public final void ciy() {
        boolean bl2 = this.ciF().Wt();
        this.kQd.a(bl2 ? SFComponent$ClipToParentEnum.INHERIT : SFComponent$ClipToParentEnum.OFF);
    }

    public final void ciz() {
        this.ciD();
    }

    public final void ciA() {
        this.ciE();
    }

    public final void op(boolean bl2) {
        this.kQd.ht(bl2);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.ciD();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        if (this.aEX.aGp() || this.kQd.aGp()) {
            LinkedList<az> linkedList = new LinkedList<az>();
            linkedList.add(new az(this.cM().kEF, "Texture: " + this.kQc.fqV.kS()));
            this.fvt.a(null, linkedList);
            return;
        }
        super.cK();
    }

    protected void ciB() {
        assert (this.Initialized);
        this.ciD();
    }

    protected void ciC() {
        assert (this.Initialized);
        this.ciE();
    }

    private final void ciD() {
        SFSize sFSize = this.kQc.fqV.kS().ang;
        aht aht2 = this.ciG();
        dhe dhe2 = aht2.axJ;
        SFSize sFSize2 = SFJNIUtils.lsb.getSinglelineTextSize(dhe2.era, dhe2.erb, dhe2.erc, dhe2.erd, this.kQc.bIj().h());
        this.kQg = sFSize2.W + aht2.axP.W;
        this.kQh = sFSize2.H + aht2.axP.H;
        int n2 = Math.max(sFSize.W, this.kQg);
        int n3 = sFSize.H;
        this.cM().byg.getClass();
        int n4 = n3 + -2 + this.kQh;
        this.aJ(n2, n4);
        this.aEX.f((n2 - sFSize.W) / 2, 0, sFSize.W, sFSize.H);
        this.aEX.b(this.kQc.fqV.kS());
        this.aEX.setRotation(this.kQc.getRotation());
        this.aEX.a(this.kQc.Ef());
        this.kQd.f(0, n4 - this.kQh, n2, this.kQh);
        this.kQd.D(this.kQc.bIj().h());
        this.ciE();
    }

    private void ciE() {
        SFVector2 sFVector2 = this.kQc.bIk();
        SFPoint sFPoint = this.ciF().b(sFVector2);
        int n2 = this.getWidth();
        SFSize sFSize = this.kQc.fqV.kS().ang;
        int n3 = sFPoint.X - n2 / 2;
        int n4 = sFPoint.Y - sFSize.H / 2;
        this.aI(n3, n4);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    protected final bub ciF() {
        return (bub)this.aFV();
    }

    private aht ciG() {
        int n2 = this.kQc.fqV.Type;
        if (n2 == lft.lbU) {
            return this.cM().kDt;
        }
        if (n2 == lft.lbV) {
            return this.cM().kDs;
        }
        return this.cM().kDr;
    }

    private void d(boolean bl2) {
        this.kQc.bIh().a(bl2, this.kQe);
        this.kQc.bIi().a(bl2, this.kQf);
    }

    static /* synthetic */ boolean a(kyu kyu2) {
        return kyu2.Initialized;
    }
}

