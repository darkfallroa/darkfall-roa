// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class boc
extends cgf
implements cgj {
    private static final boolean llj = true;
    private static final boolean llk = true;
    private static final boolean lll = true;
    private static final boolean llm = true;
    private static final boolean lln = true;
    private static final boolean llo = true;
    private static final boolean llp = true;
    private static final boolean llq = true;
    private static final boolean llr = true;
    private static final boolean lls = true;
    private static final boolean llt = true;
    private static final boolean llu = true;
    private static final boolean llv = true;
    private SFGUID lbw = null;
    private bnl lje = null;
    private bog llw = null;
    private static final float llx = 1.0f;
    private Set lly = ner.rzl();
    private Set llz = ner.rzl();
    private bof lma = null;
    public static final int lmb = 1;
    public static final int lmc = 2;
    public static final int lmd = 3;
    public static final int lme = 4;
    public static final int lmf = 5;
    public static final int lmg = 6;
    public static final int lmh = 7;
    public static final int lmi = 8;
    public static final int lmj = 9;
    public static final int lmk = 10;
    public static final int lml = 11;
    private static double lmm = 5.0;
    private double evv = 0.0;
    private List lmn = ner.rzj();

    public boc(bnl bnl2) {
        this.lje = bnl2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.edj();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5641: {
                this.aaa((geb)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 532: {
                this.aaa((mtn)sFResponseBase);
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
        this.edk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.evv -= sFGameTime.FrameTime;
        if (this.evv > 0.0) {
            return;
        }
        this.evv = lmm;
        this.bka();
        Iterator iterator = this.lmn.iterator();
        while (iterator.hasNext()) {
            boe boe2 = (boe)iterator.next();
            if (!boe2.aba(sFGameTime)) continue;
            this.aaa(boe2.egt(), boe2.ayj(), boe2.awc(), boe2.ehp());
            iterator.remove();
        }
    }

    private void bka() {
        SFGUID sFGUID;
        this.evv = lmm;
        for (SFGUID sFGUID2 : this.lly) {
            sFGUID = net.bmt(sFGUID2);
            this.aak(sFGUID, true);
        }
        for (SFGUID sFGUID2 : this.llz) {
            sFGUID = net.bmt(sFGUID2);
            this.aay(sFGUID, 11);
        }
    }

    private void edj() {
        SFVector3 sFVector3 = new SFVector3(0.6f, 0.7f, -13.3f);
        float f = 1.0f;
        assert (this.lma.dxb() > 0.0f);
        float f2 = this.lma.dxb();
        mml mml2 = (mml)this.MessageDelegator.aae(534);
        mml2.bmgz = this.lma.dxc();
        mml2.bmli = f2;
        mml2.bmlh = 0;
        mml2.nkt = 1.0f;
        mml2.bmlj = true;
        mml2.bmlk = false;
        mml2.njs = true;
        mml2.ajnu = true;
        mml2.bmle = false;
        mml2.dhk = this.GUID;
        mml2.afs = this.GUID;
        this.MessageDelegator.aaa(mml2);
    }

    private void edk() {
        if (this.lbw == null) {
            return;
        }
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.acom = false;
        mmm2.ajnu = false;
        mmm2.dhk = this.lbw;
        mmm2.afs = this.GUID;
        this.MessageDelegator.aaa(mmm2);
        this.lbw = null;
    }

    private void aaa(mtm mtm2) {
        if (mtm2.kph() != 0) {
            // empty if block
        }
        this.lbw = mtm2.gau();
    }

    private void aaa(mtn mtn2) {
        Object object;
        if (mtn2.bngn != null) {
            for (SFGUID sFGUID : mtn2.bngn) {
                SFGUID sFGUID2 = net.bmt(sFGUID);
                if (this.lly.contains(sFGUID)) {
                    this.lly.remove(sFGUID);
                    this.aln(sFGUID);
                    if (this.lje.akm(sFGUID2)) {
                        object = this.lje.aks(sFGUID2);
                        this.aaa(((bnv)object).egt(), ((bnv)object).egp(), this.lje.awc(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_LEFT);
                        this.alq(sFGUID2);
                    } else {
                        this.aay(sFGUID2, 7);
                    }
                } else if (this.llz.contains(sFGUID)) {
                    this.llz.remove(sFGUID);
                    this.aay(sFGUID2, 7);
                }
                this.alp(sFGUID2);
            }
        }
        int n = 0;
        if (mtn2.bnel != null) {
            assert (mtn2.bngl != null);
            for (int n2 : mtn2.bnel) {
                Object object2;
                object = mtn2.bngl[n];
                if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ucs) || SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ucj)) {
                    object2 = net.bmt((SFGUID)object);
                    if (this.lje.akm((SFGUID)object2)) {
                        this.aaj((SFGUID)object2, true);
                        this.lly.add(object);
                        this.alk((SFGUID)object);
                        bnv bnv2 = this.lje.aks((SFGUID)object2);
                        this.aaa(bnv2.egt(), bnv2.egp(), this.lje.awc(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLAN_PLAYER_ENTERED);
                        this.aak((SFGUID)object2, true);
                    } else {
                        this.llz.add(object);
                        this.aay((SFGUID)object2, 6);
                    }
                    this.alo((SFGUID)object2);
                } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uco)) {
                    this.aax((SFGUID)object, 1);
                } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.utq)) {
                    if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.utr)) {
                        this.aax((SFGUID)object, 10);
                    } else {
                        this.aax((SFGUID)object, 2);
                    }
                } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uub)) {
                    this.aax((SFGUID)object, 3);
                } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.utv) && !SFGamelogicInfo.sby().adz(n2, SFResourceConstants.utp) && !((String)(object2 = SFGamelogicInfo.sby().dww(n2))).toLowerCase().endsWith(" Base".toLowerCase())) {
                    this.aaa(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_STATIONARY_CANNON_ENTERED);
                }
                ++n;
            }
        }
    }

    public void ehm() {
        SFGUID sFGUID;
        if (this.lbw != null) {
            this.edk();
        }
        if (this.lma != null) {
            this.edj();
        }
        for (SFGUID sFGUID2 : this.lly) {
            sFGUID = net.bmt(sFGUID2);
            this.alq(sFGUID);
        }
        this.lly.clear();
        for (SFGUID sFGUID2 : this.llz) {
            sFGUID = net.bmt(sFGUID2);
            this.alq(sFGUID);
        }
        this.llz.clear();
    }

    private void aaa(String string, SFClanAccessLevelType sFClanAccessLevelType, String string2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        nmc nmc2 = new nmc(this.ehn().dxa());
        if (string == null) {
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc2);
            return;
        }
        nmc nmc3 = new nmc(string);
        if (string2 == null) {
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc2, nmc3);
            return;
        }
        if (sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_MOUNT_ENTERED || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_FUNHULK_ENTERED || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_WARHULK_ENTERED || sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_MANNED_THIS_CLAN_SHIP_ENTERED) {
            nmc nmc4 = new nmc(sFClanAccessLevelType.toString());
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc2, nmc4, nmc3);
            return;
        }
        nmc nmc5 = new nmc(sFClanAccessLevelType.toString());
        nmc nmc6 = new nmc(string2);
        this.lje.aad(sFChatConstants$ChatNotificationType, nmc2, nmc5, nmc3, nmc6);
    }

    private void aaa(String string, String string2, String string3, String string4, SFClanAccessLevelType sFClanAccessLevelType, String string5, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        nmc nmc2 = new nmc(string);
        nmc nmc3 = new nmc(string5);
        nmc nmc4 = new nmc(string3);
        nmc nmc5 = new nmc(string4);
        if (string2 == null) {
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc2, nmc4, nmc5, nmc3);
        } else {
            nmc nmc6 = new nmc(string2);
            nmc nmc7 = new nmc(sFClanAccessLevelType.toString());
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc2, nmc4, nmc5, nmc3, nmc7, nmc6);
        }
    }

    private void aax(SFGUID sFGUID, int n) {
        gea gea2 = (gea)this.MessageDelegator.aap(5640, this.getGUID(), sFGUID);
        gea2.aiwu = true;
        gea2.blt(n);
        this.MessageDelegator.abd(gea2);
    }

    private void aay(SFGUID sFGUID, int n) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.blt(n);
        ery2.avf(false);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(geb geb2) {
        if (geb2.dqd == null) {
            switch (geb2.nhn) {
                case 1: {
                    this.aaa(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_MOUNT_ENTERED);
                    break;
                }
                case 3: {
                    this.aaa(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_SHIP_ENTERED);
                    break;
                }
                case 2: {
                    this.aaa(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_WARHULK_ENTERED);
                    break;
                }
                case 10: {
                    this.aaa(null, null, null, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_UNMANNED_FUNHULK_ENTERED);
                    break;
                }
            }
            return;
        }
        SFGUID sFGUID = net.bmt(geb2.dqd);
        this.aay(sFGUID, geb2.nhn);
    }

    public void aaa(evt evt2) {
        if (this.lje.akm(evt2.mvx)) {
            bnv bnv2 = this.lje.aks(evt2.mvx);
            String string = new Integer(this.lma.eht()).toString();
            String string2 = new Integer(this.lma.ehv()).toString();
            if (evt2.agft) {
                this.aaa(this.lma.dxa(), this.lje.awc(), string, string2, bnv2.egp(), bnv2.egt(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_BOUND);
            } else {
                this.aaa(this.lma.dxa(), this.lje.awc(), string, string2, bnv2.egp(), bnv2.egt(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_PLAYER_UNBOUND);
            }
            return;
        }
        if (evt2.agft) {
            this.aay(evt2.mvx, 8);
        } else {
            this.aay(evt2.mvx, 9);
        }
    }

    private void aaa(erz erz2) {
        String string = erz2.avw() + " " + erz2.avy();
        if (this.lje.getGUID() == null) {
            return;
        }
        if (erz2.awc() == null || erz2.auz() == null) {
            switch (erz2.hqo()) {
                case 1: {
                    break;
                }
                case 6: {
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lje.aaa(erz2.aej(), null, true, -1);
                    this.aaa(erz2.aej(), sFChatConstants$ChatNotificationType);
                    if (erz2.kru() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    boolean bl = this.lje.aaq(erz2.aej(), null);
                    this.aaj(erz2.aej(), bl);
                    if (bl || erz2.krv() == 0.0f) {
                        this.aaa(string, null, null, sFChatConstants$ChatNotificationType);
                        break;
                    }
                    double d = this.MessageDelegator.fcs().TotalTime + 1.0 * (double)erz2.krv();
                    this.lmn.add(new boe(string, null, null, sFChatConstants$ChatNotificationType, d));
                    break;
                }
                case 7: {
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lje.aaa(erz2.aej(), null, false, -1);
                    this.aaa(erz2.aej(), sFChatConstants$ChatNotificationType);
                    if (erz2.kru() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                    boolean bl = this.lje.aaq(erz2.aej(), null);
                    if (bl || erz2.krv() == 0.0f) {
                        this.aaa(string, null, null, sFChatConstants$ChatNotificationType);
                        break;
                    }
                    double d = this.MessageDelegator.fcs().TotalTime + 1.0 * (double)erz2.krv();
                    this.lmn.add(new boe(string, null, null, sFChatConstants$ChatNotificationType, d));
                    break;
                }
                case 8: {
                    String string2 = new Integer(this.lma.eht()).toString();
                    String string3 = new Integer(this.lma.ehv()).toString();
                    this.aaa(this.lma.dxa(), null, string2, string3, null, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_BOUND);
                    break;
                }
                case 9: {
                    String string4 = new Integer(this.lma.eht()).toString();
                    String string5 = new Integer(this.lma.ehv()).toString();
                    this.aaa(this.lma.dxa(), null, string4, string5, null, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_UNBOUND);
                    break;
                }
                default: {
                    break;
                }
                case 11: {
                    SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lje.aaa(erz2.aej(), null, true, -1);
                    this.aaa(erz2.aej(), sFChatConstants$ChatNotificationType);
                    break;
                }
            }
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(erz2.ava());
        switch (erz2.hqo()) {
            case 6: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lje.aaa(erz2.aej(), erz2.auz(), true, -1);
                this.aaa(erz2.aej(), sFChatConstants$ChatNotificationType);
                if (erz2.kru() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                boolean bl = this.lje.aaq(erz2.aej(), erz2.auz());
                this.aaj(erz2.aej(), bl);
                if (bl || erz2.krv() == 0.0f) {
                    this.aaa(string, sFClanAccessLevelType, erz2.awc(), sFChatConstants$ChatNotificationType);
                    break;
                }
                double d = this.MessageDelegator.fcs().TotalTime + 1.0 * (double)erz2.krv();
                this.lmn.add(new boe(string, sFClanAccessLevelType, erz2.awc(), sFChatConstants$ChatNotificationType, d));
                break;
            }
            case 7: {
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = this.lje.aaa(erz2.aej(), erz2.auz(), false, -1);
                this.aaa(erz2.aej(), sFChatConstants$ChatNotificationType);
                if (erz2.kru() > SFPlayerAccessLevelType.PLAYER.ordinal()) break;
                boolean bl = this.lje.aaq(erz2.aej(), erz2.auz());
                if (bl || erz2.krv() == 0.0f) {
                    this.aaa(string, sFClanAccessLevelType, erz2.awc(), sFChatConstants$ChatNotificationType);
                    break;
                }
                double d = this.MessageDelegator.fcs().TotalTime + 1.0 * (double)erz2.krv();
                this.lmn.add(new boe(string, sFClanAccessLevelType, erz2.awc(), sFChatConstants$ChatNotificationType, d));
                break;
            }
            case 8: {
                String string6 = new Integer(this.lma.eht()).toString();
                String string7 = new Integer(this.lma.ehv()).toString();
                this.aaa(this.lma.dxa(), erz2.awc(), string6, string7, sFClanAccessLevelType, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_BOUND);
                break;
            }
            case 9: {
                String string8 = new Integer(this.lma.eht()).toString();
                String string9 = new Integer(this.lma.ehv()).toString();
                this.aaa(this.lma.dxa(), erz2.awc(), string8, string9, sFClanAccessLevelType, string, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_UNBOUND);
                break;
            }
        }
    }

    private void alk(SFGUID sFGUID) {
        assert (this.lma != null);
        this.lma.alv(sFGUID);
    }

    public void all(SFGUID sFGUID) {
        assert (sFGUID != null);
        for (SFGUID sFGUID2 : this.llz) {
            SFGUID sFGUID3 = net.bmt(sFGUID2);
            if (!sFGUID.equals(sFGUID3)) continue;
            this.llz.remove(sFGUID2);
            this.lly.add(sFGUID2);
            this.alk(sFGUID);
            this.aak(sFGUID, true);
            break;
        }
    }

    public void alm(SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.lly) {
            SFGUID sFGUID3 = net.bmt(sFGUID2);
            if (!sFGUID.equals(sFGUID3)) continue;
            this.aaa(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL);
            break;
        }
    }

    private void aln(SFGUID sFGUID) {
        assert (this.lma != null);
        this.lma.alw(sFGUID);
    }

    public bof ehn() {
        return this.lma;
    }

    public void aaa(bof bof2) {
        this.lma = bof2;
    }

    public Set eho() {
        return this.lly;
    }

    private void aaj(SFGUID sFGUID, boolean bl) {
        if (!bl) {
            ewo ewo2 = (ewo)this.MessageDelegator.aap(18728, this.getGUID(), sFGUID);
            ewo2.aghp = true;
            this.MessageDelegator.abd(ewo2);
        }
    }

    private void aaa(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        if (this.lje == null) {
            return;
        }
        if (this.lma == null) {
            return;
        }
        SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy = this.lma.ebw();
        if (sFGuardTowerKOSPolicy == null) {
            return;
        }
        switch (sFChatConstants$ChatNotificationType) {
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ALLIED: 
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_ENEMY: 
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_LEFT_NEUTRAL: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_ENEMY: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_LEFT_NEUTRAL: {
                this.alq(sFGUID);
                break;
            }
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ALLIED: {
                this.aak(sFGUID, true);
                break;
            }
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_NEUTRAL: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_NEUTRAL: {
                this.aak(sFGUID, sFGuardTowerKOSPolicy != SFGuardTowerKOSPolicy.KillAllButAllies);
                break;
            }
            case NOTIFICATION_CLAN_CITY_NOT_THIS_CLAN_PLAYER_ENTERED_ENEMY: 
            case NOTIFICATION_CLAN_CITY_NONCLAN_PLAYER_ENTERED_ENEMY: {
                this.aak(sFGUID, sFGuardTowerKOSPolicy == SFGuardTowerKOSPolicy.NeverAttack);
            }
        }
    }

    private void alo(SFGUID sFGUID) {
        nmc nmc2 = new nmc(this.lma.dxa());
        nmc nmc3 = new nmc(this.lje.awc());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_ENTERED);
        if (this.lma.ehy()) {
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_ENTERED_ACTIVE_SIEGE);
        }
        euj2.agbe = new nlg[]{nmc2, nmc3};
        this.MessageDelegator.abd(euj2);
        euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_CLAN_CITY_CLIENT_PLAYER_ENTERED);
        euj3.agbe = new nlg[]{nmc2, nmc3};
        this.MessageDelegator.abd(euj3);
    }

    private void alp(SFGUID sFGUID) {
        nmc nmc2 = new nmc(this.lma.dxa());
        nmc nmc3 = new nmc(this.lje.awc());
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CITY_CLIENT_PLAYER_LEFT);
        euj2.agbe = new nlg[]{nmc2, nmc3};
        this.MessageDelegator.abd(euj2);
        euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_CLAN_CITY_CLIENT_PLAYER_LEFT);
        euj3.agbe = new nlg[]{nmc2, nmc3};
        this.MessageDelegator.abd(euj3);
    }

    private void aak(SFGUID sFGUID, boolean bl) {
        gox gox2 = (gox)this.MessageDelegator.aap(523, this.GUID, sFGUID);
        gox2.csu(1);
        gox2.ayh(bl);
        this.MessageDelegator.abd(gox2);
    }

    private void alq(SFGUID sFGUID) {
        gox gox2 = (gox)this.MessageDelegator.aap(523, this.GUID, sFGUID);
        gox2.csu(0);
        this.MessageDelegator.abd(gox2);
    }
}

