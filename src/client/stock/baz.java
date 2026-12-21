// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class baz
extends cgf {
    private static final int hny = 0;
    private static final int hnz = 1;
    private boolean hoa = false;
    private bav hnt = null;
    private boolean hob = false;
    private final Map hoc = new HashMap();

    public baz(bav bav2) {
        this.hnt = bav2;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aax(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        assert (nohArray != null);
        nop[] nopArray = noo2.sql();
        assert (nopArray != null);
        int n = man2.qqw();
        switch (n) {
            case 0: {
                this.aaa(nopArray);
                break;
            }
            case 1: {
                this.aaa(nopArray, noo2.lrj());
            }
        }
    }

    public void ckp() {
        if (!this.isInitialized()) {
            return;
        }
        nhv.brk("~ [Alliance] Loading configuration");
        this.ckq();
    }

    private void ckq() {
        String string = "SELECT AcceptingMembers FROM alliance_info WHERE AllianceGUID=" + this.hnt.getGUID().getGUID() + " AND WorldID=" + SFDarkfallConfig.abkx + " AND GameID=" + SFDarkfallConfig.abkw;
        this.aac(string, 0, "Darkfall_Read");
    }

    private void aac(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.blh(string);
        mam2.dmf(n);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(nop[] nopArray, int n) {
        block9: {
            if (n != 0) {
                nhv.aav(5, "SFAllianceApplicationManager", "handleApplicationInsertResponse() application failed, error code: " + n);
                return;
            }
            if (nopArray.length != 1 || nopArray[0] == null || nopArray[0].sqn() == null || nopArray[0].sqn().length != 2) {
                nhv.aav(5, "SFAllianceApplicationManager", "handleApplicationInsertResponse() Result Format Wrong [" + String.valueOf(nopArray[0].sqn()) + "]");
                assert (false);
                return;
            }
            try {
                int n2 = Integer.parseInt(nopArray[0].sqn()[0].toString());
                SFGUID sFGUID = SFGUID.fromLong(Integer.parseInt(nopArray[0].sqn()[1].toString()));
                emr emr2 = (emr)this.hoc.get(sFGUID);
                if (emr2 == null) {
                    nhv.aav(5, this.getClass().getName(), "handleApplicationInsertResponse() clanGUID " + String.valueOf(sFGUID) + " Not In Request List.");
                    assert (false);
                    return;
                }
                ems ems2 = (ems)this.MessageDelegator.aap(30219, this.getGUID(), emr2.aej());
                this.MessageDelegator.aab(emr2, ems2);
                if (n2 == 1) {
                    ems2.cib(4);
                } else {
                    ems2.cib(2);
                }
                this.MessageDelegator.abd(ems2);
                this.hoc.remove(sFGUID);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, this.getClass().getName(), "handleApplicationInsertResponse() Result Number Format Exceptions [" + String.valueOf(nopArray[0].sqn()) + "]");
                if (hod) break block9;
                throw new AssertionError();
            }
        }
    }

    private void aaa(nop[] nopArray) {
        if (nopArray.length == 0) {
            nhv.aav(5, this.getClass().getName(), "handleRestrictionsResponseMessage() No alliance_info data for alliance " + String.valueOf(this.hnt));
            this.hob = false;
            this.hoa = true;
            this.hnt.afo(true);
            return;
        }
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray == null || nojArray.length != 1 || nojArray[0] == null) {
            nhv.aav(5, this.getClass().getName(), "handleRestrictionsResponseMessage() Fields " + String.valueOf(nojArray));
            this.hnt.afo(false);
            return;
        }
        try {
            int n = Integer.parseInt(nojArray[0].toString());
            this.hob = n != 2;
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, this.getClass().getName(), "handleRestrictionsResponseMessage() Format Exception Fields " + String.valueOf(nojArray));
            this.hnt.afo(false);
            return;
        }
        this.hoa = true;
        this.hnt.afo(true);
    }
}

