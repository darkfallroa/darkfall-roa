// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class ehk
extends cgf {
    private eby abkk = null;

    public ehk(eby eby2) {
        this.abkk = eby2;
    }

    public boolean aag(Map map2, SFGUID sFGUID) {
        Object object;
        ebx ebx2 = null;
        String string = (String)map2.get("RemoteHost");
        if (string == null) {
            nhv.aav(5, "SFWebGateJournalManager", "handleJournalRequests() Remote Host is missing!!");
            assert (false);
            return false;
        }
        if (map2.containsKey("CharacterKey")) {
            object = (String)map2.get("CharacterKey");
            if (object != null) {
                ebx2 = this.abkk.aty((String)object);
            }
            if (ebx2 == null) {
                ebx2 = this.abkk.abd((String)object, string);
            }
        } else if (map2.containsKey("SessionKey")) {
            object = (String)map2.get("SessionKey");
            ebx2 = this.abkk.atx((String)object);
        }
        if (ebx2 != null) {
            object = new ehn();
            ((ehn)object).aok = sFGUID;
            ((ehn)object).abob = ebx2;
            ((ehn)object).ablf = map2;
            return this.aaa((ehn)object);
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleJournalRequests() Cannot handle webgate request. WebSession is null!");
        return false;
    }

    private boolean aaa(ehn ehn2) {
        ehm ehm2 = ejb.aab(ehn2);
        if (ehm2 == null) {
            return false;
        }
        String string = ehm2.knv().kkz();
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Remote host is missing!");
            assert (false);
            return false;
        }
        String string2 = ehn2.abob.kkz();
        if (string2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial remote host is missing!");
            assert (false);
            return false;
        }
        if (!string.equals(string2)) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial Remote host and Remote Host Not Matching!");
            this.abkk.atz(ehn2.abob.klf());
            return false;
        }
        ehm2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ehm2);
        ehm2.eck();
        return true;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

