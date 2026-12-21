// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForParty$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFChatProxyForParty
extends bja {
    private boolean Initialized = false;
    private SFGUID dgh = null;

    public SFChatProxyForParty() {
        super(new bbf(SFChatProxyForParty.class, bja.jtu, "ChatProxyForParty", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            case 17922: {
                this.aaa((gfo)sFMessageBase);
                break;
            }
            case 17939: {
                this.aaa((ggi)sFMessageBase);
                break;
            }
            case 19732: {
                this.aaa((gfl)sFMessageBase);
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
        SFChatProxyForParty$CommandTypes[] sFChatProxyForParty$CommandTypesArray = (SFChatProxyForParty$CommandTypes[])SFChatProxyForParty$CommandTypes.class.getEnumConstants();
        SFChatProxyForParty$CommandTypes sFChatProxyForParty$CommandTypes = sFChatProxyForParty$CommandTypesArray[n];
        switch (sFChatProxyForParty$CommandTypes.ordinal()) {
            case 0: {
                this.dvb();
                return;
            }
            case 1: {
                this.acj(objectArray);
                return;
            }
            case 2: {
                this.agc(objectArray);
                return;
            }
            case 3: {
                this.dvc();
                return;
            }
            case 6: {
                this.dve();
                return;
            }
            case 7: {
                this.dvf();
                return;
            }
            case 16: {
                this.aag(objectArray, 0);
                return;
            }
            case 17: {
                this.aag(objectArray, 1);
                return;
            }
            case 18: {
                if (net.bpgc == null) {
                    return;
                }
                ggs ggs2 = (ggs)this.MessageDelegator.aap(17945, this.GUID, net.bpgc);
                ggs2.agtj = false;
                ggs2.ccrg = 1;
                this.aaj(ggs2);
                return;
            }
            case 4: {
                this.dvd();
                return;
            }
            case 5: {
                this.agd(objectArray);
                return;
            }
            case 8: {
                gfh gfh2 = (gfh)this.MessageDelegator.aap(17951, this.getGUID(), net.bpbz);
                this.MessageDelegator.abd(gfh2);
                return;
            }
            case 9: {
                this.age(objectArray);
                return;
            }
            case 10: {
                this.ahz(objectArray);
                return;
            }
            case 11: {
                this.aia(objectArray);
                return;
            }
            case 12: {
                this.aad(1, objectArray);
                return;
            }
            case 13: {
                this.aad(2, null);
                return;
            }
            case 14: {
                this.aad(3, objectArray);
                return;
            }
            case 15: {
                this.aad(4, objectArray);
                return;
            }
        }
        super.aab(n, objectArray, string);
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
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYCREATE, new nmc("create a new party"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.INVITE, new nmc("invites a member specified by his psoguid to the party"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of the player to invite")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of the player to invite"))});
        if (SFDarkfallConfig.sah()) {
            this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForParty$CommandTypes.PARTY_INVITE_PLAYER_BY_PSOGUID, new nmc("invites a member specified by his name to the party"), new SFChatCommandParameter[]{new SFChatCommandParameter("target_player_psoguid", SFChatCommandParameter$TYPE.STRING, false, new nmc("PSOGUID of the player to invite"))});
        }
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYLEAVE, new nmc("leaves the party"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForParty$CommandTypes.PARTYOFFERALL, new nmc("Offer all your quests to party members"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForParty$CommandTypes.PARTYOFFER, new nmc("Offer a quest to the party"), new SFChatCommandParameter[]{new SFChatCommandParameter("quest_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("Offered Quest Name"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.WAYPOINTREMOVE, new nmc("removes the party waypoint"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.WAYPOINT, new nmc("sets the party waypoint"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.WAYPOINTAT, new nmc("sets the party waypoint at a map position"), new SFChatCommandParameter[]{new SFChatCommandParameter("x", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("world x")), new SFChatCommandParameter("z", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("world z"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.COMMANDERWAYPOINTAT, new nmc("sets the commander waypoint at a map position"), new SFChatCommandParameter[]{new SFChatCommandParameter("x", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("world x")), new SFChatCommandParameter("z", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("world z"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.COMMANDERWAYPOINTREMOVE, new nmc("removes the commander waypoint"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTY_TOGGLE_DISPLAY, new nmc("toggle display of party symbols in the world."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYKICK, new nmc("kick a member specified by his psoguid to the party"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of the player to kick")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of the player to kick"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.LINKPARTY, new nmc("links your party with the party led by the named player"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of the party leader to link with")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of the party leader to link with"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.UNLINK, new nmc("detaches your party from its link group, or (with a name) removes that linked party"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("first name of the linked party's leader to remove (omit to detach your own party)")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("last name of the linked party's leader to remove (omit to detach your own party)"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYAPPLY, new nmc("asks to join the party of the named player"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of a member of the party to apply to")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of a member of the party to apply to"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYAPPLYCANCEL, new nmc("withdraws your pending party application"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYACCEPT, new nmc("accepts a player's application to your party"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of the applicant")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of the applicant"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYDECLINE, new nmc("declines a player's application to your party"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("first name of the applicant")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("last name of the applicant"))});
    }

    private void aad(int n, Object[] objectArray) {
        String string = null;
        String string2 = null;
        if (objectArray != null) {
            string = objectArray.length > 0 ? (String)objectArray[0] : null;
            String string3 = string2 = objectArray.length > 1 ? (String)objectArray[1] : null;
            if (string == null || string2 == null) {
                return;
            }
        }
        rsn rsn2 = (rsn)this.MessageDelegator.aap(17972, this.GUID, this.dgh);
        rsn2.ajyf = n;
        rsn2.FirstName = string;
        rsn2.LastName = string2;
        this.aaj(rsn2);
    }

    private void aaa(ett ett2) {
        if (ett2.dgh == null) {
            return;
        }
        this.dgh = ett2.dgh;
    }

    private void aaa(gfl gfl2) {
        nhv.aav(5, "SFChatProxyForParty", "handlePartyClientOfferQuestsResponse() MESSAGE RECEIVED.");
        int n = gfl2.kph();
        if (!SFPartyQuestOfferResults.isValidOrdinal(n)) {
            nhv.aav(5, "SFChatProxyForParty", "handlePartyClientOfferQuestsResponse() Invalid Result :" + n);
            assert (false);
            this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_QUEST_MESSAGE_ERROR, new nlg[0]);
            return;
        }
        SFPartyQuestOfferResults sFPartyQuestOfferResults = SFPartyQuestOfferResults.getValueByOrdinal(n);
        switch (sFPartyQuestOfferResults) {
            case PARTY_IS_NOT_CREATED_YET: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_IS_NOT_CREATED_YET, new nlg[0]);
                break;
            }
            case YOU_ARE_NOT_A_MEMBER_IN_A_PARTY: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY, new nlg[0]);
                break;
            }
            case YOU_DO_NOT_HAVE_ACTIVE_QUESTS: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_DO_NOT_HAVE_ACTIVE_QUESTS, new nlg[0]);
                break;
            }
            case INVALID_QUEST_NAME: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_INVALID_QUEST_NAME, new nlg[0]);
                break;
            }
            default: {
                assert (false);
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_QUEST_MESSAGE_ERROR, new nlg[0]);
            }
        }
    }

    private void aaa(gfo gfo2) {
        switch (gfo2.ajar) {
            case 0: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_CREATED, new nlg[0]);
                break;
            }
            case 1: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_YOU_ARE_BECOMING_A_MEMBER, new nlg[0]);
                break;
            }
            case 2: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER, new nlg[0]);
                break;
            }
            case 3: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CREATE_PARTY_NOT_ALLOWED_AS_A_MONSTER, new nlg[0]);
                break;
            }
            case 4: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_TRIAL_ACCOUNT_CANNOT_CREATE_PARTY, new nlg[0]);
                break;
            }
            default: {
                this.aac(new nly("Unknown Result provided: " + gfo2.ajar));
            }
        }
    }

    private void aaa(ggi ggi2) {
        switch (ggi2.agn) {
            case 2: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MEMBER_LEFT, new nlg[0]);
                break;
            }
            case 1: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_NOT_A_MEMBER_IN_A_PARTY, new nlg[0]);
                break;
            }
            case 3: {
                this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_CREATION_IN_PROCCESS, new nlg[0]);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForParty$CommandTypes sFChatProxyForParty$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForParty$CommandTypes.ordinal(), sFChatProxyForParty$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void dvb() {
        gfn gfn2 = (gfn)this.MessageDelegator.aap(17921, this.GUID, this.dgh);
        gfn2.avf(true);
        gfn2.aom = this.dgh;
        gfn2.qsp = this.dgh;
        this.aaj(gfn2);
    }

    private void agc(Object[] objectArray) {
        SFGUID sFGUID = SFGUID.fromString((String)objectArray[0]);
        if (sFGUID == null) {
            return;
        }
        gfi gfi2 = (gfi)this.MessageDelegator.aap(17931, this.GUID, this.dgh);
        gfi2.aizz = this.dgh;
        gfi2.ajaa = sFGUID;
        this.aaj(gfi2);
    }

    private void acj(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            return;
        }
        gfq gfq2 = (gfq)this.MessageDelegator.aap(17949, this.GUID, this.dgh);
        gfq2.FirstName = string;
        gfq2.LastName = string2;
        this.aaj(gfq2);
    }

    private void dvc() {
        ggh ggh2 = (ggh)this.MessageDelegator.aap(17938, this.GUID, this.dgh);
        this.aaj(ggh2);
    }

    private void dvd() {
        gfk gfk2 = (gfk)this.MessageDelegator.aap(19731, this.getGUID(), this.dgh);
        gfk2.ajaj = true;
        this.MessageDelegator.abd(gfk2);
    }

    private void agd(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MESSAGE, new nly("You have to give a quest name"));
            return;
        }
        gfk gfk2 = (gfk)this.MessageDelegator.aap(19731, this.getGUID(), this.dgh);
        gfk2.ajai = string;
        gfk2.ajaj = false;
        this.MessageDelegator.abd(gfk2);
    }

    private void dve() {
        if (net.bpgc == null) {
            return;
        }
        ggs ggs2 = (ggs)this.MessageDelegator.aap(17945, this.GUID, net.bpgc);
        ggs2.agtj = false;
        this.aaj(ggs2);
    }

    private void dvf() {
        if (net.bpgc == null) {
            return;
        }
        ggs ggs2 = (ggs)this.MessageDelegator.aap(17945, this.GUID, net.bpgc);
        ggs2.agtj = true;
        this.aaj(ggs2);
    }

    private void aag(Object[] objectArray, int n) {
        if (net.bpgc == null || objectArray == null || objectArray.length < 2) {
            return;
        }
        Float f = SFChatProxyForParty.afa(objectArray[0]);
        Float f2 = SFChatProxyForParty.afa(objectArray[1]);
        if (f == null || f2 == null) {
            return;
        }
        ggs ggs2 = (ggs)this.MessageDelegator.aap(17945, this.GUID, net.bpgc);
        ggs2.agtj = true;
        ggs2.gta = new SFVector3(f.floatValue(), -9000000.0f, f2.floatValue());
        ggs2.ccrg = n;
        this.aaj(ggs2);
    }

    private static Float afa(Object object) {
        if (object instanceof nfu) {
            return Float.valueOf(((nfu)object).sbe());
        }
        if (object instanceof Number) {
            return Float.valueOf(((Number)object).floatValue());
        }
        return null;
    }

    private void age(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            return;
        }
        ggh ggh2 = (ggh)this.MessageDelegator.aap(17938, this.GUID, this.dgh);
        ggh2.ljs = (string.trim() + " " + string2.trim()).trim();
        ggh2.ajca = true;
        this.aaj(ggh2);
    }

    private void ahz(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            return;
        }
        qpe qpe2 = (qpe)this.MessageDelegator.aap(17961, this.GUID, this.dgh);
        qpe2.FirstName = string;
        qpe2.LastName = string2;
        this.aaj(qpe2);
    }

    private void aia(Object[] objectArray) {
        qpm qpm2 = (qpm)this.MessageDelegator.aap(17965, this.GUID, this.dgh);
        if (objectArray != null && objectArray.length >= 2 && objectArray[0] != null && objectArray[1] != null) {
            String string = (String)objectArray[0];
            String string2 = (String)objectArray[1];
            qpm2.cgxr = (string.trim() + " " + string2.trim()).trim();
        } else {
            qpm2.cgxr = null;
        }
        this.aaj(qpm2);
    }
}

