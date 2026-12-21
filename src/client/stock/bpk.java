// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bpk
extends cgf {
    private static final boolean maf = true;
    private static final boolean mag = true;
    private static final boolean mah = true;
    private static final boolean mai = true;
    private static final boolean maj = true;
    public static final int mak = 100;
    private bnl lje = null;
    private TreeSet mal = ner.rzu();
    private SFGuardTowerKOSPolicy kzj = SFGuardTowerKOSPolicy.KillOnlyEnemies;
    private Set mam = ner.rzl();
    private Set man = ner.rzl();
    private SFGUID fid;
    private Map mao = ner.rzk();
    private Map map = ner.rzk();
    private int dah = 0;

    public bpk(bnl bnl2) {
        this.lje = bnl2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void aaa(mbw mbw2) {
        mbw2.esz = this.lje.getGUID();
        mbw2.agfu = this.kzj.ordinal();
        mbw2.bjcm = this.mal.toArray(new SFGUID[this.mal.size()]);
    }

    private void aaa(ghb ghb2) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        ghc2.fid = ghb2.fid;
        ghc2.nhn = ghb2.nhn;
        ghc2.eer = this.getGUID();
        if (!(ghb2.fus instanceof mbw)) {
            nhv.aav(5, "SFClanKOSManager", "handlePersistenceManagerApplyDataRequestMessage: Storable of wrong type: " + String.valueOf(ghb2.fus));
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
            assert (false);
            return;
        }
        mbw mbw2 = (mbw)ghb2.fus;
        this.aaa(ghb2.fid, mbw2);
        ghc2.agf = true;
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(SFGUID sFGUID, mbw mbw2) {
        if (!this.mal.isEmpty()) {
            nhv.aav(5, "SFClanKOSManager", "restoreFromStorable: Already have entries in PlayerKOSList for " + String.valueOf(this.lje));
            this.mal.clear();
            assert (false);
        }
        for (Cloneable cloneable : mbw2.bjcm) {
            this.mal.add(cloneable);
        }
        this.fid = sFGUID;
        this.kzj = SFGuardTowerKOSPolicy.getValueByOrdinal(mbw2.agfu);
        if (!this.mal.isEmpty()) {
            for (SFGUID sFGUID2 : this.mal) {
                Cloneable cloneable;
                amm amm2 = new amm();
                amm2.fai = sFGUID2.getObjectSpaceGUID();
                amm2.ehv = 4;
                cloneable = (ged)this.MessageDelegator.aap(26884, this.getGUID(), net.bozf);
                ((ged)cloneable).acom = true;
                ((ged)cloneable).dpi = amm2;
                this.MessageDelegator.abd((SFMessageBase)cloneable);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13861: {
                this.aab((fan)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13863: {
                this.aab((fal)sFMessageBase);
                break;
            }
            case 13871: {
                this.aaa((fac)sFMessageBase);
                break;
            }
            case 13873: {
                this.aaa((fae)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(fan fan2) {
        if (!SFClanKOSOperationType.isValidOrdinal(fan2.rjq) || fan2.agou == null) {
            this.aaa(fan2, SFClanKOSOperationResultType.ERROR_IN_PROCESSING);
            return;
        }
        if (!this.lje.akm(fan2.aglw)) {
            this.aaa(fan2, SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN);
            return;
        }
        SFClanKOSOperationType sFClanKOSOperationType = SFClanKOSOperationType.getValueByOrdinal(fan2.rjq);
        bnv bnv2 = this.lje.aks(fan2.aglw);
        if (!bnv2.ayk().contains((Object)SFClanRole.DIPLOMAT)) {
            this.aaa(fan2, SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK);
            return;
        }
        switch (sFClanKOSOperationType) {
            case AddPlayer: {
                if (this.mal.size() >= 100) {
                    this.aaa(fan2, SFClanKOSOperationResultType.KOS_LIST_FULL);
                    break;
                }
                if (this.mal.contains(fan2.agou)) {
                    this.aaa(fan2, SFClanKOSOperationResultType.PLAYER_ALREADY_ON_KOSLIST);
                    break;
                }
                if (this.lje.akm(fan2.agou)) {
                    this.aaa(fan2, SFClanKOSOperationResultType.PLAYER_MEMBER_OF_CLAN);
                    break;
                }
                this.aaa(bnv2, fan2.agou);
                this.aaa(fan2, SFClanKOSOperationResultType.PLAYER_ADDED_IN_KOS_LIST);
                break;
            }
            case RemovePlayer: {
                if (!this.mal.contains(fan2.agou)) {
                    this.aaa(fan2, SFClanKOSOperationResultType.PLAYER_NOT_IN_KOS_LIST);
                    break;
                }
                this.aab(bnv2, fan2.agou);
                this.aaa(fan2, SFClanKOSOperationResultType.PLAYER_REMOVED_FROM_KOS_LIST);
                break;
            }
            default: {
                this.aaa(fan2, SFClanKOSOperationResultType.ERROR_IN_PROCESSING);
            }
        }
    }

    private void aaa(fac fac2) {
        fad fad2 = (fad)this.MessageDelegator.aap(13872, this.lje.getGUID(), fac2.aej());
        this.MessageDelegator.aab(fac2, fad2);
        if (!SFGuardTowerKOSPolicy.isSafeOrdinal(fac2.kuq())) {
            fad2.cky(SFClanKOSOperationResultType.ERROR_IN_PROCESSING.ordinal());
            this.MessageDelegator.abd(fad2);
            return;
        }
        SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy = SFGuardTowerKOSPolicy.getValueByOrdinal(fac2.kuq());
        if (!this.lje.akm(fac2.aglw)) {
            fad2.cky(SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal());
            this.MessageDelegator.abd(fad2);
            return;
        }
        bnv bnv2 = this.lje.aks(fac2.aglw);
        if (!bnv2.ayk().contains((Object)SFClanRole.DIPLOMAT)) {
            fad2.cky(SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal());
            this.MessageDelegator.abd(fad2);
            return;
        }
        if (sFGuardTowerKOSPolicy == this.kzj) {
            fad2.cky(SFClanKOSOperationResultType.GUARD_KOS_POLICY_CHANGED.ordinal());
            this.MessageDelegator.abd(fad2);
            return;
        }
        this.kzj = sFGuardTowerKOSPolicy;
        this.lje.efd();
        fad2.cky(SFClanKOSOperationResultType.GUARD_KOS_POLICY_CHANGED.ordinal());
        this.MessageDelegator.abd(fad2);
        nmc nmc2 = new nmc(bnv2.egp().toString());
        nmc nmc3 = new nmc(bnv2.egt());
        nmc nmc4 = new nmc(this.kzj.toString());
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GUARDTOWER_KOS_POLICY_CHANGED, nmc2, nmc3, nmc4);
    }

    private void aaa(fan fan2, SFClanKOSOperationResultType sFClanKOSOperationResultType) {
        fao fao2 = (fao)this.MessageDelegator.aap(13862, this.getGUID(), fan2.aej());
        this.MessageDelegator.aab(fan2, fao2);
        fao2.agov = sFClanKOSOperationResultType.ordinal();
        this.MessageDelegator.abd(fao2);
    }

    private void anu(SFGUID sFGUID) {
        this.mal.add(sFGUID);
        this.lje.eey().ame(sFGUID);
        this.lje.efd();
        this.lje.vtq();
    }

    private void anv(SFGUID sFGUID) {
        this.mal.remove(sFGUID);
        this.lje.eey().amf(sFGUID);
        this.lje.efd();
        this.lje.vtq();
    }

    private void aaa(bnv bnv2, SFGUID sFGUID) {
        this.aay(sFGUID, this.dah);
        this.mao.put(this.dah, bnv2);
        ++this.dah;
        this.anu(sFGUID);
    }

    private void aab(bnv bnv2, SFGUID sFGUID) {
        this.aay(sFGUID, this.dah);
        this.map.put(this.dah, bnv2);
        ++this.dah;
        this.anv(sFGUID);
    }

    public void aae(bnv bnv2) {
        if (!this.mal.contains(bnv2.ego())) {
            return;
        }
        this.anv(bnv2.ego());
        nmc nmc2 = new nmc(bnv2.egt());
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_KOSLIST_REMOVED_BECAUSE_OF_CLAN_JOIN, nmc2);
    }

    private void aay(SFGUID sFGUID, int n) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.blt(n);
        ery2.avf(false);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        bnv bnv2 = (bnv)this.mao.remove(erz2.hqo());
        if (bnv2 != null) {
            this.aab(erz2, bnv2, true);
            this.aaa(erz2, bnv2, true);
            return;
        }
        bnv2 = (bnv)this.map.remove(erz2.hqo());
        if (bnv2 != null) {
            this.aab(erz2, bnv2, false);
            this.aaa(erz2, bnv2, false);
        }
    }

    private void aab(fal fal2) {
        SFGUID sFGUID = fal2.fkx();
        assert (sFGUID != null);
        fam fam2 = (fam)this.MessageDelegator.aap(13864, this.lje.getGUID(), fal2.aej());
        this.MessageDelegator.aab(fal2, fam2);
        if (!this.lje.akm(sFGUID)) {
            fam2.agn = SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN.ordinal();
            this.MessageDelegator.abd(fam2);
            return;
        }
        bnv bnv2 = this.lje.aks(sFGUID);
        if (!bnv2.ayk().contains((Object)SFClanRole.DIPLOMAT)) {
            fam2.agn = SFClanKOSOperationResultType.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK.ordinal();
            this.MessageDelegator.abd(fam2);
            return;
        }
        if (this.mal.isEmpty()) {
            fam2.agn = SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal();
            this.MessageDelegator.abd(fam2);
            return;
        }
        int n = fal2.afxe;
        if (n > this.mal.size() || n < 0) {
            n = 0;
        }
        int n2 = 0;
        n2 = fal2.afxf + n <= this.mal.size() ? fal2.afxf : fal2.afxf - (fal2.afxf - (this.mal.size() - n));
        SFGUID[] sFGUIDArray = new SFGUID[n2];
        SFGUID[] sFGUIDArray2 = new SFGUID[this.mal.size()];
        int n3 = 0;
        Iterator iterator = this.mal.iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID2;
            sFGUIDArray2[n3] = sFGUID2 = (SFGUID)iterator.next();
            ++n3;
        }
        System.arraycopy(sFGUIDArray2, n, sFGUIDArray, 0, sFGUIDArray.length);
        fam2.agos = sFGUIDArray;
        fam2.agn = SFClanKOSOperationResultType.OPERATION_SUCCESSFULL.ordinal();
        fam2.agot = this.mal.size();
        this.MessageDelegator.abd(fam2);
    }

    private void aaa(fae fae2) {
        faf faf2 = (faf)this.MessageDelegator.aap(13874, this.lje.getGUID(), fae2.aej());
        this.MessageDelegator.aab(fae2, faf2);
        faf2.cke(this.kzj.ordinal());
        this.MessageDelegator.abd(faf2);
    }

    private void aaa(erz erz2, bnv bnv2, boolean bl) {
        if (bl) {
            // empty if block
        }
        if (!bl) {
            // empty if block
        }
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(bnv2.egp().toString());
        nmc nmc4 = new nmc(bnv2.egt());
        if (bl) {
            this.lje.aaa(erz2.aej(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_ADDED, nmc3, nmc4, nmc2);
        } else {
            this.lje.aaa(erz2.aej(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_KOSLIST_REMOVED, nmc3, nmc4, nmc2);
        }
    }

    private void aab(erz erz2, bnv bnv2, boolean bl) {
        boolean bl2;
        if (bl) {
            // empty if block
        }
        if (!bl) {
            // empty if block
        }
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(bnv2.egp().toString());
        nmc nmc4 = new nmc(bnv2.egt());
        nmc nmc5 = new nmc(erz2.avw() + " " + erz2.avy());
        nmc nmc6 = null;
        nmc nmc7 = null;
        boolean bl3 = bl2 = erz2.auz() == null || erz2.awc() == null;
        if (!bl2) {
            nmc6 = new nmc(erz2.awc());
            nmc7 = new nmc(SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).toString());
        }
        if (bl) {
            if (bl2) {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NOCLAN_PLAYER_ADDED, nmc3, nmc4, nmc2, nmc5);
            } else {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_ADDED, nmc3, nmc4, nmc2, nmc7, nmc5, nmc6);
            }
        } else if (bl2) {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_NONCLAN_PLAYER_REMOVED, nmc3, nmc4, nmc2, nmc5);
        } else {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_KOSLIST_PLAYER_REMOVED, nmc3, nmc4, nmc2, nmc7, nmc5, nmc6);
        }
    }

    private void aaa(gee gee2) {
        aml[] amlArray = gee2.aiww;
        amm amm2 = gee2.dpi;
        if (amm2 == null) {
            nhv.aav(5, "SFClanKOSManager", "handleObjectInfoManagerLookupPlayerResponseMessage  KEY IS NULL!");
            assert (false);
            return;
        }
        int n = amm2.fai;
        SFGUID sFGUID = net.dwn(n);
        if (amlArray == null || amlArray.length == 0 || amlArray[0] == null) {
            boolean bl = this.mal.remove(sFGUID);
            if (bl) {
                nhv.aav(5, "SFClanKOSManager", "handleObjectInfoManagerLookupPlayerResponseMessage  PSOGUID " + String.valueOf(sFGUID) + " removed from clan kos list cause has been expired.");
            }
            return;
        }
    }

    public TreeSet eri() {
        return this.mal;
    }

    public void aaa(SFGUID sFGUID, SFClanPoliticsTypes sFClanPoliticsTypes) {
        if (sFClanPoliticsTypes == SFClanPoliticsTypes.ENEMY || sFClanPoliticsTypes == SFClanPoliticsTypes.PEACE_TREATY_OFFER) {
            if (this.mam.remove(sFGUID)) {
                this.lje.eey().amh(sFGUID);
            }
            if (!this.man.contains(sFGUID)) {
                this.man.add(sFGUID);
                this.lje.eey().ami(sFGUID);
            }
            return;
        }
        if (sFClanPoliticsTypes == SFClanPoliticsTypes.ALLIED) {
            if (this.man.remove(sFGUID)) {
                this.lje.eey().amj(sFGUID);
            }
            this.man.remove(sFGUID);
            this.mam.add(sFGUID);
            this.lje.eey().amg(sFGUID);
            return;
        }
        if (this.mam.remove(sFGUID)) {
            this.lje.eey().amh(sFGUID);
        }
        if (this.man.remove(sFGUID)) {
            this.lje.eey().amj(sFGUID);
        }
    }

    public Set erj() {
        return this.man;
    }

    public Set erk() {
        return this.mam;
    }

    public SFGuardTowerKOSPolicy ebw() {
        return this.kzj;
    }

    public void aac(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        this.kzj = sFGuardTowerKOSPolicy;
    }

    public void akz(SFGUID sFGUID) {
        this.fid = sFGUID;
    }

    public SFGUID efp() {
        return this.fid;
    }

    public void ehj() {
    }
}

