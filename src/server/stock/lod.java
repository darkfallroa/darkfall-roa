// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForParty$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;
import spenefett.util.SFGUID;

public class lod
extends hwv {
    private boolean Initialized = false;
    private SFGUID my = null;

    public lod() {
        super(new ahr(lod.class, hwv.iDE, "ChatProxyForParty", new ezp[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            case 17922: {
                this.a((gwm)sFMessageBase);
                break;
            }
            case 17939: {
                this.a((ebz)sFMessageBase);
                break;
            }
            case 19732: {
                this.a((kvp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        if (this.my == null) {
            return;
        }
        SFChatProxyForParty$CommandTypes[] sFChatProxyForParty$CommandTypesArray = (SFChatProxyForParty$CommandTypes[])SFChatProxyForParty$CommandTypes.class.getEnumConstants();
        SFChatProxyForParty$CommandTypes sFChatProxyForParty$CommandTypes = sFChatProxyForParty$CommandTypesArray[n2];
        switch (sFChatProxyForParty$CommandTypes) {
            case PARTYCREATE: {
                this.coA();
                return;
            }
            case INVITE: {
                this.bC(objectArray);
                return;
            }
            case PARTY_INVITE_PLAYER_BY_PSOGUID: {
                this.bB(objectArray);
                return;
            }
            case PARTYLEAVE: {
                this.coB();
                return;
            }
            case WAYPOINTREMOVE: {
                this.coD();
                return;
            }
            case WAYPOINT: {
                this.coE();
                return;
            }
            case PARTYOFFERALL: {
                this.coC();
                return;
            }
            case PARTYOFFER: {
                this.bD(objectArray);
                return;
            }
            case PARTY_TOGGLE_DISPLAY: {
                ibb ibb2 = (ibb)this.MessageDelegator.a(17951, this.getGUID(), bvd.cXq);
                this.MessageDelegator.w(ibb2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYCREATE, (hbe)new fsj("create a new party"), new aan[0]);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.INVITE, (hbe)new fsj("invites a member specified by his psoguid to the party"), new aan[]{new aan("first_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("first name of the player to invite")), new aan("last_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("last name of the player to invite"))});
        if (hip.bqA()) {
            this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForParty$CommandTypes.PARTY_INVITE_PLAYER_BY_PSOGUID, (hbe)new fsj("invites a member specified by his name to the party"), new aan[]{new aan("target_player_psoguid", SFChatCommandParameter$TYPE.STRING, false, new fsj("PSOGUID of the player to invite"))});
        }
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYLEAVE, (hbe)new fsj("leaves the party"), new aan[0]);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYOFFERALL, (hbe)new fsj("Offer all your quests to party members"), new aan[0]);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTYOFFER, (hbe)new fsj("Offer a quest to the party"), new aan[]{new aan("quest_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("Offered Quest Name"))});
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.WAYPOINTREMOVE, (hbe)new fsj("removes the party waypoint"), new aan[0]);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.WAYPOINT, (hbe)new fsj("sets the party waypoint"), new aan[0]);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForParty$CommandTypes.PARTY_TOGGLE_DISPLAY, (hbe)new fsj("toggle display of party symbols in the world."), new aan[0]);
    }

    private void a(lzl lzl2) {
        if (lzl2.my == null) {
            return;
        }
        this.my = lzl2.my;
    }

    private void a(kvp kvp2) {
        dkh.c(5, "SFChatProxyForParty", "handlePartyClientOfferQuestsResponse() MESSAGE RECEIVED.");
        int n2 = kvp2.getResult();
        if (!SFPartyQuestOfferResults.isValidOrdinal(n2)) {
            dkh.c(5, "SFChatProxyForParty", "handlePartyClientOfferQuestsResponse() Invalid Result :" + n2);
            assert (false);
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_QUEST_MESSAGE_ERROR, new hbe[0]);
            return;
        }
        SFPartyQuestOfferResults sFPartyQuestOfferResults = SFPartyQuestOfferResults.getValueByOrdinal(n2);
        switch (sFPartyQuestOfferResults) {
            case PARTY_IS_NOT_CREATED_YET: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_IS_NOT_CREATED_YET, new hbe[0]);
                break;
            }
            case YOU_ARE_NOT_A_MEMBER_IN_A_PARTY: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY, new hbe[0]);
                break;
            }
            case YOU_DO_NOT_HAVE_ACTIVE_QUESTS: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_DO_NOT_HAVE_ACTIVE_QUESTS, new hbe[0]);
                break;
            }
            case INVALID_QUEST_NAME: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVALID_QUEST_NAME, new hbe[0]);
                break;
            }
            default: {
                assert (false);
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_QUEST_MESSAGE_ERROR, new hbe[0]);
            }
        }
    }

    private void a(gwm gwm2) {
        switch (gwm2.hLn) {
            case 0: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_CREATED, new hbe[0]);
                break;
            }
            case 1: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_YOU_ARE_BECOMING_A_MEMBER, new hbe[0]);
                break;
            }
            case 2: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_ALREADY_A_MEMBER, new hbe[0]);
                break;
            }
            case 3: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CREATE_PARTY_NOT_ALLOWED_AS_A_MONSTER, new hbe[0]);
                break;
            }
            case 4: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_TRIAL_ACCOUNT_CANNOT_CREATE_PARTY, new hbe[0]);
                break;
            }
            default: {
                this.m(new lns("Unknown Result provided: " + gwm2.hLn));
            }
        }
    }

    private void a(ebz ebz2) {
        switch (ebz2.cW) {
            case 2: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MEMBER_LEFT, new hbe[0]);
                break;
            }
            case 1: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_NOT_A_MEMBER_IN_A_PARTY, new hbe[0]);
                break;
            }
            case 3: {
                this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_CREATION_IN_PROCCESS, new hbe[0]);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForParty$CommandTypes sFChatProxyForParty$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForParty$CommandTypes.ordinal(), sFChatProxyForParty$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void coA() {
        gin gin2 = (gin)this.MessageDelegator.a(17921, this.GUID, this.my);
        gin2.mP(true);
        gin2.gQ = this.my;
        gin2.dCC = this.my;
        this.a(gin2);
    }

    private void bB(Object[] objectArray) {
        SFGUID sFGUID = SFGUID.fromString((String)objectArray[0]);
        if (sFGUID == null) {
            return;
        }
        fzr fzr2 = (fzr)this.MessageDelegator.a(17931, this.GUID, this.my);
        fzr2.UX = this.my;
        fzr2.hbq = sFGUID;
        this.a(fzr2);
    }

    private void bC(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            return;
        }
        ixl ixl2 = (ixl)this.MessageDelegator.a(17949, this.GUID, this.my);
        ixl2.FirstName = string;
        ixl2.LastName = string2;
        this.a(ixl2);
    }

    private void coB() {
        fga fga2 = (fga)this.MessageDelegator.a(17938, this.GUID, this.my);
        this.a(fga2);
    }

    private void coC() {
        jdf jdf2 = (jdf)this.MessageDelegator.a(19731, this.getGUID(), this.my);
        jdf2.jwv = true;
        this.MessageDelegator.w(jdf2);
    }

    private void bD(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_MESSAGE, new lns("You have to give a quest name"));
            return;
        }
        jdf jdf2 = (jdf)this.MessageDelegator.a(19731, this.getGUID(), this.my);
        jdf2.eDb = string;
        jdf2.jwv = false;
        this.MessageDelegator.w(jdf2);
    }

    private void coD() {
        if (bvd.cZf == null) {
            return;
        }
        dov dov2 = (dov)this.MessageDelegator.a(17945, this.GUID, bvd.cZf);
        dov2.eya = false;
        this.a(dov2);
    }

    private void coE() {
        if (bvd.cZf == null) {
            return;
        }
        dov dov2 = (dov)this.MessageDelegator.a(17945, this.GUID, bvd.cZf);
        dov2.eya = true;
        this.a(dov2);
    }
}

