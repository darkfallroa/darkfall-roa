// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ddt
implements eue {
    protected final grc eoR;
    private boolean Initialized;
    private SFPoint eoS = SFPoint.ZERO;
    private SFSize ang = SFSize.llm;
    private final SFRectangle anb = new SFRectangle();
    private boolean eoT;
    private SFColorRGBA ane = SFColorRGBA.COLORSHIFT_NEUTRAL;
    private float ana;
    private int LB = 0;

    public ddt(grc grc2) {
        this.eoR = grc2;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        this.A();
    }

    @Override
    public final void cleanup() {
        assert (this.Initialized);
        this.B();
    }

    @Override
    public final void c(SFPoint sFPoint) {
        if (sFPoint.equals(this.eoS)) {
            return;
        }
        this.eoS = sFPoint;
        if (this.Initialized) {
            this.ajw();
        }
    }

    @Override
    public final void setSize(SFSize sFSize) {
        if (sFSize.j(this.ang)) {
            return;
        }
        this.ang = sFSize;
        if (this.Initialized) {
            this.ajx();
        }
    }

    @Override
    public final void b(SFRectangle sFRectangle) {
        if (sFRectangle.equals(this.anb)) {
            return;
        }
        this.anb.copyFrom(sFRectangle);
        if (this.Initialized) {
            this.yo();
        }
    }

    @Override
    public final void fj(boolean bl2) {
        if (bl2 == this.eoT) {
            return;
        }
        this.eoT = bl2;
        if (this.Initialized) {
            this.ajy();
        }
    }

    @Override
    public final void b(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.ane)) {
            return;
        }
        this.ane = sFColorRGBA;
        if (this.Initialized) {
            this.K();
        }
    }

    @Override
    public final void W(List list) {
        this.C(list);
    }

    @Override
    public final void eN(float f2) {
        assert (this.Initialized);
        if (koz.E(f2, this.ana)) {
            return;
        }
        this.ana = f2;
        this.yp();
    }

    @Override
    public final void dF(int n2) {
        if (n2 == this.LB) {
            return;
        }
        this.LB = n2;
        if (this.Initialized) {
            this.aoO();
        }
    }

    public final int afY() {
        return this.LB;
    }

    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.d(true);
    }

    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
    }

    protected void ajw() {
    }

    protected void ajx() {
    }

    protected void yo() {
    }

    protected void ajy() {
    }

    protected void K() {
    }

    protected void yp() {
    }

    protected void aoO() {
    }

    protected void C(List list) {
        list.add(new ccx("Position Absolute", this.eoS.toString()));
        list.add(new ccx("Cliprect Local", this.anb.toString()));
        list.add(new ccx("Z-Order", kax.pY("#0.00000").format(this.ana)));
    }

    protected final SFColorRGBA F() {
        return this.ane;
    }

    protected final SFPoint aoP() {
        return this.eoS;
    }

    protected final SFSize getSize() {
        return this.ang;
    }

    protected final boolean aoQ() {
        return this.eoT;
    }

    protected final float aoR() {
        return this.ana;
    }

    protected final SFRectangle aoS() {
        return new SFRectangle(this.anb);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

