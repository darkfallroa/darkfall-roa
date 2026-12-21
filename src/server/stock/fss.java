// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fss
extends alc {
    private final lzk cNR;
    private final lzk gRc;
    public final lrf gRd;
    private final att eeQ;
    private final att eeR;
    private final dck gRe;
    private final dck gRf;
    private final ihe gRg;
    private boolean eeV;

    public fss(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lrf lrf2, ihe ihe2) {
        super(hnf2, string, sFPoint, sFSize);
        bcs bcs2 = (bcs)hnf2;
        this.cNR = bcs2.kCZ.arP;
        this.gRc = bcs2.kCZ.arS;
        this.gRd = lrf2;
        this.gRg = ihe2;
        this.eeQ = new att(hnf2, "Background", SFPoint.ZERO, this.cNR.ang, this.cNR);
        this.c(this.eeQ);
        this.eeR = new att(hnf2, "Skill Icon", SFPoint.ZERO, new SFSize(32, 32), this.gRd.hO);
        this.eeR.d(32.0f / (float)this.gRd.hO.ang.W, 32.0f / (float)this.gRd.hO.ang.H);
        this.c(this.eeR);
        this.gRe = new dck(hnf2, "Skill Name", SFPoint.ZERO, SFSize.llm, bcs2.kDk, this.gRd.DisplayName);
        this.c(this.gRe);
        this.gRf = new dck(hnf2, "Skill Description", SFPoint.ZERO, SFSize.llm, bcs2.kDk, this.gRd.cIj);
        this.c(this.gRf);
        this.Ck();
    }

    private void Ck() {
        if (this.getWidth() > 0) {
            this.eeR.aI(10, 13);
            this.gRe.f(50, 5, this.getWidth() - 50, 13);
            this.gRf.f(50, 18, this.getWidth() - 50, this.getHeight() - 18);
        }
    }

    public void setSelected(boolean bl2) {
        if (bl2 == this.eeV) {
            return;
        }
        this.eeV = bl2;
        this.eeQ.b(this.eeV ? this.gRc : this.cNR);
    }

    public boolean isSelected() {
        return this.eeV;
    }

    @Override
    protected void cL() {
        super.cL();
        this.Ck();
    }

    @Override
    protected void G() {
        super.G();
        this.gRg.a(this);
    }
}

