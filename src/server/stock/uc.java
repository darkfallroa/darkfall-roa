// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class uc
extends esw {
    private static final int RH = 0;
    private static final int RI = 1;
    private int RJ;
    private final Map RK = kvs.cgz();
    private final jbz RL;

    public uc(jbz jbz2) {
        this.RL = jbz2;
    }

    public boolean a(Map map2, SFGUID sFGUID) {
        String string;
        hee hee2 = null;
        String string2 = (String)map2.get("RemoteHost");
        if (string2 == null) {
            dkh.c(5, "SFWebGateClanManager", "handleClanRequests() Remote Host is missing!!");
            assert (false);
            return false;
        }
        if (map2.containsKey("CharacterKey")) {
            string = (String)map2.get("CharacterKey");
            if (string != null) {
                hee2 = this.RL.ph(string);
            }
            if (hee2 == null) {
                hee2 = this.RL.X(string, string2);
            }
        } else if (map2.containsKey("SessionKey")) {
            string = (String)map2.get("SessionKey");
            hee2 = this.RL.pg(string);
        }
        if (hee2 != null) {
            string = hee2.bpk();
            if (string == null) {
                dkh.c(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial remote host is missing!");
                assert (false);
                return false;
            }
            if (!string2.equals(string)) {
                dkh.c(5, this.getClass().getSimpleName(), "handleWebGateJournalRequest() Initial Remote host and Remote Host Not Matching!");
                this.RL.pi(hee2.amk());
                return false;
            }
            this.a(hee2, map2, sFGUID);
            return true;
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13828: 
            case 13830: {
                if (!(sFMessageBase instanceof hbm)) {
                    assert (false);
                    break;
                }
                this.a((hbm)((Object)sFMessageBase));
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(hbm hbm2) {
        dzx dzx2 = (dzx)this.RK.get(hbm2.ac());
        if (dzx2 == null) {
            assert (false);
            return;
        }
        switch (((SFMessageBase)((Object)hbm2)).caC()) {
            case 13828: {
                dzx2.eKK = ((ddb)hbm2).nu();
                dzx2.eNL = ((ddb)hbm2).oP();
                dzx2.eoG = ((ddb)hbm2).aoL();
                dzx2.cJz = ((ddb)hbm2).IM();
                break;
            }
            case 13830: {
                dzx2.coM = ((fqv)hbm2).getSecurityLevel();
                break;
            }
            default: {
                assert (false) : "WTF!";
                break;
            }
        }
        switch (dzx2.eNM) {
            case 0: {
                dzx2.eNM = 1;
                break;
            }
            case 1: {
                this.RK.remove(hbm2.ac());
                this.a(dzx2);
                break;
            }
            default: {
                assert (false) : "WTF!";
                break;
            }
        }
    }

    private void a(dzx dzx2) {
        izp izp2 = dxk.b(dzx2);
        if (izp2 == null) {
            return;
        }
        izp2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(izp2);
        izp2.b();
    }

    private void a(hee hee2, Map map2, SFGUID sFGUID) {
        dzx dzx2 = new dzx();
        dzx2.eNN = hee2;
        dzx2.dzA = map2;
        dzx2.gO = sFGUID;
        dzx2.coM = -1;
        dzx2.eKK = null;
        dzx2.eNL = null;
        dzx2.eNM = 0;
        this.RK.put(++this.RJ, dzx2);
        epn epn2 = (epn)this.MessageDelegator.a(13827, this.GUID, hee2.EC());
        epn2.j(this.RJ);
        this.MessageDelegator.w(epn2);
        ksf ksf2 = (ksf)this.MessageDelegator.a(13829, this.GUID, hee2.EC());
        ksf2.j(this.RJ);
        this.MessageDelegator.w(ksf2);
    }
}

