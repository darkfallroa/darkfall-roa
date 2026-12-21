// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ihe
extends alc {
    private final fss[] iSh;
    private final adk aXL;
    private final lkn aXJ;
    private int aXM;
    private fss iSi;
    public final bcs aK;
    public static final int aXN = 5;
    public static final int aXO = 0;
    public static final int aXP = 64;
    public static final int aXQ = 407;
    public static final int aXR = 69;
    private final hcz aXS = new ftv(this);
    private final hcz aXT = new ftx(this);
    private final hcz aXU = new fty(this);
    private final hcz aXV = new ftz(this);
    private final hcz aXW = new fuf(this);

    public ihe(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lkn lkn2) {
        super(hnf2, string, sFPoint, sFSize);
        this.aK = (bcs)hnf2;
        this.aXJ = lkn2;
        this.iSh = new fss[this.aXJ.lmK.length];
        for (int i2 = 0; i2 < this.aXJ.lmK.length; ++i2) {
            this.iSh[i2] = new fss(hnf2, "Skill " + i2, SFPoint.ZERO, SFSize.llm, this.aXJ.lmK[i2], this);
            this.c(this.iSh[i2]);
        }
        this.aXL = new adk(hnf2, "Scrollbar", SFPoint.ZERO, SFSize.llm, this.aK.kEk, SFDimension.VERTICAL, this.aXS, this.aXT, this.aXW, this.aXV, this.aXU);
        this.c(this.aXL);
    }

    private void fv(int n2) {
        if (n2 > this.Cj() - this.getHeight()) {
            n2 = this.Cj() - this.getHeight();
        }
        if (n2 < 0) {
            n2 = 0;
        }
        this.aXM = n2;
        this.aXL.r(this.Cj(), this.aXM);
        this.Ck();
    }

    private int Cj() {
        return this.aXJ.lmK.length * 69;
    }

    private void Ck() {
        int n2 = this.aK.kEk.esT.ang.W;
        this.aXL.f(this.getWidth() - n2, 0, n2, this.getHeight());
        int n3 = 0;
        int n4 = (this.getWidth() - 407) / 2;
        for (int i2 = 0; i2 < this.iSh.length; ++i2) {
            this.iSh[i2].f(n4, (n3 += 5) - this.aXM, 407, 64);
            n3 += 64;
            n3 += 0;
        }
    }

    @Override
    protected void A() {
        super.A();
        this.fv(0);
    }

    @Override
    protected void cL() {
        super.cL();
        this.fv(this.aXM);
    }

    void a(fss fss2) {
        if (fss2.isSelected()) {
            return;
        }
        if (this.iSi != null) {
            this.iSi.setSelected(false);
        }
        this.iSi = fss2;
        this.iSi.setSelected(true);
        this.aXJ.a(this.iSi.gRd);
    }

    static /* synthetic */ int a(ihe ihe2) {
        return ihe2.aXM;
    }

    static /* synthetic */ void a(ihe ihe2, int n2) {
        ihe2.fv(n2);
    }

    static /* synthetic */ adk b(ihe ihe2) {
        return ihe2.aXL;
    }
}

