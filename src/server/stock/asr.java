// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class asr
extends alc {
    private final kii Wd = new fbj(this);
    private final kii baV = new fbl(this);
    private final hcz Uf;
    private final eqs KR;
    private boolean Initialized;
    private final hbe baW;

    public asr(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, hbe hbe2, hcz hcz2) {
        super(bcs2, string, SFPoint.ZERO, bcs2.btg().getSize());
        this.baW = hbe2;
        this.Uf = hcz2;
        sFPoint = this.b(bcs2.btg(), sFPoint);
        this.KR = new eqs(bcs2, null, sFPoint, sFSize, bcs2.kEh, 100);
        this.KR.fxt.iJ(hbe2.h());
        this.c(this.KR);
        this.i(this.KR);
    }

    public final String Dq() {
        return this.KR.fxt.Dq();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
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
    protected void G() {
        assert (this.Initialized);
        if (!this.KR.aGh()) {
            this.Ds();
            return;
        }
        super.G();
    }

    private void Dr() {
        this.KR.fxt.iJ(this.baW.h());
        this.Uf.w();
    }

    private void Ds() {
        this.Uf.w();
    }

    private void d(boolean bl2) {
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
        this.a(bl2, this.baV, 13, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ void a(asr asr2) {
        asr2.Dr();
    }

    static /* synthetic */ void b(asr asr2) {
        asr2.Ds();
    }
}

