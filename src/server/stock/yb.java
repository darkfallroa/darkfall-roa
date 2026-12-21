// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class yb
extends esw {
    private jbz RL = null;

    public yb(jbz jbz2) {
        this.RL = jbz2;
    }

    public boolean b(Map map2, SFGUID sFGUID) {
        Object object;
        hee hee2 = null;
        String string = (String)map2.get("RemoteHost");
        if (string == null) {
            dkh.c(5, "SFWebGateJournalManager", "handleJournalRequests() Remote Host is missing!!");
            assert (false);
            return false;
        }
        if (map2.containsKey("CharacterKey")) {
            object = (String)map2.get("CharacterKey");
            if (object != null) {
                hee2 = this.RL.ph((String)object);
            }
            if (hee2 == null) {
                hee2 = this.RL.X((String)object, string);
            }
        } else if (map2.containsKey("SessionKey")) {
            object = (String)map2.get("SessionKey");
            hee2 = this.RL.pg((String)object);
        }
        if (hee2 != null) {
            object = new iwb();
            ((iwb)object).gO = sFGUID;
            ((iwb)object).eNN = hee2;
            ((iwb)object).dzA = map2;
            return this.a((iwb)object);
        }
        dkh.c(5, this.getClass().getSimpleName(), "handleJournalRequests() Cannot handle webgate request. WebSession is null!");
        return false;
    }

    private boolean a(iwb iwb2) {
        ipq ipq2 = fvh.b(iwb2);
        if (ipq2 == null) {
            return false;
        }
        String string = ipq2.bIe().bpk();
        if (string == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Remote host is missing!");
            assert (false);
            return false;
        }
        String string2 = iwb2.eNN.bpk();
        if (string2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial remote host is missing!");
            assert (false);
            return false;
        }
        if (!string.equals(string2)) {
            dkh.c(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial Remote host and Remote Host Not Matching!");
            this.RL.pi(iwb2.eNN.amk());
            return false;
        }
        ipq2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(ipq2);
        ipq2.b();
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

