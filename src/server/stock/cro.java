// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class cro
extends alc {
    public final iya dXG;
    public final iya dpq;
    public final dck dXH;
    public final dck dXI;
    public final hbe dJi;
    public final hbe LG;
    private boolean Initialized;
    private final hcz dXJ = new kjk(this);

    public cro(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, int n2, int n3, String string2, hbe hbe2, hbe hbe3) {
        super(bcs2, string, sFPoint, sFSize);
        this.dXG = this.cN().aHN.kOi.hx(string2);
        this.dpq = this.cN().aHN.kOh.hx(string2);
        this.dJi = hbe2;
        this.LG = hbe3;
        this.dXH = new dck(this.fvt, null, SFPoint.ZERO, new SFSize(n2, sFSize.H), this.cM().kDd, this.dJi.h());
        this.c(this.dXH);
        this.dXI = new dck(this.fvt, null, new SFPoint(n2 + n3, 0), new SFSize(sFSize.W - (n2 + n3), sFSize.H), this.cM().kDc, lns.loC.h());
        this.c(this.dXI);
        this.refresh();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.aD(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.aD(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        assert (this.aGp());
        LinkedList<az> linkedList = new LinkedList<az>();
        linkedList.add(new az(this.cM().kEC, this.dJi.h()));
        linkedList.add(new az(this.cM().dEE, this.LG.h()));
        lzk lzk2 = null;
        this.fvt.a(lzk2, linkedList);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void refresh() {
        SFColorRGBA sFColorRGBA;
        String string;
        if (this.dXG instanceof iqv) {
            float f2 = ((iqv)this.dXG).getValue();
            float f3 = ((iqv)this.dpq).getValue();
            string = new jhx(f2).h();
            sFColorRGBA = (double)f2 < (double)f3 - 0.01 ? this.cM().byg.keD : ((double)f2 > (double)f3 + 0.01 ? this.cM().byg.keE : SFColorRGBA.COLORSHIFT_NEUTRAL);
        } else {
            string = this.dXG.aqY();
            sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        }
        this.dXI.b(sFColorRGBA);
        this.dXI.D(string);
    }

    private void aD(boolean bl2) {
        this.dXG.gO().a(bl2, this.dXJ);
    }

    static /* synthetic */ void a(cro cro2) {
        cro2.refresh();
    }
}

