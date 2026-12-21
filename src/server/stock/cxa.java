// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class cxa
extends esw {
    public void a(bnh bnh2, gkl gkl2) {
        this.a(gkl2, true);
        this.MessageDelegator.bv(bnh2.getGUID());
    }

    public void b(bnh bnh2, gkl gkl2) {
        dkh.c(5, "SFTransactionManager", "notifyTransactionFailed() Transaction " + gkl2.hqw + " failed.");
        dkh.c(5, "SFTransactionManager", "notifyTransactionFailed() " + gkl2.Pi());
        this.a(gkl2, false);
        this.MessageDelegator.bv(bnh2.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11265: {
                this.a((jef)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private bnh mH(int n2) {
        bnh bnh2 = null;
        switch (n2) {
            case 1: {
                bnh2 = new mag();
                break;
            }
            case 2: {
                bnh2 = new icu();
                break;
            }
            case 3: {
                bnh2 = new gvq();
                break;
            }
            case 4: {
                bnh2 = new gfu();
                break;
            }
            case 5: {
                bnh2 = new agk();
                break;
            }
            case 6: {
                bnh2 = new bov();
                break;
            }
            case 7: {
                bnh2 = new gna();
                break;
            }
            case 8: {
                bnh2 = new ecq();
                break;
            }
            case 9: {
                bnh2 = new jxw();
                break;
            }
            case 10: {
                bnh2 = new lfy();
                break;
            }
            case 11: {
                bnh2 = new gwz();
                break;
            }
            case 12: {
                bnh2 = new blw();
                break;
            }
            case 13: {
                bnh2 = new drf();
                break;
            }
            case 14: {
                bnh2 = new eyo();
                break;
            }
            case 15: {
                bnh2 = new ebj();
                break;
            }
            default: {
                dkh.c(5, "SFTransactionManager", "createTransactionPerformer() Invalid TransactionType provided: " + n2);
                return null;
            }
        }
        return bnh2;
    }

    private void a(jef jef2) {
        gkl gkl2 = jef2.cFw;
        if (gkl2 == null) {
            dkh.c(5, "SFTransactionManager", "handleTransactionRequest() TransactionInfo is null.");
            return;
        }
        if (!gkl2.validate()) {
            dkh.c(5, "SFTransactionManager", "handleTransactionRequest() The content of TransactionInfo is invalid.");
            this.a(gkl2, false);
            return;
        }
        bnh bnh2 = this.mH(gkl2.bfh());
        if (bnh2 == null) {
            dkh.c(5, "SFTransactionManager", "handleTransactionRequest() TransactionPerformer could not be created.");
            dkh.c(5, "SFTransactionManager", "handleTransactionRequest() TransactionType='" + gkl2.bfi() + "'");
            this.a(gkl2, false);
            return;
        }
        bnh2.setGUID(this.MessageDelegator.DT());
        bnh2.a(this);
        bnh2.a(gkl2);
        this.MessageDelegator.a(bnh2);
    }

    private void a(gkl gkl2, boolean bl2) {
        assert (gkl2 != null);
        irc irc2 = (irc)this.MessageDelegator.a(11266, this.GUID, gkl2.ada);
        irc2.efw = gkl2;
        irc2.aXH = bl2;
        this.MessageDelegator.d(irc2);
    }
}

