// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForFriend$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class SFChatProxyForFriend
extends bja {
    private boolean Initialized = false;
    private SFGUID dgh = null;

    public SFChatProxyForFriend() {
        super(new bbf(SFChatProxyForFriend.class, bja.jtu, "ChatProxyForFriend", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aab(int n, Object[] objectArray, String string) {
        if (this.dgh == null) {
            return;
        }
        SFChatProxyForFriend$CommandTypes sFChatProxyForFriend$CommandTypes = SFChatProxyForFriend$CommandTypes.values()[n];
        switch (sFChatProxyForFriend$CommandTypes.ordinal()) {
            case 0: {
                this.acm(objectArray);
                return;
            }
            case 1: {
                this.aaa(objectArray, "ACCEPT");
                return;
            }
            case 2: {
                this.aaa(objectArray, "REJECT");
                return;
            }
            case 3: {
                this.aaa(objectArray, "CANCEL");
                return;
            }
            case 4: {
                this.aaa(objectArray, "IGNORE");
                return;
            }
            case 5: {
                this.dtq();
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForFriend$CommandTypes.FRIEND_ADD, new nmc("Send a friend request to a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of the player to add to friend list")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of the player to add to friend list"))});
        SFChatCommandParameter[] sFChatCommandParameterArray = new SFChatCommandParameter[]{new SFChatCommandParameter("target_character_id", SFChatCommandParameter$TYPE.STRING, false, new nmc("target player's character id")), new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("target first name")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("target last name"))};
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForFriend$CommandTypes.FRIEND_ACCEPT_ID, new nmc("Accept an incoming friend request"), sFChatCommandParameterArray);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForFriend$CommandTypes.FRIEND_REJECT_ID, new nmc("Reject an incoming friend request"), sFChatCommandParameterArray);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForFriend$CommandTypes.FRIEND_CANCEL_OUTGOING_ID, new nmc("Cancel an outgoing friend request"), sFChatCommandParameterArray);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForFriend$CommandTypes.FRIEND_IGNORE_ID, new nmc("Reject and ignore an incoming friend request"), sFChatCommandParameterArray);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForFriend$CommandTypes.FRIEND_PENDING_LIST, new nmc("Fetch pending friend-request lists"), new SFChatCommandParameter[0]);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    private void aaa(ett ett2) {
        if (ett2.dgh == null) {
            return;
        }
        this.dgh = ett2.dgh;
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForFriend$CommandTypes sFChatProxyForFriend$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForFriend$CommandTypes.ordinal(), sFChatProxyForFriend$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void acm(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            return;
        }
        ere ere2 = (ere)this.MessageDelegator.aap(12835, this.GUID, this.dgh);
        ere2.FirstName = string;
        ere2.LastName = string2;
        this.aaj(ere2);
    }

    private void aaa(Object[] objectArray, String string) {
        int n;
        if (objectArray == null || objectArray.length < 3) {
            return;
        }
        String string2 = (String)objectArray[0];
        String string3 = (String)objectArray[1];
        String string4 = (String)objectArray[2];
        if (string2 == null || string3 == null || string4 == null) {
            return;
        }
        try {
            n = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFChatProxyForFriend", "handleFriendActionById() Bad target id: " + string2);
            return;
        }
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForFriend", "handleFriendActionById() Non-positive target id: " + n);
            return;
        }
        ere ere2 = (ere)this.MessageDelegator.aap(12835, this.GUID, this.dgh);
        if (ere2 == null) {
            nhv.aav(5, "SFChatProxyForFriend", "handleFriendActionById() Failed to create message.");
            return;
        }
        ere2.FirstName = "$ACT$" + string + "$" + n;
        ere2.LastName = (string3.trim() + " " + string4.trim()).trim();
        this.aaj(ere2);
    }

    private void dtq() {
        ere ere2 = (ere)this.MessageDelegator.aap(12835, this.GUID, this.dgh);
        if (ere2 == null) {
            return;
        }
        ere2.FirstName = "$ACT$LIST$0";
        ere2.LastName = "";
        this.aaj(ere2);
    }
}

