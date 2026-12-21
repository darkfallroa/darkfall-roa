// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;

public class ecr
extends ecb {
    private String abqa = null;
    private String fjk = null;

    public ecr(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kls();
            this.kjz();
            return;
        }
        String string = "SELECT ClanBanner,ClanName FROM clan_info WHERE ClanGUID=" + this.esz.getGUID() + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.kjz();
            return;
        }
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray != null && nopArray.length != 0 && nopArray[0].sqn() != null && nopArray[0].sqn().length == 2) {
            this.abqa = nopArray[0].sqn()[0].toString();
            this.fjk = nopArray[0].sqn()[1].toString();
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ClanBannerNode", true);
        if (this.fjk != null) {
            if (this.abqa == null || this.abqa.trim().equals("")) {
                this.abqa = "clan_banner_default.jpg";
            }
            element.appendChild(this.kka().aac(this.abqa, "ClanBannerUrl", false));
            element.appendChild(this.kka().aac(this.fjk, "ClanName", false));
            element.appendChild(this.kka().abj(this.esz, false));
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.esz = null;
        ebs.atq(this.kly().kkz());
        this.MessageDelegator.aoi(this.getGUID());
    }
}

