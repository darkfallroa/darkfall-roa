// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class buo
extends bte {
    private boolean ncn = false;

    @Override
    public void initialize() {
        if (this.jqk.equalsIgnoreCase("streamchat_start")) {
            euy euy2 = (euy)this.MessageDelegator.aap(2335, this.getGUID(), net.bozb);
            euy2.agcd = true;
            this.MessageDelegator.abd(euy2);
            TreeMap treeMap = ner.rzt();
            treeMap.put("Result", "Started chat streaming");
            treeMap.put("guid", this.getGUID().toOutString());
            this.aal(treeMap);
        } else if (this.jqk.equalsIgnoreCase("streamchat_stop")) {
            if (this.naq.get("guid") == null) {
                TreeMap treeMap = ner.rzt();
                treeMap.put("error", "Expected parameter 'guid'");
                this.aal(treeMap);
                this.ezk();
                return;
            }
            SFGUID sFGUID = SFGUID.fromString("[" + ((String)this.naq.get("guid")).replaceAll("[.]", ",") + "]");
            if (sFGUID == null) {
                TreeMap treeMap = ner.rzt();
                treeMap.put("error", "Parameter 'guid' could not be parsed");
                this.aal(treeMap);
                this.ezk();
                return;
            }
            SFObject sFObject = this.MessageDelegator.aad(sFGUID);
            if (sFObject == null || !(sFObject instanceof buo)) {
                TreeMap treeMap = ner.rzt();
                treeMap.put("error", "Object '" + String.valueOf(sFGUID) + "' is not a chat stream handler");
                this.aal(treeMap);
                this.ezk();
                return;
            }
            this.MessageDelegator.aoi(sFGUID);
            TreeMap treeMap = ner.rzt();
            treeMap.put("result", "Removed chat stream handler [" + sFGUID.toOutString() + "]");
            this.aal(treeMap);
            this.ezk();
        }
    }

    @Override
    public void cleanUp() {
        if (this.ncn) {
            euy euy2 = (euy)this.MessageDelegator.aap(2335, this.getGUID(), net.bozb);
            euy2.agcd = false;
            this.MessageDelegator.abd(euy2);
        }
    }

    private void aaa(eux eux2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("SenderNick", eux2.agbp);
        treeMap.put("SenderPSO", eux2.agca == null ? "" : eux2.agca.toOutString());
        treeMap.put("Message", eux2.agbr);
        SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget = SFChatConstants$ChatMessageTarget.getValue(eux2.agcb);
        if (sFChatConstants$ChatMessageTarget == null) {
            this.aal(treeMap);
            return;
        }
        if (sFChatConstants$ChatMessageTarget.carriesSenderRace()) {
            treeMap.put("Target", sFChatConstants$ChatMessageTarget.senderRaceFamilyLabel());
            treeMap.put("Race", eux2.agcc == null ? "" : eux2.agcc);
            this.aal(treeMap);
            return;
        }
        switch (sFChatConstants$ChatMessageTarget) {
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
                treeMap.put("NodeID", eux2.agcc);
                break;
            }
            case CHATTARGET_PARTY: {
                treeMap.put("Target", "Party");
                break;
            }
            case CHATTARGET_USER: {
                treeMap.put("Target", "User");
                treeMap.put("RecipientNick", eux2.agcc);
                break;
            }
            case CHATTARGET_CLAN_ALLIANCE: {
                treeMap.put("Target", "Clan Alliance");
                break;
            }
            case CHATTARGET_CLAN_NAME: {
                treeMap.put("Target", "CLAN_NAME");
                treeMap.put("RecipientClan", eux2.agcc);
                break;
            }
            case CHATTARGET_NEWPLAYERS: {
                treeMap.put("Target", "New Players");
                break;
            }
            case CHATTARGET_GM_EVENTS: {
                treeMap.put("Target", "GM Events");
                break;
            }
            case CHATTARGET_RACE_HUMAN: 
            case CHATTARGET_RACE_DWARF: 
            case CHATTARGET_RACE_MIRDAIN: 
            case CHATTARGET_RACE_ORK: 
            case CHATTARGET_RACE_MAHIRIM: 
            case CHATTARGET_RACE_ALFAR: 
            case CHATTARGET_RACE_ALLIANCE_MDH: 
            case CHATTARGET_RACE_ALLIANCE_MO: 
            case CHATTARGET_RACE_ALLIANCE_ARA: {
                SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel = SFChatConstants$GMRaceChannel.forTarget(eux2.agcb);
                treeMap.put("Target", sFChatConstants$GMRaceChannel != null ? sFChatConstants$GMRaceChannel.displayTarget() : "Race");
                break;
            }
        }
        this.aal(treeMap);
    }

    private void aaa(lzy lzy2) {
        this.ezk();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2336: {
                this.aaa((eux)sFMessageBase);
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
            case 270: {
                this.aaa((lzy)sFMiddlewareMessage);
            }
        }
    }
}

