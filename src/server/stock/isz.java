// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class isz
extends igu {
    private alp jfO = null;

    public isz(cgv cgv2) {
        super(cgv2);
    }

    @Override
    public final void xI(int n2) {
    }

    @Override
    public final void bIP() {
        if (((era)this.aZn).eS()) {
            this.iRX = this.jfO;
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
        assert (this.jfO == null);
        this.jfO = new alp(this.aZn);
        this.jfO.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.jfO);
        this.iRX = this.jfO;
        this.jfO.jL();
    }

    @Override
    protected final void bEC() {
        if (this.jfO.bKo()) {
            this.jfO.jM();
        }
        this.MessageDelegator.bv(this.jfO.getGUID());
    }
}

