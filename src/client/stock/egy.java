// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.util.SFGUID;

public class egy
extends cgf {
    private eby abkk = null;

    public egy(eby eby2) {
        this.abkk = eby2;
    }

    public void aac(Map map2, SFGUID sFGUID) {
        if (!map2.containsKey(ebs.atr("WebGateRequest"))) {
            nhv.aav(5, "SFWebGateExternalManager", "Cannot create harvester.Missing Required Type.Show default Journal Start Page");
            map2.put(ebs.atr("WebGateRequest"), String.valueOf(SFWebGateExternalRequest.Login.ordinal()));
        }
        try {
            int n = Integer.parseInt((String)map2.get(ebs.atr("WebGateRequest")));
            SFWebGateExternalRequest sFWebGateExternalRequest = SFWebGateExternalRequest.getRequestByType(n);
            switch (sFWebGateExternalRequest) {
                case Login: {
                    this.aaa(map2, sFGUID, true);
                    break;
                }
                case ChallengeRequest: {
                    this.aad(map2, sFGUID);
                    break;
                }
                case Characters: {
                    this.aae(map2, sFGUID);
                    break;
                }
                case Sections: {
                    this.aaf(map2, sFGUID);
                    break;
                }
                default: {
                    this.aaa(map2, sFGUID, true);
                    break;
                }
            }
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFWebGateExternalManager", "WebgateRequest Invalid : " + (String)map2.get(ebs.atr("WebGateRequest")));
        }
    }

    public void aaa(Map map2, SFGUID sFGUID, boolean bl) {
        ehb ehb2 = new ehb();
        ehb2.aok = sFGUID;
        ehb2.ablf = map2;
        ehg ehg2 = new ehg(ehb2);
        ehg2.setGUID(this.MessageDelegator.kbu());
        ehg2.avd(bl);
        this.MessageDelegator.aaa(ehg2);
        ehg2.eck();
    }

    private void aad(Map map2, SFGUID sFGUID) {
        ehb ehb2 = new ehb();
        ehb2.aok = sFGUID;
        ehb2.ablf = map2;
        ehd ehd2 = new ehd(ehb2, this.abkk);
        ehd2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ehd2);
        ehd2.eck();
    }

    private void aae(Map map2, SFGUID sFGUID) {
        ehb ehb2 = new ehb();
        ehb2.aok = sFGUID;
        ehb2.ablf = map2;
        ehe ehe2 = new ehe(ehb2, this.abkk);
        ehe2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ehe2);
        ehe2.eck();
    }

    private void aaf(Map map2, SFGUID sFGUID) {
        String string = (String)map2.get("SessionKey");
        if (string == null) {
            this.aaa(map2, sFGUID, true);
            return;
        }
        ebx ebx2 = this.abkk.atx(string);
        if (ebx2 == null) {
            this.aaa(map2, sFGUID, true);
            return;
        }
        SFGUID sFGUID2 = ebx2.kle();
        ehb ehb2 = new ehb();
        ehb2.aok = sFGUID;
        ehb2.ablf = map2;
        ehh ehh2 = new ehh(ehb2, ebx2);
        ehh2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ehh2);
        ehh2.eck();
    }
}

