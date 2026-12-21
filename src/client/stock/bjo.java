// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect2DWorldPosition;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class bjo
extends bja {
    private SFGUID esz = null;
    private SFGUID jyp = null;
    private static final int jyq = 0;
    private static final int jyr = 1;
    private static final int jys = 2;
    private static final int jyt = 3;
    private static final int jyu = 4;
    private static final int jyv = 5;
    private static final int jyw = 6;
    private static final int jyx = 7;
    private static final int jyy = 8;
    private static final int jyz = 9;
    private static final int jza = 10;
    private static final int jzb = 11;
    private static final int jzc = 12;
    private static final int jzd = 13;
    private static final int jze = 14;
    private static final int jzf = 15;
    private static final int jzg = 16;
    private static final int jzh = 17;
    private static final int jzi = 18;
    private static final int jzj = 19;
    private static final int jzk = 20;
    private static final int jzl = 21;
    private static final int jzm = 22;
    private static final int jzn = 0;
    private static final SFChatCommandParameter[] jzo = new SFChatCommandParameter[]{new SFChatCommandParameter("CreateClan", SFChatCommandParameter$TYPE.STRING, false, nfb.bqyw)};
    private static final SFChatCommandParameter[] jzp = new SFChatCommandParameter[]{new SFChatCommandParameter("ChangeAccessLevel", SFChatCommandParameter$TYPE.STRING, false, nfb.bqyy)};
    private static final SFChatCommandParameter[] jzq = new SFChatCommandParameter[]{new SFChatCommandParameter("PoliticsTypes", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jzr = new SFChatCommandParameter[]{new SFChatCommandParameter("ClanName A", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("ClanName B", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("PoliticsTypes", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jzs = new SFChatCommandParameter[]{new SFChatCommandParameter("ClanNumber", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jzt = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] jzu = new SFChatCommandParameter[]{new SFChatCommandParameter("Clanname", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("FirstName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("LastName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jzv = new SFChatCommandParameter[]{new SFChatCommandParameter("Clanname", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("FirstName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("LastName", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp), new SFChatCommandParameter("Rank", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jzw = new SFChatCommandParameter[]{new SFChatCommandParameter("InvulTime", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp), new SFChatCommandParameter("ActiveTime", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jzx = new SFChatCommandParameter[]{new SFChatCommandParameter("Clanname", SFChatCommandParameter$TYPE.STRING, false, nfb.bqdp)};
    private static final SFChatCommandParameter[] jzy = new SFChatCommandParameter[]{new SFChatCommandParameter("Color", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("Waypoint color 1-5"))};
    private static final dao[] jzz = new dao[]{new day(SFPlayerAccessLevelType.ADMIN, 0, "clan_motto", false, "DEATH TO ALL!", nfb.bqdp)};
    public static final bbf kaa = new bbf(bjo.class, bja.jtu, "ChatProxyClan", jzz, null);
    private boolean Initialized;
    private SFGUID eiy = null;
    private SFGUID jva = null;
    private SFGUID dgh = null;

    public bjo() {
        super(kaa);
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "clan_create", nfb.bqyv, jzo);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "clan_change_accesslevel", nfb.bqyx, jzp);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "clan_change_politics", nfb.bqdp, jzq);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "clan_diplomacy", nfb.bqdp, jzr);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "clan_switch_clans", nfb.bqdp, jzs);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 0, "clan_toggle_display", nfb.bqdp, jzt);
        this.aaa(SFPlayerAccessLevelType.MASTER, 8, "gm_clan_set_player_rank", nfb.bqdp, jzv);
        this.aaa(SFPlayerAccessLevelType.NOOB, 6, "gm_clan_print_player_rank", nfb.bqdp, jzu);
        this.aaa(SFPlayerAccessLevelType.NOOB, 7, "gm_clan_print_supreme_generals", nfb.bqdp, jzx);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 9, "clan_update_activity_start_timers", new nmc("Update Clan Activity Timers"), jzw);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 10, "clan_waypoint", new nmc("Set clan waypoint. Optional color 1-5."), jzy);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 11, "clan_waypoint_remove", new nmc("Remove clan waypoint."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 12, "clan_waypoint_1", new nmc("Set clan waypoint color 1."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 13, "clan_waypoint_2", new nmc("Set clan waypoint color 2."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 14, "clan_waypoint_3", new nmc("Set clan waypoint color 3."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 15, "clan_waypoint_4", new nmc("Set clan waypoint color 4."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 16, "clan_waypoint_5", new nmc("Set clan waypoint color 5."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 17, "clan_waypoint_remove_1", new nmc("Remove clan waypoint color 1."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 18, "clan_waypoint_remove_2", new nmc("Remove clan waypoint color 2."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 19, "clan_waypoint_remove_3", new nmc("Remove clan waypoint color 3."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 20, "clan_waypoint_remove_4", new nmc("Remove clan waypoint color 4."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, 21, "clan_waypoint_remove_5", new nmc("Remove clan waypoint color 5."), new SFChatCommandParameter[0]);
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 1: {
                if (this.esz != null && this.jyp != null) {
                    return;
                }
                assert (objectArray.length == 1) : objectArray.length;
                SFGUID sFGUID = net.acu(net.bpfz, net.dlr.getNodeID());
                ezo ezo2 = (ezo)this.MessageDelegator.aap(13831, this.getGUID(), sFGUID);
                ezo2.bgr(net.dgh);
                ezo2.acy((String)objectArray[0]);
                ezo2.agmv = true;
                if (this.esz != null) {
                    ezo2.agmv = false;
                }
                this.MessageDelegator.abc(ezo2);
                return;
            }
            case 2: {
                assert (objectArray.length == 1) : objectArray.length;
                return;
            }
            case 3: {
                if (this.esz == null || this.jyp == null) {
                    return;
                }
                assert (objectArray.length == 1) : objectArray.length;
                int n2 = ((ngj)objectArray[0]).sfm();
                if (!SFClanPoliticsTypes.isValidOrdinal(n2)) {
                    return;
                }
                SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal(n2);
                fbz fbz2 = (fbz)this.MessageDelegator.aap(13838, this.getGUID(), this.esz);
                fbz2.bgq(net.dgh);
                fbz2.ahp(this.jyp);
                fbz2.clj(sFClanPoliticsTypes.ordinal());
                this.MessageDelegator.abd(fbz2);
                return;
            }
            case 4: {
                return;
            }
            case 5: {
                if (this.esz == null || this.jyp == null) {
                    return;
                }
                int n3 = ((ngj)objectArray[0]).sfm();
                if (n3 > 1 || n3 < 0) {
                    return;
                }
                fbx fbx2 = (fbx)this.MessageDelegator.aap(13833, this.getGUID(), net.dgh);
                if (n3 == 0) {
                    fbx2.ahp(this.esz);
                } else {
                    fbx2.ahp(this.jyp);
                }
                fbx2.acy("WTFBBQLOL");
                fbx2.cld(SFClanAccessLevelType.SupremeGeneral.ordinal());
                this.MessageDelegator.abd(fbx2);
                return;
            }
            case 0: {
                ezk ezk2 = (ezk)this.MessageDelegator.aap(13901, this.getGUID(), net.bpbo);
                this.MessageDelegator.abd(ezk2);
                return;
            }
            case 6: {
                assert (this.dgh != null);
                String string2 = (String)objectArray[0];
                String string3 = (String)objectArray[1];
                String string4 = (String)objectArray[2];
                fcz fcz2 = (fcz)this.MessageDelegator.aap(13908, this.getGUID(), this.dgh);
                fcz2.fjk = string2;
                fcz2.dqz = string3;
                fcz2.dra = string4;
                this.aad(this.dgh, fcz2);
                return;
            }
            case 7: {
                String string5 = (String)objectArray[0];
                fdd fdd2 = (fdd)this.MessageDelegator.aap(13912, this.getGUID(), this.dgh);
                fdd2.fjk = string5;
                this.aad(this.dgh, fdd2);
                return;
            }
            case 8: {
                String string6 = (String)objectArray[0];
                String string7 = (String)objectArray[1];
                String string8 = (String)objectArray[2];
                String string9 = (String)objectArray[3];
                fdb fdb2 = (fdb)this.MessageDelegator.aap(13910, this.getGUID(), this.dgh);
                fdb2.fjk = string6;
                fdb2.dqz = string7;
                fdb2.dra = string8;
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getClanAccessLevelTypeFromString(string9);
                if (sFClanAccessLevelType == null) {
                    return;
                }
                if (sFClanAccessLevelType == SFClanAccessLevelType.NoMember) {
                    return;
                }
                fdb2.agsn = sFClanAccessLevelType.ordinal();
                this.aad(this.dgh, fdb2);
                return;
            }
            case 9: {
                int n4 = ((ngj)objectArray[0]).sfm();
                int n5 = ((ngj)objectArray[1]).sfm();
                fak fak2 = (fak)this.MessageDelegator.aap(13945, this.getGUID(), this.dgh);
                fak2.agoq = (n4 % 24 + 24) % 24;
                fak2.agor = (n5 % 24 + 24) % 24;
                this.MessageDelegator.abc(fak2);
                return;
            }
            case 10: {
                int n6 = 1;
                if (objectArray != null && objectArray.length > 0 && objectArray[0] != null) {
                    n6 = ((ngj)objectArray[0]).sfm();
                }
                this.atm(n6);
                return;
            }
            case 11: {
                this.atn(0);
                return;
            }
            case 12: {
                this.atm(1);
                return;
            }
            case 13: {
                this.atm(2);
                return;
            }
            case 14: {
                this.atm(3);
                return;
            }
            case 15: {
                this.atm(4);
                return;
            }
            case 16: {
                this.atm(5);
                return;
            }
            case 17: {
                this.atn(1);
                return;
            }
            case 18: {
                this.atn(2);
                return;
            }
            case 19: {
                this.atn(3);
                return;
            }
            case 20: {
                this.atn(4);
                return;
            }
            case 21: {
                this.atn(5);
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    @Override
    protected void aab(int n, Object object) {
        switch (n) {
            case 0: {
                String string = (String)this.aqk(0);
                return;
            }
        }
        super.aab(n, object);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13832: {
                ezp ezp2 = (ezp)sFMessageBase;
                if (ezp2.kui() != 0) {
                    return;
                }
                if (ezp2.auz() == null) {
                    assert (false);
                    return;
                }
                if (this.esz == null) {
                    this.esz = ezp2.auz();
                    break;
                }
                this.jyp = ezp2.auz();
                break;
            }
            case 13839: {
                fca fca2 = (fca)sFMessageBase;
                SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(fca2.kva());
                if (sFClanOperationsResult == SFClanOperationsResult.OPERATION_SUCCESSFULL) break;
                break;
            }
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ahz(String string) {
    }

    private void aaa(ett ett2) {
        if (ett2.eiy == null) {
            return;
        }
        if (ett2.jva == null) {
            return;
        }
        if (ett2.dgh == null) {
            return;
        }
        this.eiy = ett2.eiy;
        this.jva = ett2.jva;
        this.dgh = ett2.dgh;
    }

    private void atm(int n) {
        roo roo2;
        if (this.eiy == null) {
            return;
        }
        int n2 = n;
        if (n2 < 1 || n2 > 5) {
            n2 = 1;
        }
        if ((roo2 = ron.bws(SFSpecialEffect2DWorldPosition.getHoveredArrowGUID())) != null && roo2.cpgl == smv.fsm(n2)) {
            this.atn(n2);
            return;
        }
        int n3 = switch (n2) {
            case 2 -> SFSkillConstants.wem;
            case 3 -> SFSkillConstants.wen;
            case 4 -> SFSkillConstants.weo;
            case 5 -> SFSkillConstants.wep;
            default -> SFSkillConstants.wel;
        };
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.getGUID(), this.eiy);
        grh2.SkillType = n3;
        grh2.hjo = 1;
        this.MessageDelegator.abd(grh2);
    }

    private void atn(int n) {
        if (this.dgh == null) {
            return;
        }
        fdk fdk2 = (fdk)this.MessageDelegator.aap(13964, this.getGUID(), this.dgh);
        fdk2.agtj = false;
        fdk2.agtk = n;
        this.aaj(fdk2);
    }
}

