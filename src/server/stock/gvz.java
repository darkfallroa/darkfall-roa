// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gvz
extends esw {
    private final jis gT;
    private boolean hKp = false;

    public gvz(jis jis2) {
        this.gT = jis2;
    }

    public void bkS() {
        this.oN(1);
    }

    public void bkT() {
        this.oN(0);
    }

    public void xK(int n2) {
        if (!this.hKp) {
            dkh.c(5, "SFPersonalAdvisorManager", "handleSystemClientAdvisorMessage() Advisor is not active");
            return;
        }
        SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYG.getObjectSpaceGUID(), bvd.cYG.getObjectGUID());
        jsh jsh2 = (jsh)this.MessageDelegator.a(11112, this.getGUID(), sFGUID);
        jsh2.jPG = n2;
        this.MessageDelegator.w(jsh2);
    }

    private void oN(int n2) {
        SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYG.getObjectSpaceGUID(), bvd.cYG.getObjectGUID());
        fig fig2 = (fig)this.MessageDelegator.a(11111, this.getGUID(), sFGUID);
        fig2.jse = true;
        fig2.gdp = n2;
        this.MessageDelegator.w(fig2);
        this.hKp = n2 == 1;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11111: {
                this.a((fig)sFMessageBase);
            }
        }
    }

    private void a(fig fig2) {
        SFGUID sFGUID;
        SFGUID sFGUID2 = new SFGUID(this.gT.uD(), bvd.cYG.getObjectSpaceGUID(), bvd.cYG.getObjectGUID());
        if (!sFGUID2.equals(sFGUID = fig2.cC())) {
            dkh.c(5, "SFPersonalAdvisorManager", "handleSystemClientAdvisorMessage() Message is not from Client.From GUID  " + sFGUID + " PSOGUID " + this.gT.getGUID());
            return;
        }
        this.hKp = fig2.gdp == 1;
    }

    public void bkU() {
        SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYG.getObjectSpaceGUID(), bvd.cYG.getObjectGUID());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), sFGUID);
        lns lns2 = new lns(this.gT.kQ());
        lns lns3 = null;
        lns lns4 = null;
        String string = hip.bY(this.gT.bQR().bu().getPosition());
        String string2 = bss.eq(string);
        if (string2 != null) {
            lns3 = new lns(string2);
            int n2 = hip.lJ(string);
            List list = (List)krb.kHT.get(n2);
            if (list != null) {
                String string3 = "xml-files/server/vendor/vendors/";
                jq jq2 = new jq();
                for (ckm ckm2 : list) {
                    if (!(ckm2 instanceof git)) continue;
                    git git2 = (git)ckm2;
                    String string4 = jq2.I("xml-files/server/vendor/vendors/" + git2.bi());
                    if (!string4.contains("Councillor")) continue;
                    lns4 = new lns(string4);
                    break;
                }
            }
        }
        if (this.gT.bQO()) {
            if (lns3 != null && lns4 != null) {
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_WELCOME_MESSAGE);
                heu2.aKO = new lns[]{lns3, lns4, lns2};
            } else {
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_WELCOME_MESSAGE_SECOND);
            }
        }
        this.MessageDelegator.w(heu2);
    }
}

