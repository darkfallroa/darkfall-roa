// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.util.SFGUID;

public class hfn
extends esw {
    private jbz RL = null;

    public hfn(jbz jbz2) {
        this.RL = jbz2;
    }

    public void d(Map map2, SFGUID sFGUID) {
        if (!map2.containsKey(fin.iW("WebGateRequest"))) {
            dkh.c(5, "SFWebGateExternalManager", "Cannot create harvester.Missing Required Type.Show default Journal Start Page");
            map2.put(fin.iW("WebGateRequest"), String.valueOf(SFWebGateExternalRequest.Login.ordinal()));
        }
        try {
            int n2 = Integer.parseInt((String)map2.get(fin.iW("WebGateRequest")));
            SFWebGateExternalRequest sFWebGateExternalRequest = SFWebGateExternalRequest.getRequestByType(n2);
            switch (sFWebGateExternalRequest) {
                case Login: {
                    this.a(map2, sFGUID, true);
                    break;
                }
                case ChallengeRequest: {
                    this.e(map2, sFGUID);
                    break;
                }
                case Characters: {
                    this.f(map2, sFGUID);
                    break;
                }
                case Sections: {
                    this.g(map2, sFGUID);
                    break;
                }
                default: {
                    this.a(map2, sFGUID, true);
                    break;
                }
            }
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFWebGateExternalManager", "WebgateRequest Invalid : " + (String)map2.get(fin.iW("WebGateRequest")));
        }
    }

    public void a(Map map2, SFGUID sFGUID, boolean bl2) {
        jci jci2 = new jci();
        jci2.gO = sFGUID;
        jci2.dzA = map2;
        hue hue2 = new hue(jci2);
        hue2.setGUID(this.MessageDelegator.DT());
        hue2.lB(bl2);
        this.MessageDelegator.a(hue2);
        hue2.b();
    }

    private void e(Map map2, SFGUID sFGUID) {
        jci jci2 = new jci();
        jci2.gO = sFGUID;
        jci2.dzA = map2;
        gbh gbh2 = new gbh(jci2, this.RL);
        gbh2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(gbh2);
        gbh2.b();
    }

    private void f(Map map2, SFGUID sFGUID) {
        jci jci2 = new jci();
        jci2.gO = sFGUID;
        jci2.dzA = map2;
        gom gom2 = new gom(jci2, this.RL);
        gom2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(gom2);
        gom2.b();
    }

    private void g(Map map2, SFGUID sFGUID) {
        String string = (String)map2.get("SessionKey");
        if (string == null) {
            this.a(map2, sFGUID, true);
            return;
        }
        hee hee2 = this.RL.pg(string);
        if (hee2 == null) {
            this.a(map2, sFGUID, true);
            return;
        }
        SFGUID sFGUID2 = hee2.EC();
        jci jci2 = new jci();
        jci2.gO = sFGUID;
        jci2.dzA = map2;
        ena ena2 = new ena(jci2, hee2);
        ena2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(ena2);
        ena2.b();
    }
}

