// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bnk
extends esw {
    public static final int cFD = 0;
    public static final int cFE = 1;
    public static final int cFF = 1;
    public static final int cFG = 2;
    public static final int cFH = 3;
    private SFGUID wp = null;
    private SFGUID el = null;
    private SFGUID eo = null;
    private SFGUID em = null;
    private SFGUID ep = null;
    private boolean cFI = false;
    private SFGUID cFJ = null;
    private boolean cFK = false;
    private boolean cFL = false;
    private int ND = 0;

    public SFGUID Tg() {
        return this.wp;
    }

    public SFGUID Th() {
        return this.el;
    }

    public void dx(SFGUID sFGUID) {
        this.el = sFGUID;
    }

    public SFGUID Ti() {
        return this.em;
    }

    public void dy(SFGUID sFGUID) {
        this.em = sFGUID;
    }

    public SFGUID Tj() {
        return this.eo;
    }

    public void dz(SFGUID sFGUID) {
        this.eo = sFGUID;
    }

    public SFGUID Tk() {
        return this.ep;
    }

    public void dA(SFGUID sFGUID) {
        this.ep = sFGUID;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.cFI) {
            if (this.cFK) {
                this.cFK = false;
                this.iC(this.ND);
            }
            if (this.cFL) {
                this.cFL = false;
                this.Tn();
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 5120: {
                gku gku2 = (gku)sFResponseBase;
                assert (sFResponseBase.gJ() != null);
                if (!sFResponseBase.gJ().equals(this.cFJ)) break;
                assert (sFResponseBase.getResult() == 0);
                this.cFJ = null;
                this.cFI = true;
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void Tl() {
        assert (null != this.MessageDelegator);
        assert (!this.cFI);
        this.wp = this.MessageDelegator.DT();
        dks dks2 = (dks)this.MessageDelegator.ef(3083);
        this.cFJ = dks2.getGUID();
        dks2.oe(17);
        dks2.i(this.getGUID());
        dks2.ey(false);
        dks2.mP(true);
        dks2.c(this.wp);
        dks2.c(this.wp);
        dks2.dx(this.el);
        dks2.dz(this.eo);
        dks2.fp(true);
        dks2.dy(this.em);
        dks2.dA(this.ep);
        this.MessageDelegator.a(dks2);
        this.cFI = true;
    }

    public void Tm() {
        if (!this.cFI) {
            return;
        }
        assert (null != this.MessageDelegator);
        assert (this.cFI);
        this.cFI = false;
        dks dks2 = (dks)this.MessageDelegator.ef(3083);
        this.cFJ = dks2.getGUID();
        dks2.oe(2);
        dks2.i(this.getGUID());
        dks2.ey(false);
        dks2.mP(false);
        dks2.c(this.wp);
        dks2.c(this.wp);
        this.MessageDelegator.a(dks2);
    }

    private void iC(int n2) {
        assert (null != this.MessageDelegator);
        assert (n2 >= 0 && n2 <= 3);
        dks dks2 = (dks)this.MessageDelegator.ef(3083);
        this.cFJ = dks2.getGUID();
        dks2.oe(512);
        dks2.i(this.getGUID());
        dks2.c(this.Tg());
        dks2.c(this.Tg());
        dks2.ey(false);
        dks2.of(n2);
        this.MessageDelegator.a(dks2);
    }

    private void Tn() {
        assert (null != this.MessageDelegator);
        dks dks2 = (dks)this.MessageDelegator.ef(3083);
        this.cFJ = dks2.getGUID();
        dks2.oe(1024);
        dks2.i(this.getGUID());
        dks2.c(this.Tg());
        dks2.c(this.Tg());
        dks2.ey(false);
        this.MessageDelegator.a(dks2);
    }

    public void To() {
        this.cFK = true;
        this.ND = 0;
    }

    public void Tp() {
        this.cFK = true;
        this.ND = 1;
    }

    public void iD(int n2) {
        if (n2 == this.ND) {
            return;
        }
        this.cFK = true;
        if (!this.cFI) {
            dkh.c(0, "SFAnimationEyeController", "changeMode() BUT WE ARE NOT READY!");
        }
        this.ND = n2;
    }

    public void Tq() {
        this.cFL = true;
    }
}

