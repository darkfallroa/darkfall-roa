// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bbm
extends awl {
    private boolean bvy = false;

    @Override
    public void initialize() {
        if (this.bmM.equalsIgnoreCase("streamchat_start")) {
            lhw lhw2 = (lhw)this.MessageDelegator.a(2335, this.getGUID(), bvd.cWb);
            lhw2.ljJ = true;
            this.MessageDelegator.w(lhw2);
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("Result", "Started chat streaming");
            treeMap.put("guid", this.getGUID().toOutString());
            this.c(treeMap);
        } else if (this.bmM.equalsIgnoreCase("streamchat_stop")) {
            if (this.bmO.get("guid") == null) {
                TreeMap treeMap = kvs.cgJ();
                treeMap.put("error", "Expected parameter 'guid'");
                this.c(treeMap);
                this.FS();
                return;
            }
            SFGUID sFGUID = SFGUID.fromString("[" + ((String)this.bmO.get("guid")).replaceAll("[.]", ",") + "]");
            if (sFGUID == null) {
                TreeMap treeMap = kvs.cgJ();
                treeMap.put("error", "Parameter 'guid' could not be parsed");
                this.c(treeMap);
                this.FS();
                return;
            }
            kof kof2 = this.MessageDelegator.br(sFGUID);
            if (kof2 == null || !(kof2 instanceof bbm)) {
                TreeMap treeMap = kvs.cgJ();
                treeMap.put("error", "Object '" + sFGUID + "' is not a chat stream handler");
                this.c(treeMap);
                this.FS();
                return;
            }
            this.MessageDelegator.bv(sFGUID);
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("result", "Removed chat stream handler [" + sFGUID.toOutString() + "]");
            this.c(treeMap);
            this.FS();
        }
    }

    @Override
    public void cleanUp() {
        if (this.bvy) {
            lhw lhw2 = (lhw)this.MessageDelegator.a(2335, this.getGUID(), bvd.cWb);
            lhw2.ljJ = false;
            this.MessageDelegator.w(lhw2);
        }
    }

    private void a(fhl fhl2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("guid", "" + this.getGUID().toOutString());
        treeMap.put("SenderNick", fhl2.gcy);
        treeMap.put("SenderPSO", "" + fhl2.gcx.toOutString());
        treeMap.put("Message", fhl2.dNk);
        switch (SFChatConstants$ChatMessageTarget.getValue(fhl2.gcz)) {
            case CHATTARGET_ADMIN: {
                treeMap.put("Target", "Admins");
                break;
            }
            case CHATTARGET_AREA: {
                treeMap.put("Target", "Area");
                break;
            }
            case CHATTARGET_CLAN: {
                treeMap.put("Target", "Clan");
                break;
            }
            case CHATTARGET_CLAN_OFFICERS: {
                treeMap.put("Target", "Clan Officers");
                break;
            }
            case CHATTARGET_GLOBAL: {
                treeMap.put("Target", "Global");
                break;
            }
            case CHATTARGET_GM: {
                treeMap.put("Target", "GMs");
                break;
            }
            case CHATTARGET_GM_HELP: {
                treeMap.put("Target", "GM Help");
                break;
            }
            case CHATTARGET_GM_REPORT: {
                treeMap.put("Target", "GM Report");
                break;
            }
            case CHATTARGET_MGM: {
                treeMap.put("Target", "Master GMs");
                break;
            }
            case CHATTARGET_NODE: {
                treeMap.put("Target", "Node");
                treeMap.put("NodeID", fhl2.gcA);
                break;
            }
            case CHATTARGET_PARTY: {
                treeMap.put("Target", "Party");
                break;
            }
            case CHATTARGET_USER: {
                treeMap.put("Target", "User");
                treeMap.put("RecipientNick", fhl2.gcA);
                break;
            }
            case CHATTARGET_RACE: {
                treeMap.put("Target", "Race");
                break;
            }
            case CHATTARGET_RACE_ALLIANCE: {
                treeMap.put("Target", "Race");
                break;
            }
            case CHATTARGET_TRADE: {
                treeMap.put("Target", "Trade");
                break;
            }
            case CHATTARGET_CLAN_ALLIANCE: {
                treeMap.put("Target", "Clan Alliance");
                break;
            }
            case CHATTARGET_CLAN_NAME: {
                treeMap.put("Target", "CLAN_NAME");
                treeMap.put("RecipientClan", fhl2.gcA);
            }
        }
        this.c(treeMap);
    }

    private void b(dky dky2) {
        this.FS();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2336: {
                this.a((fhl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.b((dky)sFMiddlewareMessage);
            }
        }
    }
}

