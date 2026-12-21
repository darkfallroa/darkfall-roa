// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class er
extends alc
implements fzu {
    private final iiv bd = new iiv(null);
    public final att hM;
    private final boolean hN;
    private final lzk hO;
    protected final dck hP;
    private boolean Initialized;

    protected er(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, lzk lzk2, SFRectangle sFRectangle, boolean bl2) {
        this(bcs2, string, sFPoint, sFSize == null ? sFRectangle.getSize() : sFSize, lzk2, sFRectangle, bl2, true);
    }

    private er(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, lzk lzk2, SFRectangle sFRectangle, boolean bl2, boolean bl3) {
        super(bcs2, string, sFPoint, sFSize);
        assert (bl3);
        assert (sFSize != null);
        this.hN = bl2;
        this.hO = lzk2;
        this.hM = new att((hnf)bcs2, (String)null, SFPoint.ZERO, SFSize.llm, lzk2);
        er.a(this.hM, sFRectangle, sFSize);
        this.c(this.hM);
        this.hP = new dck(bcs2, null, SFPoint.ZERO, SFSize.llm, this.dp(), "");
        this.c(this.hP);
    }

    public final void b(SFColorRGBA sFColorRGBA) {
        this.hM.b(sFColorRGBA);
    }

    public static final void a(att att2, SFRectangle sFRectangle, SFSize sFSize) {
        lzk lzk2 = att2.kS();
        assert (sFRectangle.X >= 0 && sFRectangle.X <= lzk2.ang.W);
        assert (sFRectangle.Y >= 0 && sFRectangle.Y <= lzk2.ang.H);
        float f2 = (float)sFSize.W / (float)sFRectangle.W;
        float f3 = (float)sFSize.H / (float)sFRectangle.H;
        float f4 = Math.min(f2, f3);
        f4 = Math.min(f4, 1.0f);
        int n2 = (int)((float)sFRectangle.X * f4);
        int n3 = (int)((float)sFRectangle.Y * f4);
        int n4 = (int)((float)sFRectangle.W * f4);
        int n5 = (int)((float)sFRectangle.H * f4);
        int n6 = (sFSize.W - n4) / 2;
        int n7 = (sFSize.H - n5) / 2;
        att2.f(-(n2 -= n6), -(n3 -= n7), n4 += sFRectangle.X, n5 += sFRectangle.Y);
        att2.d(f4, f4);
    }

    @Override
    public final void df() {
        assert (this.hN);
        assert (this.Initialized);
        this.dk();
        this.L();
    }

    @Override
    public final void dg() {
        assert (this.hN);
        assert (this.Initialized);
        this.L();
    }

    @Override
    public final boolean a(alc alc2, boolean bl2) {
        assert (this.hN);
        assert (this.Initialized);
        return this.b(alc2, bl2);
    }

    @Override
    public final void dh() {
        assert (this.hN);
        assert (this.Initialized);
        this.dl();
    }

    public final boolean isEnabled() {
        return this.dm();
    }

    public final void c(List list) {
        this.d(list);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.L();
        this.layout();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        super.G();
        if (!this.fvt.btn()) {
            this.aGf();
            if (this.hN && this.isEnabled()) {
                this.cM().bAE.b(this, this.fvt.bsZ());
            }
        }
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        this.aGf();
        LinkedList linkedList = new LinkedList();
        this.d(linkedList);
        this.fvt.a(this.hO, linkedList);
    }

    @Override
    protected void di() {
        assert (this.Initialized);
        this.L();
    }

    @Override
    protected void dj() {
        assert (this.Initialized);
        this.L();
    }

    @Override
    protected boolean e(int n2, int n3) {
        assert (this.Initialized);
        if (!super.e(n2, n3)) {
            return false;
        }
        return n2 >= this.hM.aFY() && n2 < this.hM.aFY() + this.hM.getWidth() && n3 >= this.hM.aFZ() && n3 < this.hM.aFZ() + this.hM.getHeight();
    }

    protected void dk() {
    }

    protected boolean b(alc alc2, boolean bl2) {
        assert (this.hN);
        assert (this.Initialized);
        assert (kax.bz(alc2));
        assert (kax.nt(bl2));
        return true;
    }

    protected void dl() {
        this.L();
    }

    protected boolean dm() {
        return true;
    }

    protected void d(List list) {
    }

    protected hbe dn() {
        return null;
    }

    protected final void layout() {
        hbe hbe2 = this.dn();
        String string = hbe2 == null ? "" : hbe2.h();
        this.hP.D(string);
        int n2 = string.length() == 0 ? 0 : this.fvt.c(this.dp().axJ, string, true, this.getWidth(), true);
        this.rk(this.hO.ang.H + n2);
        this.hP.aI(0, this.hO.ang.H);
        this.hP.aJ(this.getWidth(), n2);
    }

    protected final SFRectangle do() {
        return this.hP.aGe();
    }

    private evp dp() {
        return this.cM().kEg;
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    protected final void L() {
        assert (this.Initialized);
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.isEnabled()) {
            if (this.cM().bAE.acF() && this.cM().bAE.acy() == this) {
                if (!this.cM().bAE.acz()) {
                    sFColorRGBA = sFColorRGBA.newShiftedBy(this.cM().byg.kbh);
                }
            } else if (this.aGp()) {
                sFColorRGBA = sFColorRGBA.newShiftedBy(this.cM().kCZ.arq);
            }
        } else {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.cM().kCZ.arp);
        }
        this.bd.T(sFColorRGBA);
    }

    private void d(boolean bl2) {
        this.bd.a(bl2, this.hM);
    }
}

