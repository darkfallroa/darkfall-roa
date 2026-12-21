// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class blf
extends mh {
    private String cCM = null;
    private String K = null;

    public blf(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.d();
            this.Dt();
            return;
        }
        String string = "SELECT ClanBanner,ClanName FROM clan_info WHERE ClanGUID=" + this.L.getGUID() + " AND   WorldID=" + hip.bbb + " AND   GameID=" + hip.bba;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.Dt();
            return;
        }
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray != null && hiuArray.length != 0 && hiuArray[0].bqM() != null && hiuArray[0].bqM().length == 2) {
            this.cCM = hiuArray[0].bqM()[0].toString();
            this.K = hiuArray[0].bqM()[1].toString();
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ClanBannerNode", true);
        if (this.K != null) {
            if (this.cCM == null || this.cCM.trim().equals("")) {
                this.cCM = "clan_banner_default.jpg";
            }
            element.appendChild(this.Dv().b(this.cCM, "ClanBannerUrl", false));
            element.appendChild(this.Dv().b(this.K, "ClanName", false));
            element.appendChild(this.Dv().b(this.L, false));
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.L = null;
        fin.iV(this.bMO().bpk());
        this.MessageDelegator.bv(this.getGUID());
    }
}

