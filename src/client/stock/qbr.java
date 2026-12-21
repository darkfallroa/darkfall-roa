// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMChannelSendType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel$GMRace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class qbr
extends bte {
    private boolean ncn = false;

    @Override
    public void initialize() {
        if (this.jqk.equalsIgnoreCase("gmchat_send")) {
            String string = (String)this.naq.get("character");
            String string2 = (String)this.naq.get("message");
            if (string == null || string2 == null) {
                this.akq("Expected parameters 'character' and 'message'");
                return;
            }
            euy euy2 = (euy)this.MessageDelegator.aap(2335, this.getGUID(), net.bozb);
            euy2.cdqq = string;
            euy2.cdqr = string2;
            this.MessageDelegator.abd(euy2);
            TreeMap treeMap = ner.rzt();
            treeMap.put("Result", "OK");
            this.aal(treeMap);
            this.ezk();
        } else if (this.jqk.equalsIgnoreCase("gmchat_channel_send")) {
            SFChatConstants$GMChannelSendType sFChatConstants$GMChannelSendType;
            String string = (String)this.naq.get("type");
            String string3 = (String)this.naq.get("channel");
            String string4 = (String)this.naq.get("text");
            if (string == null || string4 == null) {
                this.akq("Expected parameters 'type' and 'text'");
                return;
            }
            try {
                sFChatConstants$GMChannelSendType = SFChatConstants$GMChannelSendType.valueOf(string.toUpperCase(Locale.ROOT));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                this.akq("Parameter 'type' must be one of: race, race_alliance, chaos, trade, newplayers");
                return;
            }
            SFChatConstants$GMRaceChannel$GMRace sFChatConstants$GMRaceChannel$GMRace = null;
            if (sFChatConstants$GMChannelSendType.requiresRace()) {
                if (string3 == null) {
                    this.akq("Expected parameter 'channel' (a race name) for type=" + string);
                    return;
                }
                try {
                    sFChatConstants$GMRaceChannel$GMRace = SFChatConstants$GMRaceChannel$GMRace.valueOf(string3.toUpperCase(Locale.ROOT));
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    this.akq("Parameter 'channel' must be a race name: Human, Dwarf, Mirdain, Ork, Mahirim or Alfar");
                    return;
                }
            }
            if (sFChatConstants$GMChannelSendType == SFChatConstants$GMChannelSendType.CHAOS && !SFChatConstants.RestrictRedsChatAccess) {
                this.akq("The chaos channel is disabled on this server (RestrictRedsChatAccess is off)");
                return;
            }
            if (sFChatConstants$GMChannelSendType == SFChatConstants$GMChannelSendType.RACE && !SFChatConstants.RaceChatEnabled) {
                this.akq("Race chat is disabled on this server; use type=race_alliance");
                return;
            }
            euy euy3 = (euy)this.MessageDelegator.aap(2335, this.getGUID(), net.bozb);
            euy3.cqqy = sFChatConstants$GMChannelSendType;
            euy3.cqqz = sFChatConstants$GMRaceChannel$GMRace;
            euy3.cdqr = string4;
            this.MessageDelegator.abd(euy3);
            TreeMap treeMap = ner.rzt();
            treeMap.put("Result", "OK");
            this.aal(treeMap);
            this.ezk();
        } else if (this.jqk.equalsIgnoreCase("gmchat_stream_start")) {
            euy euy4 = (euy)this.MessageDelegator.aap(2335, this.getGUID(), net.bozb);
            euy4.agcd = true;
            euy4.cdqp = true;
            this.MessageDelegator.abd(euy4);
            this.ncn = true;
            TreeMap treeMap = ner.rzt();
            treeMap.put("Result", "Started");
            treeMap.put("guid", this.getGUID().toOutString());
            this.aal(treeMap);
        } else if (this.jqk.equalsIgnoreCase("gmchat_stream_stop")) {
            if (this.naq.get("guid") == null) {
                this.akq("Expected parameter 'guid'");
                return;
            }
            SFGUID sFGUID = SFGUID.fromString("[" + ((String)this.naq.get("guid")).replaceAll("[.]", ",") + "]");
            if (sFGUID == null) {
                this.akq("Parameter 'guid' could not be parsed");
                return;
            }
            SFObject sFObject = this.MessageDelegator.aad(sFGUID);
            if (sFObject == null || !(sFObject instanceof qbr)) {
                this.akq("Object '" + String.valueOf(sFGUID) + "' is not a gmchat stream handler");
                return;
            }
            this.MessageDelegator.aoi(sFGUID);
            TreeMap treeMap = ner.rzt();
            treeMap.put("Result", "OK");
            this.aal(treeMap);
            this.ezk();
        }
    }

    @Override
    public void cleanUp() {
        if (this.ncn) {
            euy euy2 = (euy)this.MessageDelegator.aap(2335, this.getGUID(), net.bozb);
            euy2.agcd = false;
            euy2.cdqp = true;
            this.MessageDelegator.abd(euy2);
        }
    }

    private void aaa(eux eux2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("SenderNick", eux2.agbp);
        treeMap.put("SenderPSO", eux2.agca == null ? "" : eux2.agca.toOutString());
        treeMap.put("Message", eux2.agbr);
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

