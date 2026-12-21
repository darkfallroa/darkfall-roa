// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ifa
extends esw
implements lct {
    private Map iNI = kvs.cgz();
    private Map iNJ = kvs.cgz();
    private Map iNK = kvs.cgz();
    private SFGameTime CurrentTime = null;
    private Map iNL = kvs.cgz();
    private Map iNM = kvs.cgz();
    private Map iNN = kvs.cgz();
    private int iNO = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13831: {
                this.a((bgv)sFMessageBase);
                break;
            }
            case 5636: {
                break;
            }
            case 13828: {
                this.a((ddb)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13841: {
                this.a((ve)sFMessageBase);
                break;
            }
            case 21509: {
                this.a((jay)sFMessageBase);
                break;
            }
            case 13896: {
                this.a((gwv)sFMessageBase);
                break;
            }
            case 13908: {
                this.a((her)sFMessageBase);
                break;
            }
            case 13910: {
                this.a((aov)sFMessageBase);
                break;
            }
            case 13912: {
                this.a((cdb)sFMessageBase);
                break;
            }
            case 19989: {
                this.a((kvc)sFMessageBase);
                break;
            }
            case 13931: {
                this.a((grt)sFMessageBase);
                break;
            }
            case 7190: {
                this.a((esm)sFMessageBase);
                break;
            }
            case 7179: {
                this.a((asf)sFMessageBase);
                break;
            }
            case 13933: {
                this.a((jqa)sFMessageBase);
                break;
            }
            case 7219: {
                this.a((cbf)sFMessageBase);
                break;
            }
            case 13935: {
                this.a((tz)sFMessageBase);
                break;
            }
            case 11113: {
                this.a((hmq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public Collection bCv() {
        TreeSet treeSet = kvs.cgK();
        treeSet.addAll(this.iNL.keySet());
        return treeSet;
    }

    private void a(gwv gwv2) {
        asd asd2 = (asd)this.iNL.get(gwv2.L);
        if (asd2 == null) {
            dkh.c(5, this.getClass().getSimpleName(), "handleClanCreatedOwnerUpdatedResponseMessage() : Clan for ClanGUID =" + gwv2.L + " does not exist. Not triggering saving of clan.");
            return;
        }
        gpq gpq2 = (gpq)this.MessageDelegator.a(7193, this.getGUID(), asd2.getGUID());
        gpq2.hxu = true;
        this.MessageDelegator.y(gpq2);
        hib hib2 = (hib)this.MessageDelegator.a(7185, this.getGUID(), bvd.cEh);
        hib2.ibR = false;
        hib2.M = asd2.CV().getObjectSpaceGUID();
        hib2.ibS = false;
        this.MessageDelegator.d(hib2);
    }

    public void a(asf asf2, SFGUID sFGUID) {
        clz clz2 = (clz)this.MessageDelegator.a(7180, this.getGUID(), asf2.cC());
        clz2.bu = asf2.bu;
        clz2.fm = sFGUID != null;
        clz2.bT = sFGUID;
        clz2.jR = asf2.jR;
        this.MessageDelegator.d(clz2);
    }

    private void a(asf asf2) {
        if (!(asf2.aH instanceof w)) {
            dkh.c(5, "SFClanManager", "handlePersistenceManagerApplyDataRequestMessage: Invalid storable type " + asf2.aH);
            this.a(asf2, null);
            return;
        }
        w w2 = (w)asf2.aH;
        if (w2.L == null) {
            dkh.c(5, "SFClanManager", "handlePersistenceManagerApplyDataRequestMessage: ClanGUID is null in storable with guid " + asf2.jR);
            this.a(asf2, null);
            return;
        }
        if (this.iNL.containsKey(w2.L)) {
            dkh.c(5, "SFClanManager", "handlePersistenceManagerApplyDataRequestMessage: Clan with GUID " + w2.L + " already exists");
            this.a(asf2, null);
            return;
        }
        asd asd2 = new asd();
        asd2.setGUID(w2.L);
        asd2.a(this);
        this.iNL.put(w2.L, asd2);
        this.MessageDelegator.a(asd2);
        asd2.receiveMessage(asf2);
    }

    private void a(ve ve2) {
        assert (ve2.nu() != null);
        asd asd2 = (asd)this.iNL.get(ve2.nu());
        if (asd2 == null) {
            dkh.c(5, "SFClanManager", "handleClanReleaseRequestMessage() Clan With GUID [" + ve2.nu() + "] Doesn't Exist");
            uk uk2 = (uk)this.MessageDelegator.a(13842, this.getGUID(), ve2.cC());
            uk2.ai(ve2.nu());
            uk2.j(1);
            this.MessageDelegator.w(uk2);
            return;
        }
        if (asd2.CS() <= 1) {
            this.iNL.remove(ve2.nu());
            this.MessageDelegator.bv(ve2.nu());
            uk uk3 = (uk)this.MessageDelegator.a(13842, this.getGUID(), ve2.cC());
            uk3.ai(ve2.nu());
            uk3.j(0);
            this.MessageDelegator.w(uk3);
        }
    }

    private void a(bgv bgv2) {
        assert (bgv2.Ma() != null);
        assert (bgv2.oP() != null);
        if (bgv2.Ma() == null || bgv2.oP() == null) {
            this.a(bgv2, 3);
            return;
        }
        if (this.iNI.containsKey(bgv2.Ma())) {
            this.a(bgv2, 1);
            return;
        }
        if (this.iNK.containsValue(bgv2.oP().toLowerCase())) {
            this.a(bgv2, 4);
            return;
        }
        boolean bl2 = this.ns(bgv2.oP());
        if (bl2) {
            assert (false) : "There is already a clan with the name :" + bgv2.oP();
            this.a(bgv2, 4);
            return;
        }
        this.iNK.put(bgv2.Ma(), bgv2.oP().toLowerCase());
        this.iNI.put(bgv2.Ma(), bgv2);
        if (bgv2.crB) {
            epn epn2 = (epn)this.MessageDelegator.a(13827, this.getGUID(), bgv2.Ma());
            epn2.hs(true);
            this.MessageDelegator.w(epn2);
        } else {
            ddb ddb2 = (ddb)this.MessageDelegator.a(13828, bgv2.Ma(), this.getGUID());
            ddb2.ai(null);
            ddb2.bM(null);
            this.receiveMessage(ddb2);
        }
    }

    private boolean ns(String string) {
        for (asd asd2 : this.iNL.values()) {
            String string2 = asd2.oP();
            if (!string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private void a(bgv bgv2, int n2) {
        xv xv2 = (xv)this.MessageDelegator.a(13832, this.getGUID(), bgv2.cC());
        this.MessageDelegator.a(bgv2, xv2);
        xv2.cy(n2);
        this.MessageDelegator.d(xv2);
    }

    private void a(ddb ddb2) {
        if (!this.iNI.containsKey(ddb2.cC())) {
            dkh.c(5, "SFClanManager", "handleClanGUIDResponseMessage() RESPONSE FROM A CHARACTER THAT ISN'T REGISTERED: " + ddb2.nu() + " Name: " + ddb2.oP());
            assert (false);
            return;
        }
        bgv bgv2 = (bgv)this.iNI.get(ddb2.cC());
        assert (bgv2 != null);
        if (ddb2.nu() != null) {
            this.a(bgv2, 2);
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), ddb2.cC());
        this.MessageDelegator.w(gmi2);
    }

    private void a(aem aem2) {
        fxl fxl2;
        if (!this.iNI.containsKey(aem2.cC())) {
            dkh.c(5, "SFClanManager", "handleCharacterNamedPropertiesResponseMessage() RESPONSE FROM A CHARACTER THAT ISN'T REGISTERED: " + aem2.cC());
            assert (false);
            return;
        }
        bgv bgv2 = (bgv)this.iNI.get(aem2.cC());
        assert (bgv2 != null);
        if (aem2.IM()) {
            this.iNI.remove(aem2.cC());
            this.iNK.remove(aem2.cC());
            this.a(bgv2, 5);
            return;
        }
        if (!hip.bqA()) {
            fxl2 = (fpj)this.MessageDelegator.a(21508, this.getGUID(), bvd.cWk);
            ((fpj)fxl2).bM(bgv2.oP());
            ((fpj)fxl2).jq(aem2.us());
            ((fpj)fxl2).jr(aem2.ut());
            ((fpj)fxl2).hi(aem2.cC());
            this.MessageDelegator.w(fxl2);
        }
        this.iNJ.put(aem2.cC(), aem2);
        if (hip.bqA()) {
            fxl2 = (jay)this.MessageDelegator.a(21509, this.getGUID(), this.getGUID());
            ((jay)fxl2).eeX = new int[3];
            ((jay)fxl2).hi(aem2.cC());
            this.receiveMessage(fxl2);
        }
    }

    private void a(jay jay2) {
        if (!this.iNJ.containsKey(jay2.aSG()) || !this.iNI.containsKey(jay2.aSG())) {
            dkh.c(5, "SFClanManager", "handleBoardClanCreationNotificationResponseMessage() RESPONSE FOR A CHARACTER THAT ISN'T REGISTERED: " + jay2.cC());
            assert (false);
            return;
        }
        aem aem2 = (aem)this.iNJ.get(jay2.aSG());
        assert (aem2 != null);
        bgv bgv2 = (bgv)this.iNI.get(jay2.aSG());
        assert (bgv2 != null);
        if (jay2.eeX == null) {
            dkh.c(5, "SFClanManager", "handleBoardClanCreationNotificationResponseMessage() ForumIDs NULL.");
            jay2.eeX = new int[]{1, 2, 3};
        }
        asd asd2 = new asd(bgv2.oP(), bgv2.Ma(), this.CurrentTime, aem2.getAlignment());
        asd2.setGUID(this.MessageDelegator.aKl());
        asd2.a(this);
        asd2.d(jay2.eeX);
        this.iNM.put(asd2.getGUID(), asd2);
        if (hip.bqA()) {
            this.a(asd2, bgv2, aem2, jay2);
            return;
        }
        lrr lrr2 = (lrr)this.MessageDelegator.a(7189, this.GUID, bvd.cEh);
        lrr2.fzX = asd2.getGUID();
        lrr2.a(SFPersistenceStorableCategory.CLAN);
        lrr2.cxD = 1;
        this.MessageDelegator.w(lrr2);
    }

    private void a(asd asd2, bgv bgv2, aem aem2, jay jay2) {
        this.MessageDelegator.a(asd2);
        this.iNL.put(asd2.getGUID(), asd2);
        xv xv2 = (xv)this.MessageDelegator.a(13832, this.getGUID(), bgv2.cC());
        this.MessageDelegator.a(bgv2, xv2);
        xv2.cy(0);
        xv2.d(jay2.eeX);
        xv2.ai(asd2.getGUID());
        this.MessageDelegator.d(xv2);
        bxt bxt2 = asd2.bQ(bgv2.Ma());
        assert (bxt2 != null);
        bxt2.setAlignment(aem2.getAlignment());
        bxt2.a(SFClanAccessLevelType.SupremeGeneral);
        bxt2.dp(aem2.uw());
        bxt2.dr(aem2.uy());
        bxt2.bK(aem2.us());
        bxt2.bL(aem2.ut());
        auf auf2 = (auf)this.MessageDelegator.a(13833, this.getGUID(), bgv2.Ma());
        auf2.bF(true);
        auf2.dD(bxt2.YP().ordinal());
        auf2.ai(asd2.getGUID());
        auf2.bM(asd2.oP());
        this.MessageDelegator.w(auf2);
        if (this.iNK.remove(bgv2.Ma()) == null) {
            assert (false) : "Clan Name Doesn't Exist [" + bgv2.oP() + "]";
            dkh.c(5, "SFClanManager", "processClanCreationForStandalone() Clan Name Doesn't Exist [" + bgv2.oP() + "]");
        }
        this.iNJ.remove(bgv2.Ma());
        this.iNI.remove(bgv2.Ma());
    }

    private void a(esm esm2) {
        if (esm2.fzX == null) {
            dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: AssociatedGUID is null");
            assert (false);
            return;
        }
        if (esm2.aCu == null) {
            dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: No GUIDs returned for " + esm2.fzX);
            assert (false);
            return;
        }
        if (esm2.p() == SFPersistenceStorableCategory.CLAN) {
            asd asd2 = (asd)this.iNM.get(esm2.fzX);
            if (asd2 == null) {
                dkh.c(5, "SFClanManager", "handleClanPersistenceIdResponseMessage: ClansPendingAdd didn't contain a clan with GUID " + esm2.fzX);
                assert (false);
                return;
            }
            asd2.p(esm2.aCu[0]);
            lrr lrr2 = (lrr)this.MessageDelegator.a(7189, this.GUID, bvd.cEh);
            lrr2.fzX = asd2.getGUID();
            lrr2.a(SFPersistenceStorableCategory.CLAN_COMPONENT);
            lrr2.cxD = 3;
            this.MessageDelegator.w(lrr2);
            return;
        }
        if (esm2.p() == SFPersistenceStorableCategory.CLAN_COMPONENT) {
            asd asd3 = (asd)this.iNM.remove(esm2.fzX);
            if (asd3 == null) {
                dkh.c(5, "SFClanManager", "handleClanPersistenceIdResponseMessage: ClansPendingAdd didn't contain a clan with GUID " + esm2.fzX);
                assert (false);
                return;
            }
            if (asd3.CV() == null) {
                dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Clan founder GUID is null for clan " + asd3);
                assert (false);
                return;
            }
            aem aem2 = (aem)this.iNJ.remove(asd3.CV());
            bgv bgv2 = (bgv)this.iNI.remove(asd3.CV());
            if (aem2 == null) {
                dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: No SFCharacterNamedPropertiesResponseMessage for clan " + asd3 + " founder " + asd3.CV());
                assert (false);
                return;
            }
            if (bgv2 == null) {
                dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: No SFClanCreateRequestMessage for clan " + asd3 + " founder " + asd3.CV());
                assert (false);
                return;
            }
            if (esm2.aCu.length != 3) {
                dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Expected 3 clan component GUIDs for " + asd3 + ", got " + esm2.aCu.length);
                assert (false);
                return;
            }
            this.MessageDelegator.a(asd3);
            this.iNL.put(asd3.getGUID(), asd3);
            asd3.Dd().p(esm2.aCu[0]);
            asd3.De().p(esm2.aCu[1]);
            asd3.Di().p(esm2.aCu[2]);
            xv xv2 = (xv)this.MessageDelegator.a(13832, this.getGUID(), bgv2.cC());
            this.MessageDelegator.a(bgv2, xv2);
            xv2.cy(0);
            xv2.d(asd3.qc());
            xv2.ai(asd3.getGUID());
            this.MessageDelegator.d(xv2);
            bxt bxt2 = asd3.bQ(bgv2.Ma());
            if (bxt2 == null) {
                dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Could not find creator with guid " + bgv2.Ma() + " in clan " + asd3);
                assert (false);
                return;
            }
            bxt2.setAlignment(aem2.getAlignment());
            bxt2.a(SFClanAccessLevelType.SupremeGeneral);
            bxt2.dp(aem2.uw());
            bxt2.dr(aem2.uy());
            bxt2.bK(aem2.us());
            bxt2.bL(aem2.ut());
            auf auf2 = (auf)this.MessageDelegator.a(13833, this.getGUID(), bgv2.Ma());
            auf2.bF(true);
            auf2.dD(bxt2.YP().ordinal());
            auf2.ai(asd3.getGUID());
            auf2.bM(asd3.oP());
            this.MessageDelegator.w(auf2);
            if (this.iNK.remove(bgv2.Ma()) == null) {
                dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: ");
                assert (false);
            }
            lzn lzn2 = (lzn)this.MessageDelegator.a(13895, this.getGUID(), bgv2.Ma());
            lzn2.L = asd3.getGUID();
            this.MessageDelegator.w(lzn2);
        } else {
            dkh.c(5, "SFClanManager", "handlePersistenceManagerGUIDResponseMessage: Unhandled category " + (Object)((Object)esm2.p()));
            assert (false);
        }
    }

    private void a(jqa jqa2) {
        if (!this.iNL.isEmpty()) {
            for (asd asd2 : this.iNL.values()) {
                if (asd2.Dc().isEmpty()) {
                    this.a(asd2, true);
                    continue;
                }
                asd2.updateInfo();
            }
        }
        ckh ckh2 = (ckh)this.MessageDelegator.a(13934, this.getGUID(), jqa2.cC());
        this.MessageDelegator.w(ckh2);
    }

    public void a(asd asd2, boolean bl2) {
        if (asd2 == null) {
            dkh.c(5, "SFClanManager", "startClanShutdown Clan is NULL.");
            assert (false);
            return;
        }
        if (!asd2.Dc().isEmpty()) {
            dkh.c(5, "SFClanManager", "startClanShutdown Clan : " + asd2.oP() + " is not empty.");
            assert (false);
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cEh, 101);
        buz buz2 = (buz)this.MessageDelegator.a(7218, this.getGUID(), sFGUID);
        buz2.L = asd2.getGUID();
        buz2.K = asd2.oP();
        buz2.cRY = SFPersistenceStorableCategory.CLAN_CONQUEST.getPersistenceGUID(asd2.ed().getObjectSpaceGUID());
        buz2.cRV = asd2.Dd().ed();
        buz2.cRU = asd2.ed();
        buz2.cRX = asd2.Di().ed();
        buz2.cRW = asd2.De().ed();
        buz2.jse = true;
        buz2.bu = this.iNO;
        this.MessageDelegator.w(buz2);
        this.iNN.put(this.iNO, asd2);
        ++this.iNO;
    }

    private void a(cbf cbf2) {
        int n2 = cbf2.bu;
        asd asd2 = (asd)this.iNN.remove(n2);
        if (asd2 == null) {
            dkh.c(5, "SFClanManager", "handlePersistenceManagerDeleteClanResponseMessage() There is no entry for Tag : " + n2);
            assert (false);
            return;
        }
        String string = cbf2.ml;
        if (string == null) {
            this.iNL.remove(asd2.getGUID());
            asd2.CT();
            return;
        }
        dkh.c(5, "SFClanManager", "handlePersistenceManagerDeleteClanResponseMessage() Clan shutdown with Name : " + asd2.oP() + " And GUID " + asd2.getGUID() + " failed. ErrorMessage : " + string);
    }

    private void a(cdb cdb2) {
        if (cdb2.K == null) {
            this.a(cdb2, null, 0);
            return;
        }
        String string = cdb2.K.toLowerCase();
        for (asd asd2 : this.iNL.values()) {
            if (asd2.oP() == null || !asd2.oP().toLowerCase().equals(string)) continue;
            List list = asd2.CU();
            String[] stringArray = null;
            if (!list.isEmpty()) {
                stringArray = new String[list.size()];
                int n2 = 0;
                for (bxt bxt2 : list) {
                    stringArray[n2] = bxt2.YR();
                    ++n2;
                }
            }
            this.a(cdb2, stringArray, 2);
            return;
        }
        this.a(cdb2, null, 1);
    }

    private void a(kvc kvc2) {
        for (asd asd2 : this.iNL.values()) {
            asd2.receiveMessage(kvc2);
        }
    }

    private void a(grt grt2) {
        if (grt2.K == null) {
            dkh.c(5, "SFClanManager", "handleClanNameCheckRequestMessage() Clan Name NULL");
            return;
        }
        boolean bl2 = false;
        for (asd asd2 : this.iNL.values()) {
            if (!asd2.oP().toLowerCase().equals(grt2.K.toLowerCase())) continue;
            bl2 = true;
            break;
        }
        dlx dlx2 = (dlx)this.MessageDelegator.a(13932, this.getGUID(), grt2.cC());
        this.MessageDelegator.a(grt2, dlx2);
        dlx2.kO = bl2;
        this.MessageDelegator.w(dlx2);
    }

    private void a(cdb cdb2, String[] stringArray, int n2) {
        ddn ddn2 = (ddn)this.MessageDelegator.a(13913, this.getGUID(), cdb2.cC());
        ddn2.eoM = stringArray;
        ddn2.cW = n2;
        this.MessageDelegator.a(cdb2, ddn2);
        this.MessageDelegator.w(ddn2);
    }

    private void a(her her2) {
        if (her2.K == null || her2.kV == null || her2.kW == null) {
            this.a(her2, SFClanAccessLevelType.NoMember, 0);
            return;
        }
        String string = her2.K.toLowerCase();
        for (asd asd2 : this.iNL.values()) {
            if (asd2.oP() == null || !asd2.oP().toLowerCase().equals(string)) continue;
            SFGUID sFGUID = asd2.g(her2.kV, her2.kW);
            if (sFGUID != null) {
                bxt bxt2 = asd2.bQ(sFGUID);
                if (bxt2 != null && bxt2.YP() != null) {
                    this.a(her2, bxt2.YP(), 3);
                    return;
                }
                if (bxt2 == null) assert (false);
            }
            this.a(her2, SFClanAccessLevelType.NoMember, 2);
            return;
        }
        this.a(her2, SFClanAccessLevelType.NoMember, 1);
    }

    private void a(her her2, SFClanAccessLevelType sFClanAccessLevelType, int n2) {
        assert (sFClanAccessLevelType != null);
        cjz cjz2 = (cjz)this.MessageDelegator.a(13909, this.getGUID(), her2.cC());
        cjz2.dHg = sFClanAccessLevelType.ordinal();
        cjz2.cW = n2;
        this.MessageDelegator.a(her2, cjz2);
        this.MessageDelegator.w(cjz2);
    }

    private void a(aov aov2) {
        if (aov2.K == null || aov2.kV == null || aov2.kW == null || !SFClanAccessLevelType.isValidOrdinal(aov2.aNk)) {
            this.a(aov2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 0);
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(aov2.aNk);
        if (sFClanAccessLevelType == SFClanAccessLevelType.NoMember) {
            this.a(aov2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 0);
            return;
        }
        String string = aov2.K.toLowerCase();
        for (asd asd2 : this.iNL.values()) {
            if (asd2.oP() == null || !asd2.oP().toLowerCase().equals(string)) continue;
            SFGUID sFGUID = asd2.g(aov2.kV, aov2.kW);
            if (sFGUID != null) {
                bxt bxt2 = asd2.bQ(sFGUID);
                if (bxt2 != null && bxt2.YP() != null) {
                    this.a(aov2, bxt2.YP(), sFClanAccessLevelType, 3);
                    asd2.a(bxt2.YO(), sFClanAccessLevelType);
                    return;
                }
                if (bxt2 == null) assert (false);
            }
            this.a(aov2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 2);
            return;
        }
        this.a(aov2, SFClanAccessLevelType.NoMember, SFClanAccessLevelType.NoMember, 1);
    }

    private void a(aov aov2, SFClanAccessLevelType sFClanAccessLevelType, SFClanAccessLevelType sFClanAccessLevelType2, int n2) {
        assert (sFClanAccessLevelType != null);
        assert (sFClanAccessLevelType2 != null);
        iyz iyz2 = (iyz)this.MessageDelegator.a(13911, this.getGUID(), aov2.cC());
        iyz2.jpu = sFClanAccessLevelType.ordinal();
        iyz2.aNk = sFClanAccessLevelType2.ordinal();
        iyz2.cW = n2;
        this.MessageDelegator.a(aov2, iyz2);
        this.MessageDelegator.w(iyz2);
    }

    private void a(tz tz2) {
        SFGUID[] sFGUIDArray = new SFGUID[this.iNL.size()];
        String[] stringArray = new String[this.iNL.size()];
        int n2 = 0;
        for (asd asd2 : this.iNL.values()) {
            sFGUIDArray[n2] = asd2.getGUID();
            stringArray[n2] = asd2.oP();
            ++n2;
        }
        bhr bhr2 = (bhr)this.MessageDelegator.a(13936, this.GUID, tz2.cC());
        bhr2.j(tz2.ac());
        bhr2.c(sFGUIDArray);
        bhr2.i(stringArray);
        this.MessageDelegator.w(bhr2);
    }

    private void a(hmq hmq2) {
        if (hmq2.kT == null) {
            dkh.c(5, "SFClanManager", "handleSystemCharacterRemovalNotification: PSO GUID IS NULL.");
            assert (false);
            return;
        }
        if (this.iNL.isEmpty()) {
            return;
        }
        for (asd asd2 : this.iNL.values()) {
            if (asd2.Dd() == null || asd2.Dd().dZ().remove(hmq2.kT)) {
                // empty if block
            }
            if (!asd2.bK(hmq2.kT)) continue;
        }
    }
}

