// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class are
extends alc {
    private final lkn aXJ;
    private final List aXK = kvs.cgy();
    private final adk aXL;
    public final bcs aK;
    private int aXM;
    public static final int aXN = 5;
    public static final int aXO = 0;
    public static final int aXP = cwh.cOD.ang.H;
    public static final int aXQ = cwh.cOD.ang.W;
    public static final int aXR = 5 + aXP + 0;
    private final hcz aXS = new iug(this);
    private final hcz aXT = new iui(this);
    private final hcz aXU = new iuj(this);
    private final hcz aXV = new iuk(this);
    private final hcz aXW = new ium(this);

    @Override
    protected boolean ar(int n2) {
        this.fv(this.aXM + aXR * -n2);
        return true;
    }

    public are(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, ems[] emsArray, lkn lkn2) {
        super(hnf2, string, sFPoint, sFSize);
        this.aK = (bcs)hnf2;
        this.aXJ = lkn2;
        int n2 = 0;
        int n3 = (this.getWidth() - 420) / 2;
        for (int i2 = 0; i2 < emsArray.length; ++i2) {
            cwh cwh2 = new cwh(hnf2, "Extension " + i2, new SFPoint(n3, n2), cwh.cOD.ang, this, emsArray[i2]);
            this.aXK.add(cwh2);
            this.c(cwh2);
            boolean bl2 = false;
            int n4 = efc.a(this.aXJ.lmP.Type, cwh2.eeP.fsj);
            switch (n4) {
                case 1: {
                    bl2 = this.aXJ.lmP.lsG == cwh2.eeP.fsj;
                    break;
                }
                case 2: {
                    bl2 = this.aXJ.lmP.lsH == cwh2.eeP.fsj;
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            cwh2.setActive(bl2);
            n2 += cwh.cOD.ang.H + 5;
        }
        this.aXL = new adk(hnf2, "Scrollbar", SFPoint.ZERO, SFSize.llm, this.aK.kEk, SFDimension.VERTICAL, this.aXS, this.aXT, this.aXW, this.aXV, this.aXU);
        this.c(this.aXL);
    }

    void Ci() {
        for (int i2 = 0; i2 < this.aXK.size(); ++i2) {
            cwh cwh2 = (cwh)this.aXK.get(i2);
            boolean bl2 = false;
            int n2 = efc.a(this.aXJ.lmP.Type, cwh2.eeP.fsj);
            switch (n2) {
                case 1: {
                    bl2 = this.aXJ.lmP.lsG == cwh2.eeP.fsj;
                    break;
                }
                case 2: {
                    bl2 = this.aXJ.lmP.lsH == cwh2.eeP.fsj;
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            cwh2.setActive(bl2);
        }
    }

    void a(cwh cwh2) {
        this.aXJ.a(cwh2.eeP);
        for (int i2 = 0; i2 < this.aXK.size(); ++i2) {
            ((cwh)this.aXK.get(i2)).setSelected(this.aXK.get(i2) == cwh2);
        }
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
        return this.aXK.size() * aXR;
    }

    private void Ck() {
        int n2 = this.aK.kEk.esT.ang.W;
        this.aXL.f(this.getWidth() - n2, 0, n2, this.getHeight());
        int n3 = 0;
        int n4 = (this.getWidth() - aXQ) / 2;
        for (int i2 = 0; i2 < this.aXK.size(); ++i2) {
            ((cwh)this.aXK.get(i2)).f(n4, (n3 += 5) - this.aXM, aXQ, aXP);
            n3 += aXP;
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

    static /* synthetic */ int a(are are2) {
        return are2.aXM;
    }

    static /* synthetic */ void a(are are2, int n2) {
        are2.fv(n2);
    }

    static /* synthetic */ adk b(are are2) {
        return are2.aXL;
    }
}

