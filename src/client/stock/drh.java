// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class drh
extends cgf {
    public void aaa(dtq dtq2, drn drn2) {
        this.aaa(drn2, true);
        this.MessageDelegator.aoi(dtq2.getGUID());
    }

    public void aab(dtq dtq2, drn drn2) {
        nhv.aav(5, "SFTransactionManager", "notifyTransactionFailed() Transaction " + String.valueOf(drn2.yzr) + " failed.");
        nhv.aav(5, "SFTransactionManager", "notifyTransactionFailed() " + drn2.jmz());
        this.aaa(drn2, false);
        this.MessageDelegator.aoi(dtq2.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11265: {
                this.aaa((hdj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private dtq cdr(int n) {
        dtq dtq2 = null;
        switch (n) {
            case 1: {
                dtq2 = new dsz();
                break;
            }
            case 2: {
                dtq2 = new dtd();
                break;
            }
            case 3: {
                dtq2 = new dtg();
                break;
            }
            case 4: {
                dtq2 = new dtf();
                break;
            }
            case 5: {
                dtq2 = new dth();
                break;
            }
            case 18: {
                dtq2 = new dtc();
                break;
            }
            case 20: {
                dtq2 = new dtb();
                break;
            }
            case 6: {
                dtq2 = new dti();
                break;
            }
            case 7: {
                dtq2 = new dtp();
                break;
            }
            case 16: {
                dtq2 = new dtj();
                break;
            }
            case 8: {
                dtq2 = new dtk();
                break;
            }
            case 9: {
                dtq2 = new dtn();
                break;
            }
            case 17: {
                dtq2 = new dtl();
                break;
            }
            case 10: {
                dtq2 = new dtm();
                break;
            }
            case 11: {
                dtq2 = new dto();
                break;
            }
            case 12: {
                dtq2 = new dts();
                break;
            }
            case 13: {
                dtq2 = new dtr();
                break;
            }
            case 14: {
                dtq2 = new dta();
                break;
            }
            case 15: {
                dtq2 = new dte();
                break;
            }
            default: {
                nhv.aav(5, "SFTransactionManager", "createTransactionPerformer() Invalid TransactionType provided: " + n);
                return null;
            }
        }
        return dtq2;
    }

    private void aaa(hdj hdj2) {
        drn drn2 = hdj2.zfc;
        if (drn2 == null) {
            nhv.aav(5, "SFTransactionManager", "handleTransactionRequest() TransactionInfo is null.");
            return;
        }
        if (!drn2.dwj()) {
            nhv.aav(5, "SFTransactionManager", "handleTransactionRequest() The content of TransactionInfo is invalid.");
            this.aaa(drn2, false);
            return;
        }
        dtq dtq2 = this.cdr(drn2.jmy());
        if (dtq2 == null) {
            nhv.aav(5, "SFTransactionManager", "handleTransactionRequest() TransactionPerformer could not be created.");
            nhv.aav(5, "SFTransactionManager", "handleTransactionRequest() TransactionType='" + drn2.jna() + "'");
            this.aaa(drn2, false);
            return;
        }
        dtq2.setGUID(this.MessageDelegator.kbu());
        dtq2.aaa(this);
        dtq2.aab(drn2);
        this.MessageDelegator.aaa(dtq2);
    }

    private void aaa(drn drn2, boolean bl) {
        assert (drn2 != null);
        hdk hdk2 = (hdk)this.MessageDelegator.aap(11266, this.GUID, drn2.afs);
        hdk2.yzi = drn2;
        hdk2.aigr = bl;
        this.MessageDelegator.abc(hdk2);
    }
}

