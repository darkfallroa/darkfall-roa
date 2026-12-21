// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForDuel$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class SFChatProxyForDuel
extends bja {
    public static final String kaj = SFChatProxyForDuel.class.getSimpleName();
    private boolean Initialized = false;
    private SFGUID dgh = null;

    public SFChatProxyForDuel() {
        super(new bbf(SFChatProxyForDuel.class, bja.jtu, "ChatProxyForDuel", new dao[0], null));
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
    public final void aab(int n, Object[] objectArray, String string) {
        if (this.dgh == null) {
            return;
        }
        SFChatProxyForDuel$CommandTypes[] sFChatProxyForDuel$CommandTypesArray = (SFChatProxyForDuel$CommandTypes[])SFChatProxyForDuel$CommandTypes.class.getEnumConstants();
        SFChatProxyForDuel$CommandTypes sFChatProxyForDuel$CommandTypes = sFChatProxyForDuel$CommandTypesArray[n];
        switch (sFChatProxyForDuel$CommandTypes.ordinal()) {
            case 0: {
                this.acj(objectArray);
                break;
            }
            case 1: {
                this.dtj();
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    @Override
    public final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForDuel$CommandTypes.DUEL_INVITE, new nmc("invite target player to duel"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of the player to duel")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of the player to duel"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForDuel$CommandTypes.DUEL_SURRENDER, new nmc("surrender"), new SFChatCommandParameter[0]);
    }

    private void aaa(ett ett2) {
        if (ett2.dgh == null) {
            nhv.acy(kaj, "handleChatGUIDInfoMessage() PersistentSessionObjectGUID is null.");
            return;
        }
        this.dgh = ett2.dgh;
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForDuel$CommandTypes sFChatProxyForDuel$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForDuel$CommandTypes.ordinal(), sFChatProxyForDuel$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void acj(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            nhv.acy(kaj, "invitePlayerByName() FirstName is invalid.");
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            nhv.acy(kaj, "invitePlayerByName() LastName is invalid.");
            return;
        }
        fkb fkb2 = this.ato(2);
        fkb2.edl = string;
        fkb2.edm = string2;
        this.aaj(fkb2);
    }

    private void dtj() {
        this.aaj(this.ato(6));
    }

    private fkb ato(int n) {
        fkb fkb2 = (fkb)this.MessageDelegator.aap(33282, this.GUID, this.dgh);
        fkb2.abac = n;
        return fkb2;
    }
}

