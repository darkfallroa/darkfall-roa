// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;
import spenefett.gamelogic.framework.object.physicalobject.bindstones.SFChaosStoneServer$GlyphChallengeState;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class crf
extends cra
implements bgf {
    public final int qyf = 1;
    public final int cnuy = 2;
    private final Map qyg = new HashMap();
    private SFGUID qyi;
    private SFGUID qyj;
    public static DateFormat qyk = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private boolean qym = false;
    private final qbw cdje = new qbw();
    private SFGUID cdjf;
    private SFRaceAlliance cdjg = SFRaceAlliance.UNKNOWN;
    private String cdjh;
    private String cnuz;
    private SFGUID cdji;
    private SFGUID cdjj;
    private List cnva;
    public static final float cnvb = 150.0f;
    private static final float cnvc = 0.25f;
    private static final double cnvd = 5.0;
    private dfl cnve;
    final Set cnvf = new HashSet();
    private double cnvg;
    private final riy cnvh = new riy();
    private Set cdjk = Collections.emptySet();
    private SFGUID cdjl;
    private rqf cnvi;
    private static final long cnvj = 60000000000L;
    private long cnvk;
    private boolean cnvl;
    private int cnvm;
    private bhm qyn;
    private boolean cdjm = false;
    private boolean cnvn = false;
    private double cdjn = -1.0;
    private static final double cdjo = 60.0;
    private final List cdjp = new ArrayList();
    private static final int cdjq = 64;
    private static final String cdjr = "DFLauncherBindstone";
    private SFGUID clml = null;
    private String clmm = null;
    double qyp = 0.0;
    SFGameTime pdm;
    private SFGUID qyq = SFGUID.DUMMY_GUID;
    private String cnvo = null;
    private static final double cnvp = 300.0;
    private static final double cnvq = 5.0;
    private roy cnvr = null;
    private int cnvs = -1;
    private double cnvt = 0.0;
    private double cnvu = 0.0;
    private boolean cnvv = false;
    private long cnvw = -1L;
    private long cnvx = -1L;
    private final rox cnvy = new rox();
    private SFGUID cnvz = null;
    private SFGUID cnwa = null;
    private SFRaceAlliance cnwb = null;

    public crf() {
        super(true);
        this.ObjectType = 101;
        this.bhs(Integer.MAX_VALUE);
        this.bhu(1000);
        this.bhv(-1000);
    }

    @Override
    public void gwm() {
        super.gwm();
        this.gxf();
    }

    @Override
    public void cleanUp() {
        this.wzj();
        if (this.cnvi != null) {
            rqf rqf2 = this.cnvi;
            this.cnvi = null;
            rqf2.shutdown();
            if (rqf2.getGUID() != null) {
                this.MessageDelegator.aoi(rqf2.getGUID());
            }
        }
        super.cleanUp();
    }

    private void gxf() {
        if (this.qyj == null) {
            mml mml2 = (mml)this.MessageDelegator.aae(534);
            mml2.bmgb = true;
            mml2.bmlj = true;
            mml2.bmlk = false;
            mml2.afs = this.GUID;
            mml2.ajnu = true;
            mml2.njs = true;
            mml2.dhk = SFGUID.DUMMY_GUID;
            mml2.bmlh = 0;
            mml2.bmli = 6.0f;
            mml2.bmgz = this.gdz().gaw();
            this.qyi = mml2.GUID;
            this.MessageDelegator.aaa(mml2);
        }
    }

    public void aaa(bhm bhm2) {
        this.qyn = bhm2;
        if (this.uog()) {
            this.uoh();
            nhv.acv("SFChaosStoneServer", "loadPersistenceData() skipping glyph persistence for 'DFLauncherBindstone' (excluded from territory control); it shares tile " + SFDarkfallConfig.ajj(this.gdz().gaw()) + " with a real glyph");
            return;
        }
        nhv.acv("SFChaosStoneServe", "loadPersistenceData() requesting glyph persistence data.");
        String string = SFDarkfallConfig.ajj(this.gdz().gaw());
        int n = this.bvu();
        if (n == 2 || n == 8) {
            ghy ghy2 = (ghy)this.MessageDelegator.aap(7224, this.GUID, net.tzr);
            ghy2.flz = string;
            this.cdjm = true;
            this.cdjn = -1.0;
            this.wzp();
            this.MessageDelegator.abd(ghy2);
        }
    }

    @Override
    public String bvv() {
        String string;
        afo afo2 = this.gvx();
        if (afo2 != null && (string = afo2.adm(9744)) != null && !string.equals("")) {
            return super.bvv() + "::owner::" + string;
        }
        return super.bvv();
    }

    @Override
    public int bvu() {
        int n = this.getResourceType();
        return n == SFResourceConstants.urz || n == SFResourceConstants.cooj ? 8 : 2;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            nhv.acv("SFChaosStoneServer", "Response is NOT ok " + String.valueOf(sFResponseBase));
            return;
        }
        switch (sFResponseBase.roa()) {
            case 532: {
                this.aaa((mtn)sFResponseBase);
                break;
            }
            case 512: {
                this.aab((mtm)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aaa(mtn mtn2) {
        nhv.acv("SFChaosStoneServer", "handleSphereSensorObjectResponse() sphere response received.");
        SFGUID[] sFGUIDArray = mtn2.bngl;
        SFGUID[] sFGUIDArray2 = mtn2.bngn;
        int[] nArray = mtn2.bnel;
        if (sFGUIDArray2 != null && sFGUIDArray2.length > 0) {
            for (SFGUID sFGUID : sFGUIDArray2) {
                nhv.acv("SFChaosStoneServer", "handleSphereSensorObjectResponse() lost GUID " + String.valueOf(sFGUID));
                if (!this.qyg.containsKey(sFGUID) || this.qyg.get(sFGUID) == null) continue;
                bgo bgo2 = (bgo)this.qyg.remove(sFGUID);
                this.abi(bgo2.boo(), "left-area");
                this.abt(bgo2.boo(), "left-area");
                bgo2.doa();
                bgo2.dqd();
                bgo2.cww();
            }
        }
        if (sFGUIDArray != null) {
            nhv.acv("SFChaosStoneServer", "handleSphereSensorObjectResponse() meshGuids count " + sFGUIDArray.length);
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                boolean bl;
                int n = nArray[i];
                if (n <= 0) continue;
                SFGUID sFGUID = sFGUIDArray[i];
                boolean bl2 = !SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucl);
                boolean bl3 = bl = !SFGamelogicInfo.sby().adz(n, SFResourceConstants.uci);
                if (bl2 && bl) {
                    nhv.acv("SFChaosStoneServer", "handleSphereSensorObjectResponse() Not a living creature! " + String.valueOf(sFGUID));
                    continue;
                }
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uco)) continue;
                if (this.qyg.containsKey(sFGUID)) {
                    nhv.acv("SFChaosStoneServer", "handleSphereSensorObjectResponse() already in attacker map " + String.valueOf(sFGUID));
                    continue;
                }
                if (!this.bie(n)) {
                    nhv.acv("SFChaosStoneServer", "handleSphereSensorObjectResponse() NOT A RACE?!");
                    continue;
                }
                SFGUID sFGUID2 = net.bmt(sFGUID);
                bgo bgo3 = new bgo(sFGUID, sFGUID2, n);
                bgo3.aaa(this);
                bgo3.setGUID(this.MessageDelegator.kbu());
                this.MessageDelegator.aaa(bgo3);
                this.qyg.put(sFGUID, bgo3);
                bgo3.dqc();
                bgo3.dnz();
            }
        }
    }

    public boolean bie(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uci);
    }

    private void aab(mtm mtm2) {
        if (this.qyi != null && this.qyi.equals(mtm2.agm)) {
            this.qyj = mtm2.ple;
        } else {
            nhv.acy("SFChaosStoneServer", "handleSensorResponse() Unknown sensor response.");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13954: {
                if (((faa)sFMessageBase).hqo() == faa.agno) {
                    this.aae((faa)sFMessageBase);
                    break;
                }
                if (((faa)sFMessageBase).hqo() != faa.agnp) break;
                this.aad((faa)sFMessageBase);
                break;
            }
            case 7225: {
                this.aaa((ghz)sFMessageBase);
                break;
            }
            case 13826: {
                fah fah2 = (fah)sFMessageBase;
                if (fah2.hqo() == 1) {
                    this.aae(fah2);
                    break;
                }
                if (fah2.hqo() != 2) break;
                this.aah(fah2);
                break;
            }
            case 17409: {
                this.aab((eoj)sFMessageBase);
                break;
            }
            case 17415: {
                if (((eom)sFMessageBase).hqo() == 1) {
                    this.aab((eom)sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 19969: {
                fgo fgo2 = (fgo)sFMessageBase;
                if (fgo2.hqo() == 0x7FFFFFFC) {
                    SFGUID sFGUID = fgo2.aej();
                    if (sFGUID == null || sFGUID.getNodeID() < 0 || sFGUID.getNodeID() > 1023) {
                        nhv.aav(4, "SFChaosStoneServer", "receiveMessage() refusing an unclanned glyph challenge from " + String.valueOf(sFGUID) + " on " + this.getTileID() + " -- only a session object may send it");
                        break;
                    }
                    this.aad(fgo2);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 13952: {
                fbq fbq2 = (fbq)sFMessageBase;
                if (fbq2.hqo() == bpb.lys) {
                    this.aab(fbq2);
                    break;
                }
                if (fbq2.hqo() == bpb.lyt) {
                    this.aaa(fbq2);
                    break;
                }
                if (fbq2.hqo() == bpb.cdhg) {
                    this.aac(fbq2);
                    break;
                }
                if (fbq2.hqo() == bpb.clmf) {
                    this.aad(fbq2);
                    break;
                }
                if (bpb.exd(fbq2.hqo())) {
                    this.aaf(fbq2);
                    break;
                }
                if (fbq2.hqo() != 6) break;
                this.aag(fbq2);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aad(faa faa2) {
        afo afo2 = this.gvx();
        if (afo2 == null || this.gdz() == null) {
            return;
        }
        SFGUID sFGUID = SFGUID.DUMMY_GUID;
        afw afw2 = afo2.adk(9840);
        if (afw2 != null) {
            sFGUID = afw2.aoo();
        }
        int n = afo2.adj(9874);
        boolean bl = afo2.ada(9876);
        int n2 = afo2.adj(9875);
        String string = SFDarkfallConfig.ajk(this.gdz().gaw());
        fab fab2 = (fab)this.MessageDelegator.aap(13955, this.GUID, faa2.aej());
        bpi bpi2 = new bpi();
        bpi2.akb(string);
        bpi2.ahp(sFGUID);
        bpi2.ant(this.getGUID());
        bpi2.aww(n);
        bpi2.aix(bl);
        bpi2.awx(n2);
        fab2.avg(true);
        this.MessageDelegator.abd(fab2);
    }

    private void aae(faa faa2) {
        fab fab2 = (fab)this.MessageDelegator.aap(13955, this.GUID, faa2.auz());
        if (faa2.auz() == null || !faa2.auz().equals(this.gxq())) {
            nhv.acv("SFChaosStoneServer", "handleClanGlyphRequest() wrong clan! requesting clan: " + String.valueOf(faa2.auz()) + " owning: " + String.valueOf(this.gxq()));
            fab2.avg(false);
            this.MessageDelegator.abd(fab2);
            return;
        }
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        afo2.aam(9874, faa2.kum());
        afo2.aam(9875, faa2.kun());
        afo2.aab(9876, faa2.erd());
        bpi bpi2 = new bpi();
        bpi2.ant(this.getGUID());
        bpi2.aww(afo2.adj(9874));
        bpi2.aix(afo2.ada(9876));
        bpi2.awx(afo2.adj(9875));
        fab2.aaa(new bpi[]{bpi2});
        fab2.avg(true);
        fab2.ant(this.getGUID());
        this.MessageDelegator.abd(fab2);
        this.qym = true;
    }

    private void aaa(ghz ghz2) {
        int n;
        this.cnvn = true;
        if (!ghz2.hnx) {
            nhv.acv("SFChaosStoneServer", "handleLoadGlyphResponseMessage() no persisted glyph row, treating as unowned but registered.");
            this.uoc();
            return;
        }
        if (ghz2.ajcw == null) {
            nhv.acy("SFChaosStoneServer", "handleLoagGlyphResponseMessage() glyph data is null?!");
            this.uoc();
            return;
        }
        if (ghz2.ajcw.ahwf == null || ghz2.ajcw.ahwf.length == 0) {
            nhv.acv("SFChaosStoneServer", "handleLoadGlyphResponseMessage() no attributes");
            this.uoc();
            return;
        }
        nhv.acv("SFChaosStoneServer", "handleLoadGlyphResponseMessage() received glyph persistence data attributes= " + ghz2.ajcw.ahwf.length);
        Map map2 = this.gvx().anq();
        boolean bl = false;
        for (afm afm2 : ghz2.ajcw.ahwf) {
            afm afm3;
            if (afm2 == null) continue;
            if (afm2.getType() == 9877) {
                bl = true;
            }
            if ((afm3 = (afm)map2.get(afm2.getType())) == null) {
                nhv.acv("SFChaosStoneServer", "handleLoadGlyphResponseMessage() attribute not found: " + afm2.anh());
                continue;
            }
            afm3.aae(afm2.anl());
            nhv.acv("SFChaosStoneServer", "handleLoadGlyphResponseMessage() loading attribute '" + String.valueOf(afm2) + "'");
        }
        afm afm4 = (afm)map2.get(9840);
        int n2 = n = afm4 != null && afm4.anl() != null ? 1 : 0;
        if (n != 0 && !bl) {
            this.gxg();
        }
        this.uoc();
        if (n != 0 && !bl) {
            this.qym = true;
        }
    }

    private void uoc() {
        this.cdjm = false;
        this.uod();
        this.wzq();
        this.wzm();
        this.uon();
        this.wgh();
        if (this.qyn != null) {
            this.qyn.aad(this);
        }
        this.uok();
        this.uos();
    }

    private void uod() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        afx afx2 = afo2.adi(9879);
        if (afx2 == null) {
            return;
        }
        int n = afx2.aop();
        if (n == 2) {
            double d = this.uoe();
            if (d > 0.0) {
                this.cdje.akq(d);
                nhv.acv("SFChaosStoneServer", "restoreChallengeStateFromPersistence() glyph immune for another " + (long)d + "s");
                return;
            }
        } else if (n == 1) {
            nhv.acv("SFChaosStoneServer", "restoreChallengeStateFromPersistence() dropping a persisted CHALLENGED state, challenger context is gone.");
        }
        this.cdje.reset();
        this.uon();
        this.ajx(0.0);
        this.ajy(this.uom());
    }

    private double uoe() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return 0.0;
        }
        agi agi2 = afo2.adl(9881);
        if (agi2 == null) {
            return 0.0;
        }
        String string = agi2.aqc();
        if (string == null || string.isEmpty() || "NULL".equalsIgnoreCase(string)) {
            return 0.0;
        }
        try {
            Date date = qyk.parse(string);
            return (double)(date.getTime() - Calendar.getInstance().getTimeInMillis()) / 1000.0;
        }
        catch (ParseException parseException) {
            nhv.acz("SFChaosStoneServer", "Failed to parse glyph immunity end time '" + string + "'");
            return 0.0;
        }
    }

    private void gxg() {
        agi agi2 = this.gxh();
        if (agi2 == null) {
            return;
        }
        Date date = new Date(Calendar.getInstance().getTimeInMillis());
        agi2.aae(qyk.format(date));
    }

    private agi gxh() {
        Map map2 = this.gvx().anq();
        if (map2 == null) {
            return null;
        }
        afm afm2 = (afm)map2.get(9877);
        if (afm2 == null) {
            afm2 = new agi();
            afm2.setType(9877);
            afm2.aae("");
            this.gvx().aab(afm2);
        }
        return (agi)afm2;
    }

    private void aae(fah fah2) {
        if (fah2.awc() == null || fah2.awc().equals("")) {
            nhv.acy("SFChaosStoneServer", "handleClanNameForAreaChat() OWNERSHIP FLIP LOST on glyph " + this.getTileID() + " (" + this.gxm() + "): clan " + String.valueOf(fah2.auz()) + " (flip requested for " + String.valueOf(this.cdjl) + ") returned an empty clan name. Glyph is immune but ownership is unchanged.");
            this.cdjl = null;
            this.uok();
            return;
        }
        this.cdjl = null;
        SFVector3 sFVector3 = this.gdz().gaw();
        String string = this.gxm();
        rpe rpe2 = this.wze();
        this.aaa(fah2.awc(), fah2.auz(), string);
        if (fah2.auz() != null && fah2.auz().equals(this.gxq())) {
            this.aaa(rpe2, rpe.aam(fah2.awc(), fah2.auz()), this.qyq, this.cnvo, sFVector3);
        }
        this.qym = true;
        this.qyn.aad(this);
        eud eud2 = (eud)this.MessageDelegator.aap(2347, this.GUID, net.bozb);
        eud2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_CAPTURE_GLYPH);
        eud2.agbk = sFVector3;
        eud2.SphereRadius = 500.0f;
        eud2.agbe = new nlg[]{new nly(fah2.awc()), new nly(string)};
        this.MessageDelegator.abd(eud2);
        this.uok();
    }

    private rpe wze() {
        SFGUID sFGUID = this.gxq();
        if (sFGUID != null && !sFGUID.equals(SFGUID.DUMMY_GUID)) {
            afo afo2 = this.gvx();
            String string = afo2 == null ? null : afo2.adm(9744);
            return rpe.aam(string, sFGUID);
        }
        SFRaceAlliance sFRaceAlliance = this.eae();
        if (sFRaceAlliance != SFRaceAlliance.UNKNOWN) {
            return rpe.aas(sFRaceAlliance);
        }
        return rpe.xjv();
    }

    private void aaa(rpe rpe2, rpe rpe3, SFGUID sFGUID, String string, SFVector3 sFVector3) {
        boolean bl = sFGUID != null && !sFGUID.equals(SFGUID.DUMMY_GUID);
        String string2 = rpd.aaa(this.getTileID(), this.gxm(), this.GUID, this.uof(), rpe2, rpe3, bl ? sFGUID.getObjectSpaceGUID() : 0, string, sFVector3);
        rpd.aaa(this.MessageDelegator, this.GUID, string2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (rpd.aaa(sFMiddlewareMessage, "glyph stone " + String.valueOf(this.GUID))) {
            return;
        }
        if (rjw.aaa(this.MessageDelegator, sFMiddlewareMessage, "glyph stone " + String.valueOf(this.GUID))) {
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    private void gxj() {
        if (this.gdz() == null) {
            return;
        }
        if (this.uog()) {
            nhv.acv("SFChaosStoneServer", "requestSave() refused for 'DFLauncherBindstone' (excluded from territory control; shares its persistence key with a real glyph)");
            return;
        }
        if (nju.cjmg) {
            nhv.acv("SFChaosStoneServer", "requestSave() refused on an instance node for glyph " + this.getTileID());
            return;
        }
        String string = SFDarkfallConfig.ajj(this.gdz().gaw());
        giw giw2 = (giw)this.MessageDelegator.aap(7226, this.GUID, net.tzr);
        giw2.flz = string;
        giw2.ajeu = this.gxk();
        this.MessageDelegator.abd(giw2);
    }

    private mcb gxk() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return new mcb();
        }
        ArrayList arrayList = new ArrayList();
        crf.aaa(arrayList, afo2.adl(9744));
        crf.aaa(arrayList, afo2.adk(9840));
        crf.aaa(arrayList, afo2.adi(9874));
        crf.aaa(arrayList, afo2.adi(9875));
        crf.aaa(arrayList, afo2.acz(9876));
        crf.aaa(arrayList, afo2.adl(9877));
        crf.aaa(arrayList, afo2.adi(9878));
        crf.aaa(arrayList, afo2.adi(9879));
        crf.aaa(arrayList, afo2.adl(9880));
        crf.aaa(arrayList, afo2.adl(9881));
        crf.aaa(arrayList, afo2.adl(9890));
        mcb mcb2 = new mcb();
        mcb2.ahwf = arrayList.toArray(new afm[arrayList.size()]);
        return mcb2;
    }

    private static void aaa(List list, afm afm2) {
        if (afm2 != null) {
            list.add(afm2);
        }
    }

    private String gxm() {
        SFVector3 sFVector3 = this.gdz().gaw();
        return SFDarkfallConfig.ajk(sFVector3);
    }

    private String getTileID() {
        if (this.gdz() == null) {
            return null;
        }
        return SFDarkfallConfig.ajj(this.gdz().gaw());
    }

    public boolean uof() {
        SFTerritoryGlyphDef sFTerritoryGlyphDef = this.uoi();
        return sFTerritoryGlyphDef != null && sFTerritoryGlyphDef.isLawful();
    }

    private boolean uog() {
        return SFDarkfallConfig.cbl(super.bvv());
    }

    private void uoh() {
        afo afo2 = this.gvx();
        if (afo2 == null || afo2.adl(1328) == null) {
            nhv.acy("SFChaosStoneServer", "markExcludedStoneForClient() no DISPLAY_NAME attribute on '" + super.bvv() + "'; the client cannot tell it from a glyph");
            return;
        }
        String string = super.bvv();
        afo2.aaa(1328, string == null || string.length() == 0 ? cdjr : string);
    }

    public SFTerritoryGlyphDef uoi() {
        if (this.uog()) {
            return null;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return null;
        }
        String string = this.getTileID();
        if (string == null) {
            return null;
        }
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(string);
        if (sFTerritoryGlyphDef != null) {
            return sFTerritoryGlyphDef;
        }
        String string2 = sFTerritoryMapConfig.getOwningGlyphForTileID(string);
        if (string2 == null) {
            return null;
        }
        return sFTerritoryMapConfig.getGlyphByTileCode(string2);
    }

    public SFChaosStoneServer$GlyphChallengeState uoj() {
        return SFChaosStoneServer$GlyphChallengeState.fromOrdinal(this.cdje.hcv());
    }

    public SFRaceAlliance eae() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return SFRaceAlliance.UNKNOWN;
        }
        afx afx2 = afo2.adi(9878);
        if (afx2 == null) {
            return SFRaceAlliance.UNKNOWN;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(afx2.aop());
        return sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance;
    }

    public void aad(SFRaceAlliance sFRaceAlliance) {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            nhv.acy("SFChaosStoneServer", "setOwningRaceAlliance() attribute manager is null");
            return;
        }
        if (sFRaceAlliance == null) {
            sFRaceAlliance = SFRaceAlliance.UNKNOWN;
        }
        this.aaa("", null, this.gxm());
        afo2.aam(9878, sFRaceAlliance.ordinal());
        afo2.aaa(9744, sFRaceAlliance == SFRaceAlliance.UNKNOWN ? "" : sFRaceAlliance.dsz());
        this.qym = true;
    }

    private void aak(SFRaceAlliance sFRaceAlliance) {
        if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return;
        }
        SFGUID sFGUID = (SFGUID)net.bpav.get((Object)sFRaceAlliance);
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nfb.cdvv.aad(new nly(this.gxm()))};
        this.MessageDelegator.abd(euj2);
    }

    private void whz() {
        if (!this.uof()) {
            return;
        }
        SFRaceAlliance sFRaceAlliance = this.eae();
        if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return;
        }
        SFGUID sFGUID = (SFGUID)net.bpav.get((Object)sFRaceAlliance);
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GLYPH_CHALLENGE_DEFENDER_WARNING);
        euj2.agbe = new nlg[]{new nly(this.gxm()), new nly(Integer.toString(this.wzg()))};
        this.MessageDelegator.abd(euj2);
        nhv.acv("SFChaosStoneServer", "announceGlyphChallengedToRaceAlliance() warned " + String.valueOf((Object)sFRaceAlliance) + " that " + this.gxm() + " is under challenge");
    }

    private boolean aap(SFRaceAlliance sFRaceAlliance) {
        if (!this.uof()) {
            return false;
        }
        if (!this.cdje.uoy()) {
            return false;
        }
        if (this.cdje.upd()) {
            return false;
        }
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        if (this.cdjg == null || this.cdjg == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        return this.cdjg != sFRaceAlliance;
    }

    private void aaq(SFRaceAlliance sFRaceAlliance) {
        SFRaceAlliance sFRaceAlliance2 = this.cdjg;
        if (sFRaceAlliance2 == null || sFRaceAlliance2 == SFRaceAlliance.UNKNOWN) {
            return;
        }
        nlg nlg2 = nfb.cxym.aad(new nly(this.gxm()), new nly(sFRaceAlliance == null ? "" : sFRaceAlliance.dsz()));
        SFGUID sFGUID = (SFGUID)net.bpav.get((Object)sFRaceAlliance2);
        if (sFGUID != null) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            euj2.agbe = new nlg[]{nlg2};
            this.MessageDelegator.abd(euj2);
        }
        this.aac(this.cdjj, nlg2);
        nhv.acv("SFChaosStoneServer", "announceChallengeTakenOver() told " + String.valueOf((Object)sFRaceAlliance2) + " that " + String.valueOf((Object)sFRaceAlliance) + " took the challenge on " + this.gxm());
    }

    private void wia() {
        if (this.gdz() == null) {
            return;
        }
        eud eud2 = (eud)this.MessageDelegator.aap(2347, this.GUID, net.bozb);
        eud2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GLYPH_CHALLENGE_STARTED);
        eud2.agbk = this.gdz().gaw();
        eud2.SphereRadius = 500.0f;
        eud2.agbe = new nlg[]{new nly(this.gxm()), new nly(Integer.toString(this.wzg()))};
        this.MessageDelegator.abd(eud2);
    }

    private void aac(SFGUID sFGUID, nlg nlg2) {
        this.aaa(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nlg2);
    }

    private void aad(SFGUID sFGUID, nlg nlg2) {
        this.aaa(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_SINGLE_PARAM_ONSCREEN_LARGE, nlg2);
    }

    public void bvz(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, sFGUID);
        feg2.rjq = 102;
        this.MessageDelegator.abd(feg2);
    }

    private void aaa(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg nlg2) {
        if (sFGUID == null || nlg2 == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = new nlg[]{nlg2};
        this.MessageDelegator.abd(euj2);
    }

    private String wzf() {
        return rls.aaa(this.cdjg, this.cdjf, this.cnuz, this.cdjh);
    }

    public void aaa(SFGUID sFGUID, SFRaceAlliance sFRaceAlliance, String string, SFGUID sFGUID2) {
        if (this.uog()) {
            nhv.acy("SFChaosStoneServer", "startChallenge() refused on 'DFLauncherBindstone' (excluded from territory control), challenger clan " + String.valueOf(sFGUID));
            return;
        }
        afo afo2 = this.gvx();
        if (afo2 == null) {
            nhv.acy("SFChaosStoneServer", "startChallenge() attribute manager is null");
            return;
        }
        this.uol();
        if (!this.cdje.ajz(this.uom())) {
            if (!this.aap(sFRaceAlliance) || !this.cdje.amy(this.uom())) {
                nhv.acv("SFChaosStoneServer", (String)(this.cdje.upd() ? "startChallenge() refused, a persisted immunity is still waiting to be applied" : "startChallenge() refused, glyph is " + String.valueOf((Object)this.uoj()) + " (" + (long)this.cdje.akc(this.uom()) + "s remaining)"));
                return;
            }
            this.aaq(sFRaceAlliance);
            nhv.acv("SFChaosStoneServer", "startChallenge() " + String.valueOf((Object)sFRaceAlliance) + " took the running challenge on " + this.gxm() + " from " + String.valueOf((Object)this.cdjg));
        }
        this.cdjf = sFGUID;
        this.cdjg = sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance;
        this.cdjh = string;
        this.cnuz = null;
        this.cdjj = sFGUID2;
        this.cdji = null;
        if (rls.aaa(this.cdjg, this.cdjf)) {
            this.bwb(this.cdjf);
        }
        this.uon();
        afo2.aaa(9880, string == null ? "" : string);
        afo2.aam(9882, this.cdjg.ordinal());
        this.ajy(this.uom());
        this.uok();
        this.whz();
        this.wia();
        this.wzh();
        this.amh(this.uom());
        this.bvz(sFGUID2);
        this.qym = true;
        nhv.acv("SFChaosStoneServer", "startChallenge() window open for " + (long)this.cdje.xjl() + "s on " + this.gxm());
    }

    private int wzg() {
        return (int)Math.round(this.cdje.xjl() / 60.0);
    }

    private void wzh() {
        SFGUID sFGUID;
        nly nly2 = new nly(Integer.toString(this.wzg()));
        if (crf.bwa(this.cdjf)) {
            this.aan(this.cdjf, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GLYPH_ATTACK_START, new nly(this.gxm()), nly2);
        }
        if (!crf.bwa(sFGUID = this.gxq())) {
            return;
        }
        this.aan(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GLYPH_UNDER_ATTACK, new nmc(this.gxm()), nly2);
        for (SFGUID sFGUID2 : this.cdjk) {
            if (!crf.bwa(sFGUID2) || sFGUID2.equals(sFGUID)) continue;
            this.aan(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_GLYPH_UNDER_ATTACK, new nmc(this.gxm()), nly2);
        }
    }

    private static boolean bwa(SFGUID sFGUID) {
        return sFGUID != null && !sFGUID.equals(SFGUID.DUMMY_GUID);
    }

    private void aan(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
        euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj3.aaf(sFChatConstants$ChatNotificationType);
        euj3.agbe = nlgArray;
        gsz gsz2 = (gsz)this.MessageDelegator.aap(3599, this.GUID, net.bpgk);
        gsz2.ajud = euj3;
        gsz2.esz = sFGUID;
        this.MessageDelegator.abd(gsz2);
    }

    public boolean bph(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (!this.cdje.uoy()) {
            nhv.acv("SFChaosStoneServer", "beginCancelChannel() refused, glyph is " + String.valueOf((Object)this.uoj()));
            return false;
        }
        if (this.cdje.upb()) {
            boolean bl = crf.bpi(sFGUID).equals(this.cdje.upc());
            nhv.acv("SFChaosStoneServer", bl ? "beginCancelChannel() already channelling, leaving progress alone" : "beginCancelChannel() refused, another defender is already channelling");
            return bl;
        }
        bgo bgo2 = this.bpj(sFGUID);
        if (bgo2 == null) {
            nhv.acv("SFChaosStoneServer", "beginCancelChannel() refused, player is not in the glyph's interaction sphere");
            return false;
        }
        if (!this.aaa(bgo2)) {
            nhv.acv("SFChaosStoneServer", "beginCancelChannel() refused, player is not an entitled defender");
            return false;
        }
        SFVector3 sFVector3 = bgo2.fuw();
        if (sFVector3 == null) {
            bgo2.dnz();
            nhv.acv("SFChaosStoneServer", "beginCancelChannel() refused, defender position not known yet");
            return false;
        }
        this.uol();
        if (!this.cdje.aaa(crf.bpi(sFGUID), this.uom(), sFVector3.x, sFVector3.y, sFVector3.z)) {
            return false;
        }
        this.cdji = sFGUID;
        this.bvz(sFGUID);
        bgo2.dnz();
        bgo2.dqc();
        this.ajy(this.uom());
        nhv.acv("SFChaosStoneServer", "beginCancelChannel() " + (long)this.cdje.uow() + "s channel started by " + String.valueOf(sFGUID));
        return true;
    }

    public void uok() {
        SFTerritoryGlyphDef sFTerritoryGlyphDef = this.uoi();
        nhv.acv("SFChaosStoneServer", "notifyTerritoryManager() tile=" + this.getTileID() + " glyph=" + (sFTerritoryGlyphDef == null ? "(unmapped)" : sFTerritoryGlyphDef.TileCode) + " state=" + String.valueOf((Object)this.uoj()) + " lawful=" + this.uof() + " clanOwner=" + String.valueOf(this.gxq()) + " raceOwner=" + String.valueOf((Object)this.eae()));
        if (sFTerritoryGlyphDef == null || sFTerritoryGlyphDef.TileCode == null) {
            return;
        }
        String string = super.bvv();
        if (string != null && sFTerritoryGlyphDef.Name != null && !string.equals(sFTerritoryGlyphDef.Name)) {
            nhv.acy("SFChaosStoneServer", "notifyTerritoryManager() bind stone '" + string + "' is registering under glyph " + sFTerritoryGlyphDef.TileCode + " ('" + sFTerritoryGlyphDef.Name + "'), which is not its own; it is not a declared glyph and belongs in SFDarkfallConfig.TERRITORY_EXCLUDED_BINDSTONE_NAMES");
        }
        this.uot();
        qbz qbz2 = qbz.uph();
        if (qbz2 != null) {
            double d = this.uom();
            double d2 = this.amj(d);
            qbz2.aaa(sFTerritoryGlyphDef.TileCode, this.wzo(), d + this.cdje.akb(d), d2 > 0.0 ? (int)Math.ceil(d2) : 0);
        }
    }

    private static String bpi(SFGUID sFGUID) {
        return String.valueOf(sFGUID.getObjectSpaceGUID());
    }

    private bgo bpj(SFGUID sFGUID) {
        for (bgo bgo2 : this.qyg.values()) {
            if (bgo2 == null || !sFGUID.equals(bgo2.boo())) continue;
            return bgo2;
        }
        return null;
    }

    private boolean aaa(bgo bgo2) {
        if (this.uof()) {
            if (!SFDarkfallAlignmentRules.aaz(bgo2.wht(), bgo2.whu())) {
                return false;
            }
            SFRaceAlliance sFRaceAlliance = this.eae();
            if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
                return false;
            }
            return sFRaceAlliance.isAlliedToRaceAlliance(bgo2.unk());
        }
        SFGUID sFGUID = this.gxq();
        if (sFGUID == null) {
            return false;
        }
        SFGUID sFGUID2 = bgo2.auz();
        if (sFGUID2 == null) {
            return false;
        }
        return sFGUID.equals(sFGUID2) || this.cdjk.contains(sFGUID2);
    }

    private void abd(SFGUID[] sFGUIDArray) {
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.cdjk = Collections.emptySet();
            return;
        }
        this.cdjk = new HashSet<SFGUID>(Arrays.asList(sFGUIDArray));
    }

    private void abi(SFGUID sFGUID, String string) {
        if (sFGUID == null) {
            return;
        }
        if (!this.cdje.adw(crf.bpi(sFGUID), string)) {
            return;
        }
        this.cdji = null;
        this.uoo();
        nhv.acv("SFChaosStoneServer", "cancel channel interrupted (" + string + ") for " + String.valueOf(sFGUID));
    }

    private void bzs(String string) {
        if (!this.cdje.bzt(string)) {
            return;
        }
        this.cdji = null;
        this.uoo();
        nhv.acv("SFChaosStoneServer", "cancel channel interrupted (" + string + ")");
    }

    private void uol() {
        this.cdje.aak(SFClanConquestConfig.uns(), SFClanConquestConfig.unt(), SFClanConquestConfig.unu());
    }

    private double uom() {
        return this.pdm == null ? 0.0 : this.pdm.TotalTime;
    }

    private void uon() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        if (afo2.adi(9879) == null) {
            afx afx2 = new afx();
            afx2.setType(9879);
            afx2.aae(this.cdje.hcv());
            afo2.aab(afx2);
            nhv.acv("SFChaosStoneServer", "writeChallengeStateAttribute() created GLYPH_CHALLENGE_STATE on " + this.getTileID() + ", state " + this.cdje.hcv());
            return;
        }
        afo2.aam(9879, this.cdje.hcv());
    }

    private void ajx(double d) {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        if (afo2.adl(9881) == null) {
            return;
        }
        if (d <= 0.0) {
            afo2.aaa(9881, "");
            return;
        }
        Date date = new Date(Calendar.getInstance().getTimeInMillis() + (long)(d * 1000.0));
        afo2.aaa(9881, qyk.format(date));
    }

    private void ajy(double d) {
        String string;
        String string2;
        agi agi2;
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        afu afu2 = afo2.adb(9872);
        if (afu2 != null) {
            float f = (float)this.cdje.akc(d);
            if (afu2.aom() != f) {
                afu2.aak(f);
            }
        }
        if ((agi2 = afo2.adl(9873)) == null) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (this.cdje.upb() && this.cdji != null) {
            stringBuilder.append("ID:").append(this.cdji.getObjectSpaceGUID()).append('=').append((long)Math.ceil(this.cdje.akd(d))).append(';');
        }
        if (this.cnvy.isActive() && this.cnvz != null) {
            stringBuilder.append("ID:").append(this.cnvz.getObjectSpaceGUID()).append('=').append((long)Math.ceil(this.cnvy.anc(d))).append(';');
        }
        if (!(string2 = stringBuilder.toString()).equals((string = agi2.aqc()) == null ? "" : string)) {
            agi2.ach(string2);
        }
    }

    private void uoo() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        agi agi2 = afo2.adl(9873);
        if (agi2 != null) {
            agi2.ach("");
        }
    }

    private void uop() {
        if (this.uof()) {
            if (this.cdjg == SFRaceAlliance.UNKNOWN) {
                nhv.acy("SFChaosStoneServer", "applyChallengeWon() REFUSED on lawful glyph " + this.getTileID() + ": challenger race alliance is UNKNOWN (challenger clan " + String.valueOf(this.cdjf) + "). Ownership unchanged -- a lawful glyph must never become clan-owned.");
                this.uoq();
                return;
            }
            this.gxg();
            rpe rpe2 = this.wze();
            this.aad(this.cdjg);
            if (this.eae() == this.cdjg) {
                this.aaa(rpe2, rpe.aas(this.cdjg), this.cdjj, this.cdjh, this.gdz().gaw());
            }
            if (this.eae() == this.cdjg) {
                List<SFGUID> list = this.cnva != null && !this.cnva.isEmpty() ? this.cnva : (this.cdjj == null ? null : Collections.singletonList(this.cdjj));
                this.cnvh.aaa(this.MessageDelegator, this.GUID, list, this.cdjh, this.cdjg, true, this.getTileID());
            }
            if (this.qyn != null) {
                this.qyn.aad(this);
            }
            this.aak(this.cdjg);
            this.uoq();
            return;
        }
        if (this.cdjf != null) {
            this.qyq = this.cdjj != null ? this.cdjj : SFGUID.DUMMY_GUID;
            this.cnvo = this.cdjh;
            this.gxg();
            this.bpk(this.cdjf);
        } else {
            nhv.acy("SFChaosStoneServer", "applyChallengeWon() no challenger recorded on " + this.getTileID() + ", ownership unchanged");
        }
        this.uoq();
    }

    private void uoq() {
        this.cdjf = null;
        this.cdjg = SFRaceAlliance.UNKNOWN;
        this.cdjh = null;
        this.cnuz = null;
        this.cdjj = null;
        this.cnva = null;
        this.cdji = null;
        afo afo2 = this.gvx();
        if (afo2 != null && afo2.adl(9880) != null) {
            afo2.aaa(9880, "");
        }
        if (afo2 != null && afo2.adi(9882) != null) {
            afo2.aam(9882, SFRaceAlliance.UNKNOWN.ordinal());
        }
    }

    private void aaa(fbq fbq2) {
        if (fbq2.kfp() == null) {
            nhv.acy("SFChaosStoneServer", "handleGlyphNotifyStartAttack() attacker GUID is null");
            return;
        }
        if (this.uog()) {
            nhv.acy("SFChaosStoneServer", "handleGlyphNotifyStartAttack() refused on 'DFLauncherBindstone' (excluded from territory control)");
            return;
        }
        bgo bgo2 = (bgo)this.qyg.get(fbq2.kfp());
        if (bgo2 != null) {
            bgo2.dnz();
            bgo2.dqc();
        }
    }

    private void aab(fbq fbq2) {
        SFGUID sFGUID;
        if (this.cnvi != null || this.wzk() != null) {
            nhv.aav(5, "SFChaosStoneServer", "handleGlyphNotifyStartTimer() refused on rune glyph " + this.getTileID() + " (clan " + String.valueOf(fbq2.auz()) + "): classic windows never run on a rune glyph");
            return;
        }
        if (this.uog()) {
            nhv.acy("SFChaosStoneServer", "handleGlyphNotifyStartTimer() refused on 'DFLauncherBindstone' (excluded from territory control), clan " + String.valueOf(fbq2.auz()));
            return;
        }
        if (fbq2.auz() == null) {
            nhv.acv("SFChaosStoneServer", "handleGlyphNotifyStartTimer() conquests can only be initiated by clans");
            return;
        }
        this.abd(fbq2.usc());
        SFRaceAlliance sFRaceAlliance = this.uof() ? SFRaceAlliance.getRaceAllianceFromOrdinal(fbq2.usd()) : SFRaceAlliance.UNKNOWN;
        SFGUID sFGUID2 = sFGUID = fbq2.kfp() != null ? net.bmt(fbq2.kfp()) : null;
        if (this.uof() && sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            nhv.acy("SFChaosStoneServer", "handleGlyphNotifyStartTimer() refused on lawful glyph " + this.getTileID() + ": challenger race alliance could not be resolved (challenger clan " + String.valueOf(fbq2.auz()) + ")");
            this.aac(sFGUID, nfb.cdvw);
            return;
        }
        this.aaa(fbq2.auz(), sFRaceAlliance, fbq2.use(), sFGUID);
    }

    private void aad(fgo fgo2) {
        if (fgo2.aej() == null) {
            nhv.acy("SFChaosStoneServer", "handleUnclannedGlyphChallengeRequest() no sender to answer");
            return;
        }
        if (this.uog()) {
            nhv.acy("SFChaosStoneServer", "handleUnclannedGlyphChallengeRequest() refused on 'DFLauncherBindstone' (excluded from territory control)");
            this.aac(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        if (!this.uof()) {
            nhv.acv("SFChaosStoneServer", "handleUnclannedGlyphChallengeRequest() refused on lawless glyph " + this.getTileID() + ": an unclanned player cannot take a clan-owned glyph");
            this.aac(fgo2, SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER_GLYPH);
            return;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(fgo2.usd());
        if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            nhv.acy("SFChaosStoneServer", "handleUnclannedGlyphChallengeRequest() refused on lawful glyph " + this.getTileID() + ": challenger race alliance could not be resolved");
            this.aac(fgo2, SFClanConquestOperationsResult.GLYPH_CHALLENGE_RACE_UNKNOWN);
            return;
        }
        if (this.eae() == sFRaceAlliance) {
            this.aac(fgo2, SFClanConquestOperationsResult.RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH);
            return;
        }
        if (this.cnvi != null) {
            this.aac(fgo2, this.aab(null, fgo2.eyp(), sFRaceAlliance.ordinal(), fgo2.awb()));
            return;
        }
        if (this.wzk() != null) {
            this.bwf(fgo2.eyp());
            this.aac(fgo2, SFClanConquestOperationsResult.RUNE_GLYPH_UNAVAILABLE);
            return;
        }
        if (this.cdje.uoz() || this.cdje.upd()) {
            this.aac(fgo2, SFClanConquestOperationsResult.GLYPH_IMMUNE);
            return;
        }
        if (this.cdje.uoy() && !this.aap(sFRaceAlliance)) {
            this.aac(fgo2, SFClanConquestOperationsResult.GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN);
            return;
        }
        this.abd(null);
        this.aaa(null, sFRaceAlliance, fgo2.awb(), fgo2.eyp());
        if (!this.cdje.uoy()) {
            nhv.acy("SFChaosStoneServer", "handleUnclannedGlyphChallengeRequest() startChallenge() refused on " + this.getTileID());
            this.aac(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        nhv.acv("SFChaosStoneServer", "handleUnclannedGlyphChallengeRequest() window open on " + this.gxm() + " for unclanned challenger " + fgo2.awb() + " (" + String.valueOf((Object)sFRaceAlliance) + ")");
        this.aac(fgo2, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
    }

    private void aac(fgo fgo2, SFClanConquestOperationsResult sFClanConquestOperationsResult) {
        fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.GUID, fgo2.aej());
        this.MessageDelegator.aab(fgo2, fgp2);
        fgp2.acom = true;
        fgp2.cmu(sFClanConquestOperationsResult.ordinal());
        fgp2.cmv(0);
        this.MessageDelegator.abd(fgp2);
    }

    private void aac(fbq fbq2) {
        if (fbq2.kfp() == null) {
            nhv.acy("SFChaosStoneServer", "handleGlyphNotifyCancelChallenge() attacker GUID is null");
            return;
        }
        SFGUID sFGUID = net.bmt(fbq2.kfp());
        if (!this.cdje.uoy() && this.cnvr != null && SFClanConquestConfig.wst()) {
            this.bwc(sFGUID);
            return;
        }
        boolean bl = this.cdje.upb();
        boolean bl2 = this.bph(sFGUID);
        if (!bl2) {
            this.aac(sFGUID, this.bto(sFGUID));
            return;
        }
        if (!bl) {
            this.aac(sFGUID, nfb.cdvt);
        }
    }

    private nlg bto(SFGUID sFGUID) {
        if (!this.uof()) {
            return nfb.cdvs;
        }
        bgo bgo2 = this.bpj(sFGUID);
        if (bgo2 == null) {
            return nfb.cdvs;
        }
        if (!SFDarkfallAlignmentRules.aaz(bgo2.wht(), bgo2.whu())) {
            return nfb.clwl;
        }
        return nfb.cdvs;
    }

    private void aad(fbq fbq2) {
        SFGUID sFGUID = fbq2.auz();
        if (sFGUID == null) {
            nhv.acy("SFChaosStoneServer", "handleGlyphNotifyReleaseOwner() clan GUID is null");
            return;
        }
        if (this.cdjm) {
            this.clml = sFGUID;
            this.clmm = fbq2.use();
            nhv.acv("SFChaosStoneServer", "handleGlyphNotifyReleaseOwner() glyph " + this.getTileID() + " still loading; release for " + String.valueOf(sFGUID) + " parked");
            return;
        }
        if (!this.abq(sFGUID, fbq2.use())) {
            return;
        }
        if (this.qyn != null) {
            this.qyn.aad(this);
        }
        this.uok();
    }

    private void wgh() {
        if (this.clml == null) {
            return;
        }
        SFGUID sFGUID = this.gxq();
        if (sFGUID == null || sFGUID.equals(SFGUID.DUMMY_GUID)) {
            return;
        }
        SFGUID sFGUID2 = this.clml;
        String string = this.clmm;
        this.clml = null;
        this.clmm = null;
        this.abq(sFGUID2, string);
    }

    private boolean abq(SFGUID sFGUID, String string) {
        if (!qev.adj(this.gxq(), sFGUID)) {
            nhv.acv("SFChaosStoneServer", "applyOwnerRelease() ignored on " + this.getTileID() + ": owner is " + String.valueOf(this.gxq()) + ", release was for " + String.valueOf(sFGUID));
            return false;
        }
        afo afo2 = this.gvx();
        if (afo2 == null) {
            nhv.acy("SFChaosStoneServer", "applyOwnerRelease() attribute manager is null");
            return false;
        }
        afo2.aab(9840, null);
        afo2.aaa(9744, "");
        this.abd(null);
        this.qym = true;
        nhv.aav(2, "SFChaosStoneServer", "applyOwnerRelease() glyph " + this.getTileID() + " (" + this.gxm() + ") released: owner clan '" + string + "' " + String.valueOf(sFGUID) + " was deleted");
        return true;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        double d;
        this.pdm = sFGameTime;
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        if (this.cnvi != null) {
            try {
                this.cnvi.doTick(sFGameTime);
            }
            catch (RuntimeException runtimeException) {
                this.aac("doTick", runtimeException);
            }
        }
        if ((d = this.pdm.TotalTime) < this.qyp) {
            return;
        }
        this.qyp = d + 1.0;
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        if (this.qym) {
            this.qym = false;
            this.gxj();
        }
        if (this.cdjm) {
            if (this.cdjn < 0.0) {
                this.cdjn = d;
            } else if (d - this.cdjn >= 60.0) {
                nhv.acy("SFChaosStoneServer", "doTick() glyph persistence load on " + this.getTileID() + " has not answered in 60s; completing the load with default state so ownership queries (" + this.cdjp.size() + " parked) stop waiting. Ownership may be WRONG until persistence recovers.");
                this.uoc();
            }
        }
        if (afo2.adi(9879) == null) {
            return;
        }
        this.uol();
        if (this.cdje.upd()) {
            this.cdje.akr(d);
            this.uon();
        }
        try {
            this.aml(d);
            this.amn(d);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFChaosStoneServer", "glyph harvest tick on " + this.getTileID() + " failed: " + String.valueOf(runtimeException));
        }
        this.uor();
        this.ami(d);
        int n = this.cdje.ake(d);
        switch (n) {
            case 1: {
                nhv.acv("SFChaosStoneServer", "doTick() challenge window closed, glyph flips.");
                this.uop();
                this.uon();
                this.ajx(this.cdje.akb(d));
                this.uok();
                this.qym = true;
                break;
            }
            case 2: {
                nhv.acv("SFChaosStoneServer", "doTick() defender completed the cancel channel, ownership unchanged.");
                SFGUID sFGUID = this.cdji;
                this.uoq();
                this.uon();
                this.ajx(this.cdje.akb(d));
                this.uok();
                this.qym = true;
                this.aac(sFGUID, nfb.cdvu);
                if (!this.uof()) break;
                this.cnvh.aaa(this.MessageDelegator, this.GUID, sFGUID, null, this.eae(), false, this.getTileID());
                break;
            }
            case 4: {
                nhv.aav(2, "SFChaosStoneServer", "doTick() challenge on " + this.getTileID() + " abandoned: contester " + String.valueOf(this.cdjj) + " (" + this.cdjh + ") stayed out of the 150 m leash for " + (long)this.cdje.xjm() + "s");
                SFGUID sFGUID = this.cdjj;
                this.uoq();
                this.uon();
                this.ajx(0.0);
                this.uok();
                this.qym = true;
                this.aad(sFGUID, nfb.cxyr.aad(new nly(this.gxm())));
                break;
            }
            case 3: {
                nhv.acv("SFChaosStoneServer", "doTick() immunity expired, glyph is challengeable again.");
                this.uon();
                this.ajx(0.0);
                this.uok();
                this.qym = true;
                break;
            }
        }
        if (!this.cdje.uoy()) {
            this.wzj();
        }
        this.ajy(d);
    }

    private void uor() {
        if (!this.cdje.upb()) {
            return;
        }
        if (this.cdji == null) {
            this.bzs("left-area");
            return;
        }
        bgo bgo2 = this.bpj(this.cdji);
        if (bgo2 == null) {
            this.bzs("left-area");
            return;
        }
        SFVector3 sFVector3 = bgo2.fuw();
        if (sFVector3 == null) {
            return;
        }
        if (this.cdje.abh(sFVector3.x, sFVector3.y, sFVector3.z)) {
            this.cdji = null;
            this.uoo();
            nhv.acv("SFChaosStoneServer", "cancel channel interrupted (moved too far)");
        }
    }

    private void amh(double d) {
        if (this.cdjj == null) {
            nhv.acy("SFChaosStoneServer", "openChallengerLeash() challenge on " + this.getTileID() + " has no contester PSO; it runs without a leash");
            return;
        }
        this.wzi();
        this.cnvg = d;
        this.aad(this.cdjj, nfb.cxyn.aad(new nly(Integer.toString(150)), new nly(Long.toString((long)this.cdje.xjm()))));
    }

    private void ami(double d) {
        if (!this.cdje.uoy()) {
            return;
        }
        if (this.cdjj == null) {
            return;
        }
        if (this.cnve == null) {
            this.wzi();
            this.cnvg = d;
        }
        if (this.cnve == null) {
            return;
        }
        boolean bl = this.cnvf.contains(this.cdjj);
        if (!bl && d - this.cnvg < 5.0) {
            return;
        }
        switch (this.cdje.aad(bl, d)) {
            case 1: {
                nhv.aav(2, "SFChaosStoneServer", "checkChallengerLeash() contester " + String.valueOf(this.cdjj) + " left the leash of " + this.getTileID() + ", " + (long)this.cdje.xjm() + "s to return");
                this.aad(this.cdjj, nfb.cxyo.aad(new nly(this.gxm()), new nly(Long.toString((long)this.cdje.xjm()))));
                break;
            }
            case 2: {
                nhv.aav(2, "SFChaosStoneServer", "checkChallengerLeash() contester " + String.valueOf(this.cdjj) + " returned to " + this.getTileID());
                if (!(this.cdje.aka(d) > 0.0)) break;
                this.aad(this.cdjj, nfb.cxyq.aad(new nly(this.gxm())));
                break;
            }
        }
        int n = this.cdje.anb(d);
        if (n > 0) {
            this.aad(this.cdjj, nfb.cxyp.aad(new nly(this.gxm()), new nly(Integer.toString(n))));
        }
    }

    private void wzi() {
        if (this.cnve != null) {
            return;
        }
        if (this.gdz() == null) {
            return;
        }
        this.cnvf.clear();
        this.cnve = new dfl(0.25f, 150.0f, this.gdz().gaw(), new rlr(this));
        this.cnve.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cnve);
    }

    private void wzj() {
        if (this.cnve == null) {
            return;
        }
        dfl dfl2 = this.cnve;
        this.cnve = null;
        if (dfl2.getGUID() != null) {
            this.MessageDelegator.aoi(dfl2.getGUID());
        }
        this.cnvf.clear();
    }

    private void aaa(String string, SFGUID sFGUID, String string2) {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            nhv.acy("SFChaosStoneServer", "handleBindstoneClanOwnerRequestMessage() attribute manager is null");
            return;
        }
        afw afw2 = afo2.adk(9840);
        if (afw2 == null) {
            nhv.acy("SFChaosStoneServer", "setOwningClanName() OWNERSHIP WRITE SKIPPED on glyph " + this.getTileID() + " (" + string2 + ", stone '" + super.bvv() + "', guid " + String.valueOf(this.getGUID()) + "): the resource has no CLAN_GUID attribute, so '" + string + "' (" + String.valueOf(sFGUID) + ") cannot be recorded. Ownership is unchanged.");
            return;
        }
        SFGUID sFGUID2 = afw2.aoo();
        if (sFGUID2 != null) {
            epj epj2 = (epj)this.MessageDelegator.aap(17431, this.GUID, sFGUID2);
            epj2.blt(epj.afst);
            bpi bpi2 = new bpi();
            bpi2.ant(this.getGUID());
            bpi2.akb(string2);
            bpi2.ahp(sFGUID2);
            epj2.aaa(bpi2);
            this.MessageDelegator.abd(epj2);
        }
        afo2.aab(9840, sFGUID);
        afo2.aaa(9744, string);
        if (sFGUID != null) {
            if (afo2.adi(9878) != null) {
                afo2.aam(9878, SFRaceAlliance.UNKNOWN.ordinal());
            }
            this.aaa(sFGUID, string2, afo2.adj(9874), afo2.adj(9875), afo2.ada(9876));
        }
    }

    private void aaa(SFGUID sFGUID, String string, int n, int n2, boolean bl) {
        epj epj2 = (epj)this.MessageDelegator.aap(17431, this.GUID, sFGUID);
        epj2.blt(epj.afsu);
        bpi bpi2 = new bpi();
        bpi2.ant(this.getGUID());
        bpi2.ahp(sFGUID);
        bpi2.akb(string);
        bpi2.aww(n);
        bpi2.awx(n2);
        bpi2.aix(bl);
        epj2.aaa(bpi2);
        epj2.aru(this.qyq);
        this.MessageDelegator.abd(epj2);
    }

    private void bpk(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        this.cdjl = sFGUID;
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUID);
        fag2.blt(1);
        this.MessageDelegator.abd(fag2);
    }

    private void bwb(SFGUID sFGUID) {
        fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, sFGUID);
        fag2.blt(2);
        this.MessageDelegator.abd(fag2);
    }

    private void aah(fah fah2) {
        if (!rls.aaa(this.cdje.uoy(), this.cdjf, fah2.auz(), fah2.awc())) {
            nhv.acv("SFChaosStoneServer", "handleChallengerClanName() ignoring clan " + String.valueOf(fah2.auz()) + " name '" + fah2.awc() + "' on " + this.gxm() + ": glyph is " + String.valueOf((Object)this.uoj()) + ", challenger clan " + String.valueOf(this.cdjf));
            return;
        }
        this.cnuz = fah2.awc().trim();
        this.uok();
    }

    private void aab(eom eom2) {
        if (this.uog() && net.cdvn != null && net.cdvn.equals(eom2.aej())) {
            nhv.acv("SFChaosStoneServer", "handleBindStoneClanOwnerRequestMessage() ignoring territory-manager pull on 'DFLauncherBindstone' (excluded from territory control)");
            return;
        }
        if (this.cdjm) {
            this.aac(eom2);
            return;
        }
        this.adc(eom2.aej(), eom2.hqo());
    }

    private void aac(eom eom2) {
        if (this.cdjp.size() >= 64) {
            nhv.acy("SFChaosStoneServer", "parkOwnerRequest() park full (64) on glyph " + this.getTileID() + ", dropping request from " + String.valueOf(eom2.aej()));
            return;
        }
        this.cdjp.add(new qbv(eom2.aej(), eom2.hqo()));
        nhv.acv("SFChaosStoneServer", "parkOwnerRequest() glyph " + this.getTileID() + " is still loading persistence; parked ownership query from " + String.valueOf(eom2.aej()) + " (" + this.cdjp.size() + " parked)");
    }

    private void uos() {
        if (this.cdjp.isEmpty()) {
            return;
        }
        nhv.acv("SFChaosStoneServer", "drainParkedOwnerRequests() glyph " + this.getTileID() + " answering " + this.cdjp.size() + " parked ownership query(s) with the restored state");
        ArrayList arrayList = new ArrayList(this.cdjp);
        this.cdjp.clear();
        for (int i = 0; i < arrayList.size(); ++i) {
            this.adc(((qbv)arrayList.get((int)i)).ccpc, ((qbv)arrayList.get((int)i)).cdjt);
        }
    }

    private void adc(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            return;
        }
        nhv.acv("SFChaosStoneServer", "handleBindStoneClanOwnerRequestMessage() owning clan guid: " + String.valueOf(this.gxq()));
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), sFGUID);
        eon2.blt(n);
        this.aae(eon2);
        this.MessageDelegator.abd(eon2);
    }

    private void aae(eon eon2) {
        afo afo2 = this.gvx();
        eon2.avm(true);
        eon2.ahp(this.gxq());
        eon2.akb(SFDarkfallConfig.ajk(this.gwv()));
        eon2.avu(this.uof());
        SFRaceAlliance sFRaceAlliance = this.eae();
        eon2.aad(sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance);
        eon2.aev(afo2 == null ? null : afo2.adm(9744));
        eon2.abs(this.gwv());
        eon2.egt(this.wzo());
        double d = this.amj(this.uom());
        eon2.egu(d > 0.0 ? (int)Math.ceil(d) : 0);
        eon2.akb(this.wzn() ? this.cnvi.xmb() : (this.cdje.uoy() ? this.wzf() : null));
        SFTerritoryGlyphDef sFTerritoryGlyphDef = this.uoi();
        eon2.cbg(sFTerritoryGlyphDef == null ? null : sFTerritoryGlyphDef.TileCode);
    }

    private void uot() {
        if (net.cdvn == null) {
            return;
        }
        if (this.gdz() == null) {
            return;
        }
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), net.cdvn);
        this.aae(eon2);
        this.MessageDelegator.abd(eon2);
    }

    private SFTerritoryGlyphDef wzk() {
        SFTerritoryGlyphDef sFTerritoryGlyphDef = this.uoi();
        if (sFTerritoryGlyphDef == null || !sFTerritoryGlyphDef.isRuneConquest()) {
            return null;
        }
        return rqh.afr(super.bvv(), sFTerritoryGlyphDef.Name) ? sFTerritoryGlyphDef : null;
    }

    public void wzl() {
        String string;
        String string2;
        boolean bl;
        boolean bl2;
        if (this.gdz() == null) {
            return;
        }
        boolean bl3 = this.wzk() != null;
        int n = rrf.aag(bl3, bl2 = bl3 && lqq.bey("xml/prop/all/rune_glyph_01.xml"), bl = bl3 && rrf.acm(afl.acb("prop/all/rune_glyph_01.xml")));
        String string3 = rrf.ade(n, string2 = this.gdz().getFileName());
        if (string3 != string2) {
            this.gdz().amr(string3);
        }
        if ((string = rrf.abd(n, super.bvv(), string2)) != null) {
            nhv.aav(n == 1 ? 3 : 5, "SFChaosStoneServer", "applyRuneGlyphMesh() " + string);
        }
    }

    private void wzm() {
        if (this.cnvi != null) {
            return;
        }
        SFTerritoryGlyphDef sFTerritoryGlyphDef = this.wzk();
        if (sFTerritoryGlyphDef == null) {
            SFTerritoryGlyphDef sFTerritoryGlyphDef2 = this.uoi();
            if (sFTerritoryGlyphDef2 != null && sFTerritoryGlyphDef2.isRuneConquest()) {
                nhv.aav(4, "SFChaosStoneServer", "createRuneHostIfRuneGlyph() stone '" + super.bvv() + "' stands on rune glyph '" + sFTerritoryGlyphDef2.Name + "' (" + sFTerritoryGlyphDef2.TileCode + ") but is not it: no rune host here");
            }
            return;
        }
        this.cnvi = new rqf(this, sFTerritoryGlyphDef);
        this.cnvi.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cnvi);
    }

    private boolean wzn() {
        return this.cnvi != null && this.cnvi.xlz();
    }

    private int wzo() {
        return this.wzn() ? 1 : this.cdje.hcv();
    }

    private double amj(double d) {
        return this.wzn() ? this.cnvi.xma() : this.cdje.akc(d);
    }

    public void aaa(SFGUID sFGUID, SFRaceAlliance sFRaceAlliance, SFGUID sFGUID2, String string, List list, double d) {
        this.cdjf = sFGUID;
        this.cdjg = sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance;
        this.cdjj = sFGUID2;
        this.cnva = list;
        this.cdjh = string;
        this.cnuz = null;
        this.uop();
        this.amk(d);
    }

    public void amk(double d) {
        if (!(d > 0.0)) {
            return;
        }
        double d2 = this.uom();
        this.cdje.aam(d2, d);
        this.uon();
        this.ajx(this.cdje.akb(d2));
        this.ajy(d2);
        this.uok();
        this.qym = true;
    }

    private void wzp() {
        afm afm2;
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return;
        }
        if (afo2.adl(9890) == null) {
            afm2 = new agi();
            afm2.setType(9890);
            ((agi)afm2).aae("");
            afo2.aab(afm2);
        }
        if (afo2.adi(9891) == null) {
            afm2 = new afx();
            afm2.setType(9891);
            ((afx)afm2).aae(0);
            afo2.aab(afm2);
        }
    }

    private void wzq() {
        if (this.uoi() == null) {
            return;
        }
        afo afo2 = this.gvx();
        String string = afo2 == null ? null : afo2.adm(9890);
        this.cnvr = roy.aab(string, SFClanConquestConfig.wsp(), SFClanConquestConfig.wsq());
        this.cnvs = -1;
        this.aaa(this.uom(), System.currentTimeMillis());
    }

    private boolean wzr() {
        if (this.wzu() != null) {
            return true;
        }
        SFRaceAlliance sFRaceAlliance = this.eae();
        return sFRaceAlliance != null && sFRaceAlliance.ordinal() > 0;
    }

    private void aml(double d) {
        if (this.cnvr == null || !this.cnvn || this.cdjm) {
            return;
        }
        if (!SFClanConquestConfig.wst()) {
            this.wzs();
            return;
        }
        long l = System.currentTimeMillis();
        int n = this.cnvr.ele();
        this.cnvr.aaa(l, this.wzr());
        if (this.cnvr.ele() != n) {
            this.anp(n, this.cnvr.ele());
            this.amm(d);
        } else if (d >= this.cnvt) {
            this.amm(d);
        }
        this.aaa(d, l);
        this.aes(l);
    }

    private void wzs() {
        afo afo2 = this.gvx();
        if (afo2 != null && this.cnvs != 0 && afo2.adi(9891) != null) {
            afo2.aam(9891, 0);
            this.cnvs = 0;
        }
        if (this.cnvw >= 0L && this.uoi() != null && net.cdvn != null) {
            fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.getGUID(), net.cdvn);
            rpb.aaa(fbq2, this.getGUID(), this.getTileID(), -1);
            this.MessageDelegator.abd(fbq2);
            this.cnvv = false;
            this.cnvw = -1L;
            this.cnvx = System.currentTimeMillis();
        }
    }

    private void aes(long l) {
        long l2;
        if (this.uoi() == null || net.cdvn == null || this.cnvr == null) {
            return;
        }
        boolean bl = this.wzr();
        long l3 = l2 = bl ? l + this.cnvr.afn(l) * 1000L : -1L;
        if (!rpb.aaa(this.cnvv, bl, this.cnvw, l2, this.cnvx, l)) {
            return;
        }
        fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.getGUID(), net.cdvn);
        int n = l2 < 0L ? -1 : (int)Math.min(Integer.MAX_VALUE, (l2 - l) / 1000L);
        rpb.aaa(fbq2, this.getGUID(), this.getTileID(), n);
        this.MessageDelegator.abd(fbq2);
        this.cnvv = bl;
        this.cnvw = l2;
        this.cnvx = l;
    }

    private void amm(double d) {
        afo afo2 = this.gvx();
        if (afo2 == null || this.cnvr == null) {
            return;
        }
        afo2.aaa(9890, this.cnvr.xju());
        this.qym = true;
        this.cnvt = d + 300.0;
    }

    private void aaa(double d, long l) {
        boolean bl;
        afo afo2 = this.gvx();
        if (afo2 == null || this.cnvr == null) {
            return;
        }
        int n = rpc.aaa(this.cnvr, l, this.wzr());
        if (n == this.cnvs) {
            return;
        }
        boolean bl2 = bl = this.cnvs >= 0 && rpc.fhm(n) == 5 && rpc.fhm(this.cnvs) == 5;
        if (bl && d < this.cnvu) {
            return;
        }
        afo2.aam(9891, n);
        this.cnvs = n;
        this.cnvu = d + 5.0;
    }

    private void bwc(SFGUID sFGUID) {
        SFVector3 sFVector3;
        String string = crf.bpi(sFGUID);
        if (this.cnvy.isActive()) {
            if (!string.equals(this.cnvy.xjr())) {
                this.aac(sFGUID, nfb.cxyc);
            }
            return;
        }
        if (!this.cnvr.cqx()) {
            this.aac(sFGUID, nfb.cxyb);
            return;
        }
        bgo bgo2 = this.bpj(sFGUID);
        if (bgo2 == null) {
            this.aac(sFGUID, nfb.cxyd);
            return;
        }
        SFRaceAlliance sFRaceAlliance = bgo2.unk();
        if (this.uof()) {
            if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN || !SFDarkfallAlignmentRules.aaz(bgo2.wht(), bgo2.whu())) {
                this.aac(sFGUID, nfb.cxyg);
                return;
            }
        } else if (!crf.bwa(bgo2.auz())) {
            this.aac(sFGUID, nfb.cxyf);
            return;
        }
        if ((sFVector3 = bgo2.fuw()) == null) {
            bgo2.dnz();
            this.aac(sFGUID, nfb.cxye);
            return;
        }
        double d = this.uom();
        if (!this.cnvy.aaa(string, d, SFClanConquestConfig.unt(), sFVector3.x, sFVector3.y, sFVector3.z)) {
            this.aac(sFGUID, nfb.cxyc);
            return;
        }
        this.cnvz = sFGUID;
        this.cnwa = bgo2.auz();
        this.cnwb = sFRaceAlliance;
        bgo2.dnz();
        bgo2.dqc();
        this.ajy(d);
        this.aac(sFGUID, nfb.cxya);
        nhv.aav(2, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": " + String.valueOf(sFGUID) + " collecting (" + (long)SFClanConquestConfig.unt() + " s)");
    }

    private void abt(SFGUID sFGUID, String string) {
        if (sFGUID == null || !this.cnvy.afm(crf.bpi(sFGUID), string)) {
            return;
        }
        this.abu(sFGUID, string);
    }

    private void abu(SFGUID sFGUID, String string) {
        this.cnvz = null;
        this.ajy(this.uom());
        this.aac(sFGUID, nfb.cxyh);
        nhv.aav(2, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": " + String.valueOf(sFGUID) + " interrupted (" + string + ")");
    }

    private void amn(double d) {
        if (!this.cnvy.isActive()) {
            return;
        }
        SFGUID sFGUID = this.cnvz;
        if (sFGUID == null || this.cnvr == null || !this.cnvr.cqx()) {
            if (this.cnvy.cmt("state-change") && sFGUID != null) {
                this.abu(sFGUID, "state-change");
            }
            return;
        }
        bgo bgo2 = this.bpj(sFGUID);
        if (bgo2 == null) {
            if (this.cnvy.cmt("left-area")) {
                this.abu(sFGUID, "left-area");
            }
            return;
        }
        SFVector3 sFVector3 = bgo2.fuw();
        if (sFVector3 != null && this.cnvy.abs(sFVector3.x, sFVector3.y, sFVector3.z)) {
            this.abu(sFGUID, "moved");
            return;
        }
        if (this.cnvy.and(d)) {
            this.aai(sFGUID, d);
        }
    }

    private void aai(SFGUID sFGUID, double d) {
        this.cnvz = null;
        long l = System.currentTimeMillis();
        if (!this.cnvr.afl(l)) {
            return;
        }
        this.amm(d);
        this.cnvs = -1;
        this.aaa(d, l);
        this.ajy(d);
        this.aac(sFGUID, nfb.cxyi);
        this.abg(SFChatConstants$ChatNotificationType.NOTIFICATION_GLYPH_HARVEST_COLLECTED, new nlg[]{new nly(this.wzt()), this.aab(this.cnwa, this.cnwb)});
        nhv.aav(2, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": collected by " + String.valueOf(sFGUID) + " (clan " + String.valueOf(this.cnwa) + ", race " + String.valueOf((Object)this.cnwb) + ")");
        this.aaa(sFGUID, this.cnwa, this.cnwb);
    }

    private String wzt() {
        SFTerritoryGlyphDef sFTerritoryGlyphDef = this.uoi();
        return sFTerritoryGlyphDef != null && sFTerritoryGlyphDef.Name != null ? sFTerritoryGlyphDef.Name : this.getTileID();
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFRaceAlliance sFRaceAlliance) {
        double d = SFClanConquestConfig.wsp();
        String string = this.wzt();
        if (!this.uof()) {
            int n = rpa.aal(SFClanConquestConfig.wsr(), d);
            boolean bl = n > 0 && crf.bwa(sFGUID2) && pzo.aab(this.MessageDelegator, this.getGUID(), sFGUID2, n, string);
            nhv.aav(bl ? 2 : 5, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": " + n + " maintenance points to clan " + String.valueOf(sFGUID2) + (bl ? " sent" : " NOT sent"));
            return;
        }
        this.aaa(sFGUID, sFRaceAlliance);
    }

    private void aaa(SFGUID sFGUID, SFRaceAlliance sFRaceAlliance) {
        Cloneable cloneable;
        Object object;
        SFFactionWarScoreConfig sFFactionWarScoreConfig = SFGamelogicInfo.yrm();
        if (sFFactionWarScoreConfig == null || !sFFactionWarScoreConfig.isEnabled() || nju.cjmg || sFGUID == null || sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            nhv.aav(4, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": faction-war scoring is off or the collector has no alliance; no faction points paid");
            return;
        }
        int n = sFFactionWarScoreConfig.getGlyphHarvestPoints();
        ArrayList<Cloneable> arrayList = new ArrayList<Cloneable>();
        arrayList.add(sFGUID);
        if (this.cnvi != null) {
            object = this.cnvi.fiu(sFRaceAlliance.ordinal()).iterator();
            while (object.hasNext()) {
                cloneable = (SFGUID)object.next();
                if (((SFGUID)cloneable).equals(sFGUID)) continue;
                arrayList.add(cloneable);
            }
        }
        object = rpa.apb(n, arrayList.size());
        cloneable = new ArrayList();
        for (int i = 0; i < ((Object)object).length; ++i) {
            if (object[i] <= 0) continue;
            cloneable.add(new rjx(((SFGUID)arrayList.get(i)).getObjectSpaceGUID(), null, sFRaceAlliance.ordinal(), 7, (int)object[i], 0, this.getTileID(), this.getTileID()));
        }
        if (cloneable.isEmpty()) {
            return;
        }
        try {
            long l = System.currentTimeMillis();
            rjw.aaa(this.MessageDelegator, this.GUID, (List)((Object)cloneable), l);
            for (int i = 0; i < ((Object)object).length; ++i) {
                rju.aaa(this.MessageDelegator, this.GUID, (SFGUID)arrayList.get(i), (int)object[i], "faction_war_reason_glyph_harvest");
            }
            nhv.aav(2, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": " + n + " score each to " + cloneable.size() + " player(s) of " + String.valueOf((Object)sFRaceAlliance));
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": score record failed: " + String.valueOf(runtimeException));
            nhv.aad("SFChaosStoneServer", runtimeException);
        }
    }

    private void anp(int n, int n2) {
        nhv.aav(2, "SFChaosStoneServer", "glyph harvest on " + this.getTileID() + ": phase " + n + " -> " + n2 + " (" + this.cnvr.xju() + ")");
        if (n2 == 1) {
            long l = Math.max(1L, (long)Math.ceil(SFClanConquestConfig.wsq() / 60.0));
            this.abg(SFChatConstants$ChatNotificationType.NOTIFICATION_GLYPH_HARVEST_FULL, new nlg[]{new nly(this.wzt()), new nly(Long.toString(l))});
        }
    }

    private void abg(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        Object object;
        SFGUID sFGUID = this.wzu();
        if (sFGUID == null && (object = this.eae()) != null && object != SFRaceAlliance.UNKNOWN) {
            sFGUID = (SFGUID)net.bpav.get(object);
        }
        if (sFGUID == null) {
            return;
        }
        object = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        ((euj)object).aaf(sFChatConstants$ChatNotificationType);
        ((euj)object).agbe = nlgArray;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private nlg aab(SFGUID sFGUID, SFRaceAlliance sFRaceAlliance) {
        if (this.uof() && sFRaceAlliance != null) {
            return sFRaceAlliance.getDisplayUtterance();
        }
        String string = this.cnvi == null ? null : this.cnvi.bxl(sFGUID);
        return new nly(string != null && !string.isEmpty() ? string : "Unknown clan");
    }

    public void aip(List list) {
        if (!this.uof() || list == null || list.isEmpty()) {
            return;
        }
        this.cnvh.aaa(this.MessageDelegator, this.GUID, list, null, this.eae(), false, this.getTileID());
    }

    public void aai(List list, String string) {
        if (list == null || string == null || string.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : list) {
            if (sFGUID == null) continue;
            this.aac(sFGUID, new nly(string));
        }
    }

    public void bwd(SFGUID sFGUID) {
        if (crf.bwa(sFGUID)) {
            this.bpk(sFGUID);
        }
    }

    public SFGUID wzu() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            return null;
        }
        afw afw2 = afo2.adk(9840);
        SFGUID sFGUID = afw2 == null ? null : afw2.aoo();
        return crf.bwa(sFGUID) ? sFGUID : null;
    }

    public String wzv() {
        afo afo2 = this.gvx();
        String string = afo2 == null ? null : afo2.adm(9744);
        return string == null ? "" : string;
    }

    public boolean wzw() {
        return this.cdje.uoz() || this.cdje.upd();
    }

    public double wzx() {
        if (this.cdje.uoz()) {
            return this.cdje.akb(this.uom());
        }
        if (this.cdje.upd()) {
            return Math.max(0.0, this.uoe());
        }
        return 0.0;
    }

    public boolean wzy() {
        return this.cnvn;
    }

    private String wzz() {
        SFTerritoryGlyphDef sFTerritoryGlyphDef = this.uoi();
        return sFTerritoryGlyphDef != null && sFTerritoryGlyphDef.Name != null ? sFTerritoryGlyphDef.Name : this.gxm();
    }

    private static boolean bwe(SFGUID sFGUID) {
        return sFGUID != null && sFGUID.getNodeID() >= 0 && sFGUID.getNodeID() <= 1023;
    }

    private void bwf(SFGUID sFGUID) {
        rrj rrj2 = rqn.aaa(10, 0L, 0, 0);
        if (rrj2 != null && sFGUID != null) {
            new rqn(this.GUID, this.MessageDelegator).aaa(rrj2, sFGUID, this.wzz());
        }
    }

    private SFClanConquestOperationsResult aab(SFGUID sFGUID, SFGUID sFGUID2, int n, String string) {
        try {
            return this.cnvi.aac(sFGUID, sFGUID2, n, string);
        }
        catch (RuntimeException runtimeException) {
            this.aac("declare", runtimeException);
            try {
                this.bwf(sFGUID2);
            }
            catch (RuntimeException runtimeException2) {
                this.aac("declare (unavailable notice)", runtimeException2);
            }
            return SFClanConquestOperationsResult.RUNE_GLYPH_UNAVAILABLE;
        }
    }

    private void aac(String string, RuntimeException runtimeException) {
        String string2;
        String string3;
        long l = System.nanoTime();
        if (this.cnvl && l - this.cnvk < 60000000000L) {
            ++this.cnvm;
            return;
        }
        boolean bl = !this.cnvl;
        int n = this.cnvm;
        this.cnvl = true;
        this.cnvk = l;
        this.cnvm = 0;
        try {
            string3 = this.wzz();
            string2 = this.getTileID();
        }
        catch (RuntimeException runtimeException2) {
            string3 = "?";
            string2 = "?";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("rune host ").append(string).append("() threw on stone ").append(this.GUID).append(" (glyph '").append(string3).append("', tile ").append(string2).append("): ").append(runtimeException);
        if (n > 0) {
            stringBuilder.append(" (").append(n).append(" more suppressed since the last report)");
        }
        if (bl) {
            stringBuilder.append('\n').append(nhv.aae("SFChaosStoneServer", runtimeException));
        } else {
            stringBuilder.append("; at most one report per 60 s, the first one on this stone has the stack trace");
        }
        nhv.aav(5, "SFChaosStoneServer", stringBuilder.toString());
    }

    private void aaf(fbq fbq2) {
        SFClanConquestOperationsResult sFClanConquestOperationsResult;
        SFGUID sFGUID = fbq2.aej();
        if (!crf.bwe(sFGUID)) {
            nhv.aav(4, "SFChaosStoneServer", "handleRuneDeclare() refusing a rune declaration from " + String.valueOf(sFGUID) + " on " + this.getTileID() + " -- only a clan manager may send it");
            return;
        }
        if (fbq2.auz() == null || fbq2.kfp() == null) {
            nhv.aav(5, "SFChaosStoneServer", "handleRuneDeclare() declaration without a clan or a declarer on " + this.getTileID() + "; not answered (the clan side times out and the wand is not used)");
            return;
        }
        SFGUID sFGUID2 = net.bmt(fbq2.kfp());
        if (this.cnvi != null) {
            sFClanConquestOperationsResult = this.aab(fbq2.auz(), sFGUID2, fbq2.usd(), fbq2.use());
        } else {
            nhv.aav(5, "SFChaosStoneServer", "handleRuneDeclare() no rune host on " + this.getTileID() + " (stone '" + super.bvv() + "'); refused as unavailable");
            this.bwf(sFGUID2);
            sFClanConquestOperationsResult = SFClanConquestOperationsResult.RUNE_GLYPH_UNAVAILABLE;
        }
        fbq fbq3 = (fbq)this.MessageDelegator.aap(13952, this.GUID, sFGUID);
        fbq3.blt(fbq2.hqo());
        fbq3.ahp(fbq2.auz());
        fbq3.bgu(fbq2.kfp());
        fbq3.egv(sFClanConquestOperationsResult.ordinal());
        fbq3.cbh(null);
        this.MessageDelegator.abd(fbq3);
    }

    private void aag(fbq fbq2) {
        SFGUID sFGUID = fbq2.aej();
        if (!crf.bwe(sFGUID)) {
            nhv.aav(4, "SFChaosStoneServer", "handleRuneGmCommand() refusing a GM command from " + String.valueOf(sFGUID) + " on " + this.getTileID());
            return;
        }
        SFGUID sFGUID2 = fbq2.kfp();
        if (sFGUID2 == null) {
            nhv.aav(5, "SFChaosStoneServer", "handleRuneGmCommand() no GM to answer on " + this.getTileID());
            return;
        }
        int n = rrg.fjz(fbq2.usd());
        StringBuilder stringBuilder = new StringBuilder();
        if (this.cnvi == null) {
            stringBuilder.append("gm_runeconquest: stone ").append(this.GUID).append(" ('").append(super.bvv()).append("') hosts no rune battle");
        } else if (n == 1) {
            stringBuilder.append(this.cnvi.xmd());
        } else if (n == 2) {
            boolean bl = this.cnvi.xmc();
            stringBuilder.append("gm_runeconquest: abort ").append(bl ? "VOIDED the running battle" : "found no running battle to void").append('\n').append(this.cnvi.xmd());
        } else {
            stringBuilder.append("gm_runeconquest: unknown verb ").append(fbq2.usd());
        }
        nhv.aav(2, "SFChaosStoneServer", "handleRuneGmCommand() " + rrg.fka(n) + " on " + this.getTileID() + " ('" + fbq2.use() + "') for " + String.valueOf(sFGUID2));
        for (String string : rqh.adb(stringBuilder.toString(), 40)) {
            this.aaa(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(string));
        }
    }

    private SFGUID gxq() {
        afo afo2 = this.gvx();
        if (afo2 == null) {
            nhv.acy("SFChaosStoneServer", "handleBindstoneClanOwnerRequestMessage() attribute manager is null");
            return null;
        }
        afw afw2 = afo2.adk(9840);
        if (afw2 == null || afw2.equals(SFGUID.DUMMY_GUID)) {
            nhv.acy("SFChaosStoneServer", "handleBindstoneClanOwnerRequestMessage() clan GUID attribute is null");
            return null;
        }
        return afw2.aoo();
    }

    private void aab(eoj eoj2) {
        if (this.bvu() == 2 && this.uoi() != null) {
            nhv.acv("SFChaosStoneServer", "handleBindStoneBindRequestMessage() refused: " + this.getTileID() + " is a rune glyph, not a bind point");
            this.aaa(eoj2, 34, this.getGUID());
            return;
        }
        int n = this.aaa(eoj2);
        if (n == 1) {
            this.abx(eoj2.kpx(), eoj2.kpy());
        }
        this.aaa(eoj2, n, this.getGUID());
    }

    @Override
    public void aaa(bge bge2) {
        if (bge2 instanceof bft) {
            bft bft2 = (bft)bge2;
            if (!bft2.dld()) {
                return;
            }
            bgo bgo2 = (bgo)this.qyg.get(bft2.dkn());
            if (bgo2 == null) {
                return;
            }
            this.abi(bgo2.boo(), "damage");
            this.abt(bgo2.boo(), "damage");
        }
    }
}

