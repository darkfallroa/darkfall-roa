// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jrp
extends igu {
    private enj jOD = null;

    public jrp(cgv cgv2) {
        super(cgv2);
    }

    public boolean m(int n2, float f2) {
        if (this.jOD != null) {
            return this.jOD.m(n2, f2);
        }
        return false;
    }

    @Override
    public final void xI(int n2) {
        dkh.c(5, "SFControllerManagerFlyingMonsterClient", "changeController() Controllermanager only contains one controller.");
        assert (false);
    }

    @Override
    public final void bIP() {
        if (((gn)this.aZn).eS()) {
            this.iRX = this.jOD;
        }
    }

    @Override
    public final void m(mq mq2) {
        exx exx2 = (exx)this.MessageDelegator.a(20483, this.GUID, this.aZn.atH());
        exx2.aQa = mq2;
        this.MessageDelegator.d(exx2);
    }

    @Override
    protected final void bEB() {
        assert (this.iRW == null);
        assert (this.jOD == null);
        this.jOD = new enj(this.aZn);
        this.jOD.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jOD);
        this.iRX = this.jOD;
        this.jOD.jL();
    }

    @Override
    protected final void bEC() {
        if (this.jOD.bKo()) {
            this.jOD.jM();
        }
        this.MessageDelegator.bv(this.jOD.getGUID());
    }
}

