// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class jhl
extends hwv {
    private SFGUID L = null;
    private SFGUID jAb = null;
    private static final int jAc = 0;
    private static final int jAd = 1;
    private static final int jAe = 2;
    private static final int jAf = 3;
    private static final int jAg = 4;
    private static final int jAh = 5;
    private static final int jAi = 6;
    private static final int jAj = 7;
    private static final int jAk = 8;
    private static final int Iw = 9;
    private static final int jAl = 0;
    private static final aan[] jAm = new aan[]{new aan("CreateClan", SFChatCommandParameter$TYPE.STRING, false, eab.eVX)};
    private static final aan[] jAn = new aan[]{new aan("ChangeAccessLevel", SFChatCommandParameter$TYPE.STRING, false, eab.eVZ)};
    private static final aan[] jAo = new aan[]{new aan("PoliticsTypes", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] jAp = new aan[]{new aan("ClanName A", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("ClanName B", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("PoliticsTypes", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] jAq = new aan[]{new aan("ClanNumber", SFChatCommandParameter$TYPE.INTEGER, false, eab.eNT)};
    private static final aan[] jAr = new aan[0];
    private static final aan[] jAs = new aan[]{new aan("Clanname", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("FirstName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("LastName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final aan[] jAt = new aan[]{new aan("Clanname", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("FirstName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("LastName", SFChatCommandParameter$TYPE.STRING, false, eab.eNT), new aan("Rank", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final aan[] jAu = new aan[]{new aan("Clanname", SFChatCommandParameter$TYPE.STRING, false, eab.eNT)};
    private static final ezp[] eH = new ezp[]{new hdi(SFPlayerAccessLevelType.ADMIN, 0, "clan_motto", false, "DEATH TO ALL!", eab.eNT)};
    public static final ahr jAv = new ahr(jhl.class, hwv.iDE, "ChatProxyClan", eH, null);
    private boolean Initialized;
    private SFGUID Ix = null;
    private SFGUID my = null;

    public jhl() {
        super(jAv);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        if (hip.bqA()) {
            this.a(SFPlayerAccessLevelType.ADMIN, 1, "clan_create", eab.eVW, jAm);
            this.a(SFPlayerAccessLevelType.ADMIN, 2, "clan_change_accesslevel", eab.eVY, jAn);
            this.a(SFPlayerAccessLevelType.ADMIN, 3, "clan_change_politics", eab.eNT, jAo);
            this.a(SFPlayerAccessLevelType.ADMIN, 4, "clan_diplomacy", eab.eNT, jAp);
            this.a(SFPlayerAccessLevelType.ADMIN, 5, "clan_switch_clans", eab.eNT, jAq);
        }
        this.a(SFPlayerAccessLevelType.PLAYER, 0, "clan_toggle_display", eab.eNT, jAr);
        this.a(SFPlayerAccessLevelType.MASTER, 8, "gm_clan_set_player_rank", eab.eNT, jAt);
        this.a(SFPlayerAccessLevelType.NOOB, 6, "gm_clan_print_player_rank", eab.eNT, jAs);
        this.a(SFPlayerAccessLevelType.NOOB, 7, "gm_clan_print_supreme_generals", eab.eNT, jAu);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 1: {
                if (this.L != null && this.jAb != null) {
                    return;
                }
                assert (objectArray.length == 1) : objectArray.length;
                SFGUID sFGUID = bvd.i(bvd.cZd, bvd.cVV.getNodeID());
                bgv bgv2 = (bgv)this.MessageDelegator.a(13831, this.getGUID(), sFGUID);
                bgv2.cO(bvd.my);
                bgv2.bM((String)objectArray[0]);
                bgv2.crB = true;
                if (this.L != null) {
                    bgv2.crB = false;
                }
                this.MessageDelegator.d(bgv2);
                return;
            }
            case 2: {
                assert (objectArray.length == 1) : objectArray.length;
                return;
            }
            case 3: {
                if (this.L == null || this.jAb == null) {
                    return;
                }
                assert (objectArray.length == 1) : objectArray.length;
                int n3 = ((lth)objectArray[0]).intValue();
                if (!SFClanPoliticsTypes.isValidOrdinal(n3)) {
                    return;
                }
                SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal(n3);
                iay iay2 = (iay)this.MessageDelegator.a(13838, this.getGUID(), this.L);
                iay2.q(bvd.my);
                iay2.ai(this.jAb);
                iay2.BD(sFClanPoliticsTypes.ordinal());
                this.MessageDelegator.w(iay2);
                return;
            }
            case 4: {
                return;
            }
            case 5: {
                if (this.L == null || this.jAb == null) {
                    return;
                }
                int n4 = ((lth)objectArray[0]).intValue();
                if (n4 > 1 || n4 < 0) {
                    return;
                }
                auf auf2 = (auf)this.MessageDelegator.a(13833, this.getGUID(), bvd.my);
                if (n4 == 0) {
                    auf2.ai(this.L);
                } else {
                    auf2.ai(this.jAb);
                }
                auf2.bM("WTFBBQLOL");
                auf2.dD(SFClanAccessLevelType.SupremeGeneral.ordinal());
                this.MessageDelegator.w(auf2);
                return;
            }
            case 0: {
                kiw kiw2 = (kiw)this.MessageDelegator.a(13901, this.getGUID(), bvd.cXf);
                this.MessageDelegator.w(kiw2);
                return;
            }
            case 6: {
                assert (this.my != null);
                String string2 = (String)objectArray[0];
                String string3 = (String)objectArray[1];
                String string4 = (String)objectArray[2];
                her her2 = (her)this.MessageDelegator.a(13908, this.getGUID(), this.my);
                her2.K = string2;
                her2.kV = string3;
                her2.kW = string4;
                this.a(this.my, her2);
                return;
            }
            case 7: {
                String string5 = (String)objectArray[0];
                cdb cdb2 = (cdb)this.MessageDelegator.a(13912, this.getGUID(), this.my);
                cdb2.K = string5;
                this.a(this.my, cdb2);
                return;
            }
            case 8: {
                String string6 = (String)objectArray[0];
                String string7 = (String)objectArray[1];
                String string8 = (String)objectArray[2];
                String string9 = (String)objectArray[3];
                aov aov2 = (aov)this.MessageDelegator.a(13910, this.getGUID(), this.my);
                aov2.K = string6;
                aov2.kV = string7;
                aov2.kW = string8;
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getClanAccessLevelTypeFromString(string9);
                if (sFClanAccessLevelType == null) {
                    return;
                }
                if (sFClanAccessLevelType == SFClanAccessLevelType.NoMember) {
                    return;
                }
                aov2.aNk = sFClanAccessLevelType.ordinal();
                this.a(this.my, aov2);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            case 0: {
                String string = (String)this.C(0);
                return;
            }
        }
        super.b(n2, object);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13832: {
                xv xv2 = (xv)sFMessageBase;
                if (xv2.qb() != 0) {
                    return;
                }
                if (xv2.nu() == null) {
                    assert (false);
                    return;
                }
                if (this.L == null) {
                    this.L = xv2.nu();
                    break;
                }
                this.jAb = xv2.nu();
                break;
            }
            case 13839: {
                bjk bjk2 = (bjk)sFMessageBase;
                SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(bjk2.Ol());
                if (sFClanOperationsResult == SFClanOperationsResult.OPERATION_SUCCESSFULL) break;
                break;
            }
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void pt(String string) {
    }

    private void a(lzl lzl2) {
        if (lzl2.Ix == null) {
            return;
        }
        if (lzl2.my == null) {
            return;
        }
        this.Ix = lzl2.Ix;
        this.my = lzl2.my;
    }
}

