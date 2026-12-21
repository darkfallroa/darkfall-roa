// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ari
extends cgf {
    private final aiq gdn;
    private boolean gdo = false;

    public ari(aiq aiq2) {
        this.gdn = aiq2;
    }

    public void bwv() {
        this.akg(1);
    }

    public void bww() {
        this.akg(0);
    }

    public void akf(int n) {
        if (!this.gdo) {
            nhv.aav(5, "SFPersonalAdvisorManager", "handleSystemClientAdvisorMessage() Advisor is not active");
            return;
        }
        SFGUID sFGUID = new SFGUID(this.gdn.axt(), net.bpfb.getObjectSpaceGUID(), net.bpfb.getObjectGUID());
        gwb gwb2 = (gwb)this.MessageDelegator.aap(11112, this.getGUID(), sFGUID);
        gwb2.ajzg = n;
        this.MessageDelegator.abd(gwb2);
    }

    private void akg(int n) {
        SFGUID sFGUID = new SFGUID(this.gdn.axt(), net.bpfb.getObjectSpaceGUID(), net.bpfb.getObjectGUID());
        gwa gwa2 = (gwa)this.MessageDelegator.aap(11111, this.getGUID(), sFGUID);
        gwa2.acom = true;
        gwa2.zie = n;
        this.MessageDelegator.abd(gwa2);
        this.gdo = n == 1;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11111: {
                this.aaa((gwa)sFMessageBase);
            }
        }
    }

    private void aaa(gwa gwa2) {
        SFGUID sFGUID;
        SFGUID sFGUID2 = new SFGUID(this.gdn.axt(), net.bpfb.getObjectSpaceGUID(), net.bpfb.getObjectGUID());
        if (!sFGUID2.equals(sFGUID = gwa2.aej())) {
            nhv.aav(5, "SFPersonalAdvisorManager", "handleSystemClientAdvisorMessage() Message is not from Client.From GUID  " + String.valueOf(sFGUID) + " PSOGUID " + String.valueOf(this.gdn.getGUID()));
            return;
        }
        this.gdo = gwa2.zie == 1;
    }

    public void bwx() {
        SFGUID sFGUID = new SFGUID(this.gdn.axt(), net.bpfb.getObjectSpaceGUID(), net.bpfb.getObjectGUID());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        nly nly2 = new nly(this.gdn.awb());
        nly nly3 = null;
        nly nly4 = null;
        String string = SFDarkfallConfig.ajh(this.gdn.axi().gdz().gav());
        String string2 = ajz.adl(string);
        if (string2 != null) {
            nly3 = new nly(string2);
            int n = SFDarkfallConfig.bqs(string);
            List list = (List)ahe.dgw.get(n);
            if (list != null) {
                String string3 = "xml-files/server/vendor/vendors/";
                pki pki2 = new pki();
                for (SFLevelObject sFLevelObject : list) {
                    cfv cfv2;
                    String string4;
                    if (!(sFLevelObject instanceof cfv) || !(string4 = pki2.bxe("xml-files/server/vendor/vendors/" + (cfv2 = (cfv)sFLevelObject).fum())).contains("Councillor")) continue;
                    nly4 = new nly(string4);
                    break;
                }
            }
        }
        if (this.gdn.axe()) {
            if (nly3 != null && nly4 != null) {
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_WELCOME_MESSAGE);
                euj2.agbe = new nly[]{nly3, nly4, nly2};
            } else {
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_WELCOME_MESSAGE_SECOND);
            }
        }
        this.MessageDelegator.abd(euj2);
    }
}

