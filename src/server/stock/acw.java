// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;

public class acw
extends esw {
    private epg ahR = null;
    private jis gT = null;
    private static final int ahS = 1942;

    public acw(jis jis2) {
        this.gT = jis2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18714: {
                this.a((epg)sFMessageBase);
                break;
            }
            case 18695: {
                this.a((dkf)sFMessageBase);
                break;
            }
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            case 18717: {
                this.a((kv)sFMessageBase);
                break;
            }
            case 18728: {
                this.a((jsd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void a(kv kv2) {
        if (this.gT.bRw() == null) {
            return;
        }
        if (this.gT.bRw() != SFPlayerAccessLevelType.ADMIN) {
            return;
        }
        switch (kv2.qS) {
            case 1: {
                kfi.nA(kv2.qT);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                iit.bo(kv2.qU);
                break;
            }
            case 4: {
                iit.bp(kv2.qV);
                break;
            }
            case 5: {
                iit.bo(kv2.qW);
                iit.bp(kv2.qW);
                break;
            }
            case 6: {
                iit.iTq = kv2.qX;
                break;
            }
        }
    }

    private void a(epg epg2) {
        if (this.ahR != null) {
            return;
        }
        if (!this.gT.bQJ()) {
            return;
        }
        if (this.gT.bQR() == null) {
            return;
        }
        if (!this.gT.bQR().atE()) {
            return;
        }
        if (epg2.el() == null) {
            return;
        }
        if (this.gT.bQR().eR() == null) {
            return;
        }
        if (this.gT.bQR().eR().rK() == null) {
            return;
        }
        float f2 = this.gT.bQR().eR().rK().ccY().sN(lft.lfe);
        this.ahR = epg2;
        ecj ecj2 = (ecj)this.MessageDelegator.a(18690, this.getGUID(), epg2.el());
        ecj2.dt(this.gT.aIp().ordinal());
        ecj2.ai(this.gT.nu());
        ecj2.bY(this.gT.getGUID());
        ecj2.pT((int)f2);
        ecj2.mP(true);
        ecj2.j(1942);
        ecj2.pR(epg2.aAi());
        ecj2.pS(epg2.aAj());
        ecj2.iY(epg2.VA());
        this.MessageDelegator.w(ecj2);
    }

    private void a(dkf dkf2) {
        if (this.ahR == null) {
            return;
        }
        dkf2.hD(this.ahR.cC());
        this.MessageDelegator.w(dkf2);
        this.ahR = null;
    }

    private void a(lpv lpv2) {
        if (lpv2.cpb() != 1942) {
            assert (false);
            return;
        }
        if (this.ahR == null) {
            assert (false);
            return;
        }
        dkf dkf2 = (dkf)this.MessageDelegator.a(18695, this.gT.getGUID(), this.ahR.cC());
        dkf2.aM(7);
        dkf2.a((log[])null);
        dkf2.a((log)null);
        this.MessageDelegator.w(dkf2);
        this.ahR = null;
    }

    private void a(jsd jsd2) {
        if (this.gT.bRw() != null && this.gT.bRw().ordinal() > SFPlayerAccessLevelType.PLAYER.ordinal()) {
            return;
        }
        if (jsd2.jOY && this.gT.bQR() != null && this.gT.bQR().yg() != null && this.gT.bQR().yg() instanceof hnd) {
            ((hnd)this.gT.bQR().yg()).bsL();
        }
    }
}

