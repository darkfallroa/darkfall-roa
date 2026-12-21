// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class esd
extends gwf {
    private static final SFSize boY = new SFSize(10, 10);
    public static final SFSize fzM = new SFSize(200, 86);
    private final Object fzN;
    private final py fzO;
    private final int fzP;
    private final boolean fzQ;
    private final hcz cxf = new cre(this);
    private final hcz fzR = new crc(this);
    private boolean Initialized;
    private int jW;

    public esd(bcs bcs2, String string, SFPoint sFPoint, String string2, int n2, Object object, hcz hcz2, boolean bl2) {
        super(bcs2, string, sFPoint, fzM, bcs2.aLF, true, true, false, false, hcz2, null);
        assert (string2 != null);
        this.fzN = object;
        this.fzP = n2;
        this.fzQ = bl2;
        this.jW = 0;
        int n3 = esd.boY.W;
        int n4 = esd.boY.H;
        int n5 = (this.getWidth() - esd.boY.W * 3) / 2;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n4), new SFSize(n5, 22), bcs2.kDJ, string2);
        this.c(dck2);
        n3 += dck2.getWidth();
        this.fzO = new py(this.fvt, null, new SFPoint(n3 += esd.boY.W, n4), new SFSize(n5, 22), bcs2.kEI, 0.0, n2, n2, 0, 1.0);
        this.c(this.fzO);
        n3 = esd.boY.W;
        n4 += this.fzO.getHeight();
        n4 += esd.boY.H;
    }

    public final int eo() {
        assert (this.Initialized);
        return this.jW;
    }

    public final Object aHR() {
        assert (this.Initialized);
        return this.fzN;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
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
    protected void aHS() {
        this.jW = (int)this.fzO.lT().bpd();
    }

    @Override
    protected void aHT() {
    }

    @Override
    protected boolean aHU() {
        assert (!this.fzO.lT().aMd());
        if (this.fzQ) {
            return false;
        }
        return this.fzO.lT().bpd() == (double)this.fzP;
    }

    @Override
    protected boolean aHV() {
        return !this.fzO.lT().aMd();
    }

    private an aHW() {
        return (an)this.aFV();
    }

    private void d(boolean bl2) {
        this.aHW().aFU().a(bl2, this.cxf);
        this.fzO.lT().bpc().a(bl2, this.fzR);
    }

    static /* synthetic */ boolean a(esd esd2) {
        return esd2.Initialized;
    }

    static /* synthetic */ an b(esd esd2) {
        return esd2.aHW();
    }

    static /* synthetic */ py c(esd esd2) {
        return esd2.fzO;
    }
}

