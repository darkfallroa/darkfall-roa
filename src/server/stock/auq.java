// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class auq
extends bhz {
    private final kou biF;
    private final att biG;
    private final dsj biH;
    private final hcz biI = new ai(this);
    private boolean Initialized;
    private boolean biJ;

    public auq(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, kou kou2, float f2, float f3, float f4, hbe hbe2) {
        super(bcs2, string, sFPoint, sFSize, kou2.kFK, f2, f3, f4, hbe2);
        this.biF = kou2;
        this.biH = new dsj(bcs2.JP);
        this.biG = new att((hnf)bcs2, (String)null, this.biF.kFL, null, this.biF.kFN);
        this.biG.b(SFColorRGBA.BRIGHT_WHITE_TRANSPARENT);
        this.c(this.biG);
        this.biG.aGg();
    }

    public void bN(boolean bl2) {
        if (bl2 == this.biJ) {
            return;
        }
        this.biJ = bl2;
        this.ES();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.bO(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.biH.isStarted()) {
            this.biH.stop();
        }
        this.bO(false);
        super.B();
        this.Initialized = false;
    }

    protected void ES() {
        this.biH.setStarted(this.biJ);
        this.bF(this.biJ ? 1.0f : 0.0f);
    }

    private void bF(float f2) {
        assert (f2 >= 0.0f && f2 <= 1.0f);
        this.biG.b(new SFColorRGBA(1.0f, 1.0f, 1.0f, f2));
    }

    private void bO(boolean bl2) {
        this.biH.adX().a(bl2, this.biI);
    }

    static /* synthetic */ dsj a(auq auq2) {
        return auq2.biH;
    }

    static /* synthetic */ kou b(auq auq2) {
        return auq2.biF;
    }

    static /* synthetic */ void a(auq auq2, float f2) {
        auq2.bF(f2);
    }
}

