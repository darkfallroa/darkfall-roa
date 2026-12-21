// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class ciz
extends cgf {
    private Map plb = ner.rzk();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11098: {
                this.aab((gyh)sFMessageBase);
                break;
            }
            case 29966: {
                this.aaa((gav)sFMessageBase);
                break;
            }
            case 29965: {
                this.aaa((gan)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aaa((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.aaa((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(man man2) {
    }

    private void aaa(gav gav2) {
        if (gav2.hiu == null) {
            nhv.aav(5, "SFMarketManager", "handleMarketSellResponse() MarketItem is null");
            return;
        }
        cja cja2 = (cja)this.plb.get(gav2.aiqt);
        if (cja2 != null) {
            nlg[] nlgArray = new nlg[]{new nls(gav2.hiu.gjm), new nly(SFResourceConstants.brt(gav2.hiu.ResourceType))};
            this.aad(cja2.dbz, SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_ITEM_BOUGHT, nlgArray);
            gav2.bfa(cja2.dbz);
            this.MessageDelegator.abd(gav2);
        }
    }

    private void aaa(gan gan2) {
        if (gan2.hiu == null) {
            nhv.aav(5, "SFMarketManager", "handleMarketPurchaseResponse() MarketItem is null");
            return;
        }
        cja cja2 = (cja)this.plb.get(gan2.aiqt);
        if (cja2 != null) {
            nlg[] nlgArray = new nlg[]{new nls(gan2.hiu.gjm), new nly(SFResourceConstants.brt(gan2.hiu.ResourceType))};
            this.aad(cja2.dbz, SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET_ITEM_SOLD, nlgArray);
            gan2.bfa(cja2.dbz);
            this.MessageDelegator.abd(gan2);
        }
    }

    private void aab(gyh gyh2) {
        if (gyh2.agoz == 1) {
            this.abo(gyh2.dbz, gyh2.NodeID);
        } else {
            this.avh(gyh2.dbz);
        }
    }

    private void abo(SFGUID sFGUID, int n) {
        if (this.plb.containsKey(sFGUID.getObjectSpaceGUID())) {
            return;
        }
        cja cja2 = new cja(this);
        cja2.dfe = sFGUID.getObjectSpaceGUID();
        cja2.dbz = sFGUID;
        cja2.dcl = n;
        this.plb.put(cja2.dfe, cja2);
    }

    private void avh(SFGUID sFGUID) {
        if (this.plb.remove(sFGUID.getObjectSpaceGUID()) == null) {
            // empty if block
        }
    }

    private void aad(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(lzy lzy2) {
        nhv.aav(5, "SFMarketManager", "handleDeliveryError() Delivery ERROR OriginalToGUID: " + String.valueOf(lzy2.acon));
    }
}

