// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$PoliticFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bpq
extends cgf {
    private TreeMap mbo = ner.rzt();
    private TreeMap mbp = ner.rzt();
    private TreeMap mbq = ner.rzt();
    private TreeMap mbr = ner.rzt();
    private TreeMap mbs = ner.rzt();
    private TreeMap mbt = ner.rzt();
    private double mbu = -1.0;
    private double mbv = -1200000.0;
    private Map mbw = ner.rzk();
    private Map mbx = ner.rzk();
    private SFGUID fid = null;
    private bnl lje = null;
    private SFGUID mby = null;
    private Map mbz = ner.rzk();
    private Map mca = ner.rzk();
    private Map mcb = ner.rzk();
    private Map mcc = ner.rzk();
    private Map mcd = ner.rzk();
    private List mce = ner.rzj();
    private int dah = 0;
    private boolean mcf = false;
    private Map mcg = ner.rzk();
    private double gfb = 0.0;
    private Map mch = ner.rzk();
    private Map mci = ner.rzk();

    public bpq(bnl bnl2) {
        this.lje = bnl2;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.mcf && SFGamelogicServerStatus.atr().ats()) {
            this.ese();
            this.mcf = false;
        }
        if (!SFGamelogicServerStatus.atr().ats()) {
            return;
        }
        double d = sFGameTime.TotalTime;
        if (d - this.gfb >= 1.0) {
            this.gfb = d;
            if (!this.mcg.isEmpty()) {
                this.ers();
            }
            if (!this.mbq.isEmpty()) {
                this.esf();
            }
        }
    }

    private void ers() {
        Iterator iterator = this.mcg.values().iterator();
        while (iterator.hasNext()) {
            Object object;
            SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.ENEMY;
            nlc nlc2 = (nlc)iterator.next();
            fbz fbz2 = (fbz)nlc2.bszv;
            long l = (Long)nlc2.bszw;
            bnv bnv2 = (bnv)nlc2.bszx;
            if (this.getMessageDelegator().kbz().getTimeInMillis() - l < 600000L) continue;
            boolean bl = false;
            bpm bpm2 = (bpm)this.mbq.get(fbz2.auz());
            if (bpm2 != null) {
                bl = bpm2.ero() == SFClanPoliticsTypes.ALLIED;
            } else {
                bpm2 = new bpm();
            }
            if (bl && (object = (String)this.mbw.remove(fbz2.auz())) != null) {
                this.akc((String)object);
            }
            this.abc(fbz2.auz(), -100);
            this.mbu = this.MessageDelegator.kbz().getTimeInMillis();
            this.mbv = this.MessageDelegator.kbz().getTimeInMillis();
            bpm2.aac(sFClanPoliticsTypes);
            bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
            this.mbq.put(fbz2.auz(), bpm2);
            object = new bpm();
            ((bpm)object).azy = this.MessageDelegator.kbz().getTimeInMillis();
            ((bpm)object).maw = sFClanPoliticsTypes;
            this.mbr.put(fbz2.auz(), object);
            this.aaa(sFClanPoliticsTypes, fbz2.auz(), bnv2);
            this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
            this.aaa(fbz2.auz(), fbz2.ktz(), false);
            this.aaa(fbz2.auz(), sFClanPoliticsTypes);
            this.aaa(fbz2, SFClanOperationsResult.CLAN_SET_AS_ENEMY);
            iterator.remove();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13838: {
                this.aaa((fbz)sFMessageBase);
                break;
            }
            case 13843: {
                this.aaa((fch)sFMessageBase);
                break;
            }
            case 13840: {
                this.aaa((fcb)sFMessageBase);
                break;
            }
            case 13927: {
                this.aaa((fcd)sFMessageBase);
                break;
            }
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 13869: {
                this.aaa((fbr)sFMessageBase);
                break;
            }
            case 13886: {
                this.aaa((fcl)sFMessageBase);
                break;
            }
            case 13922: {
                this.aaa((fcg)sFMessageBase);
                break;
            }
            case 13929: {
                this.aaa((fce)sFMessageBase);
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

    private void aaa(ghb ghb2) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        ghc2.fid = ghb2.fid;
        ghc2.nhn = ghb2.nhn;
        ghc2.eer = this.getGUID();
        if (!(ghb2.fus instanceof mby)) {
            nhv.aav(5, "SFClanPoliticsManager", "handlePersistenceManagerApplyDataRequestMessage: Storable of wrong type: " + String.valueOf(ghb2.fus));
            ghc2.agf = false;
            this.MessageDelegator.abc(ghc2);
            assert (false);
            return;
        }
        mby mby2 = (mby)ghb2.fus;
        this.aaa(ghb2.fid, mby2);
        ghc2.agf = true;
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(SFGUID sFGUID, mby mby2) {
        int n;
        this.fid = sFGUID;
        if (!this.mbq.isEmpty()) {
            nhv.aav(5, "SFClanPoliticsManager", "restoreFromStorable: ThisClanPoliticsMap is not empty for " + String.valueOf(this.lje));
            this.mbq.clear();
            assert (false);
        }
        if (!this.mbr.isEmpty()) {
            nhv.aav(5, "SFClanPoliticsManager", "restoreFromStorable: OtherClanPoliticsMap is not empty for " + String.valueOf(this.lje));
            this.mbr.clear();
            assert (false);
        }
        if (!this.mbs.isEmpty()) {
            nhv.aav(5, "SFClanPoliticsManager", "restoreFromStorable: ThisClanTreatyMap is not empty for " + String.valueOf(this.lje));
            this.mbs.clear();
            assert (false);
        }
        if (!this.mbt.isEmpty()) {
            nhv.aav(5, "SFClanPoliticsManager", "restoreFromStorable: OtherClanTreatyMap is not empty for " + String.valueOf(this.lje));
            this.mbt.clear();
            assert (false);
        }
        Random random = new Random();
        for (n = 0; n < mby2.bjcn.length; ++n) {
            bpm bpm2 = mby2.bjco[n].erp();
            this.mbq.put(mby2.bjcn[n], bpm2);
            this.aaa(mby2.bjcn[n], bpm2.maw);
        }
        for (n = 0; n < mby2.bjcp.length; ++n) {
            this.mbr.put(mby2.bjcp[n], mby2.bjcq[n].erp());
        }
        for (n = 0; n < mby2.bjcr.length; ++n) {
            this.mbs.put(mby2.bjcr[n], mby2.bjcs[n]);
        }
        for (n = 0; n < mby2.bjct.length; ++n) {
            this.mbt.put(mby2.bjct[n], mby2.bjcu[n]);
        }
        this.mbu = mby2.mbu;
        this.mbv = mby2.mbv;
        this.esc();
        this.esd();
        this.mcf = true;
    }

    private void aaa(fcl fcl2) {
        fcm fcm2 = (fcm)this.MessageDelegator.aap(13887, this.lje.getGUID(), fcl2.aej());
        this.MessageDelegator.aab(fcl2, fcm2);
        fcm2.agrp = SFClanPoliticsTypes.NEUTRAL.ordinal();
        bpm bpm2 = (bpm)this.mbq.get(fcl2.esz);
        if (bpm2 != null) {
            fcm2.agrp = bpm2.maw.ordinal();
        }
        this.MessageDelegator.abd(fcm2);
    }

    public final void aaa(mby mby2) {
        SFGUID[] sFGUIDArray = new SFGUID[this.mbq.size()];
        bpn[] bpnArray = new bpn[this.mbq.size()];
        int n = 0;
        for (Map.Entry iterator : this.mbq.entrySet()) {
            sFGUIDArray[n] = (SFGUID)iterator.getKey();
            bpnArray[n] = new bpn((bpm)iterator.getValue());
            ++n;
        }
        mby2.bjcn = sFGUIDArray;
        mby2.bjco = bpnArray;
        sFGUIDArray = new SFGUID[this.mbr.size()];
        bpnArray = new bpn[this.mbr.size()];
        n = 0;
        for (Map.Entry entry : this.mbr.entrySet()) {
            sFGUIDArray[n] = (SFGUID)entry.getKey();
            bpnArray[n] = new bpn((bpm)entry.getValue());
            ++n;
        }
        mby2.bjcp = sFGUIDArray;
        mby2.bjcq = bpnArray;
        sFGUIDArray = new SFGUID[this.mbs.size()];
        Object object = new double[this.mbs.size()];
        n = 0;
        for (Map.Entry entry : this.mbs.entrySet()) {
            sFGUIDArray[n] = (SFGUID)entry.getKey();
            object[n] = (Double)entry.getValue();
            ++n;
        }
        mby2.bjcr = sFGUIDArray;
        mby2.bjcs = (double[])object;
        sFGUIDArray = new SFGUID[this.mbt.size()];
        object = new double[this.mbt.size()];
        n = 0;
        for (Map.Entry entry : this.mbt.entrySet()) {
            sFGUIDArray[n] = (SFGUID)entry.getKey();
            object[n] = (Double)entry.getValue();
            ++n;
        }
        mby2.bjct = sFGUIDArray;
        mby2.bjcu = (double[])object;
        mby2.mbv = this.mbv;
        mby2.mbu = this.mbu;
        mby2.esz = this.lje.getGUID();
    }

    private SFClanOperationsResult anz(SFGUID sFGUID) {
        bnv bnv2 = this.lje.aks(sFGUID);
        if (bnv2 == null) {
            return SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER;
        }
        if (bnv2.ayk().contains((Object)SFClanRole.DIPLOMAT)) {
            return SFClanOperationsResult.OPERATION_SUCCESSFULL;
        }
        return SFClanOperationsResult.INVALID_ACCESS_LEVEL;
    }

    private boolean aaa(bpm bpm2) {
        double d = (double)this.MessageDelegator.kbz().getTimeInMillis() - bpm2.ern();
        return d > 1200000.0;
    }

    private void aaa(SFClanPoliticsTypes sFClanPoliticsTypes, SFGUID sFGUID, bnv bnv2) {
        fcb fcb2 = (fcb)this.MessageDelegator.aap(13840, this.getGUID(), sFGUID);
        fcb2.cll(sFClanPoliticsTypes.ordinal());
        fcb2.ahp(this.lje.getGUID());
        fcb2.acy(this.lje.awc());
        fcb2.ava(this.lje.efg());
        fcb2.clm(this.lje.efh());
        fcb2.ckp(this.lje.eff());
        fcb2.cln(this.lje.eey().eic());
        fcb2.clo(this.lje.een());
        if (bnv2 != null) {
            fcb2.clp(bnv2.egp().ordinal());
            fcb2.aus(bnv2.egt());
        } else {
            fcb2.clp(SFClanAccessLevelType.Recruit.ordinal());
            fcb2.aus("");
        }
        this.MessageDelegator.abd(fcb2);
    }

    private void aaa(SFGUID sFGUID, bnv bnv2) {
        fcd fcd2 = (fcd)this.MessageDelegator.aap(13927, this.getGUID(), sFGUID);
        fcd2.ahp(this.lje.getGUID());
        fcd2.acy(this.lje.awc());
        fcd2.ava(this.lje.efg());
        fcd2.clm(this.lje.efh());
        fcd2.ckp(this.lje.eff());
        fcd2.cln(this.lje.eey().eic());
        fcd2.clo(this.lje.een());
        fcd2.clp(bnv2.egp().ordinal());
        fcd2.aus(bnv2.egt());
        fcd2.abi(this.MessageDelegator.kbz().getTimeInMillis());
        fcd2.abj(600000L);
        this.MessageDelegator.abd(fcd2);
    }

    private void aaa(fbz fbz2, SFClanOperationsResult sFClanOperationsResult) {
        fca fca2 = (fca)this.MessageDelegator.aap(13839, this.getGUID(), fbz2.aej());
        this.MessageDelegator.aab(fbz2, fca2);
        fca2.clf(sFClanOperationsResult.ordinal());
        this.MessageDelegator.abd(fca2);
        if (sFClanOperationsResult == SFClanOperationsResult.CLAN_SET_AS_ALLY || sFClanOperationsResult == SFClanOperationsResult.CLAN_SET_AS_ENEMY || sFClanOperationsResult == SFClanOperationsResult.CLAN_SET_AS_NEUTRAL || sFClanOperationsResult == SFClanOperationsResult.CLAN_SET_AS_FRIEND || sFClanOperationsResult == SFClanOperationsResult.CLAN_SET_AS_WEARY || sFClanOperationsResult == SFClanOperationsResult.WAR_TIMER_STARTED) {
            this.lje.efd();
        }
    }

    private SFClanOperationsResult aoa(SFGUID sFGUID) {
        bnv bnv2 = this.lje.aks(sFGUID);
        if (bnv2 == null) {
            return SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER;
        }
        if (!bnv2.ayk().contains((Object)SFClanRole.VIEW_DIPLOMACY)) {
            return SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK;
        }
        return SFClanOperationsResult.OPERATION_SUCCESSFULL;
    }

    private void aaa(fch fch2, SFClanOperationsResult sFClanOperationsResult) {
        fci fci2 = (fci)this.MessageDelegator.aap(13844, this.getGUID(), fch2.aej());
        this.MessageDelegator.aab(fch2, fci2);
        fci2.aglz = sFClanOperationsResult.ordinal();
        this.MessageDelegator.abd(fci2);
    }

    public boolean aob(SFGUID sFGUID) {
        bpm bpm2 = (bpm)this.mbq.get(sFGUID);
        if (bpm2 == null) {
            return false;
        }
        return bpm2.ero().isAtWar();
    }

    public void aoc(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        bpm bpm2 = (bpm)this.mbq.get(sFGUID);
        if (bpm2 == null) {
            return;
        }
        if (!bpm2.maw.isAtWar()) {
            return;
        }
        double d = bpm2.azy;
        double d2 = d + 6.048E8;
        if (d2 - (double)this.MessageDelegator.kbz().getTimeInMillis() < 3600000.0) {
            bpm2.azy = (double)this.MessageDelegator.kbz().getTimeInMillis() - 6.048E8 + 3600000.0;
        }
    }

    private void aaa(fbz fbz2) {
        if (fbz2.auz() == null) {
            nhv.aav(5, "SFClanPoliticsManager", "handleClanPoliticsManagementRequestMessage() Clan GUID is NULL!!");
            assert (false);
            this.aaa(fbz2, SFClanOperationsResult.INVALID_OPERATION);
            return;
        }
        if (fbz2.auz().equals(this.lje.getGUID())) {
            this.aaa(fbz2, SFClanOperationsResult.INVALID_OPERATION);
            return;
        }
        if (!SFClanPoliticsTypes.isValidOrdinal(fbz2.kvg())) {
            this.aaa(fbz2, SFClanOperationsResult.INVALID_OPERATION);
            return;
        }
        SFClanOperationsResult sFClanOperationsResult = this.anz(fbz2.ktz());
        if (!sFClanOperationsResult.isSuccessFull()) {
            this.aaa(fbz2, sFClanOperationsResult);
            return;
        }
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.values()[fbz2.kvg()];
        if (SFDarkfallAlignmentRules.aaa(sFClanPoliticsTypes)) {
            this.abc(fbz2.auz(), -101);
            this.mci.put(fbz2.auz(), fbz2);
            return;
        }
        this.aab(fbz2);
    }

    private void aab(fbz fbz2) {
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.OPERATION_SUCCESSFULL;
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.values()[fbz2.kvg()];
        if (this.mcg.containsKey(fbz2.auz())) {
            this.aaa(fbz2, SFClanOperationsResult.WAR_ALREADY_REQUESTED);
            return;
        }
        bnv bnv2 = this.lje.aks(fbz2.ktz());
        boolean bl = false;
        boolean bl2 = this.mbq.containsKey(fbz2.auz());
        boolean bl3 = false;
        bpm bpm2 = null;
        if (fbz2.kvg() == SFClanPoliticsTypes.SET_STANDING.ordinal()) {
            // empty if block
        }
        if (bl2) {
            bpm2 = (bpm)this.mbq.get(fbz2.auz());
            if (!this.aaa(bpm2)) {
                sFClanOperationsResult = SFClanOperationsResult.TIME_STILL_FROZEN;
                this.aaa(fbz2, sFClanOperationsResult);
                return;
            }
            bl = bpm2.ero() == SFClanPoliticsTypes.ENEMY;
            bl3 = bpm2.ero() == SFClanPoliticsTypes.ALLIED;
        } else {
            bpm2 = new bpm();
            if (sFClanPoliticsTypes == SFClanPoliticsTypes.NEUTRAL && !this.mbr.containsKey(fbz2.auz())) {
                sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                this.aaa(fbz2, sFClanOperationsResult);
                return;
            }
            this.mbq.put(fbz2.auz(), bpm2);
        }
        if (bpm2.ero() == sFClanPoliticsTypes) {
            sFClanOperationsResult = SFClanOperationsResult.STATE_ALREADY_SET;
            this.aaa(fbz2, sFClanOperationsResult);
            return;
        }
        switch (sFClanPoliticsTypes) {
            case ALLIED: {
                if (bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                bpm2.aac(sFClanPoliticsTypes);
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                this.aaa(sFClanPoliticsTypes, fbz2.auz(), bnv2);
                this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
                this.abc(fbz2.auz(), -100);
                this.aaa(fbz2.auz(), fbz2.ktz(), false);
                this.aaa(fbz2.auz(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_ALLY;
                bpm bpm3 = (bpm)this.mbr.get(fbz2.auz());
                if (bpm3 != null) break;
                bpm3 = new bpm();
                bpm3.azy = this.MessageDelegator.kbz().getTimeInMillis();
                bpm3.maw = SFClanPoliticsTypes.NEUTRAL;
                this.mbr.put(fbz2.auz(), bpm3);
                break;
            }
            case FRIEND: {
                Object object;
                if (bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (bl3) {
                    object = (String)this.mbw.remove(fbz2.auz());
                    if (object != null) {
                        this.akc((String)object);
                    }
                    this.lje.aat(fbz2.auz(), 26);
                }
                bpm2.aac(sFClanPoliticsTypes);
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                this.aaa(sFClanPoliticsTypes, fbz2.auz(), bnv2);
                this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
                this.aaa(fbz2.auz(), fbz2.ktz(), false);
                this.aaa(fbz2.auz(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_FRIEND;
                object = (bpm)this.mbr.get(fbz2.auz());
                if (object != null) break;
                object = new bpm();
                ((bpm)object).azy = this.MessageDelegator.kbz().getTimeInMillis();
                ((bpm)object).maw = SFClanPoliticsTypes.NEUTRAL;
                this.mbr.put(fbz2.auz(), object);
                break;
            }
            case WARY: {
                Object object;
                if (bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (bl3) {
                    object = (String)this.mbw.remove(fbz2.auz());
                    if (object != null) {
                        this.akc((String)object);
                    }
                    this.lje.aat(fbz2.auz(), 26);
                }
                bpm2.aac(sFClanPoliticsTypes);
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                this.aaa(sFClanPoliticsTypes, fbz2.auz(), bnv2);
                this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
                this.aaa(fbz2.auz(), fbz2.ktz(), false);
                this.aaa(fbz2.auz(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_WEARY;
                object = (bpm)this.mbr.get(fbz2.auz());
                if (object != null) break;
                object = new bpm();
                ((bpm)object).azy = this.MessageDelegator.kbz().getTimeInMillis();
                ((bpm)object).maw = SFClanPoliticsTypes.NEUTRAL;
                this.mbr.put(fbz2.auz(), object);
                break;
            }
            case NEUTRAL: {
                if (bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (bl3) {
                    String string = (String)this.mbw.remove(fbz2.auz());
                    if (string != null) {
                        this.akc(string);
                    }
                    this.lje.aat(fbz2.auz(), 26);
                }
                if (this.mbr.containsKey(fbz2.auz()) && ((bpm)this.mbr.get((Object)fbz2.auz())).maw == SFClanPoliticsTypes.NEUTRAL) {
                    this.mbr.remove(fbz2.auz());
                    this.mbq.remove(fbz2.auz());
                } else if (!this.mbr.containsKey(fbz2.auz())) {
                    this.mbq.remove(fbz2.auz());
                } else {
                    bpm2.aac(SFClanPoliticsTypes.NEUTRAL);
                    bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                }
                this.aaa(sFClanPoliticsTypes, fbz2.auz(), bnv2);
                this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
                this.aaa(fbz2.auz(), fbz2.ktz(), false);
                this.aaa(fbz2.auz(), sFClanPoliticsTypes);
                sFClanOperationsResult = SFClanOperationsResult.CLAN_SET_AS_NEUTRAL;
                break;
            }
            case ENEMY: {
                Object object;
                if (!this.mcg.isEmpty()) {
                    sFClanOperationsResult = SFClanOperationsResult.ANOTHER_WAR_ALREADY_REQUESTED;
                    break;
                }
                if (this.mch.containsKey(fbz2.auz())) {
                    sFClanOperationsResult = SFClanOperationsResult.PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN;
                    break;
                }
                double d = 8.64E7 - ((double)this.MessageDelegator.kbz().getTimeInMillis() - this.mbu);
                if (d > 0.0) {
                    sFClanOperationsResult = SFClanOperationsResult.CAN_NOT_START_ANOTHER_WAR;
                    break;
                }
                if (!this.lje.aca(SFResourceConstants.ukv, 25000)) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_ENOUGH_GOLD_TO_START_A_WAR;
                    break;
                }
                cei[] ceiArray = new cei[]{new cei(SFResourceConstants.ukv, 25000, false)};
                gta gta2 = (gta)this.MessageDelegator.aap(3585, this.getGUID(), net.bpgk);
                gta2.esz = this.lje.getGUID();
                gta2.ObjectType = 5;
                gta2.zdi = ceiArray;
                gta2.aayw = fbz2.auz();
                this.MessageDelegator.abd(gta2);
                this.mcg.put(fbz2.auz(), new nlc(fbz2, this.getMessageDelegator().kbz().getTimeInMillis(), bnv2));
                if (bl3) {
                    object = (String)this.mbw.remove(fbz2.auz());
                    if (object != null) {
                        this.akc((String)object);
                    }
                    this.lje.aat(fbz2.auz(), 22);
                }
                if (bpm2.ero() != SFClanPoliticsTypes.WARY) {
                    bpm2.aac(SFClanPoliticsTypes.WARY);
                    this.aaa(SFClanPoliticsTypes.WARY, fbz2.auz(), bnv2);
                    this.aaa(fbz2.auz(), fbz2.ktz(), SFClanPoliticsTypes.WARY);
                    this.aaa(fbz2.auz(), fbz2.ktz(), true);
                    this.aaa(fbz2.auz(), SFClanPoliticsTypes.WARY);
                    object = (bpm)this.mbr.get(fbz2.auz());
                    if (object == null) {
                        object = new bpm();
                        ((bpm)object).azy = this.MessageDelegator.kbz().getTimeInMillis();
                        ((bpm)object).maw = SFClanPoliticsTypes.NEUTRAL;
                        this.mbr.put(fbz2.auz(), object);
                    }
                } else {
                    object = this.aay(600000L);
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_THISCLAN, new nlg[]{bnv2.egq(), bnv2.egw(), new nmc(fbz2.awc()), object});
                    this.aaa(fbz2.auz(), bnv2);
                }
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                this.aaa(fbz2, SFClanOperationsResult.WAR_TIMER_STARTED);
                return;
            }
            case PEACE_TREATY_OFFER: {
                if (this.mbs.containsKey(fbz2.auz())) {
                    sFClanOperationsResult = SFClanOperationsResult.STATE_ALREADY_SET;
                    break;
                }
                if (!bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (this.aof(fbz2.auz())) {
                    sFClanOperationsResult = SFClanOperationsResult.CLAN_LOCKED_FOR_CONQUEST;
                    break;
                }
                if (this.mbt.containsKey(fbz2.auz())) {
                    this.mbt.remove(fbz2.auz());
                    bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                    bpm2.aac(SFClanPoliticsTypes.WARY);
                    this.aaa(fbz2.auz(), SFClanPoliticsTypes.WARY);
                    bpm bpm4 = (bpm)this.mbr.get(fbz2.auz());
                    if (bpm4 == null) {
                        bpm4 = new bpm();
                        bpm4.aac(SFClanPoliticsTypes.WARY);
                        bpm4.adl(this.MessageDelegator.kbz().getTimeInMillis());
                        this.mbr.put(fbz2.auz(), bpm4);
                    }
                    bpm4.aac(SFClanPoliticsTypes.WARY);
                    bpm4.adl(this.MessageDelegator.kbz().getTimeInMillis());
                    this.aay(fbz2.auz(), fbz2.ktz());
                    this.aaa(SFClanPoliticsTypes.PEACE_TREATY_ACCEPT, fbz2.auz(), bnv2);
                    sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_ACCEPTED;
                    this.mbx.remove(fbz2.auz());
                } else {
                    this.mbs.put(fbz2.auz(), new Double(this.MessageDelegator.kbz().getTimeInMillis()));
                    this.aaa(SFClanPoliticsTypes.PEACE_TREATY_OFFER, fbz2.auz(), bnv2);
                    this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
                    this.aav(fbz2.auz(), fbz2.ktz());
                    this.aaa(fbz2.auz(), SFClanPoliticsTypes.PEACE_TREATY_OFFER);
                    sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_SENT;
                }
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                break;
            }
            case PEACE_TREATY_ACCEPT: {
                if (!bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                if (this.aof(fbz2.auz())) {
                    sFClanOperationsResult = SFClanOperationsResult.CLAN_LOCKED_FOR_CONQUEST;
                    break;
                }
                if (!this.mbt.containsKey(fbz2.auz())) {
                    sFClanOperationsResult = SFClanOperationsResult.NO_PEACE_OFFER_FROM;
                    break;
                }
                String string = (String)this.mbx.remove(fbz2.auz());
                if (string != null) {
                    this.ake(string);
                }
                this.mbt.remove(fbz2.auz());
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                bpm2.aac(SFClanPoliticsTypes.WARY);
                bpm bpm5 = new bpm();
                bpm5.azy = this.MessageDelegator.kbz().getTimeInMillis();
                bpm5.maw = SFClanPoliticsTypes.WARY;
                this.mbr.put(fbz2.auz(), bpm5);
                this.aaa(fbz2.auz(), SFClanPoliticsTypes.WARY);
                this.aay(fbz2.auz(), fbz2.ktz());
                this.aaa(SFClanPoliticsTypes.PEACE_TREATY_ACCEPT, fbz2.auz(), bnv2);
                sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_ACCEPTED;
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                break;
            }
            case PEACE_TREATY_CANCEL: {
                if (!this.mbs.containsKey(fbz2.auz())) {
                    sFClanOperationsResult = SFClanOperationsResult.NO_PEACE_OFFER_TO;
                    break;
                }
                if (!bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                this.mbs.remove(fbz2.auz());
                this.aaa(SFClanPoliticsTypes.PEACE_TREATY_CANCEL, fbz2.auz(), bnv2);
                this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
                this.aaw(fbz2.auz(), fbz2.ktz());
                this.aaa(fbz2.auz(), SFClanPoliticsTypes.PEACE_TREATY_CANCEL);
                sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_CANCELED;
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                break;
            }
            case PEACE_TREATY_REJECT: {
                if (!this.mbt.containsKey(fbz2.auz())) {
                    sFClanOperationsResult = SFClanOperationsResult.NO_PEACE_OFFER_FROM;
                    break;
                }
                if (!bl) {
                    sFClanOperationsResult = SFClanOperationsResult.NOT_CORRECT_PREVIOUS_STATE;
                    break;
                }
                this.mbt.remove(fbz2.auz());
                this.aaa(SFClanPoliticsTypes.PEACE_TREATY_REJECT, fbz2.auz(), bnv2);
                this.aaa(fbz2.auz(), fbz2.ktz(), sFClanPoliticsTypes);
                this.aax(fbz2.auz(), fbz2.ktz());
                this.aaa(fbz2.auz(), SFClanPoliticsTypes.PEACE_TREATY_REJECT);
                sFClanOperationsResult = SFClanOperationsResult.PEACE_OFFER_REJECTED;
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        switch (sFClanOperationsResult) {
            case NOT_CORRECT_PREVIOUS_STATE: 
            case NO_PEACE_OFFER_TO: 
            case NO_PEACE_OFFER_FROM: 
            case STATE_ALREADY_SET: 
            case CLAN_LOCKED_FOR_CONQUEST: 
            case ANOTHER_WAR_ALREADY_REQUESTED: 
            case PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN: 
            case CAN_NOT_START_ANOTHER_WAR: 
            case NOT_ENOUGH_GOLD_TO_START_A_WAR: {
                break;
            }
            default: {
                this.mbv = this.MessageDelegator.kbz().getTimeInMillis();
                this.esd();
            }
        }
        this.aaa(fbz2, sFClanOperationsResult);
    }

    private void aaa(fcb fcb2) {
        if (fcb2.auz().equals(this.lje.getGUID())) {
            return;
        }
        if (!SFClanPoliticsTypes.isValidOrdinal(fcb2.kvi())) {
            assert (false);
            return;
        }
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.values()[fcb2.kvi()];
        bpm bpm2 = (bpm)this.mbq.get(fcb2.auz());
        bpm bpm3 = (bpm)this.mbr.get(fcb2.auz());
        if (bpm3 == null) {
            bpm3 = new bpm();
            bpm3.aac(sFClanPoliticsTypes);
            this.mbr.put(fcb2.auz(), bpm3);
        }
        switch (sFClanPoliticsTypes) {
            case ENEMY: {
                if (this.mch.remove(fcb2.auz()) == null) {
                    // empty if block
                }
                if (bpm2 == null) {
                    bpm2 = new bpm();
                    bpm2.aac(sFClanPoliticsTypes);
                    bpm2.adl(-1.0);
                    this.mbq.put(fcb2.auz(), bpm2);
                }
                if (this.mbw.containsKey(fcb2.auz())) {
                    String string = (String)this.mbw.remove(fcb2.auz());
                    this.akc(string);
                    this.lje.aat(fcb2.auz(), 22);
                }
                bpm2.aac(sFClanPoliticsTypes);
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                bpm3.aac(sFClanPoliticsTypes);
                bpm3.adl(this.MessageDelegator.kbz().getTimeInMillis());
                this.aaa(fcb2, SFClanPoliticsTypes.ENEMY);
                this.aaa(fcb2.auz(), SFClanPoliticsTypes.ENEMY);
                this.abc(fcb2.auz(), -100);
                break;
            }
            case ALLIED: 
            case FRIEND: 
            case WARY: {
                if (bpm2 == null) {
                    bpm2 = new bpm();
                    bpm2.aac(SFClanPoliticsTypes.NEUTRAL);
                    bpm2.adl(-1.0);
                    this.mbq.put(fcb2.auz(), bpm2);
                }
                bpm3.aac(sFClanPoliticsTypes);
                bpm3.adl(this.MessageDelegator.kbz().getTimeInMillis());
                this.aaa(fcb2, sFClanPoliticsTypes);
                break;
            }
            case NEUTRAL: {
                if (bpm2 == null) {
                    this.mbr.remove(fcb2.auz());
                } else if (bpm2.ero() == SFClanPoliticsTypes.NEUTRAL) {
                    this.mbq.remove(fcb2.auz());
                    this.mbr.remove(fcb2.auz());
                } else {
                    bpm3.aac(SFClanPoliticsTypes.NEUTRAL);
                    bpm3.adl(this.MessageDelegator.kbz().getTimeInMillis());
                }
                this.aaa(fcb2, sFClanPoliticsTypes);
                break;
            }
            case WAR_EXPIRED: {
                Double d;
                Double d2;
                Object object;
                bpm bpm4 = (bpm)this.mbq.get(fcb2.auz());
                if (bpm4 == null) {
                    nhv.aav(5, "SFClanPoliticsManager", "handleClanPoliticsManagementSystemMessage() [War Expired] No entry for OtherClanGUID :" + String.valueOf(fcb2.auz()));
                    assert (false) : "Can not happen";
                    return;
                }
                assert (bpm4.maw == SFClanPoliticsTypes.ENEMY);
                if (bpm4.maw != SFClanPoliticsTypes.ENEMY) break;
                if (this.lje.efq().amp(fcb2.auz())) {
                    assert (false) : "Could not happen";
                    return;
                }
                bpm4.maw = SFClanPoliticsTypes.WARY;
                bpm4.azy = this.MessageDelegator.kbz().getTimeInMillis();
                bpm bpm5 = (bpm)this.mbr.get(fcb2.auz());
                if (bpm5 == null) {
                    assert (false);
                    object = new bpm();
                    ((bpm)object).maw = SFClanPoliticsTypes.WARY;
                    ((bpm)object).azy = this.MessageDelegator.kbz().getTimeInMillis();
                    this.mbr.put(fcb2.auz(), object);
                } else {
                    bpm5.maw = SFClanPoliticsTypes.WARY;
                    bpm5.azy = this.MessageDelegator.kbz().getTimeInMillis();
                }
                object = (String)this.mbx.remove(fcb2.auz());
                if (object != null) {
                    this.ake((String)object);
                }
                if ((d2 = (Double)this.mbs.remove(fcb2.auz())) != null) {
                    // empty if block
                }
                if ((d = (Double)this.mbt.remove(fcb2.auz())) != null) {
                    // empty if block
                }
                this.aaa(fcb2.auz(), SFClanPoliticsTypes.WAR_EXPIRED);
                this.aaa(fcb2, sFClanPoliticsTypes);
                break;
            }
            case PEACE_TREATY_OFFER: {
                if (this.mbt.containsKey(fcb2.auz())) {
                    this.mbt.remove(fcb2.auz());
                }
                this.mbt.put(fcb2.auz(), new Double(this.MessageDelegator.kbz().getTimeInMillis()));
                if (this.mbs.containsKey(fcb2.auz())) {
                    nhv.aav(0, "SFClanPoliticsManager", "handleClanPoliticsManagementSystemMessage() 2 clans happened to call peace treaty at the same time");
                    if (this.getGUID().getGUID() < fcb2.auz().getGUID()) {
                        this.mbt.remove(fcb2.auz());
                        bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                        bpm2.aac(SFClanPoliticsTypes.WARY);
                        bpm3.adl(this.MessageDelegator.kbz().getTimeInMillis());
                        bpm3.aac(SFClanPoliticsTypes.WARY);
                        fcb fcb3 = (fcb)this.MessageDelegator.aap(13840, this.getGUID(), fcb2.auz());
                        fcb3.cll(SFClanPoliticsTypes.WARY.ordinal());
                        this.MessageDelegator.abd(fcb3);
                        this.mbx.remove(fcb2.auz());
                    }
                    this.mbs.remove(fcb2.auz());
                }
                this.aaa(fcb2, sFClanPoliticsTypes);
                break;
            }
            case PEACE_TREATY_ACCEPT: {
                if (!this.mbs.containsKey(fcb2.auz())) break;
                this.mbs.remove(fcb2.auz());
                bpm2.adl(this.MessageDelegator.kbz().getTimeInMillis());
                bpm2.aac(SFClanPoliticsTypes.WARY);
                bpm bpm6 = new bpm();
                bpm6.adl(this.MessageDelegator.kbz().getTimeInMillis());
                bpm6.maw = SFClanPoliticsTypes.WARY;
                this.mbr.put(fcb2.auz(), bpm6);
                this.aaa(fcb2, SFClanPoliticsTypes.PEACE_TREATY_ACCEPT);
                if (this.mbx.containsKey(fcb2.auz())) {
                    String string = (String)this.mbx.get(fcb2.auz());
                    this.ake(string);
                    this.mbx.remove(fcb2.auz());
                }
                this.lje.efq().amn(fcb2.auz());
                this.aaa(fcb2.auz(), SFClanPoliticsTypes.PEACE_TREATY_ACCEPT);
                break;
            }
            case PEACE_TREATY_REJECT: {
                if (!this.mbs.containsKey(fcb2.auz())) break;
                this.mbs.remove(fcb2.auz());
                this.aaa(fcb2, sFClanPoliticsTypes);
                break;
            }
            case PEACE_TREATY_CANCEL: {
                if (!this.mbt.containsKey(fcb2.auz())) break;
                this.mbt.remove(fcb2.auz());
                this.aaa(fcb2, sFClanPoliticsTypes);
                break;
            }
            default: {
                nhv.aav(5, "SFClanPoliticsManager", "handleClanPoliticsManagementSystemMessage() UNKNOWN PoliticsType: " + String.valueOf((Object)sFClanPoliticsTypes));
                assert (false);
                break;
            }
        }
        this.esc();
    }

    private void aaa(fcd fcd2) {
        if (this.mch.containsKey(fcd2.auz())) {
            assert (false) : "War already initiated";
            return;
        }
        this.aab(fcd2);
        this.mch.put(fcd2.auz(), fcd2);
    }

    public void aal(bnv bnv2) {
        nmc nmc2;
        nmc nmc3;
        Object object;
        Comparable comparable;
        Object object2;
        if (!this.mch.isEmpty()) {
            for (Object object3 : this.mch.values()) {
                object2 = SFClanAccessLevelType.getValueByOrdinal(((fcd)object3).kvm());
                comparable = new nmc(((fcd)object3).awc());
                object = new nmc(((fcd)object3).kvn());
                nmc3 = new nmc(((SFClanAccessLevelType)((Object)object2)).toString());
                long l = this.MessageDelegator.kbz().getTimeInMillis() - ((fcd)object3).kvo();
                long l2 = ((fcd)object3).kvp() - l;
                nmc2 = this.aay(l2);
                this.lje.aaa(bnv2.ego(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_OTHERCLAN, new nlg[]{nmc3, object, comparable, nmc2});
            }
        }
        if (!this.mcg.isEmpty()) {
            for (Object object3 : this.mcg.values()) {
                object2 = (fbz)((nlc)object3).bszv;
                comparable = (Long)((nlc)object3).bszw;
                object = (bnv)((nlc)object3).bszx;
                nmc3 = new nmc(((fbz)object2).awc());
                nmc nmc4 = new nmc(Integer.toString(this.lje.een()));
                nmc nmc5 = new nmc(Integer.toString(this.lje.eff()));
                nmc nmc6 = new nmc(Integer.toString(this.lje.efg()));
                nmc nmc7 = new nmc(Integer.toString(this.lje.efh()));
                nmc2 = new nmc(Integer.toString(this.lje.eey().eic()));
                nmc nmc8 = ((bnv)object).egw();
                nmc nmc9 = ((bnv)object).egp().getAccessLevelNameUtterance();
                long l = this.MessageDelegator.kbz().getTimeInMillis() - (Long)comparable;
                long l3 = 600000L - l;
                nmc nmc10 = this.aay(l3);
                this.lje.aaa(bnv2.ego(), SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_THISCLAN, nmc9, nmc8, nmc3, nmc4, nmc5, nmc6, nmc7, nmc2, nmc10);
            }
        }
    }

    private void aaa(fch fch2) {
        SFGUID sFGUID = fch2.dqd;
        SFClanOperationsResult sFClanOperationsResult = this.aoa(sFGUID);
        if (!sFClanOperationsResult.isSuccessFull()) {
            this.aaa(fch2, sFClanOperationsResult);
            return;
        }
        boolean bl = fch2.agqw;
        int n = fch2.aboi;
        TreeMap treeMap = null;
        boolean bl2 = n == Filters$PoliticFilters.PEACE_TREATIES.ordinal();
        int n2 = 0;
        treeMap = bl ? (bl2 ? this.mbs : this.mbq) : (bl2 ? this.mbt : this.mbr);
        SFGUID[] sFGUIDArray = null;
        int[] nArray = null;
        int[] nArray2 = null;
        int[] nArray3 = null;
        fci fci2 = (fci)this.MessageDelegator.aap(13844, this.getGUID(), fch2.aej());
        if (treeMap.size() != 0) {
            SFGUID[] sFGUIDArray2 = new SFGUID[treeMap.size()];
            int[] nArray4 = new int[treeMap.size()];
            int[] nArray5 = new int[treeMap.size()];
            int[] nArray6 = new int[treeMap.size()];
            for (Object k : treeMap.keySet()) {
                bpm bpm2;
                SFGUID sFGUID2 = (SFGUID)k;
                if (bl2) {
                    sFGUIDArray2[n2] = sFGUID2;
                    nArray4[n2] = SFClanPoliticsTypes.ENEMY.ordinal();
                    nArray5[n2] = SFClanPoliticsTypes.ENEMY.ordinal();
                    nArray6[n2] = bl ? 0 : 1;
                    ++n2;
                    continue;
                }
                bpm bpm3 = bpm2 = bl ? (bpm)this.mbq.get(sFGUID2) : (bpm)this.mbr.get(sFGUID2);
                if (bpm2.maw.ordinal() != n) continue;
                sFGUIDArray2[n2] = sFGUID2;
                nArray4[n2] = this.mbq.containsKey(sFGUID2) ? ((bpm)this.mbq.get((Object)sFGUID2)).maw.ordinal() : SFClanPoliticsTypes.NEUTRAL.ordinal();
                nArray5[n2] = this.mbr.containsKey(sFGUID2) ? ((bpm)this.mbr.get((Object)sFGUID2)).maw.ordinal() : SFClanPoliticsTypes.NEUTRAL.ordinal();
                if (bpm2.maw == SFClanPoliticsTypes.ENEMY) {
                    nArray6[n2] = this.mbs.containsKey(sFGUID2) ? 0 : (this.mbt.containsKey(sFGUID2) ? 1 : 2);
                }
                ++n2;
            }
            int n3 = fch2.afxe;
            if (n3 > n2 || n3 < 0) {
                n3 = 0;
            }
            int n4 = 0;
            n4 = fch2.afxf + n3 <= n2 ? fch2.afxf : fch2.afxf - (fch2.afxf - (n2 - n3));
            sFGUIDArray = new SFGUID[n4];
            nArray = new int[n4];
            nArray2 = new int[n4];
            nArray3 = new int[n4];
            try {
                System.arraycopy(nArray4, n3, nArray, 0, n4);
                System.arraycopy(nArray5, n3, nArray2, 0, n4);
                System.arraycopy(sFGUIDArray2, n3, sFGUIDArray, 0, n4);
                System.arraycopy(nArray6, n3, nArray3, 0, n4);
            }
            catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                nhv.aav(5, "SFClanPoliticsManager", "handleClanPoliticsRequestMessage() Out of Range StartFromIndex[" + n3 + "] Counter[" + n2 + "] ArraySize[" + n4 + "]");
                assert (false);
                sFGUIDArray = null;
                nArray = null;
                nArray2 = null;
                nArray3 = null;
            }
            double d = 8.64E7 - ((double)this.MessageDelegator.kbz().getTimeInMillis() - this.mbu);
            double d2 = 1200000.0 - ((double)this.MessageDelegator.kbz().getTimeInMillis() - this.mbv);
            if (d2 > 0.0 && d2 != -1200000.0) {
                fci2.agqy = d2;
            }
            if (d > 0.0 && this.mbu != -1.0) {
                fci2.agqz = d;
            }
        }
        fci2.agra = sFGUIDArray;
        fci2.agrb = nArray;
        fci2.agrc = nArray2;
        fci2.agrd = nArray3;
        fci2.aglz = SFClanOperationsResult.OPERATION_SUCCESSFULL.ordinal();
        fci2.agqx = n2;
        this.MessageDelegator.aab(fch2, fci2);
        this.MessageDelegator.abd(fci2);
    }

    private void aaa(fce fce2) {
        Object object;
        if (this.mbq.isEmpty()) {
            fcf fcf2 = (fcf)this.MessageDelegator.aap(13930, this.getGUID(), fce2.aej());
            this.MessageDelegator.aab(fce2, fcf2);
            this.MessageDelegator.abd(fcf2);
            return;
        }
        boolean bl = fce2.aghw != null && fce2.aghw.length > 0;
        boolean bl2 = fce2.agqs != null && fce2.agqs.length > 0;
        ArrayList arrayList = ner.dwb(0);
        if (bl2) {
            for (int i = 0; i < fce2.agqs.length; ++i) {
                arrayList.add(fce2.agqs[i]);
            }
        }
        ArrayList arrayList2 = ner.dwb(0);
        if (bl) {
            for (int i = 0; i < fce2.aghw.length; ++i) {
                arrayList2.add(fce2.aghw[i]);
            }
        }
        ArrayList arrayList3 = ner.rzj();
        for (Map.Entry entry : this.mbq.entrySet()) {
            object = (bpm)entry.getValue();
            if (bl2 && !arrayList.contains(object.maw.ordinal()) || bl && !arrayList2.contains(entry.getKey())) continue;
            arrayList3.add(new nhz((SFGUID)entry.getKey(), object));
        }
        int n = arrayList3.size();
        if (n == 0) {
            object = (fcf)this.MessageDelegator.aap(13930, this.getGUID(), fce2.aej());
            this.MessageDelegator.aab(fce2, (SFMessageBase)object);
            this.MessageDelegator.abd((SFMessageBase)object);
            return;
        }
        if (!bl && !fce2.agqt) {
            List list;
            int n2;
            block14: {
                int n3 = fce2.afxe;
                if (n3 > n || n3 < 0) {
                    n3 = 0;
                }
                n2 = 0;
                n2 = fce2.afxf + n3 <= n ? fce2.afxf : fce2.afxf - (fce2.afxf - (n - n3));
                list = ner.rzj();
                try {
                    list = arrayList3.subList(n3, n2);
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    nhv.aav(5, "SFClanPoliticsManager", "handleClanPoliticsRelationsRequestMessage() Out of Range StartFromIndex[" + n3 + "] Counter[" + n + "] ArraySize[" + n2 + "]");
                    if (mcj) break block14;
                    throw new AssertionError();
                }
            }
            SFGUID[] sFGUIDArray = new SFGUID[n2];
            int[] nArray = new int[n2];
            int n4 = 0;
            for (nhz nhz2 : list) {
                sFGUIDArray[n4] = (SFGUID)nhz2.bszv;
                nArray[n4] = ((bpm)nhz2.bszw).maw.ordinal();
                ++n4;
            }
            fcf fcf3 = (fcf)this.MessageDelegator.aap(13930, this.getGUID(), fce2.aej());
            this.MessageDelegator.aab(fce2, fcf3);
            fcf3.aghw = sFGUIDArray;
            fcf3.agqs = nArray;
            fcf3.agqv = list.size();
            this.MessageDelegator.abd(fcf3);
            return;
        }
        if (fce2.afxe != -1 || fce2.afxf != 0) {
            nhv.aav(5, "SFClanPoliticsManager", "handleClanPoliticsRelationsRequestMessage() Searching for specific clans does not needs paging");
            object = (fcf)this.MessageDelegator.aap(13930, this.getGUID(), fce2.aej());
            this.MessageDelegator.aab(fce2, (SFMessageBase)object);
            this.MessageDelegator.abd((SFMessageBase)object);
            return;
        }
        object = new SFGUID[arrayList3.size()];
        int[] nArray = new int[arrayList3.size()];
        int n5 = 0;
        for (nhz nhz3 : arrayList3) {
            object[n5] = (SFGUID)nhz3.bszv;
            nArray[n5] = ((bpm)nhz3.bszw).maw.ordinal();
            ++n5;
        }
        fcf fcf4 = (fcf)this.MessageDelegator.aap(13930, this.getGUID(), fce2.aej());
        this.MessageDelegator.aab(fce2, fcf4);
        fcf4.aghw = object;
        fcf4.agqs = nArray;
        fcf4.agqv = ((SFGUID[])object).length;
        this.MessageDelegator.abd(fcf4);
    }

    private void aaa(fbr fbr2) {
        int n;
        SFGUID sFGUID = fbr2.aglw;
        SFClanOperationsResult sFClanOperationsResult = this.aoa(sFGUID);
        if (!sFClanOperationsResult.isSuccessFull()) {
            this.aaa(fbr2, sFClanOperationsResult, null, null, 0);
            return;
        }
        SFGUID[] sFGUIDArray = this.ert();
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.aaa(fbr2, SFClanOperationsResult.OPERATION_SUCCESSFULL, null, null, 0);
            return;
        }
        int n2 = fbr2.afxe;
        if (n2 > sFGUIDArray.length || n2 < 0) {
            n2 = 0;
        }
        int n3 = 0;
        n3 = 20 + n2 <= sFGUIDArray.length ? 20 : 20 - (20 - (sFGUIDArray.length - n2));
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (n = n2; n < n3; ++n) {
            SFGUID sFGUID2 = sFGUIDArray[n];
            if (this.mbs.containsKey(sFGUID2)) {
                arrayList.add(sFGUID2);
                arrayList2.add(Boolean.TRUE);
                continue;
            }
            if (!this.mbt.containsKey(sFGUID2)) continue;
            arrayList.add(sFGUID2);
            arrayList2.add(Boolean.FALSE);
        }
        n = this.mbs.size() + this.mbt.size();
        this.aaa(fbr2, SFClanOperationsResult.OPERATION_SUCCESSFULL, arrayList, arrayList2, n);
    }

    private SFGUID[] ert() {
        if (this.mbq.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (SFGUID sFGUID : this.mbq.keySet()) {
            bpm bpm2 = (bpm)this.mbq.get(sFGUID);
            if (bpm2.maw != SFClanPoliticsTypes.ENEMY) continue;
            arrayList.add(sFGUID);
        }
        return arrayList.toArray(new SFGUID[arrayList.size()]);
    }

    private void aaa(fbr fbr2, SFClanOperationsResult sFClanOperationsResult, List list, List list2, int n) {
        fbs fbs2 = (fbs)this.MessageDelegator.aap(13870, this.lje.getGUID(), fbr2.aej());
        boolean[] blArray = null;
        if (list != null) {
            blArray = new boolean[list2.size()];
            for (int i = 0; i < list2.size(); ++i) {
                blArray[i] = (Boolean)list2.get(i);
            }
            fbs2.aghw = list.toArray(new SFGUID[list.size()]);
        } else {
            fbs2.aghw = null;
        }
        fbs2.agqd = blArray;
        fbs2.agn = sFClanOperationsResult.ordinal();
        fbs2.agqc = n;
        this.MessageDelegator.aab(fbr2, fbs2);
        this.MessageDelegator.abd(fbs2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFClanPoliticsTypes sFClanPoliticsTypes) {
        gti gti2 = (gti)this.MessageDelegator.aap(3587, this.getGUID(), net.bpgk);
        gti2.ajvi = this.lje.getGUID();
        gti2.ajvj = sFGUID;
        gti2.ajvk = sFGUID2;
        gti2.agqj = sFClanPoliticsTypes.ordinal();
        this.MessageDelegator.abd(gti2);
    }

    private void aaa(SFGUID sFGUID, SFClanPoliticsTypes sFClanPoliticsTypes) {
        this.lje.efc().aaa(sFGUID, sFClanPoliticsTypes);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, boolean bl) {
        this.abc(sFGUID, this.dah);
        this.mbz.put(this.dah, new nhz(sFGUID2, bl));
        ++this.dah;
    }

    private void aav(SFGUID sFGUID, SFGUID sFGUID2) {
        this.abc(sFGUID, this.dah);
        this.mca.put(this.dah, sFGUID2);
        ++this.dah;
    }

    private void aaw(SFGUID sFGUID, SFGUID sFGUID2) {
        this.abc(sFGUID, this.dah);
        this.mcc.put(this.dah, sFGUID2);
        ++this.dah;
    }

    private void aax(SFGUID sFGUID, SFGUID sFGUID2) {
        this.abc(sFGUID, this.dah);
        this.mcd.put(this.dah, sFGUID2);
        ++this.dah;
    }

    private void aay(SFGUID sFGUID, SFGUID sFGUID2) {
        this.abc(sFGUID, this.dah);
        this.mcb.put(this.dah, sFGUID2);
        ++this.dah;
    }

    private void aod(SFGUID sFGUID) {
        this.abc(sFGUID, this.dah);
        this.mce.add(this.dah);
        ++this.dah;
    }

    private void abc(SFGUID sFGUID, int n) {
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), sFGUID);
        fag2.blt(n);
        this.MessageDelegator.abd(fag2);
    }

    private void aaa(fcb fcb2, SFClanPoliticsTypes sFClanPoliticsTypes) {
        Enum enum_;
        if (!SFClanAccessLevelType.isValidOrdinal(fcb2.kvm())) {
            fcb2.clp(SFClanAccessLevelType.NoMember.ordinal());
        }
        nmc nmc2 = new nmc(fcb2.awc());
        nmc nmc3 = new nmc(Integer.toString(fcb2.kvl()));
        nmc nmc4 = new nmc(Integer.toString(fcb2.eff()));
        nmc nmc5 = new nmc(Integer.toString(fcb2.efg()));
        nmc nmc6 = new nmc(Integer.toString(fcb2.kvj()));
        nmc nmc7 = new nmc(Integer.toString(fcb2.kvk()));
        nmc nmc8 = new nmc("");
        nmc nmc9 = new nmc("");
        if (fcb2.kvm() != -1 && fcb2.kvn() != null) {
            enum_ = SFClanAccessLevelType.getValueByOrdinal(fcb2.kvm());
            nmc8 = new nmc(fcb2.kvn());
            nmc9 = new nmc(((SFClanAccessLevelType)enum_).toString());
        }
        switch (sFClanPoliticsTypes) {
            case ALLIED: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_OTHERCLAN;
                break;
            }
            case ENEMY: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_OTHERCLAN;
                break;
            }
            case FRIEND: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_OTHERCLAN;
                break;
            }
            case NEUTRAL: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_OTHERCLAN;
                break;
            }
            case WARY: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_OFFER: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_ACCEPT: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_CANCEL: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED_OTHERCLAN;
                break;
            }
            case PEACE_TREATY_REJECT: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED_OTHERCLAN;
                break;
            }
            case WAR_EXPIRED: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_WAR_EXPIRED;
                this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_WAR_EXPIRED, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
                return;
            }
            default: {
                enum_ = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_OTHERCLAN;
                assert (false);
                break;
            }
        }
        this.lje.aad((SFChatConstants$ChatNotificationType)enum_, nmc9, nmc8, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
    }

    private void aab(fcd fcd2) {
        if (!SFClanAccessLevelType.isValidOrdinal(fcd2.kvm())) {
            fcd2.clp(SFClanAccessLevelType.NoMember.ordinal());
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(fcd2.kvm());
        nmc nmc2 = new nmc(fcd2.awc());
        nmc nmc3 = new nmc(fcd2.kvn());
        nmc nmc4 = new nmc(sFClanAccessLevelType.toString());
        long l = this.MessageDelegator.kbz().getTimeInMillis() - fcd2.kvo();
        long l2 = fcd2.kvp() - l;
        nmc nmc5 = this.aay(l2);
        this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_OTHERCLAN, nmc4, nmc3, nmc2, nmc5);
    }

    private void aab(fah fah2) {
        if (fah2.hqo() == -101) {
            this.aac(fah2);
            return;
        }
        if (fah2.hqo() == -100) {
            this.aad(fah2);
            return;
        }
        nmc nmc2 = new nmc(fah2.awc());
        nmc nmc3 = new nmc(Integer.toString(fah2.kus()));
        nmc nmc4 = new nmc(Integer.toString(fah2.eff()));
        nmc nmc5 = new nmc(Integer.toString(fah2.efg()));
        nmc nmc6 = new nmc(Integer.toString(fah2.efh()));
        nmc nmc7 = new nmc(Integer.toString(fah2.kut()));
        nhz nhz2 = (nhz)this.mbz.remove(fah2.hqo());
        if (nhz2 != null) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType;
            nmc nmc8;
            nmc nmc9;
            SFGUID sFGUID = (SFGUID)nhz2.bszv;
            bnv bnv2 = this.lje.aks(sFGUID);
            if (bnv2 != null) {
                nmc9 = new nmc(bnv2.egt());
                nmc8 = new nmc(bnv2.egp().toString());
            } else {
                nmc9 = new nmc("Unknown Name");
                nmc8 = new nmc("Unknown Rank");
            }
            bpm bpm2 = (bpm)this.mbq.get(fah2.auz());
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2 = null;
            if (bpm2 != null) {
                switch (bpm2.ero()) {
                    case ALLIED: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ALLIED_GLOBAL;
                        break;
                    }
                    case ENEMY: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_ENEMY_GLOBAL;
                        break;
                    }
                    case FRIEND: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_FRIENDLY_GLOBAL;
                        break;
                    }
                    case WARY: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WARY_GLOBAL;
                        break;
                    }
                    case PEACE_TREATY_OFFER: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED;
                        break;
                    }
                    default: {
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL;
                        sFChatConstants$ChatNotificationType2 = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL_GLOBAL;
                        break;
                    }
                }
            } else {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_NEUTRAL;
            }
            this.lje.aad(sFChatConstants$ChatNotificationType, nmc8, nmc9, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
            if (sFChatConstants$ChatNotificationType2 != null) {
                nmc nmc10 = new nmc(this.lje.awc());
                this.lje.aae(sFChatConstants$ChatNotificationType2, nmc10, nmc2);
                if (((Boolean)nhz2.bszw).booleanValue()) {
                    nmc nmc11 = this.aay(600000L);
                    this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_WAR_WAIT_THISCLAN, nmc8, nmc9, new nmc(fah2.awc()), nmc11);
                    this.aaa(fah2.auz(), bnv2);
                }
            }
            return;
        }
        SFGUID sFGUID = (SFGUID)this.mca.remove(fah2.hqo());
        if (sFGUID != null) {
            nmc nmc12;
            nmc nmc13;
            bnv bnv3 = this.lje.aks(sFGUID);
            if (bnv3 != null) {
                nmc13 = new nmc(bnv3.egt());
                nmc12 = new nmc(bnv3.egp().toString());
            } else {
                nmc13 = new nmc("Unknown Name");
                nmc12 = new nmc("Unknown Rank");
            }
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_OFFERED, nmc12, nmc13, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
            return;
        }
        sFGUID = (SFGUID)this.mcb.remove(fah2.hqo());
        if (sFGUID != null) {
            nmc nmc14;
            nmc nmc15;
            bnv bnv4 = this.lje.aks(sFGUID);
            if (bnv4 != null) {
                nmc15 = new nmc(bnv4.egt());
                nmc14 = new nmc(bnv4.egp().toString());
            } else {
                nmc15 = new nmc("Unknown Name");
                nmc14 = new nmc("Unknown Rank");
            }
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED, nmc14, nmc15, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
            this.lje.aae(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_ACCEPTED_GLOBAL, new nmc(this.lje.awc()), nmc2);
            return;
        }
        sFGUID = (SFGUID)this.mcc.remove(fah2.hqo());
        if (sFGUID != null) {
            nmc nmc16;
            nmc nmc17;
            bnv bnv5 = this.lje.aks(sFGUID);
            if (bnv5 != null) {
                nmc17 = new nmc(bnv5.egt());
                nmc16 = new nmc(bnv5.egp().toString());
            } else {
                nmc17 = new nmc("Unknown Name");
                nmc16 = new nmc("Unknown Rank");
            }
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_CANCELLED, nmc16, nmc17, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
            return;
        }
        sFGUID = (SFGUID)this.mcd.remove(fah2.hqo());
        if (sFGUID != null) {
            nmc nmc18;
            nmc nmc19;
            bnv bnv6 = this.lje.aks(sFGUID);
            if (bnv6 != null) {
                nmc19 = new nmc(bnv6.egt());
                nmc18 = new nmc(bnv6.egp().toString());
            } else {
                nmc19 = new nmc("Unknown Name");
                nmc18 = new nmc("Unknown Rank");
            }
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_CHANGE_AFFILIATION_PEACE_TREATY_REJECTED, nmc18, nmc19, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
            return;
        }
        boolean bl = this.mce.remove((Object)fah2.hqo());
        if (bl) {
            this.lje.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_POLITICS_WAR_EXPIRED, nmc2, nmc3, nmc4, nmc5, nmc6, nmc7);
            return;
        }
    }

    private void aac(fah fah2) {
        boolean bl;
        SFGUID sFGUID = fah2.auz();
        fbz fbz2 = (fbz)this.mci.remove(sFGUID);
        if (fbz2 == null) {
            return;
        }
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.values()[fbz2.kvg()];
        SFRaceAlliance sFRaceAlliance = this.lje.bbc();
        boolean bl2 = this.lje.isLawful();
        SFRaceAlliance sFRaceAlliance2 = SFRaceAlliance.getRaceAllianceFromOrdinal(fah2.ktn());
        boolean bl3 = SFDarkfallAlignmentRules.aaa(sFClanPoliticsTypes, sFRaceAlliance, sFRaceAlliance2, bl2, bl = fah2.isLawful());
        if (!bl3) {
            this.aaa(fbz2, SFClanOperationsResult.LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH);
            return;
        }
        this.aab(fbz2);
    }

    public void aoe(SFGUID sFGUID) {
        this.mby = sFGUID;
    }

    public boolean aof(SFGUID sFGUID) {
        if (this.mby == null) {
            return false;
        }
        return this.mby.equals(sFGUID);
    }

    public void eru() {
        this.mby = null;
    }

    public SFGUID erv() {
        return this.mby;
    }

    public void aog(SFGUID sFGUID) {
        this.mby = sFGUID;
    }

    public double erw() {
        return this.mbv;
    }

    public void adm(double d) {
        this.mbv = d;
    }

    public double erx() {
        return this.mbu;
    }

    public void adn(double d) {
        this.mbu = d;
    }

    public TreeMap ery() {
        return this.mbr;
    }

    public Map erz() {
        return this.mbt;
    }

    public TreeMap esa() {
        return this.mbq;
    }

    public Map esb() {
        return this.mbs;
    }

    private void esc() {
        int n = 0;
        for (bpm bpm2 : this.mbr.values()) {
            assert (bpm2 != null);
            n += bpm2.ero().getScore();
        }
        this.lje.ava(n);
    }

    private void esd() {
        int n = 0;
        for (bpm bpm2 : this.mbq.values()) {
            assert (bpm2 != null);
            n += bpm2.ero().getScore();
        }
        this.lje.avb(n);
    }

    public SFGUID efp() {
        return this.fid;
    }

    public void akz(SFGUID sFGUID) {
        this.fid = sFGUID;
    }

    public void aaa(bnv bnv2) {
        if (bnv2.bla() && bnv2.axt() > 0) {
            this.aan(bnv2);
        }
    }

    public void aab(bnv bnv2) {
        if (bnv2.bla() && bnv2.axt() > 0) {
            this.aam(bnv2);
        }
    }

    public void aae(bnv bnv2) {
        if (bnv2.bla() && bnv2.axt() > 0) {
            this.aan(bnv2);
        }
    }

    private void ese() {
        if (this.mbq.isEmpty()) {
            return;
        }
        for (Map.Entry entry : this.mbq.entrySet()) {
            if (((bpm)entry.getValue()).maw == null || !((bpm)entry.getValue()).maw.equals((Object)SFClanPoliticsTypes.ALLIED) && !((bpm)entry.getValue()).maw.equals((Object)SFClanPoliticsTypes.ENEMY)) continue;
            this.abc((SFGUID)entry.getKey(), -100);
        }
    }

    private void aad(fah fah2) {
        if (fah2.auz() == null) {
            nhv.aav(5, "SFClanPoliticsManager", "handleClanNameResponse() ClanGUID == null");
            return;
        }
        if (fah2.awc() == null) {
            nhv.aav(5, "SFClanPoliticsManager", "handleClanNameResponse() Clan Name == null");
            return;
        }
        if (fah2.awc().isEmpty()) {
            nhv.aav(5, "SFClanPoliticsManager", "handleClanNameResponse() Clan Name is empty");
            return;
        }
        bpm bpm2 = (bpm)this.mbq.get(fah2.auz());
        if (bpm2 == null) {
            nhv.aav(5, "SFClanPoliticsManager", "handleClanNameResponse() Could not find key for this: " + fah2.awc());
            return;
        }
        if (bpm2.maw == SFClanPoliticsTypes.ALLIED) {
            if (this.mbw.containsKey(fah2.auz())) {
                assert (false);
            } else {
                this.mbw.put(fah2.auz(), fah2.awc());
                this.akd(fah2.awc());
            }
        } else if (bpm2.maw == SFClanPoliticsTypes.ENEMY) {
            if (this.mbx.containsKey(fah2.auz())) {
                assert (false);
            } else {
                this.mbx.put(fah2.auz(), fah2.awc());
                this.akf(fah2.awc());
            }
        }
    }

    private void aam(bnv bnv2) {
        SFGUID sFGUID = new SFGUID(bnv2.axt(), net.bpbo.getObjectSpaceGUID(), net.bpbo.getObjectGUID());
        ezl ezl2 = (ezl)this.MessageDelegator.aap(13906, this.getGUID(), sFGUID);
        ezl2.aghv = null;
        ezl2.afnn = 5;
        this.MessageDelegator.abd(ezl2);
    }

    private void aan(bnv bnv2) {
        ezl ezl2;
        SFGUID sFGUID;
        int n;
        int n2;
        Iterator iterator;
        if (this.mbq.isEmpty()) {
            return;
        }
        String[] stringArray = null;
        if (!this.mbx.isEmpty()) {
            iterator = this.mbx.values().iterator();
            n2 = 0;
            do {
                n = n2 + 100 < this.mbx.size() ? 100 : this.mbx.size() - n2;
                n2 += n;
                stringArray = new String[n];
                assert (iterator.hasNext());
                for (int i = 0; i < n; ++i) {
                    stringArray[i] = (String)iterator.next();
                }
                sFGUID = new SFGUID(bnv2.axt(), net.bpbo.getObjectSpaceGUID(), net.bpbo.getObjectGUID());
                ezl2 = (ezl)this.MessageDelegator.aap(13906, this.getGUID(), sFGUID);
                ezl2.aghv = stringArray;
                ezl2.afnn = 1;
                this.MessageDelegator.abd(ezl2);
            } while (n2 < this.mbx.size());
        }
        if (!this.mbw.isEmpty()) {
            iterator = this.mbw.values().iterator();
            n2 = 0;
            do {
                n = n2 + 100 < this.mbw.size() ? 100 : this.mbw.size() - n2;
                n2 += n;
                stringArray = new String[n];
                assert (iterator.hasNext());
                for (int i = 0; i < n; ++i) {
                    stringArray[i] = (String)iterator.next();
                }
                sFGUID = new SFGUID(bnv2.axt(), net.bpbo.getObjectSpaceGUID(), net.bpbo.getObjectGUID());
                ezl2 = (ezl)this.MessageDelegator.aap(13906, this.getGUID(), sFGUID);
                ezl2.aghv = stringArray;
                ezl2.afnn = 3;
                this.MessageDelegator.abd(ezl2);
            } while (n2 < this.mbw.size());
        }
    }

    private void akc(String string) {
        String[] stringArray = new String[]{string};
        ezl ezl2 = (ezl)this.MessageDelegator.aap(13906, this.getGUID(), net.bpbo);
        ezl2.aghv = stringArray;
        ezl2.afnn = 4;
        this.lje.aam(ezl2);
    }

    private void akd(String string) {
        String[] stringArray = new String[]{string};
        ezl ezl2 = (ezl)this.MessageDelegator.aap(13906, this.getGUID(), net.bpbo);
        ezl2.aghv = stringArray;
        ezl2.afnn = 3;
        this.lje.aam(ezl2);
    }

    private void ake(String string) {
        String[] stringArray = new String[]{string};
        ezl ezl2 = (ezl)this.MessageDelegator.aap(13906, this.getGUID(), net.bpbo);
        ezl2.aghv = stringArray;
        ezl2.afnn = 2;
        this.lje.aam(ezl2);
    }

    private void akf(String string) {
        String[] stringArray = new String[]{string};
        ezl ezl2 = (ezl)this.MessageDelegator.aap(13906, this.getGUID(), net.bpbo);
        ezl2.aghv = stringArray;
        ezl2.afnn = 1;
        this.lje.aam(ezl2);
    }

    public void ehj() {
        fcg fcg2;
        for (SFGUID sFGUID : this.mbq.keySet()) {
            fcg2 = (fcg)this.MessageDelegator.aap(13922, this.getGUID(), sFGUID);
            fcg2.esz = this.lje.getGUID();
            this.MessageDelegator.abd(fcg2);
        }
        for (SFGUID sFGUID : this.mbr.keySet()) {
            fcg2 = (fcg)this.MessageDelegator.aap(13922, this.getGUID(), sFGUID);
            fcg2.esz = this.lje.getGUID();
            this.MessageDelegator.abd(fcg2);
        }
        for (SFGUID sFGUID : this.mbs.keySet()) {
            if (this.mbq.containsKey(sFGUID) || this.mbr.containsKey(sFGUID)) continue;
            fcg2 = (fcg)this.MessageDelegator.aap(13922, this.getGUID(), sFGUID);
            fcg2.esz = this.lje.getGUID();
            this.MessageDelegator.abd(fcg2);
        }
        for (SFGUID sFGUID : this.mbt.keySet()) {
            if (this.mbq.containsKey(sFGUID) || this.mbr.containsKey(sFGUID) || this.mbs.containsKey(sFGUID)) continue;
            fcg2 = (fcg)this.MessageDelegator.aap(13922, this.getGUID(), sFGUID);
            fcg2.esz = this.lje.getGUID();
            this.MessageDelegator.abd(fcg2);
        }
    }

    private void aaa(fcg fcg2) {
        String string;
        this.mbq.remove(fcg2.esz);
        this.mbr.remove(fcg2.esz);
        String string2 = (String)this.mbw.remove(fcg2.esz);
        if (string2 != null) {
            this.akc(string2);
        }
        if ((string = (String)this.mbx.remove(fcg2.esz)) != null) {
            this.ake(string);
        }
        this.mbs.remove(fcg2.esz);
        this.mbt.remove(fcg2.esz);
    }

    private nmc aay(long l) {
        long l2 = TimeUnit.MILLISECONDS.toMinutes(l);
        long l3 = TimeUnit.MILLISECONDS.toSeconds(l);
        long l4 = l3 - TimeUnit.MINUTES.toSeconds(l2);
        String string = String.format("%d min, %d sec", l2, l4);
        return new nmc(string);
    }

    private void esf() {
        for (Map.Entry entry : this.mbq.entrySet()) {
            Double d;
            Double d2;
            Object object;
            bpm bpm2 = (bpm)entry.getValue();
            if (bpm2.maw != SFClanPoliticsTypes.ENEMY) continue;
            SFGUID sFGUID = (SFGUID)entry.getKey();
            if (this.lje.getGUID().getGUID() <= sFGUID.getGUID()) continue;
            long l = (long)bpm2.azy;
            if (this.lje.efq().amp(sFGUID) || this.MessageDelegator.kbz().getTimeInMillis() < l + 604800000L) continue;
            this.mbv = this.MessageDelegator.kbz().getTimeInMillis();
            bpm2.maw = SFClanPoliticsTypes.WARY;
            bpm2.azy = this.MessageDelegator.kbz().getTimeInMillis();
            bpm bpm3 = (bpm)this.mbr.get(sFGUID);
            if (bpm3 == null) {
                assert (false);
                object = new bpm();
                ((bpm)object).maw = SFClanPoliticsTypes.WARY;
                ((bpm)object).azy = this.MessageDelegator.kbz().getTimeInMillis();
                this.mbr.put(sFGUID, object);
            } else {
                bpm3.maw = SFClanPoliticsTypes.WARY;
                bpm3.azy = this.MessageDelegator.kbz().getTimeInMillis();
            }
            object = (String)this.mbx.remove(sFGUID);
            if (object != null) {
                this.ake((String)object);
            }
            if ((d2 = (Double)this.mbs.remove(sFGUID)) != null) {
                // empty if block
            }
            if ((d = (Double)this.mbt.remove(sFGUID)) != null) {
                // empty if block
            }
            this.aod(sFGUID);
            this.aaa(sFGUID, SFClanPoliticsTypes.WAR_EXPIRED);
            this.aaa(sFGUID, net.boys, SFClanPoliticsTypes.WAR_EXPIRED);
            this.aaa(SFClanPoliticsTypes.WAR_EXPIRED, sFGUID, null);
        }
    }
}

