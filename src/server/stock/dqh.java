// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public class dqh
extends esw {
    private SFGUID ezL = null;
    private HashSet ezM = new HashSet();
    private SFGUID dzd = null;
    private final hux ezN;

    public dqh(hux hux2) {
        this.ezN = hux2;
    }

    public void enable() {
        this.asJ();
    }

    public void disable() {
        this.asI();
    }

    public void ox(int n2) {
        assert (n2 > 0);
        this.ezM.add(n2);
    }

    public boolean oy(int n2) {
        return this.ezM.remove(n2);
    }

    public void asH() {
        this.ezM.clear();
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5636: {
                this.a((apm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 513: {
                this.a((ees)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.asI();
    }

    private void a(fwe fwe2) {
        assert (fwe2.ckF != null);
        if (fwe2.ckF == null) {
            return;
        }
        this.ezL = fwe2.ckF;
    }

    private void a(ees ees2) {
        if (this.ezM.isEmpty() || this.ezM.contains(ees2.fgU)) {
            ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), ees2.fgT);
            ggn2.aNN = 1;
            ggn2.j(ees2.fgU);
            this.MessageDelegator.w(ggn2);
        }
    }

    private void a(apm apm2) {
        if (this.ezL == null) {
            return;
        }
        if (this.ezN == null) {
            return;
        }
        if (apm2.aau != null) {
            this.ezN.h(apm2.ac(), apm2.aau);
        }
    }

    private void asI() {
        if (this.ezL == null) {
            return;
        }
        eqr eqr2 = (eqr)this.MessageDelegator.ef(515);
        eqr2.rn(2);
        eqr2.i(this.getGUID());
        eqr2.ey(false);
        eqr2.mP(false);
        eqr2.a(this.ezL);
        eqr2.eq(this.dzd);
        eqr2.ro(1);
        this.MessageDelegator.a(eqr2);
    }

    private void asJ() {
        if (this.ezL != null) {
            return;
        }
        eqr eqr2 = (eqr)this.MessageDelegator.ef(515);
        eqr2.b(true);
        eqr2.rn(1);
        eqr2.i(this.getGUID());
        eqr2.eq(this.dzd);
        eqr2.ro(1);
        this.MessageDelegator.a(eqr2);
    }
}

