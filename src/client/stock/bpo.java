// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationResult;
import spenefett.gamelogic.framework.object.clan.politics.SFClanPlayerBindManagementOperationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bpo
extends cgf {
    private static final boolean mbc = true;
    private static final boolean mbd = true;
    private static final boolean mbe = true;
    private static final boolean mbf = true;
    private static final int mbg = 20;
    private bnl lje = null;
    private Set mbh = ner.rzl();
    private SFGUID fid;
    private Map mbi = ner.rzk();
    private Map mbj = ner.rzk();
    private int dah = 0;
    private Map mbk = ner.rzk();
    private Map mbl = ner.rzk();

    public bpo(bnl bnl2) {
        this.lje = bnl2;
    }

    public boolean anw(SFGUID sFGUID) {
        return this.mbh.contains(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13865: {
                this.aaa((fbv)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13867: {
                this.aaa((fbt)sFMessageBase);
                break;
            }
            case 13904: {
                this.aaa((ezb)sFMessageBase);
                break;
            }
            case 18727: {
                this.aaa((evs)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void aaa(mbx mbx2) {
        mbx2.esz = this.lje.getGUID();
        mbx2.agqe = this.mbh.toArray(new SFGUID[this.mbh.size()]);
    }

    private void aaa(ghb ghb2) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        ghc2.fid = ghb2.fid;
        ghc2.nhn = ghb2.nhn;
        ghc2.eer = this.getGUID();
        if (!(ghb2.fus instanceof mbx)) {
            nhv.aav(5, "SFClanPlayerPoliticsManager", "handlePersistenceManagerApplyDataRequestMessage: Storable of wrong type: " + String.valueOf(ghb2.fus));
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
            assert (false);
            return;
        }
        mbx mbx2 = (mbx)ghb2.fus;
        this.aaa(ghb2.fid, mbx2);
        ghc2.agf = true;
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(SFGUID sFGUID, mbx mbx2) {
        if (!this.mbh.isEmpty()) {
            nhv.aav(5, "SFClanPlayerPoliticsManager", "restoreFromStorable: PlayerBindAllowList is not empty for " + String.valueOf(this.lje));
            this.mbh.clear();
            assert (false);
        }
        this.fid = sFGUID;
        for (SFGUID sFGUID2 : mbx2.agqe) {
            this.mbh.add(sFGUID2);
        }
    }

    private void aaa(ezb ezb2) {
        if (this.mbk.containsKey(ezb2.hqo())) {
            this.aaa(ezb2, 21);
            return;
        }
        SFGUID sFGUID = ezb2.ktz();
        bnv bnv2 = this.lje.aks(sFGUID);
        if (bnv2 == null) {
            this.aaa(ezb2, 17);
            return;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.DIRECTOR)) {
            this.aaa(ezb2, 18);
            return;
        }
        SFGUID sFGUID2 = ezb2.bod();
        bof bof2 = this.lje.eey().alz(sFGUID2);
        if (bof2 == null) {
            this.aaa(ezb2, 19);
            return;
        }
        SFGUID[] sFGUIDArray = ezb2.kua();
        int[] nArray = ezb2.kud();
        nlc nlc2 = new nlc();
        nlc2.bszv = new nlc(ezb2, bnv2, bof2.dxa());
        nlc2.bszw = 0;
        nlc2.bszx = ner.rzk();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            evr evr2 = (evr)this.MessageDelegator.aap(18711, this.lje.getGUID(), sFGUID2);
            evr2.agfs = sFGUIDArray[i];
            evr2.afsp = nArray[i];
            evr2.aoi = true;
            evr2.blt(ezb2.hqo());
            evr2.avf(true);
            this.MessageDelegator.abd(evr2);
            nlc2.bszw = (Integer)nlc2.bszw + 1;
            ((Map)nlc2.bszx).put(sFGUIDArray[i], -1);
        }
        this.mbk.put(ezb2.hqo(), nlc2);
    }

    private void aaa(evs evs2) {
        int n = evs2.hqo();
        nlc nlc2 = (nlc)this.mbk.get(n);
        if (nlc2 == null) {
            nhv.aav(5, "SFClanPlayerPoliticsManager", "handleCityClanAllowedSpawnListUpdateResponseMessage() MESSAGE TAG UNKNOWN " + n);
            return;
        }
        SFGUID sFGUID = evs2.fkx();
        int n2 = evs2.ksr();
        if (n2 == 13) {
            this.aaa((bnv)((nlc)nlc2.bszv).bszw, sFGUID, (String)((nlc)nlc2.bszv).bszx);
        }
        Map map2 = (Map)nlc2.bszx;
        map2.put(sFGUID, n2);
        int n3 = (Integer)nlc2.bszw;
        nlc2.bszw = n3 - 1;
        if ((Integer)nlc2.bszw <= 0) {
            this.mbk.remove(n);
            ezb ezb2 = (ezb)((nlc)nlc2.bszv).bszv;
            int[] nArray = new int[map2.size()];
            SFGUID[] sFGUIDArray = new SFGUID[map2.size()];
            int n4 = 0;
            for (Map.Entry entry : map2.entrySet()) {
                sFGUIDArray[n4] = (SFGUID)entry.getKey();
                nArray[n4] = (Integer)entry.getValue();
                ++n4;
            }
            ezc ezc2 = (ezc)this.MessageDelegator.aap(13905, this.getGUID(), ezb2.aej());
            this.MessageDelegator.aab(ezb2, ezc2);
            ezc2.awf(false);
            ezc2.aaq(sFGUIDArray);
            ezc2.abo(nArray);
            this.MessageDelegator.abd(ezc2);
        }
    }

    private void aaa(ezb ezb2, int n) {
        ezc ezc2 = (ezc)this.MessageDelegator.aap(13905, this.getGUID(), ezb2.aej());
        this.MessageDelegator.aab(ezb2, ezc2);
        ezc2.awf(true);
        ezc2.cks(n);
        this.MessageDelegator.abd(ezc2);
    }

    private void aaa(fbv fbv2) {
        if (!SFClanPlayerBindManagementOperationType.isSafeOrdinal(fbv2.agqf)) {
            this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.ERROR_IN_PROCESSING);
            return;
        }
        if (!this.lje.akm(fbv2.ktz())) {
            this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.REQUESTING_PLAYER_NOT_MEMBER_OF_CLAN);
            return;
        }
        if (this.lje.ako(fbv2.fkx())) {
            this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.PLAYER_BANNED);
            return;
        }
        SFClanPlayerBindManagementOperationType sFClanPlayerBindManagementOperationType = SFClanPlayerBindManagementOperationType.getValueByOrdinal(fbv2.agqf);
        bnv bnv2 = this.lje.aks(fbv2.aglw);
        if (!bnv2.ayk().contains((Object)SFClanRole.CITY_MANAGER)) {
            this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.REQUESTING_PLAYER_NOT_HIGH_ENOUGH_RANK);
            return;
        }
        switch (sFClanPlayerBindManagementOperationType) {
            case AddPlayerToAllowedBindList: {
                if (this.mbh.size() >= 20) {
                    this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.BIND_LIST_FULL);
                    return;
                }
                if (this.mbh.contains(fbv2.fkx())) {
                    this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.PLAYER_ALREADY_ON_BINDLIST);
                    return;
                }
                if (this.lje.akm(fbv2.fkx())) {
                    this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.PLAYER_MEMBER_OF_CLAN);
                    return;
                }
                this.aac(bnv2, fbv2.fkx());
                this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.OPERATION_SUCCESSFUL);
                break;
            }
            case RemovePlayerFromAllowedBindList: {
                if (!this.mbh.contains(fbv2.fkx())) {
                    this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.PLAYER_NOT_IN_BINDLIST);
                    return;
                }
                this.aad(bnv2, fbv2.fkx());
                this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.OPERATION_SUCCESSFUL);
                break;
            }
            default: {
                this.aaa(fbv2, SFClanPlayerBindManagementOperationResult.ERROR_IN_PROCESSING);
            }
        }
    }

    private void aaa(fbt fbt2) {
        fbu fbu2 = (fbu)this.MessageDelegator.aap(13868, this.getGUID(), fbt2.aej());
        this.MessageDelegator.aab(fbt2, fbu2);
        SFGUID[] sFGUIDArray = new SFGUID[this.mbh.size()];
        this.mbh.toArray(sFGUIDArray);
        fbu2.agqe = sFGUIDArray;
        this.MessageDelegator.abd(fbu2);
    }

    private void anx(SFGUID sFGUID) {
        this.mbh.add(sFGUID);
        this.lje.eey().amc(sFGUID);
    }

    private void any(SFGUID sFGUID) {
        this.mbh.remove(sFGUID);
        this.lje.eey().amd(sFGUID);
    }

    private void aac(bnv bnv2, SFGUID sFGUID) {
        this.aay(sFGUID, this.dah);
        this.mbi.put(this.dah, bnv2);
        ++this.dah;
        this.anx(sFGUID);
    }

    private void aad(bnv bnv2, SFGUID sFGUID) {
        this.aay(sFGUID, this.dah);
        this.mbj.put(this.dah, bnv2);
        ++this.dah;
        this.any(sFGUID);
    }

    private void aaa(bnv bnv2, SFGUID sFGUID, String string) {
        this.aay(sFGUID, this.dah);
        this.mbl.put(this.dah, new nhz(bnv2, string));
        ++this.dah;
    }

    private void aaa(fbv fbv2, SFClanPlayerBindManagementOperationResult sFClanPlayerBindManagementOperationResult) {
        fbw fbw2 = (fbw)this.MessageDelegator.aap(13866, this.getGUID(), fbv2.aej());
        this.MessageDelegator.aab(fbv2, fbw2);
        fbw2.cli(sFClanPlayerBindManagementOperationResult.ordinal());
        this.MessageDelegator.abd(fbw2);
    }

    private void aay(SFGUID sFGUID, int n) {
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.blt(n);
        ery2.avf(false);
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        bnv bnv2 = (bnv)this.mbi.remove(erz2.hqo());
        if (bnv2 != null) {
            this.aaa(erz2, bnv2, 16, null);
            this.aab(erz2, bnv2, 16, null);
            return;
        }
        bnv2 = (bnv)this.mbj.remove(erz2.hqo());
        if (bnv2 != null) {
            this.aaa(erz2, bnv2, 15, null);
            this.aab(erz2, bnv2, 15, null);
            return;
        }
        nhz nhz2 = (nhz)this.mbl.remove(erz2.hqo());
        if (nhz2 != null) {
            bnv2 = (bnv)nhz2.bszv;
            this.aaa(erz2, bnv2, 13, (String)nhz2.bszw);
            this.aab(erz2, bnv2, 13, (String)nhz2.bszw);
        } else {
            nhv.aav(5, "SFClanKOSManager", "handleCharacterNamedPropertiesResponseMessage() No recongized messagetag!");
        }
    }

    private void aaa(erz erz2, bnv bnv2, int n, String string) {
        boolean bl;
        if (n == 16) {
            // empty if block
        }
        if (n == 15) {
            // empty if block
        }
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(bnv2.egp().toString());
        nmc nmc4 = new nmc(bnv2.egt());
        nmc nmc5 = new nmc(string);
        nmc nmc6 = new nmc(erz2.avw() + " " + erz2.avy());
        nmc nmc7 = null;
        nmc nmc8 = null;
        boolean bl2 = bl = erz2.auz() == null || erz2.awc() == null;
        if (!bl) {
            nmc7 = new nmc(erz2.awc());
            nmc8 = new nmc(SFClanAccessLevelType.getValueByOrdinal(erz2.ava()).toString());
        } else {
            nmc7 = new nmc("");
            nmc8 = new nmc("");
        }
        switch (n) {
            case 16: {
                if (bl) {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_ADDED, nmc3, nmc4, nmc2, nmc6);
                    break;
                }
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_ADDED, nmc3, nmc4, nmc2, nmc8, nmc6, nmc7);
                break;
            }
            case 15: {
                if (bl) {
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_NOCLAN_REMOVED, nmc3, nmc4, nmc2, nmc6);
                    break;
                }
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYERBINDLIST_REMOVED, nmc3, nmc4, nmc2, nmc8, nmc6, nmc7);
                break;
            }
            case 13: {
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_PLAYER_KICKED_FROM_BINDSTONE, nmc3, nmc4, nmc2, nmc8, nmc6, nmc7, nmc5);
            }
        }
    }

    private void aab(erz erz2, bnv bnv2, int n, String string) {
        if (n == 16) {
            // empty if block
        }
        if (n == 15) {
            // empty if block
        }
        nmc nmc2 = new nmc(this.lje.awc());
        nmc nmc3 = new nmc(bnv2.egp().toString());
        nmc nmc4 = new nmc(bnv2.egt());
        nmc nmc5 = new nmc(string);
        switch (n) {
            case 16: {
                this.lje.aaa(erz2.aej(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_ADDED, nmc3, nmc4, nmc2);
                break;
            }
            case 15: {
                this.lje.aaa(erz2.aej(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDLIST_REMOVED, nmc3, nmc4, nmc2);
                break;
            }
            case 13: {
                this.lje.aaa(erz2.aej(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PERSONAL_PLAYERBINDSTONE_KICKED, nmc5, nmc3, nmc4, nmc2);
            }
        }
    }

    public void aae(bnv bnv2) {
        if (!this.mbh.contains(bnv2.ego())) {
            return;
        }
        this.any(bnv2.ego());
        nmc nmc2 = new nmc(bnv2.egt());
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_PLAYERBINDLIST_REMOVED_BECAUSE_OF_CLAN_JOIN, nmc2);
    }

    public void akz(SFGUID sFGUID) {
        this.fid = sFGUID;
    }

    public SFGUID efp() {
        return this.fid;
    }
}

