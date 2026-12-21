// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bnu
extends cgf
implements cgj {
    private Map ljg = ner.rzk();
    private Map ljh = ner.rzk();
    private Map lji = ner.rzk();
    private SFGameTime CurrentTime = null;
    private Map ljj = ner.rzk();
    private Map ljk = ner.rzk();
    private static final int ljl = 3;
    private Map ljm = ner.rzk();
    private int ljn = 0;
    private final Set cmwu = ner.rzl();
    private final Set cmwv = ner.rzl();
    private boolean cmww = false;
    private double cmwx = 0.0;
    private static final double cmwy = 300.0;
    private static final int cmwz = 321927;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        if (!this.cmww && sFGameTime.TotalTime >= this.cmwx && (SFDarkfallConfig.sai() || SFDarkfallConfig.sah())) {
            this.cmwx = sFGameTime.TotalTime + 300.0;
            this.wsl();
        }
        this.wsm();
    }

    private void wsl() {
        if (SFDarkfallConfig.sah()) {
            this.cmww = true;
            return;
        }
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(321927);
        mam2.blh("SELECT ClanGUID FROM clan_guid_tombstones WHERE GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 260 && ((man)sFMiddlewareMessage).qqw() == 321927) {
            this.aaw(((man)sFMiddlewareMessage).qrc());
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    private void aaw(noo noo2) {
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFClanManager", "handleLoadTombstonesResult() could not read clan_guid_tombstones (error code " + (noo2 != null ? noo2.lrj() : -1) + ") -- clan creation stays DISABLED on this node until it loads, retrying every 300 s. Table not provisioned? The DDL is in the #321 MR.");
            return;
        }
        if (this.cmww) {
            return;
        }
        nga nga2 = this.MessageDelegator.kbw().kcg();
        int n = 0;
        nop[] nopArray = noo2.sql();
        if (nopArray != null) {
            for (nop nop2 : nopArray) {
                long l;
                noj[] nojArray = nop2.sqn();
                if (nojArray == null || nojArray.length < 1 || (l = bnu.aam(nojArray[0])) == 0L) continue;
                SFGUID sFGUID = SFGUID.fromLong(l);
                this.cmwu.add(sFGUID);
                if (!sFGUID.equalsObjectSpace(this.getGUID())) continue;
                nga2.azw(sFGUID);
                ++n;
            }
        }
        this.cmww = true;
        nhv.aav(3, "SFClanManager", "handleLoadTombstonesResult() " + this.cmwu.size() + " deleted clan GUID(s) loaded, " + n + " of them in this object space reserved -- clan creation enabled");
    }

    private static long aam(noj noj2) {
        if (noj2 instanceof non) {
            return ((non)noj2).sqj();
        }
        if (noj2 instanceof nom) {
            return ((nom)noj2).getValue();
        }
        if (noj2 instanceof noq) {
            try {
                return Long.parseLong(((noq)noj2).exk().trim());
            }
            catch (RuntimeException runtimeException) {
                return 0L;
            }
        }
        return 0L;
    }

    private void wsm() {
        if (this.cmwv.isEmpty()) {
            return;
        }
        nga nga2 = this.MessageDelegator.kbw().kcg();
        Iterator iterator = this.cmwv.iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            if (nga2.blo(sFGUID)) continue;
            nga2.azw(sFGUID);
            iterator.remove();
        }
    }

    private SFGUID wsn() {
        for (int i = 0; i < 10000; ++i) {
            SFGUID sFGUID = this.MessageDelegator.kbv();
            if (sFGUID == null) {
                return null;
            }
            if (this.cmwu.contains(sFGUID)) continue;
            return sFGUID;
        }
        return null;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13831: {
                this.aaa((ezo)sFMessageBase);
                break;
            }
            case 5636: {
                break;
            }
            case 13828: {
                this.aaa((ezv)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13841: {
                this.aaa((fcn)sFMessageBase);
                break;
            }
            case 21509: {
                this.aaa((epq)sFMessageBase);
                break;
            }
            case 13896: {
                this.aaa((ezr)sFMessageBase);
                break;
            }
            case 13908: {
                this.aaa((fcz)sFMessageBase);
                break;
            }
            case 13910: {
                this.aaa((fdb)sFMessageBase);
                break;
            }
            case 13912: {
                this.aaa((fdd)sFMessageBase);
                break;
            }
            case 19989: {
                this.aaa((fhj)sFMessageBase);
                break;
            }
            case 13931: {
                this.aaa((fbj)sFMessageBase);
                break;
            }
            case 13943: {
                this.aaa((fbl)sFMessageBase);
                break;
            }
            case 7190: {
                this.aaa((ghm)sFMessageBase);
                break;
            }
            case 7179: {
                this.aaa((ghb)sFMessageBase);
                break;
            }
            case 13933: {
                this.aaa((ezi)sFMessageBase);
                break;
            }
            case 7219: {
                this.aaa((ghg)sFMessageBase);
                break;
            }
            case 13935: {
                this.aaa((fap)sFMessageBase);
                break;
            }
            case 11113: {
                this.aaa((gvu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public Collection egn() {
        TreeSet treeSet = ner.rzu();
        treeSet.addAll(this.ljj.keySet());
        return treeSet;
    }

    public Collection ulf() {
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(this.ljj.values());
        return arrayList;
    }

    private void aaa(ezr ezr2) {
        bnl bnl2 = (bnl)this.ljj.get(ezr2.esz);
        if (bnl2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleClanCreatedOwnerUpdatedResponseMessage() : Clan for ClanGUID =" + String.valueOf(ezr2.esz) + " does not exist. Not triggering saving of clan.");
            return;
        }
        gja gja2 = (gja)this.MessageDelegator.aap(7193, this.getGUID(), bnl2.getGUID());
        gja2.ajep = true;
        this.MessageDelegator.abg(gja2);
        giu giu2 = (giu)this.MessageDelegator.aap(7185, this.getGUID(), net.tzr);
        giu2.ajes = false;
        giu2.dfe = bnl2.ees().getObjectSpaceGUID();
        giu2.ajet = false;
        this.MessageDelegator.abc(giu2);
    }

    public void aaa(ghb ghb2, SFGUID sFGUID) {
        ghc ghc2 = (ghc)this.MessageDelegator.aap(7180, this.getGUID(), ghb2.aej());
        ghc2.nhn = ghb2.nhn;
        ghc2.agf = sFGUID != null;
        ghc2.eer = sFGUID;
        ghc2.fid = ghb2.fid;
        this.MessageDelegator.abc(ghc2);
    }

    private void aaa(ghb ghb2) {
        if (!(ghb2.fus instanceof mbq)) {
            nhv.aav(5, "SFClanManager", "handlePersistenceManagerApplyDataRequestMessage: Invalid storable type " + String.valueOf(ghb2.fus));
            this.aaa(ghb2, null);
            return;
        }
        mbq mbq2 = (mbq)ghb2.fus;
        if (mbq2.esz == null) {
            nhv.aav(5, "SFClanManager", "handlePersistenceManagerApplyDataRequestMessage: ClanGUID is null in storable with guid " + String.valueOf(ghb2.fid));
            this.aaa(ghb2, null);
            return;
        }
        if (this.ljj.containsKey(mbq2.esz)) {
            nhv.aav(5, "SFClanManager", "handlePersistenceManagerApplyDataRequestMessage: Clan with GUID " + String.valueOf(mbq2.esz) + " already exists");
            this.aaa(ghb2, null);
            return;
        }
        bnl bnl2 = new bnl();
        bnl2.setGUID(mbq2.esz);
        bnl2.aaa(this);
        this.ljj.put(mbq2.esz, bnl2);
        this.MessageDelegator.aaa(bnl2);
        bnl2.receiveMessage(ghb2);
    }

    private void aaa(fcn fcn2) {
        assert (fcn2.auz() != null);
        bnl bnl2 = (bnl)this.ljj.get(fcn2.auz());
        if (bnl2 == null) {
            nhv.aav(5, "SFClanManager", "handleClanReleaseRequestMessage() Clan With GUID [" + String.valueOf(fcn2.auz()) + "] Doesn't Exist");
            fco fco2 = (fco)this.MessageDelegator.aap(13842, this.getGUID(), fcn2.aej());
            fco2.ahp(fcn2.auz());
            fco2.blt(1);
            this.MessageDelegator.abd(fco2);
            return;
        }
        if (bnl2.een() <= 1) {
            this.ljj.remove(fcn2.auz());
            this.MessageDelegator.aoi(fcn2.auz());
            fco fco3 = (fco)this.MessageDelegator.aap(13842, this.getGUID(), fcn2.aej());
            fco3.ahp(fcn2.auz());
            fco3.blt(0);
            this.MessageDelegator.abd(fco3);
        }
    }

    private void aaa(ezo ezo2) {
        assert (ezo2.kuh() != null);
        assert (ezo2.awc() != null);
        if (ezo2.kuh() == null || ezo2.awc() == null) {
            this.aaa(ezo2, 3);
            return;
        }
        if (!this.cmww) {
            nhv.aav(5, "SFClanManager", "handleClanCreateRequestMessage() refusing clan '" + ezo2.awc() + "': deleted clan GUIDs (clan_guid_tombstones) not loaded on this node");
            this.aaa(ezo2, 9);
            return;
        }
        if (this.ljg.containsKey(ezo2.kuh())) {
            this.aaa(ezo2, 1);
            return;
        }
        if (this.lji.containsValue(ezo2.awc().toLowerCase())) {
            this.aaa(ezo2, 4);
            return;
        }
        boolean bl = this.ajp(ezo2.awc());
        if (bl) {
            assert (false) : "There is already a clan with the name :" + ezo2.awc();
            this.aaa(ezo2, 4);
            return;
        }
        this.lji.put(ezo2.kuh(), ezo2.awc().toLowerCase());
        this.ljg.put(ezo2.kuh(), ezo2);
        if (ezo2.agmv) {
            ezu ezu2 = (ezu)this.MessageDelegator.aap(13827, this.getGUID(), ezo2.kuh());
            ezu2.awg(true);
            this.MessageDelegator.abd(ezu2);
        } else {
            ezv ezv2 = (ezv)this.MessageDelegator.aap(13828, ezo2.kuh(), this.getGUID());
            ezv2.ahp(null);
            ezv2.acy(null);
            this.receiveMessage(ezv2);
        }
    }

    private boolean ajp(String string) {
        for (bnl bnl2 : this.ljj.values()) {
            String string2 = bnl2.awc();
            if (!string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private void aaa(ezo ezo2, int n) {
        ezp ezp2 = (ezp)this.MessageDelegator.aap(13832, this.getGUID(), ezo2.aej());
        this.MessageDelegator.aab(ezo2, ezp2);
        ezp2.ckt(n);
        this.MessageDelegator.abc(ezp2);
    }

    private void aaa(ezv ezv2) {
        if (!this.ljg.containsKey(ezv2.aej())) {
            nhv.aav(5, "SFClanManager", "handleClanGUIDResponseMessage() RESPONSE FROM A CHARACTER THAT ISN'T REGISTERED: " + String.valueOf(ezv2.auz()) + " Name: " + ezv2.awc());
            assert (false);
            return;
        }
        ezo ezo2 = (ezo)this.ljg.get(ezv2.aej());
        assert (ezo2 != null);
        if (SFClanConstants.cmwt.equals(ezv2.auz())) {
            this.ljg.remove(ezv2.aej());
            this.lji.remove(ezv2.aej());
            this.aaa(ezo2, 10);
            return;
        }
        if (ezv2.auz() != null) {
            this.ljg.remove(ezv2.aej());
            this.lji.remove(ezv2.aej());
            this.aaa(ezo2, 2);
            return;
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), ezv2.aej());
        this.MessageDelegator.abd(ery2);
    }

    private void aaa(erz erz2) {
        ept ept2;
        if (!this.ljg.containsKey(erz2.aej())) {
            nhv.aav(5, "SFClanManager", "handleCharacterNamedPropertiesResponseMessage() RESPONSE FROM A CHARACTER THAT ISN'T REGISTERED: " + String.valueOf(erz2.aej()));
            assert (false);
            return;
        }
        ezo ezo2 = (ezo)this.ljg.get(erz2.aej());
        assert (ezo2 != null);
        if (erz2.bas()) {
            this.ljg.remove(erz2.aej());
            this.lji.remove(erz2.aej());
            this.aaa(ezo2, 5);
            return;
        }
        if (!SFDarkfallConfig.sah()) {
            ept2 = (epp)this.MessageDelegator.aap(21508, this.getGUID(), net.bozk);
            ((epp)ept2).acy(ezo2.awc());
            ((epp)ept2).aun(erz2.avw());
            ((epp)ept2).auo(erz2.avy());
            ((epp)ept2).bgi(erz2.aej());
            this.MessageDelegator.abd(ept2);
        }
        this.ljh.put(erz2.aej(), erz2);
        if (SFDarkfallConfig.sah()) {
            ept2 = (epq)this.MessageDelegator.aap(21509, this.getGUID(), this.getGUID());
            ((epq)ept2).jni = new int[3];
            ((epq)ept2).bgi(erz2.aej());
            this.receiveMessage(ept2);
        }
    }

    private void aaa(epq epq2) {
        SFGUID sFGUID;
        if (!this.ljh.containsKey(epq2.kqv()) || !this.ljg.containsKey(epq2.kqv())) {
            nhv.aav(5, "SFClanManager", "handleBoardClanCreationNotificationResponseMessage() RESPONSE FOR A CHARACTER THAT ISN'T REGISTERED: " + String.valueOf(epq2.aej()));
            assert (false);
            return;
        }
        erz erz2 = (erz)this.ljh.get(epq2.kqv());
        assert (erz2 != null);
        ezo ezo2 = (ezo)this.ljg.get(epq2.kqv());
        assert (ezo2 != null);
        if (epq2.jni == null) {
            nhv.aav(5, "SFClanManager", "handleBoardClanCreationNotificationResponseMessage() ForumIDs NULL.");
            epq2.jni = new int[]{1, 2, 3};
        }
        if ((sFGUID = this.wsn()) == null) {
            nhv.aav(5, "SFClanManager", "handleBoardClanCreationNotificationResponseMessage() no unused clan GUID left in " + String.valueOf(this.getGUID()) + "'s object space -- refusing clan '" + ezo2.awc() + "'");
            this.ljg.remove(epq2.kqv());
            this.ljh.remove(epq2.kqv());
            this.lji.remove(epq2.kqv());
            this.aaa(ezo2, 9);
            return;
        }
        bnl bnl2 = new bnl(ezo2.awc(), ezo2.kuh(), this.CurrentTime, erz2.aqf());
        bnl2.setGUID(sFGUID);
        bnl2.aaa(this);
        bnl2.aar(epq2.jni);
        this.ljk.put(bnl2.getGUID(), bnl2);
        if (SFDarkfallConfig.sah()) {
            this.aaa(bnl2, ezo2, erz2, epq2);
            return;
        }
        ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.GUID, net.tzr);
        ghl2.ajcs = bnl2.getGUID();
        ghl2.aae(SFPersistenceStorableCategory.CLAN);
        ghl2.kym = 1;
        this.MessageDelegator.abd(ghl2);
    }

    private void aaa(bnl bnl2, ezo ezo2, erz erz2, epq epq2) {
        this.MessageDelegator.aaa(bnl2);
        this.ljj.put(bnl2.getGUID(), bnl2);
        ezp ezp2 = (ezp)this.MessageDelegator.aap(13832, this.getGUID(), ezo2.aej());
        this.MessageDelegator.aab(ezo2, ezp2);
        ezp2.ckt(0);
        ezp2.aar(epq2.jni);
        ezp2.ahp(bnl2.getGUID());
        this.MessageDelegator.abc(ezp2);
        bnv bnv2 = bnl2.aks(ezo2.kuh());
        assert (bnv2 != null);
        bnv2.afb(erz2.aqf());
        bnv2.aab(SFClanAccessLevelType.SupremeGeneral);
        bnv2.agl(erz2.axu());
        bnv2.agm(erz2.axw());
        bnv2.acw(erz2.avw());
        bnv2.acx(erz2.avy());
        fbx fbx2 = (fbx)this.MessageDelegator.aap(13833, this.getGUID(), ezo2.kuh());
        fbx2.awi(true);
        fbx2.cld(bnv2.egp().ordinal());
        fbx2.ahp(bnl2.getGUID());
        fbx2.acy(bnl2.awc());
        this.MessageDelegator.abd(fbx2);
        if (this.lji.remove(ezo2.kuh()) == null) {
            assert (false) : "Clan Name Doesn't Exist [" + ezo2.awc() + "]";
            nhv.aav(5, "SFClanManager", "processClanCreationForStandalone() Clan Name Doesn't Exist [" + ezo2.awc() + "]");
        }
        this.ljh.remove(ezo2.kuh());
        this.ljg.remove(ezo2.kuh());
    }

    private void aaa(ghm ghm2) {
        if (ghm2.ajcs == null) {
            nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: AssociatedGUID is null");
            assert (false);
            return;
        }
        if (ghm2.fux == null) {
            nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: No GUIDs returned for " + String.valueOf(ghm2.ajcs));
            assert (false);
            return;
        }
        if (ghm2.bsi() == SFPersistenceStorableCategory.CLAN) {
            bnl bnl2 = (bnl)this.ljk.get(ghm2.ajcs);
            if (bnl2 == null) {
                nhv.aav(5, "SFClanManager", "handleClanPersistenceIdResponseMessage: ClansPendingAdd didn't contain a clan with GUID " + String.valueOf(ghm2.ajcs));
                assert (false);
                return;
            }
            bnl2.akz(ghm2.fux[0]);
            ghl ghl2 = (ghl)this.MessageDelegator.aap(7189, this.GUID, net.tzr);
            ghl2.ajcs = bnl2.getGUID();
            ghl2.aae(SFPersistenceStorableCategory.CLAN_COMPONENT);
            ghl2.kym = 3;
            this.MessageDelegator.abd(ghl2);
            return;
        }
        if (ghm2.bsi() == SFPersistenceStorableCategory.CLAN_COMPONENT) {
            bnl bnl3 = (bnl)this.ljk.remove(ghm2.ajcs);
            if (bnl3 == null) {
                nhv.aav(5, "SFClanManager", "handleClanPersistenceIdResponseMessage: ClansPendingAdd didn't contain a clan with GUID " + String.valueOf(ghm2.ajcs));
                assert (false);
                return;
            }
            if (bnl3.ees() == null) {
                nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Clan founder GUID is null for clan " + String.valueOf(bnl3));
                assert (false);
                return;
            }
            erz erz2 = (erz)this.ljh.remove(bnl3.ees());
            ezo ezo2 = (ezo)this.ljg.remove(bnl3.ees());
            if (erz2 == null) {
                nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: No SFCharacterNamedPropertiesResponseMessage for clan " + String.valueOf(bnl3) + " founder " + String.valueOf(bnl3.ees()));
                assert (false);
                return;
            }
            if (ezo2 == null) {
                nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: No SFClanCreateRequestMessage for clan " + String.valueOf(bnl3) + " founder " + String.valueOf(bnl3.ees()));
                assert (false);
                return;
            }
            if (ghm2.fux.length != 3) {
                nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Expected 3 clan component GUIDs for " + String.valueOf(bnl3) + ", got " + ghm2.fux.length);
                assert (false);
                return;
            }
            this.MessageDelegator.aaa(bnl3);
            this.ljj.put(bnl3.getGUID(), bnl3);
            bnl3.efc().akz(ghm2.fux[0]);
            bnl3.efe().akz(ghm2.fux[1]);
            bnl3.efo().akz(ghm2.fux[2]);
            ezp ezp2 = (ezp)this.MessageDelegator.aap(13832, this.getGUID(), ezo2.aej());
            this.MessageDelegator.aab(ezo2, ezp2);
            ezp2.ckt(0);
            ezp2.aar(bnl3.efa());
            ezp2.ahp(bnl3.getGUID());
            this.MessageDelegator.abc(ezp2);
            bnv bnv2 = bnl3.aks(ezo2.kuh());
            if (bnv2 == null) {
                nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Could not find creator with guid " + String.valueOf(ezo2.kuh()) + " in clan " + String.valueOf(bnl3));
                assert (false);
                return;
            }
            bnv2.afb(erz2.aqf());
            bnv2.aab(SFClanAccessLevelType.SupremeGeneral);
            bnv2.agl(erz2.axu());
            bnv2.agm(erz2.axw());
            bnv2.acw(erz2.avw());
            bnv2.acx(erz2.avy());
            fbx fbx2 = (fbx)this.MessageDelegator.aap(13833, this.getGUID(), ezo2.kuh());
            fbx2.awi(true);
            fbx2.cld(bnv2.egp().ordinal());
            fbx2.avd(bnv2.egr());
            fbx2.ahp(bnl3.getGUID());
            fbx2.acy(bnl3.awc());
            this.MessageDelegator.abd(fbx2);
            if (this.lji.remove(ezo2.kuh()) == null) {
                nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: ");
                assert (false);
            }
            ezq ezq2 = (ezq)this.MessageDelegator.aap(13895, this.getGUID(), ezo2.kuh());
            ezq2.esz = bnl3.getGUID();
            this.MessageDelegator.abd(ezq2);
        } else {
            nhv.aav(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Unhandled category " + String.valueOf((Object)ghm2.bsi()));
            assert (false);
        }
    }

    private void aaa(ezi ezi2) {
        if (!this.ljj.isEmpty()) {
            for (bnl bnl2 : this.ljj.values()) {
                if (bnl2.efb().isEmpty()) {
                    this.aaa(bnl2, true);
                    continue;
                }
                bnl2.eeq();
            }
        }
        ezj ezj2 = (ezj)this.MessageDelegator.aap(13934, this.getGUID(), ezi2.aej());
        this.MessageDelegator.abd(ezj2);
    }

    public void aaa(bnl bnl2, boolean bl) {
        if (bnl2 == null) {
            nhv.aav(5, "SFClanManager", "startClanShutdown Clan is NULL.");
            assert (false);
            return;
        }
        if (!bnl2.efb().isEmpty()) {
            nhv.aav(5, "SFClanManager", "startClanShutdown Clan : " + bnl2.awc() + " is not empty.");
            assert (false);
            return;
        }
        SFGUID sFGUID = net.acu(net.tzr, 101);
        ghf ghf2 = (ghf)this.MessageDelegator.aap(7218, this.getGUID(), sFGUID);
        ghf2.esz = bnl2.getGUID();
        ghf2.fjk = bnl2.awc();
        ghf2.fjp = SFPersistenceStorableCategory.CLAN_CONQUEST.getPersistenceGUID(bnl2.efp().getObjectSpaceGUID());
        ghf2.fjm = bnl2.efc().efp();
        ghf2.fjl = bnl2.efp();
        ghf2.fjo = bnl2.efo().efp();
        ghf2.fjn = bnl2.efe().efp();
        ghf2.acom = true;
        ghf2.nhn = this.ljn;
        this.MessageDelegator.abd(ghf2);
        this.ljm.put(this.ljn, bnl2);
        ++this.ljn;
    }

    private void aaa(ghg ghg2) {
        int n = ghg2.nhn;
        bnl bnl2 = (bnl)this.ljm.remove(n);
        if (bnl2 == null) {
            nhv.aav(5, "SFClanManager", "handlePersistenceManagerDeleteClanResponseMessage() There is no entry for Tag : " + n);
            assert (false);
            return;
        }
        String string = ghg2.fte;
        if (string == null) {
            this.ljj.remove(bnl2.getGUID());
            this.cmwu.add(bnl2.getGUID());
            this.cmwv.add(bnl2.getGUID());
            if (pzo.uln() != null) {
                pzo.uln().boq(bnl2.getGUID());
            }
            bnl2.wge();
            bnl2.eep();
            this.wsm();
            return;
        }
        nhv.aav(5, "SFClanManager", "handlePersistenceManagerDeleteClanResponseMessage() Clan shutdown with Name : " + bnl2.awc() + " And GUID " + String.valueOf(bnl2.getGUID()) + " failed. ErrorMessage : " + string);
    }

    private void aaa(fdd fdd2) {
        if (fdd2.fjk == null) {
            this.aaa(fdd2, null, 0);
            return;
        }
        String string = fdd2.fjk.toLowerCase();
        for (bnl bnl2 : this.ljj.values()) {
            if (bnl2.awc() == null || !bnl2.awc().toLowerCase().equals(string)) continue;
            List list = bnl2.eer();
            String[] stringArray = null;
            if (!list.isEmpty()) {
                stringArray = new String[list.size()];
                int n = 0;
                for (bnv bnv2 : list) {
                    stringArray[n] = bnv2.egt();
                    ++n;
                }
            }
            this.aaa(fdd2, stringArray, 2);
            return;
        }
        this.aaa(fdd2, null, 1);
    }

    private void aaa(fhj fhj2) {
        for (bnl bnl2 : this.ljj.values()) {
            bnl2.receiveMessage(fhj2);
        }
    }

    private void aaa(fbj fbj2) {
        if (fbj2.fjk == null) {
            nhv.aav(5, "SFClanManager", "handleClanNameCheckRequestMessage() Clan Name NULL");
            return;
        }
        boolean bl = false;
        for (bnl bnl2 : this.ljj.values()) {
            if (!bnl2.awc().toLowerCase().equals(fbj2.fjk.toLowerCase())) continue;
            bl = true;
            break;
        }
        fbk fbk2 = (fbk)this.MessageDelegator.aap(13932, this.getGUID(), fbj2.aej());
        this.MessageDelegator.aab(fbj2, fbk2);
        fbk2.agmt = bl;
        this.MessageDelegator.abd(fbk2);
    }

    private void aaa(fbl fbl2) {
        if (fbl2.fjk == null || fbl2.aave == null) {
            nhv.aav(5, "SFClanManager", "handleClanNameUpdateRequestMessage() Clan Name NULL");
            return;
        }
        boolean bl = false;
        for (bnl bnl2 : this.ljj.values()) {
            if (!bnl2.awc().toLowerCase().equals(fbl2.fjk.toLowerCase())) continue;
            bnl2.acy(fbl2.aave);
            if (bnl2.eey().eex()) {
                Collection collection = bnl2.eey().eif();
                for (bof bof2 : collection) {
                    if (bof2 == null || bof2.bod() == null) continue;
                    ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.getGUID(), bof2.bod());
                    ewc2.avz(false);
                    ewc2.acy(fbl2.aave);
                    ewc2.awc(true);
                    this.MessageDelegator.abd(ewc2);
                }
            }
            bl = true;
            break;
        }
        fbm fbm2 = (fbm)this.MessageDelegator.aap(13944, this.getGUID(), fbl2.aej());
        this.MessageDelegator.aab(fbl2, fbm2);
        fbm2.agmt = bl;
        this.MessageDelegator.abd(fbm2);
    }

    private void aaa(fdd fdd2, String[] stringArray, int n) {
        fde fde2 = (fde)this.MessageDelegator.aap(13913, this.getGUID(), fdd2.aej());
        fde2.agsw = stringArray;
        fde2.agn = n;
        this.MessageDelegator.aab(fdd2, fde2);
        this.MessageDelegator.abd(fde2);
    }

    private void aaa(fcz fcz2) {
        if (fcz2.fjk == null || fcz2.dqz == null || fcz2.dra == null) {
            this.aaa(fcz2, SFClanAccessLevelType.NoMember, 0);
            return;
        }
        String string = fcz2.fjk.toLowerCase();
        for (bnl bnl2 : this.ljj.values()) {
            if (bnl2.awc() == null || !bnl2.awc().toLowerCase().equals(string)) continue;
            SFGUID sFGUID = bnl2.aav(fcz2.dqz, fcz2.dra);
            if (sFGUID != null) {
                bnv bnv2 = bnl2.aks(sFGUID);
                if (bnv2 != null && bnv2.egp() != null) {
                    this.aaa(fcz2, bnv2.egp(), 3);
                    return;
                }
                if (bnv2 == null) assert (false);
            }
            this.aaa(fcz2, SFClanAccessLevelType.NoMember, 2);
            return;
        }
        this.aaa(fcz2, SFClanAccessLevelType.NoMember, 1);
    }

    private void aaa(fcz fcz2, SFClanAccessLevelType sFClanAccessLevelType, int n) {
        assert (sFClanAccessLevelType != null);
        fda fda2 = (fda)this.MessageDelegator.aap(13909, this.getGUID(), fcz2.aej());
        fda2.agsm = sFClanAccessLevelType.ordinal();
        fda2.agn = n;
        this.MessageDelegator.aab(fcz2, fda2);
        this.MessageDelegator.abd(fda2);
    }

    private void aaa(fdb fdb2) {
        if (fdb2.fjk == null || fdb2.dqz == null || fdb2.dra == null || !SFClanAccessLevelType.isValidOrdinal(fdb2.agsn)) {
            this.aaa(fdb2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 0);
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(fdb2.agsn);
        if (sFClanAccessLevelType == SFClanAccessLevelType.NoMember) {
            this.aaa(fdb2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 0);
            return;
        }
        String string = fdb2.fjk.toLowerCase();
        for (bnl bnl2 : this.ljj.values()) {
            if (bnl2.awc() == null || !bnl2.awc().toLowerCase().equals(string)) continue;
            SFGUID sFGUID = bnl2.aav(fdb2.dqz, fdb2.dra);
            if (sFGUID != null) {
                bnv bnv2 = bnl2.aks(sFGUID);
                if (bnv2 != null && bnv2.egp() != null) {
                    this.aaa(fdb2, bnv2.egp(), sFClanAccessLevelType, 3);
                    bnl2.aaa(bnv2.ego(), sFClanAccessLevelType);
                    return;
                }
                if (bnv2 == null) assert (false);
            }
            this.aaa(fdb2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 2);
            return;
        }
        this.aaa(fdb2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 1);
    }

    private void aaa(fdb fdb2, SFClanAccessLevelType sFClanAccessLevelType, SFClanAccessLevelType sFClanAccessLevelType2, int n) {
        assert (sFClanAccessLevelType != null);
        assert (sFClanAccessLevelType2 != null);
        fdc fdc2 = (fdc)this.MessageDelegator.aap(13911, this.getGUID(), fdb2.aej());
        fdc2.agss = sFClanAccessLevelType.ordinal();
        fdc2.agsn = sFClanAccessLevelType2.ordinal();
        fdc2.agn = n;
        this.MessageDelegator.aab(fdb2, fdc2);
        this.MessageDelegator.abd(fdc2);
    }

    private void aaa(fap fap2) {
        SFGUID[] sFGUIDArray = new SFGUID[this.ljj.size()];
        String[] stringArray = new String[this.ljj.size()];
        int n = 0;
        for (bnl bnl2 : this.ljj.values()) {
            sFGUIDArray[n] = bnl2.getGUID();
            stringArray[n] = bnl2.awc();
            ++n;
        }
        faq faq2 = (faq)this.MessageDelegator.aap(13936, this.GUID, fap2.aej());
        faq2.blt(fap2.hqo());
        faq2.aac(sFGUIDArray);
        faq2.aay(stringArray);
        this.MessageDelegator.abd(faq2);
    }

    private void aaa(gvu gvu2) {
        if (gvu2.dbz == null) {
            nhv.aav(5, "SFClanManager", "handleSystemCharacterRemovalNotification: PSO GUID IS NULL.");
            assert (false);
            return;
        }
        if (this.ljj.isEmpty()) {
            return;
        }
        for (bnl bnl2 : this.ljj.values()) {
            if (bnl2.efc() == null || bnl2.efc().eri().remove(gvu2.dbz)) {
                // empty if block
            }
            if (!bnl2.akl(gvu2.dbz)) continue;
        }
    }
}

