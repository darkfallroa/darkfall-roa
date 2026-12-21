// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ibv
extends esw {
    private static final boolean iIZ = true;
    private static final boolean iJa = true;
    private static final boolean iJb = true;
    private static final boolean iJc = true;
    private static final boolean iJd = true;
    private static final boolean iJe = true;
    private static final boolean iJf = true;
    private static final boolean iJg = true;
    private static final boolean iJh = true;
    private static final boolean iJi = true;
    private static final boolean iJj = true;
    private static final boolean iJk = true;
    private static final boolean iJl = true;
    private SFGUID iJm = null;
    private asd jM = null;
    private bkq bwn = null;
    private static final float axU = 2.0f;
    private Set iJn = kvs.cgA();
    private Set iJo = kvs.cgA();
    private bbv iJp = null;
    public static final int iJq = 1;
    public static final int iJr = 2;
    public static final int iJs = 3;
    public static final int iJt = 4;
    public static final int iJu = 5;
    public static final int iJv = 6;
    public static final int iJw = 7;
    public static final int iJx = 8;
    public static final int iJy = 9;
    public static final int iJz = 10;

    public ibv(asd asd2) {
        this.jM = asd2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.abR();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 5641: {
                this.a((auu)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 532: {
                this.a((kqf)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.abU();
    }

    private void abR() {
        SFVector3 sFVector3 = new SFVector3(0.6f, 0.7f, -13.3f);
        float f2 = 1.0f;
        assert (this.iJp.zn() > 0.0f);
        fkv fkv2 = (fkv)this.MessageDelegator.ef(534);
        fkv2.ggh = this.iJp.zl();
        fkv2.wC = this.iJp.zn();
        fkv2.wA = 0;
        fkv2.wB = 2.0f;
        fkv2.wD = true;
        fkv2.wF = false;
        fkv2.V = true;
        fkv2.awP = true;
        fkv2.aa = false;
        fkv2.ab = this.GUID;
        fkv2.ada = this.GUID;
        this.MessageDelegator.a(fkv2);
    }

    private void abU() {
        if (this.iJm == null) {
            return;
        }
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.jse = false;
        agc2.awP = false;
        agc2.ab = this.iJm;
        agc2.ada = this.GUID;
        this.MessageDelegator.a(agc2);
        this.iJm = null;
    }

    private void a(fwe fwe2) {
        if (fwe2.getResult() != 0) {
            // empty if block
        }
        this.iJm = fwe2.Jr();
    }

    private void a(kqf kqf2) {
        Object object;
        if (kqf2.kGE != null) {
            for (SFGUID sFGUID : kqf2.kGE) {
                SFGUID sFGUID2 = bvd.dO(sFGUID);
                if (this.iJn.contains(sFGUID)) {
                    this.iJn.remove(sFGUID);
                    this.jE(sFGUID);
                    if (this.jM.bL(sFGUID2)) {
                        object = this.jM.bQ(sFGUID2);
                        this.a(((bxt)object).YR(), ((bxt)object).YP(), this.jM.oP(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_LEFT);
                        this.nm(sFGUID2);
                    } else {
                        this.b(sFGUID2, 7);
                    }
                } else if (this.iJo.contains(sFGUID)) {
                    this.iJo.remove(sFGUID);
                    this.b(sFGUID2, 7);
                }
                this.nl(sFGUID2);
            }
        }
        int n2 = 0;
        if (kqf2.egv != null) {
            assert (kqf2.kGC != null);
            for (int n3 : kqf2.egv) {
                Object object2;
                object = kqf2.kGC[n2];
                if (hsj.bvJ().isDescendant(n3, lft.kYg) || hsj.bvJ().isDescendant(n3, lft.kXZ)) {
                    object2 = bvd.dO((SFGUID)object);
                    if (this.jM.bL((SFGUID)object2)) {
                        this.s((SFGUID)object2, true);
                        this.iJn.add(object);
                        this.jD((SFGUID)object);
                        bxt bxt2 = this.jM.bQ((SFGUID)object2);
                        this.a(bxt2.YR(), bxt2.YP(), this.jM.oP(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_ENTERED);
                        this.H((SFGUID)object2, true);
                    } else {
                        this.iJo.add(object);
                        this.b((SFGUID)object2, 6);
                    }
                    this.nk((SFGUID)object2);
                } else if (hsj.bvJ().isDescendant(n3, lft.kYe)) {
                    this.E((SFGUID)object, 1);
                } else if (hsj.bvJ().isDescendant(n3, lft.lcY)) {
                    if (hsj.bvJ().isDescendant(n3, lft.lcZ)) {
                        this.E((SFGUID)object, 10);
                    } else {
                        this.E((SFGUID)object, 2);
                    }
                } else if (hsj.bvJ().isDescendant(n3, lft.ldi)) {
                    this.E((SFGUID)object, 3);
                } else if (hsj.bvJ().isDescendant(n3, lft.ldc) && !hsj.bvJ().isDescendant(n3, lft.lcX) && !((String)(object2 = hsj.bvJ().getName(n3))).toLowerCase().endsWith(" Base".toLowerCase())) {
                    this.a(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STATIONARY_CANNON_ENTERED);
                }
                ++n2;
            }
        }
    }

    private void a(String string, SFClanAccessLevelType sFClanAccessLevelType, String string2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        fsj fsj2 = new fsj(this.bAR().pe());
        if (string == null) {
            this.jM.a(sFChatConstants$ChatNotificationType, fsj2);
            return;
        }
        fsj fsj3 = new fsj(string);
        if (string2 == null) {
            this.jM.a(sFChatConstants$ChatNotificationType, fsj2, fsj3);
            return;
        }
        if (sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_MOUNT_ENTERED || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_FUNHULK_ENTERED || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_WARHULK_ENTERED || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_SHIP_ENTERED) {
            fsj fsj4 = new fsj(sFClanAccessLevelType.toString());
            this.jM.a(sFChatConstants$ChatNotificationType, fsj2, fsj4, fsj3);
            return;
        }
        fsj fsj5 = new fsj(sFClanAccessLevelType.toString());
        fsj fsj6 = new fsj(string2);
        this.jM.a(sFChatConstants$ChatNotificationType, fsj2, fsj5, fsj3, fsj6);
    }

    private void a(String string, String string2, String string3, String string4, SFClanAccessLevelType sFClanAccessLevelType, String string5, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        fsj fsj2 = new fsj(string);
        fsj fsj3 = new fsj(string5);
        fsj fsj4 = new fsj(string3);
        fsj fsj5 = new fsj(string4);
        if (string2 == null) {
            this.jM.a(sFChatConstants$ChatNotificationType, fsj2, fsj4, fsj5, fsj3);
        } else {
            fsj fsj6 = new fsj(string2);
            fsj fsj7 = new fsj(sFClanAccessLevelType.toString());
            this.jM.a(sFChatConstants$ChatNotificationType, fsj2, fsj4, fsj5, fsj3, fsj7, fsj6);
        }
    }

    private void E(SFGUID sFGUID, int n2) {
        kzp kzp2 = (kzp)this.MessageDelegator.a(5640, this.getGUID(), sFGUID);
        kzp2.kRf = true;
        kzp2.j(n2);
        this.MessageDelegator.w(kzp2);
    }

    private void b(SFGUID sFGUID, int n2) {
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        gmi2.j(n2);
        gmi2.mP(false);
        this.MessageDelegator.w(gmi2);
    }

    private void a(auu auu2) {
        if (auu2.Uk == null) {
            switch (auu2.bu) {
                case 1: {
                    this.a(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_MOUNT_ENTERED);
                    break;
                }
                case 3: {
                    this.a(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_SHIP_ENTERED);
                    break;
                }
                case 2: {
                    this.a(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_WARHULK_ENTERED);
                    break;
                }
                case 10: {
                    this.a(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_FUNHULK_ENTERED);
                    break;
                }
            }
            return;
        }
        SFGUID sFGUID = bvd.dO(auu2.Uk);
        this.b(sFGUID, auu2.bu);
    }

    public void a(hr hr2) {
        if (this.jM.bL(hr2.mD)) {
            bxt bxt2 = this.jM.bQ(hr2.mD);
            String string = new Integer(this.iJp.Ij()).toString();
            String string2 = new Integer(this.iJp.Il()).toString();
            if (hr2.mE) {
                this.a(this.iJp.pe(), this.jM.oP(), string, string2, bxt2.YP(), bxt2.YR(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_BOUND);
            } else {
                this.a(this.iJp.pe(), this.jM.oP(), string, string2, bxt2.YP(), bxt2.YR(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_UNBOUND);
            }
            return;
        }
        if (hr2.mE) {
            this.b(hr2.mD, 8);
        } else {
            this.b(hr2.mD, 9);
        }
    }

    private void a(aem aem2) {
        String string = aem2.us() + " " + aem2.ut();
        if (this.jM.getGUID() == null) {
            return;
        }
        if (aem2.oP() == null || aem2.nu() == null) {
            switch (aem2.ac()) {
                case 1: {
                    if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), null, true, 1);
                    this.a(string, null, null, sFChatConstants$ChatNotificationType);
                    break;
                }
                case 3: {
                    if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), null, true, 3);
                    this.a(string, null, null, sFChatConstants$ChatNotificationType);
                    break;
                }
                case 2: {
                    if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), null, true, 2);
                    this.a(string, null, null, sFChatConstants$ChatNotificationType);
                    break;
                }
                case 10: {
                    if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), null, true, 10);
                    this.a(string, null, null, sFChatConstants$ChatNotificationType);
                    break;
                }
                case 6: {
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), null, true, -1);
                    this.b(aem2.cC(), sFChatConstants$ChatNotificationType);
                    if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    boolean bl2 = this.jM.m(aem2.cC(), null);
                    this.s(aem2.cC(), bl2);
                    this.a(string, null, null, sFChatConstants$ChatNotificationType);
                    break;
                }
                case 7: {
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), null, false, -1);
                    this.b(aem2.cC(), sFChatConstants$ChatNotificationType);
                    if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    this.a(string, null, null, sFChatConstants$ChatNotificationType);
                    break;
                }
                case 8: {
                    String string2 = new Integer(this.iJp.Ij()).toString();
                    String string3 = new Integer(this.iJp.Il()).toString();
                    this.a(this.iJp.pe(), null, string2, string3, null, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_BOUND);
                    break;
                }
                case 9: {
                    String string4 = new Integer(this.iJp.Ij()).toString();
                    String string5 = new Integer(this.iJp.Il()).toString();
                    this.a(this.iJp.pe(), null, string4, string5, null, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_UNBOUND);
                    break;
                }
            }
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(aem2.uB());
        switch (aem2.ac()) {
            case 1: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), aem2.nu(), true, 1);
                this.a(string, sFClanAccessLevelType, aem2.oP(), sFChatConstants$ChatNotificationType);
                break;
            }
            case 3: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), aem2.nu(), true, 3);
                this.a(string, sFClanAccessLevelType, aem2.oP(), sFChatConstants$ChatNotificationType);
                break;
            }
            case 2: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), aem2.nu(), true, 2);
                this.a(string, sFClanAccessLevelType, aem2.oP(), sFChatConstants$ChatNotificationType);
                break;
            }
            case 10: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), aem2.nu(), true, 10);
                this.a(string, sFClanAccessLevelType, aem2.oP(), sFChatConstants$ChatNotificationType);
                break;
            }
            case 6: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), aem2.nu(), true, -1);
                this.b(aem2.cC(), sFChatConstants$ChatNotificationType);
                if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                boolean bl3 = this.jM.m(aem2.cC(), aem2.nu());
                this.s(aem2.cC(), bl3);
                this.a(string, sFClanAccessLevelType, aem2.oP(), sFChatConstants$ChatNotificationType);
                break;
            }
            case 7: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.jM.a(aem2.cC(), aem2.nu(), false, -1);
                this.b(aem2.cC(), sFChatConstants$ChatNotificationType);
                if (aem2.uE() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                this.a(string, sFClanAccessLevelType, aem2.oP(), sFChatConstants$ChatNotificationType);
                break;
            }
            case 8: {
                String string6 = new Integer(this.iJp.Ij()).toString();
                String string7 = new Integer(this.iJp.Il()).toString();
                this.a(this.iJp.pe(), aem2.oP(), string6, string7, sFClanAccessLevelType, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_BOUND);
                break;
            }
            case 9: {
                String string8 = new Integer(this.iJp.Ij()).toString();
                String string9 = new Integer(this.iJp.Il()).toString();
                this.a(this.iJp.pe(), aem2.oP(), string8, string9, sFClanAccessLevelType, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_UNBOUND);
                break;
            }
        }
    }

    private void jD(SFGUID sFGUID) {
        assert (this.iJp != null);
        this.iJp.cz(sFGUID);
    }

    public void cE(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (SFGUID sFGUID2 : this.iJo) {
            SFGUID sFGUID3 = bvd.dO(sFGUID2);
            if (!sFGUID.equals(sFGUID3)) continue;
            this.iJo.remove(sFGUID2);
            this.iJn.add(sFGUID2);
            this.jD(sFGUID);
            this.H(sFGUID, true);
            break;
        }
    }

    public void cB(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.iJn) {
            SFGUID sFGUID3 = bvd.dO(sFGUID2);
            if (!sFGUID.equals(sFGUID3)) continue;
            this.b(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL);
            break;
        }
    }

    private void jE(SFGUID sFGUID) {
        assert (this.iJp != null);
        this.iJp.cA(sFGUID);
    }

    public bbv bAR() {
        return this.iJp;
    }

    public void c(bbv bbv2) {
        this.iJp = bbv2;
    }

    public Set bAS() {
        return this.iJn;
    }

    private void s(SFGUID sFGUID, boolean bl2) {
        if (!bl2) {
            jsd jsd2 = (jsd)this.MessageDelegator.a(18728, this.getGUID(), sFGUID);
            jsd2.jOY = true;
            this.MessageDelegator.w(jsd2);
        }
    }

    private void b(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        if (this.jM == null) {
            return;
        }
        if (this.jM.Dd() == null) {
            return;
        }
        if (this.jM.Dd().ec() == null) {
            return;
        }
        SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy = this.jM.Dd().ec();
        switch (sFChatConstants$ChatNotificationType) {
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ALLIED: 
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY: 
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_ENEMY: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_NEUTRAL: {
                this.nm(sFGUID);
                break;
            }
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ALLIED: {
                this.H(sFGUID, true);
                break;
            }
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_NEUTRAL: {
                this.H(sFGUID, sFGuardTowerKOSPolicy != SFGuardTowerKOSPolicy.KillAllButAllies);
                break;
            }
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_ENEMY: {
                this.H(sFGUID, sFGuardTowerKOSPolicy == SFGuardTowerKOSPolicy.NeverAttack);
            }
        }
    }

    private void nk(SFGUID sFGUID) {
        fsj fsj2 = new fsj(this.iJp.pe());
        fsj fsj3 = new fsj(this.jM.oP());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_ENTERED);
        heu2.aKO = new hbe[]{fsj2, fsj3};
        this.MessageDelegator.w(heu2);
        heu heu3 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_CLAN_CITY_CLIENT_PLAYER_ENTERED);
        heu3.aKO = new hbe[]{fsj2, fsj3};
        this.MessageDelegator.w(heu3);
    }

    private void nl(SFGUID sFGUID) {
        fsj fsj2 = new fsj(this.iJp.pe());
        fsj fsj3 = new fsj(this.jM.oP());
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_LEFT);
        heu2.aKO = new hbe[]{fsj2, fsj3};
        this.MessageDelegator.w(heu2);
        heu heu3 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_CLAN_CITY_CLIENT_PLAYER_LEFT);
        heu3.aKO = new hbe[]{fsj2, fsj3};
        this.MessageDelegator.w(heu3);
    }

    private void H(SFGUID sFGUID, boolean bl2) {
        mcr mcr2 = (mcr)this.MessageDelegator.a(523, this.GUID, sFGUID);
        mcr2.MH(1);
        mcr2.qc(bl2);
        this.MessageDelegator.w(mcr2);
    }

    private void nm(SFGUID sFGUID) {
        mcr mcr2 = (mcr)this.MessageDelegator.a(523, this.GUID, sFGUID);
        mcr2.MH(0);
        this.MessageDelegator.w(mcr2);
    }
}

