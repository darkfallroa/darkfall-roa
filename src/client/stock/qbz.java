// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryHoldingDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class qbz
extends cgf
implements cgj,
dua {
    private static final String cdlk = "SFTerritoryControlManager";
    private static qbz cdll;
    private static final long cdlm = 500L;
    private static final long cdln = 86400000L;
    private static final int cdlo = 1;
    private static final int cdlp = 2;
    private static final int cdlq = 3;
    private static final double cdlr = 60.0;
    private static final double cdls = 60.0;
    private static final double cdlt = 2.0;
    private static final int cdlv = 321902;
    private static final int cdlw = 321903;
    private static final String cdlx = "maintenance_tick";
    private qcg cdly;
    private final Map cdlz = new HashMap();
    private final rpi cplc = new rpi();
    private final Map cdma = new HashMap();
    private final Map cdmb = new HashMap();
    private final Map cdmc = new HashMap();
    public static final double cpld = 600.0;
    private final row cple = new row(600000L);
    private final row cplf = new row(600000L);
    private ros cplg;
    private final Map cdmd = new HashMap();
    private static final int cdme = 0;
    private static final int cdmf = 1;
    private static final int cdmg = 2;
    private boolean Initialized = false;
    private boolean rmt = false;
    private boolean lrt = false;
    private duc cdmh;
    private duc cdmi;
    private duc cdmj;
    private boolean cdmk = false;
    private double cdml = 0.0;
    private boolean cdmm = false;
    private final List cdmn = new ArrayList();
    private static final int cdmo = 4096;
    private final Map cdmp = new HashMap();
    private boolean cdmq = false;
    private boolean ccom = false;
    private long cdmr = 0L;
    private boolean cdms = false;
    private boolean cdmt = false;
    private final Map cdmu = new HashMap();
    private static final int cdmv = 0;
    private static final int cdmw = 1;
    private static final int cdmx = 2;
    private static final int cdmy = 3;
    private static final String cdmz = "pzo";
    private static final String cdna = "routeTerritoryCredit";
    private int cdnb = 0;
    private Method cdnc;
    private boolean clmp = false;
    private int cdnd = 0;
    private static final int cdne = 0;
    private static final int cdnf = 1;
    private static final int cdng = 2;
    private static final long cdnh = 37497600000000L;
    private final Map cjpg = ner.rzk();
    private static final int cdni = 40;
    private final Map cplh = new HashMap();
    private static final long cpli = 60000L;
    private static final long cplj = 360000L;
    private static final long cdnj = 120000L;
    private long cdnk = 0L;
    private int cdnl = 0;
    private int cdnm = 0;
    private static final int cdnn = 2;
    private int cdno = 0;
    static final int cdnp = 0;
    static final int cdnq = 1;
    static final int cdnr = 2;
    static final int cdns = 3;
    static final int cdnt = 4;
    static final int cdnu = 5;
    static final int cdnv = 6;
    public static final int cdnw = 5211001;
    public static final int cdnx = 5211002;
    public static final int cdny = 6211000;
    public static final int cdnz = 1000000;
    static final long cdoa = 300000L;
    private final Map cdob = new HashMap();
    static final int cdoc = 0;
    static final int cdod = 1;
    static final int cdoe = 2;
    static final int cdof = 3;
    static final int cdog = 4;
    private final Map cplk = new HashMap();
    private final Map cpll = new HashMap();
    private static final String cdoh = "network";
    private static final String cdoi = "gateway component (not owned by this holder)";

    public qbz() {
        cdll = this;
    }

    void aaa(qcg qcg2) {
        this.cdly = qcg2;
    }

    public static qbz uph() {
        return cdll;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        if (!this.Initialized) {
            this.Initialized = true;
            this.aaa(SFGamelogicInfo.yrp().getCooldownMs(), SFGamelogicInfo.yrp().getCooldownWarmupMs(), System.currentTimeMillis());
            this.upi();
        }
        if (this.cdml > 0.0) {
            this.cdml -= sFGameTime.FrameTime;
        }
        if (this.cple.afj(System.currentTimeMillis())) {
            this.cdmk = true;
        }
        if (this.cplf.afj(System.currentTimeMillis())) {
            this.cdmk = true;
        }
        if (this.cdmk && this.cdly != null && this.cdml <= 0.0) {
            this.caf("change");
            this.cdml = 2.0;
        }
    }

    private void upi() {
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            this.rmt = true;
            nhv.aav(5, cdlk, "initializeOnce() no territory map loaded -- territory control DISABLED (all bonuses 0%, all siege gates open, no maintenance credits)");
            return;
        }
        this.cdly = qcg.aaa(sFTerritoryMapConfig);
        this.cdly.uru();
        nhv.aav(2, cdlk, "initializeOnce() territory network ready: " + this.cdly.getGlyphCount() + " glyphs, " + this.cdly.getOwnedTileCount() + " tiles, " + this.cdly.getHoldingCount() + " holdings");
        this.upj();
        this.urp();
        this.uri();
        this.ekv();
        this.ure();
        this.urd();
        this.urf();
        this.cdmk = true;
    }

    private void upj() {
        if (this.cdmn.isEmpty()) {
            return;
        }
        int n = 0;
        for (int i = 0; i < this.cdmn.size(); ++i) {
            qca qca2 = (qca)this.cdmn.get(i);
            if (!this.aab(qca2)) continue;
            ++n;
        }
        nhv.aav(2, cdlk, "drainPendingOwnerEvents() replayed " + n + " of " + this.cdmn.size() + " ownership event(s) that arrived before the model was built");
        this.cdmn.clear();
        this.cdly.urt();
        if (n > 0) {
            this.cdmk = true;
        }
    }

    private void urd() {
        double d = SFClanConquestConfig.unv();
        if (d <= 0.0) {
            nhv.aav(5, cdlk, "startMaintenanceTimer() configured tick time is " + d + " -- maintenance credits disabled this boot");
            return;
        }
        this.cdmh = new duc(d, this, 1);
        this.cdmh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cdmh);
        nhv.aav(2, cdlk, "startMaintenanceTimer() maintenance tick every " + d + "s");
    }

    private void ure() {
        this.cdmi = new duc(60.0, this, 2);
        this.cdmi.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cdmi);
        nhv.aav(2, cdlk, "startHoldingsRefreshTimer() holdings resync every 60.0s");
    }

    private void urf() {
        this.cdmj = new duc(60.0, this, 3);
        this.cdmj.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cdmj);
        nhv.aav(2, cdlk, "startSnapshotPushTimer() ownership snapshot push every 60.0s (plus immediately on ownership change)");
    }

    @Override
    public void aha(int n) {
        if (n == 1) {
            this.urn();
        } else if (n == 2) {
            this.ekv();
        } else if (n == 3) {
            this.caf("periodic");
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 17421: {
                this.aab((eox)sFMessageBase);
                break;
            }
            case 17416: {
                if (rov.aat((eon)sFMessageBase)) {
                    this.abg((eon)sFMessageBase);
                    break;
                }
                if (rdh.aah((eon)sFMessageBase)) {
                    this.aag((eon)sFMessageBase);
                    break;
                }
                if (ror.aao((eon)sFMessageBase)) {
                    this.abf((eon)sFMessageBase);
                    break;
                }
                this.aaf((eon)sFMessageBase);
                break;
            }
            case 16661: {
                this.aac((fdx)sFMessageBase);
                break;
            }
            case 13952: {
                if (((fbq)sFMessageBase).hqo() != 10) break;
                this.aaj((fbq)sFMessageBase);
                break;
            }
            case 18702: {
                this.aae((ewl)sFMessageBase);
                break;
            }
            case 34818: {
                this.aaa((qwp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(qwp qwp2) {
        boolean bl;
        SFGUID sFGUID = qwp2.aej();
        if (sFGUID == null || sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, cdlk, "handleObeliskRegistration() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (qwp2.lms == null || qwp2.lbi == null) {
            return;
        }
        int[] nArray = qwp2.nok;
        float[] fArray = qwp2.ajlj;
        boolean bl2 = bl = !(nArray != null && nArray.length != 0 || fArray != null && fArray.length != 0);
        if (bl) {
            if (this.cjpg.remove(qwp2.lms) != null) {
                nhv.aav(3, cdlk, "handleObeliskRegistration() unregistered obelisk buffs for city " + String.valueOf(qwp2.lms) + " ('" + qwp2.lbi + "')");
                this.cdmk = true;
            }
            return;
        }
        if (nArray == null || fArray == null || nArray.length != fArray.length) {
            nhv.aav(5, cdlk, "handleObeliskRegistration() malformed arrays from city " + String.valueOf(qwp2.lms) + " (types=" + String.valueOf(nArray == null ? "null" : Integer.valueOf(nArray.length)) + " values=" + String.valueOf(fArray == null ? "null" : Integer.valueOf(fArray.length)) + ") -- ignored");
            return;
        }
        qwo qwo2 = (qwo)this.cjpg.get(qwp2.lms);
        if (qwo2 != null && qwo2.aaa(qwp2.lbi, nArray, fArray)) {
            return;
        }
        this.cjpg.put(qwp2.lms, new qwo(qwp2.lbi, (int[])nArray.clone(), (float[])fArray.clone()));
        nhv.aav(3, cdlk, "handleObeliskRegistration() registered " + nArray.length + " obelisk buff type(s) for city " + String.valueOf(qwp2.lms) + " ('" + qwp2.lbi + "')");
        this.cdmk = true;
    }

    private void aac(fdx fdx2) {
        SFGUID sFGUID = fdx2.aej();
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, cdlk, "handleTerritoryProbeCommand() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (fdx2.kwz() == 13 && "runeconquest".equals(fdx2.aqc())) {
            this.abv(sFGUID, fdx2.dxa());
            return;
        }
        List list = fdx2.kwz() == 14 ? this.cai(fdx2.dxa()) : ("obelisks".equalsIgnoreCase(fdx2.dxa()) ? this.vtt() : ("factionsiege".equalsIgnoreCase(fdx2.dxa()) ? this.afo(System.currentTimeMillis()) : this.cah(fdx2.dxa())));
        int n = 0;
        for (int i = 0; i < list.size() && n < 40; ++i, ++n) {
            this.abj(sFGUID, (String)list.get(i));
        }
        if (list.size() > 40) {
            this.abj(sFGUID, "... " + (list.size() - 40) + " more line(s) suppressed; name a holding or glyph to narrow the report.");
        }
    }

    private List vtt() {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        arrayList.add("obelisk sources registered: " + this.cjpg.size());
        if (this.cdly == null) {
            arrayList.add("(no model -- system disabled?)");
            return arrayList;
        }
        for (Map.Entry entry : this.cjpg.entrySet()) {
            int n;
            qwo qwo2 = (qwo)entry.getValue();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("'").append(qwo2.cjph).append("' (city ").append(entry.getKey()).append("): ");
            qch qch2 = this.cdly.cay(qwo2.cjph);
            if (qch2 == null) {
                stringBuilder.append("NO SUCH HOLDING in territory_map -- inert");
                arrayList.add(stringBuilder.toString());
                continue;
            }
            String string = this.cdly.cat(qwo2.cjph);
            stringBuilder.append("tile ").append(qch2.cdpo).append(", owner=").append(string == null ? "UNOWNED" : string);
            if (string != null && this.cdly.caw(qwo2.cjph)) {
                n = this.cdly.cfk(qwo2.cjph);
                int n2 = this.cdly.egp(n).size();
                stringBuilder.append(", linked=yes (component ").append(n).append(", ").append(n2).append(" glyph(s))");
            } else {
                stringBuilder.append(", linked=no (holding tile only)");
            }
            stringBuilder.append(", buffs:");
            for (n = 0; n < qwo2.cjpi.length; ++n) {
                String string2 = SFGamelogicInfo.sbv() != null ? SFGamelogicInfo.sbv().dww(qwo2.cjpi[n]) : null;
                stringBuilder.append(' ').append(string2 != null ? string2 : String.valueOf(qwo2.cjpi[n])).append('=').append(qwo2.ajlj[n]);
            }
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }

    List afo(long l) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (this.cplg == null) {
            arrayList.add("faction siege cooldowns: not started yet (the manager has not had its first RUNNING tick)");
        } else {
            arrayList.add("faction siege cooldowns" + (this.cplg.afh(l) ? " (WARMING UP after a restart: every declaration is refused 'try again shortly')" : "") + ":");
            for (SFRaceAlliance sFRaceAlliance : SFRaceAlliance.values()) {
                if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) continue;
                int n = this.cplg.aal(sFRaceAlliance.ordinal(), l);
                arrayList.add("  " + sFRaceAlliance.name() + ": " + (String)(n <= 0 ? "free" : rou.fhh(n) + " left"));
            }
        }
        if (this.cdly == null) {
            return arrayList;
        }
        int n = 0;
        for (qch qch2 : this.cdly.getAllHoldings()) {
            if (qch2 == null || !this.cplf.aai(qch2.cdpo, l)) continue;
            arrayList.add("  siege friendly fire ON: '" + qch2.cdpn + "' tile " + qch2.cdpo);
            ++n;
        }
        arrayList.add("holding tiles with siege friendly fire: " + n);
        return arrayList;
    }

    private void abj(SFGUID sFGUID, String string) {
        if (string == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nly(string)};
        this.MessageDelegator.abd(euj2);
    }

    private void abv(SFGUID sFGUID, String string) {
        rrg rrg2 = rrg.cno(string);
        if (!rrg2.isValid()) {
            this.abj(sFGUID, "Usage: gm_runeconquest <glyph name or tile>  |  gm_runeconquest abort <glyph name or tile>");
            return;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            this.abj(sFGUID, "gm_runeconquest: the territory map is not loaded on this node");
            return;
        }
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByName(rrg2.kvb());
        if (sFTerritoryGlyphDef == null) {
            sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(rrg2.kvb());
        }
        if (sFTerritoryGlyphDef == null) {
            this.abj(sFGUID, "gm_runeconquest: no glyph named '" + rrg2.kvb() + "' (use a glyph name or tile code)");
            return;
        }
        String string2 = "'" + sFTerritoryGlyphDef.Name + "' (" + sFTerritoryGlyphDef.TileCode + ")";
        if (!sFTerritoryGlyphDef.isRuneConquest()) {
            this.abj(sFGUID, "gm_runeconquest: " + string2 + " is not a rune glyph (no valid ConquestMode='rune' site in territory_map.xml)");
            return;
        }
        List list = this.cna(sFTerritoryGlyphDef.TileCode);
        if (list.isEmpty()) {
            this.abj(sFGUID, "gm_runeconquest: no stone has reported for " + string2 + " yet; try again after the ownership pull");
            return;
        }
        this.abj(sFGUID, "gm_runeconquest: " + rrg.fka(rrg2.xpr()) + " sent to " + list.size() + " stone(s) of " + string2 + "; the stone answers next");
        for (int i = 0; i < list.size(); ++i) {
            fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.getGUID(), (SFGUID)list.get(i));
            fbq2.blt(6);
            fbq2.ahp(sFGUID);
            fbq2.bgu(sFGUID);
            fbq2.egv(rrg2.xpr());
            fbq2.cbh(sFTerritoryGlyphDef.Name);
            this.MessageDelegator.abd(fbq2);
        }
    }

    private void aaj(fbq fbq2) {
        String string;
        SFGUID sFGUID = fbq2.aej();
        String string2 = string = sFGUID == null ? null : (String)this.cdmp.get(sFGUID);
        if (string == null) {
            return;
        }
        long l = System.currentTimeMillis();
        int n = rpb.aah(fbq2);
        if (n < 0) {
            if (this.cplh.remove(string) != null) {
                this.cdmk = true;
            }
            return;
        }
        long l2 = l + (long)n * 1000L;
        long[] lArray = this.cplh.put(string, new long[]{l2, l});
        if (lArray == null || rpb.aaa(lArray[0], l2, 60000L, l)) {
            this.cdmk = true;
        }
    }

    private void aai(qco qco2) {
        if (this.cplh.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<Integer, Integer>();
        Iterator iterator = this.cplh.entrySet().iterator();
        while (iterator.hasNext()) {
            int[] nArray;
            Map.Entry entry = iterator.next();
            if (l - ((long[])entry.getValue())[1] > 360000L) {
                iterator.remove();
                continue;
            }
            if (this.cdly == null || this.cdly.cas((String)entry.getKey()) == null || (nArray = SFTerritoryMapConfig.gridFromTileCode((String)entry.getKey())) == null) continue;
            int n = (int)Math.max(0L, (((long[])entry.getValue())[0] - l) / 1000L);
            linkedHashMap.put(qci.akr(nArray[0], nArray[1]), n);
        }
        rpb.aab(qco2, linkedHashMap);
    }

    private List cna(String string) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return arrayList;
        }
        for (Map.Entry entry : this.cdmp.entrySet()) {
            if (entry.getKey() == null || !string2.equals(qcg.normalizeTileCode((String)entry.getValue()))) continue;
            arrayList.add((SFGUID)entry.getKey());
        }
        return arrayList;
    }

    public boolean urh() {
        if (this.cdnk == 0L) {
            return false;
        }
        if (this.cdno >= 2 && this.cdnl > 0 && this.cdnm >= this.cdnl) {
            return true;
        }
        return this.cdnm > 0 && System.currentTimeMillis() - this.cdnk >= 120000L;
    }

    static boolean egj(int n) {
        return n != 1;
    }

    static String egk(int n) {
        switch (n) {
            case 0: {
                return "UNLOCKED";
            }
            case 1: {
                return "LOCKED";
            }
            case 2: {
                return "FAIL-OPEN (query named no holding)";
            }
            case 3: {
                return "FAIL-OPEN (query named no attacking clan)";
            }
            case 4: {
                return "FAIL-OPEN (territory system disabled)";
            }
            case 5: {
                return "FAIL-OPEN (glyph ownership not seeded yet)";
            }
            case 6: {
                return "FAIL-OPEN (query named no attacking race)";
            }
        }
        return "FAIL-OPEN (unknown verdict " + n + ")";
    }

    int aak(String string, SFGUID sFGUID) {
        if (string == null || string.trim().length() == 0) {
            return 2;
        }
        if (sFGUID == null) {
            return 3;
        }
        if (!this.isEnabled()) {
            return 4;
        }
        if (!this.urh()) {
            return 5;
        }
        return this.abk(sFGUID, string) ? 0 : 1;
    }

    int abw(String string, int n) {
        if (string == null || string.trim().length() == 0) {
            return 2;
        }
        if (n <= 0) {
            return 6;
        }
        if (!this.isEnabled()) {
            return 4;
        }
        if (!this.urh()) {
            return 5;
        }
        return this.acg(n, string) ? 0 : 1;
    }

    private void aad(ewl ewl2) {
        String string;
        SFGUID sFGUID = ewl2.aej();
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, cdlk, "handleSiegeGateQuery() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        String string2 = ewl2.gql;
        SFGUID sFGUID2 = ewl2.hnr;
        int n = this.aak(string2, sFGUID2);
        boolean bl = qbz.egj(n);
        String string3 = qbz.egk(n) + (String)(n == 5 ? " [" + this.cdnm + "/" + this.cdnl + " snapshot(s) in, " + this.cdno + "/2 stone list(s) in]" : "");
        String string4 = string2 == null ? null : this.bzz(string2);
        String string5 = string2 == null ? null : this.bzy(string2);
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), sFGUID);
        this.MessageDelegator.aab(ewl2, eon2);
        eon2.avm(bl);
        eon2.aev(string2);
        eon2.als(ewl2.lms);
        eon2.akb(string5);
        String string6 = string = string4 != null && this.cdly != null ? this.cdly.cas(string4) : null;
        if (qcg.cap(string)) {
            eon2.ahp((SFGUID)this.cdma.get(string));
        } else if (qcg.cao(string)) {
            eon2.aad(SFRaceAlliance.getRaceAllianceFromOrdinal(qcg.car(string)));
        }
        if (string4 != null) {
            SFTerritoryGlyphDef sFTerritoryGlyphDef;
            SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
            SFTerritoryGlyphDef sFTerritoryGlyphDef2 = sFTerritoryGlyphDef = sFTerritoryMapConfig != null ? sFTerritoryMapConfig.getGlyphByTileCode(string4) : null;
            if (sFTerritoryGlyphDef != null) {
                eon2.avu(sFTerritoryGlyphDef.isLawful());
            }
        }
        this.MessageDelegator.abd(eon2);
        nhv.aav(2, cdlk, "handleSiegeGateQuery() holding '" + string2 + "' gateway " + string4 + " (" + string5 + ") -> " + string3 + " for clan " + String.valueOf(sFGUID2) + ", asked by " + String.valueOf(sFGUID));
    }

    static boolean egl(int n) {
        return n != 1;
    }

    static String egm(int n) {
        switch (n) {
            case 0: {
                return "OPEN";
            }
            case 1: {
                return "LOCKED";
            }
            case 2: {
                return "OPEN(disabled)";
            }
            case 3: {
                return "OPEN(no glyph)";
            }
            case 4: {
                return "OPEN(unknown glyph)";
            }
        }
        return "OPEN(" + n + ")";
    }

    private void acs(long l) {
        if (this.cdob.isEmpty()) {
            return;
        }
        Iterator iterator = this.cdob.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (entry.getValue() != null && ((qcb)entry.getValue()).cdop > l) continue;
            iterator.remove();
            nhv.aav(2, cdlk, "siege lock for holding '" + (String)entry.getKey() + "' expired -- its gateway glyph is contestable again");
        }
    }

    void aaa(String string, SFGUID sFGUID, long l) {
        if (string == null || string.trim().length() == 0) {
            return;
        }
        this.acs(l);
        qcb qcb2 = (qcb)this.cdob.get(string);
        if (qcb2 != null) {
            qcb2.cdop = l + 300000L;
            return;
        }
        String string2 = this.bzz(string);
        this.cdob.put(string, new qcb(string2, sFGUID, l + 300000L));
        nhv.aav(2, cdlk, "siege lock OPENED for holding '" + string + "' by clan " + String.valueOf(sFGUID) + " -> gateway glyph " + (string2 == null ? "(unresolvable, locks nothing)" : string2));
    }

    void bzv(String string) {
        if (string == null) {
            return;
        }
        if (this.cdob.remove(string) != null) {
            nhv.aav(2, cdlk, "siege lock RELEASED for holding '" + string + "'");
        }
    }

    String bzw(String string) {
        if (string == null) {
            return null;
        }
        this.acs(System.currentTimeMillis());
        String string2 = qcg.normalizeTileCode(string);
        for (Map.Entry entry : this.cdob.entrySet()) {
            qcb qcb2 = (qcb)entry.getValue();
            if (qcb2 == null || qcb2.cdoo == null || !qcg.normalizeTileCode(qcb2.cdoo).equals(string2)) continue;
            return (String)entry.getKey();
        }
        return null;
    }

    int bpm(SFGUID sFGUID) {
        if (!this.isEnabled()) {
            return 2;
        }
        if (sFGUID == null) {
            return 3;
        }
        String string = (String)this.cdmp.get(sFGUID);
        if (string == null) {
            return 4;
        }
        return this.bzw(string) != null ? 1 : 0;
    }

    private void aae(ewl ewl2) {
        int n = ewl2.hqo();
        if (n == 5211001) {
            this.aaa(ewl2, false);
            return;
        }
        if (n == 5211002) {
            this.aaa(ewl2, true);
            return;
        }
        if (n >= 6211000 && n < 7211000) {
            this.aaf(ewl2);
            return;
        }
        this.aad(ewl2);
    }

    private void aaa(ewl ewl2, boolean bl) {
        SFGUID sFGUID = ewl2.aej();
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, cdlk, "handleSiegeLockLease() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        if (bl) {
            this.bzv(ewl2.gql);
        } else {
            this.aaa(ewl2.gql, ewl2.hnr, System.currentTimeMillis());
        }
    }

    private void aaf(ewl ewl2) {
        SFGUID sFGUID = ewl2.aej();
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.getNodeID() >= 1024) {
            nhv.aav(5, cdlk, "handleSiegeLockQuery() rejected non-server sender " + String.valueOf(sFGUID));
            return;
        }
        SFGUID sFGUID2 = ewl2.lms;
        int n = this.bpm(sFGUID2);
        boolean bl = qbz.egl(n);
        String string = sFGUID2 == null ? null : (String)this.cdmp.get(sFGUID2);
        String string2 = n == 1 ? this.bzw(string) : null;
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), sFGUID);
        this.MessageDelegator.aab(ewl2, eon2);
        eon2.avm(bl);
        eon2.als(sFGUID2);
        eon2.aev(string2);
        eon2.cbg(string);
        if (string != null) {
            SFTerritoryGlyphDef sFTerritoryGlyphDef;
            SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
            SFTerritoryGlyphDef sFTerritoryGlyphDef2 = sFTerritoryGlyphDef = sFTerritoryMapConfig != null ? sFTerritoryMapConfig.getGlyphByTileCode(string) : null;
            if (sFTerritoryGlyphDef != null) {
                eon2.akb(sFTerritoryGlyphDef.Name != null && sFTerritoryGlyphDef.Name.length() > 0 ? sFTerritoryGlyphDef.Name : string);
                eon2.avu(sFTerritoryGlyphDef.isLawful());
            }
        }
        this.MessageDelegator.abd(eon2);
        nhv.aav(2, cdlk, "handleSiegeLockQuery() glyph stone " + String.valueOf(sFGUID2) + " (tile " + string + ") -> " + qbz.egm(n) + (String)(string2 == null ? "" : " by the siege of '" + string2 + "'") + ", asked by " + String.valueOf(sFGUID));
    }

    public void uri() {
        if (!this.isEnabled()) {
            return;
        }
        if (net.bpgq == null) {
            nhv.aav(5, cdlk, "requestChaosStoneList() no global bindstone manager GUID -- glyph ownership will only arrive from stones that push after this point");
            return;
        }
        this.cdmq = true;
        if (this.cdnk == 0L) {
            this.cdnk = System.currentTimeMillis();
        }
        this.egn(2);
        this.egn(8);
    }

    private void egn(int n) {
        eow eow2 = (eow)this.MessageDelegator.aap(17420, this.getGUID(), net.bpgq);
        eow2.gan = n;
        this.MessageDelegator.abd(eow2);
    }

    private void aab(eox eox2) {
        if (!this.isEnabled()) {
            return;
        }
        ++this.cdno;
        if (eox2.afsl == null) {
            nhv.aav(5, cdlk, "handleChaosStoneListResponse() empty chaos stone list for bindstone type " + eox2.gan);
            return;
        }
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < eox2.afsl.length; ++i) {
            SFGUID sFGUID = eox2.afsl[i];
            if (sFGUID == null) continue;
            SFVector3 sFVector3 = eox2.afsm != null && i < eox2.afsm.length ? eox2.afsm[i] : null;
            String string = this.alk(sFVector3);
            if (string != null) {
                this.cdmp.put(sFGUID, string);
                ++n;
            }
            eom eom2 = (eom)this.MessageDelegator.aap(17415, this.getGUID(), sFGUID);
            eom2.blt(1);
            this.MessageDelegator.abd(eom2);
            ++n2;
        }
        this.cdnl += n2;
        nhv.aav(2, cdlk, "handleChaosStoneListResponse() type " + eox2.gan + ": " + eox2.afsl.length + " chaos stone(s), " + n + " mapped to a baked glyph, " + n2 + " ownership request(s) sent");
    }

    private void aaf(eon eon2) {
        Double d;
        if (!eon2.kqb()) {
            nhv.acv(cdlk, "handleGlyphOwnerResponse() ignoring a not-OK ownership snapshot from " + String.valueOf(eon2.aej()) + " (no ownership data -- not a claim that the glyph is unowned)");
            return;
        }
        String string = this.bzx(eon2.usa());
        if (string == null) {
            string = this.alk(eon2.dxc());
        }
        if (string == null) {
            string = (String)this.cdmp.get(eon2.aej());
        }
        if (string == null) {
            nhv.acv(cdlk, "handleGlyphOwnerResponse() could not resolve a glyph for sender " + String.valueOf(eon2.aej()) + " -- ignored");
            return;
        }
        if (eon2.aej() != null) {
            this.cdmp.put(eon2.aej(), string);
        }
        ++this.cdnm;
        SFRaceAlliance sFRaceAlliance = eon2.eae();
        this.aaa(string, eon2.auz(), sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN.ordinal() : sFRaceAlliance.ordinal(), eon2.dxa());
        String string2 = eon2.erb();
        if (string2 == null || string2.trim().length() == 0) {
            this.cpll.remove(string);
        } else {
            this.cpll.put(string, string2.trim());
        }
        int n = eon2.urz();
        double d2 = 0.0;
        if (n == 2 && (d = (Double)this.cdmc.get(qcg.normalizeTileCode(string))) != null) {
            d2 = d;
        }
        this.aaa(string, n, d2, eon2.usb());
        if (n != 0) {
            nhv.acv(cdlk, "handleGlyphOwnerResponse() glyph " + string + " reports state " + this.cam(string) + " (ordinal " + n + ")");
        }
    }

    private String bzx(String string) {
        if (string == null || string.length() == 0) {
            return null;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return null;
        }
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(string);
        return sFTerritoryGlyphDef == null ? null : sFTerritoryGlyphDef.TileCode;
    }

    private String alk(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return null;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            return null;
        }
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(string);
        if (sFTerritoryGlyphDef != null) {
            return sFTerritoryGlyphDef.TileCode;
        }
        return sFTerritoryMapConfig.getOwningGlyphForTileID(string);
    }

    public boolean urj() {
        return this.cdmq;
    }

    public void aaa(String string, SFGUID sFGUID, int n) {
        this.aaa(string, sFGUID, n, (String)null);
    }

    public void aaa(String string, SFGUID sFGUID, int n, String string2) {
        if (this.rmt || string == null) {
            return;
        }
        if (this.cdly == null) {
            this.aaa(new qca(false, string, sFGUID, n, string2));
            return;
        }
        if (this.aab(new qca(false, string, sFGUID, n, string2))) {
            this.cdmk = true;
        }
    }

    public void aaa(String string, int n, double d) {
        this.aaa(string, n, d, 0);
    }

    public void aaa(String string, int n, double d, int n2) {
        if (this.rmt || string == null) {
            return;
        }
        String string2 = qcg.normalizeTileCode(string);
        if (string2 == null) {
            return;
        }
        this.cdmb.put(string2, n);
        this.cdmc.put(string2, d);
        if (this.cdly != null && this.cdly.cba(string2) && this.cple.aaa(string2, n == 1, System.currentTimeMillis())) {
            this.cdmk = true;
        }
        if (n == 0 || n2 <= 0) {
            this.cdmd.put(string2, 0L);
        } else {
            this.cdmd.put(string2, System.currentTimeMillis() + (long)n2 * 1000L);
        }
        this.cdmk = true;
    }

    public void aab(String string, SFGUID sFGUID, int n) {
        this.aab(string, sFGUID, n, null);
    }

    public void aab(String string, SFGUID sFGUID, int n, String string2) {
        if (this.rmt || string == null) {
            return;
        }
        if (this.cdly == null) {
            this.aaa(new qca(true, string, sFGUID, n, string2));
            return;
        }
        if (this.aab(new qca(true, string, sFGUID, n, string2))) {
            this.cdmk = true;
        }
    }

    private void abf(eon eon2) {
        rpm rpm2;
        if (this.rmt) {
            return;
        }
        if (!eon2.kqb()) {
            nhv.acv(cdlk, "handleFactionCityStatusReport() ignoring a not-OK report from " + String.valueOf(eon2.aej()));
            return;
        }
        String string = eon2.dxa();
        if (string == null || string.trim().length() == 0) {
            nhv.acv(cdlk, "handleFactionCityStatusReport() report from " + String.valueOf(eon2.aej()) + " names no holding -- ignored");
            return;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        rpm rpm3 = new rpm(ror.aap(eon2), ror.aaq(eon2), ror.aar(eon2), ror.aas(eon2), System.currentTimeMillis());
        if (!rpm3.aaa(rpm2 = this.cplk.put(string2, rpm3))) {
            this.cdmk = true;
        }
        if (rou.aaa(this.cplf, rou.aaa(this.cdly, string), rpm3.cplm, rpm3.cplq)) {
            this.cdmk = true;
        }
    }

    void aaa(long l, long l2, long l3) {
        this.cplg = new ros(l, l2, l3);
        nhv.aav(2, cdlk, "startFactionSiegeCooldowns() faction siege cooldown " + l / 1000L + " s, warm-up " + l2 / 1000L + " s (declarations refused until the holdings have reported)");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void abg(eon eon2) {
        SFGUID sFGUID = eon2.aej();
        if (!rou.bww(sFGUID)) {
            nhv.aav(5, cdlk, "handleFactionSiegeMessage() rejected non-server sender " + String.valueOf(sFGUID) + " (tag " + eon2.hqo() + ")");
            return;
        }
        int n = eon2.hqo();
        long l = System.currentTimeMillis();
        if (n == 3210332) {
            eon eon3 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), sFGUID);
            this.aaa(eon2, eon3, l);
            this.MessageDelegator.abd(eon3);
            nhv.aav(2, cdlk, "handleFactionSiegeMessage() RESERVE defender " + rov.aau(eon3) + " holding '" + rov.aax(eon3) + "' request " + rov.aav(eon3) + " -> " + rou.fhf(rov.abb(eon3)) + " (" + rov.aaq(eon3) + " s left, granted at " + rov.abe(eon3) + "), asked by " + String.valueOf(sFGUID));
            return;
        } else if (n == 3210334) {
            long l2;
            String string;
            int n2;
            boolean bl = this.aad(n2 = rov.aau(eon2), string = rov.aax(eon2), l2 = rov.abd(eon2));
            nhv.aav(2, cdlk, "handleFactionSiegeMessage() RELEASE defender " + n2 + " holding '" + string + "' granted at " + l2 + " -> " + (bl ? "released" : "matches no recorded grant, ignored") + ", from " + String.valueOf(sFGUID));
            return;
        } else {
            if (n == 3210335) {
                long l3;
                String string;
                int n3 = rov.aau(eon2);
                if (this.aae(n3, string = rov.aax(eon2), l3 = rov.abd(eon2))) return;
            }
            if (n == 3210336) {
                int n4 = rov.aau(eon2);
                int n5 = this.aam(n4, l);
                String string = rou.aaa(this.cplg, n4, n5, l);
                nhv.aav(3, cdlk, "handleFactionSiegeMessage() ADMIN_CLEAR from " + String.valueOf(sFGUID) + ": " + string);
                this.abj(sFGUID, string);
                return;
            } else {
                nhv.aav(5, cdlk, "handleFactionSiegeMessage() tag " + n + " is not addressed to the territory manager - dropped (from " + String.valueOf(sFGUID) + ")");
            }
        }
    }

    eon aaa(eon eon2, eon eon3, long l) {
        String string;
        int n = rov.aau(eon2);
        int[] nArray = rou.aaa(this.cplg, n, string = rov.aax(eon2), l);
        long l2 = nArray[0] == 0 ? this.cplg.fhc(n) : 0L;
        return rov.aaa(eon3, rov.aav(eon2), nArray[0], nArray[1], n, string, l2);
    }

    boolean aad(int n, String string, long l) {
        if (this.cplg == null) {
            return false;
        }
        boolean bl = this.cplg.fhc(n) != 0L;
        this.cplg.aab(n, string, l);
        return bl && this.cplg.fhc(n) == 0L;
    }

    boolean aae(int n, String string, long l) {
        if (this.cplg == null || l <= 0L) {
            return false;
        }
        this.cplg.aac(n, string, l);
        return rou.aab(this.cplg, n, l);
    }

    int aam(int n, long l) {
        return rou.aaa(this.cplg, n, l);
    }

    private void aag(eon eon2) {
        if (this.rmt) {
            return;
        }
        if (!eon2.kqb()) {
            nhv.acv(cdlk, "handleHoldingOwnerReport() ignoring a not-OK report from " + String.valueOf(eon2.aej()));
            return;
        }
        String string = eon2.dxa();
        if (string == null || string.trim().length() == 0) {
            nhv.acv(cdlk, "handleHoldingOwnerReport() report from " + String.valueOf(eon2.aej()) + " names no holding -- ignored");
            return;
        }
        SFGUID sFGUID = eon2.auz();
        String string2 = eon2.erb();
        if (this.cdly != null && this.cdly.cay(string) != null) {
            String string3 = this.cdly.cat(string);
            String string4 = qbz.add(sFGUID, 0);
            if (string3 == null ? string4 == null : string3.equals(string4)) {
                this.aac(string4, sFGUID, string2);
                return;
            }
        }
        this.aab(string, sFGUID, 0, string2);
    }

    private void aaa(qca qca2) {
        if (this.cdmn.size() >= 4096) {
            nhv.aav(5, cdlk, "queueOwnerEvent() pre-init ownership queue is full (4096) -- dropping " + qca2.cdok + "; the boot-time pull will still recover glyph ownership");
            return;
        }
        this.cdmn.add(qca2);
    }

    private boolean aab(qca qca2) {
        String string = qbz.add(qca2.cdol, qca2.cdom);
        this.aac(string, qca2.cdol, qca2.cdon);
        if (qca2.cdoj) {
            if (this.cdly.cay(qca2.cdok) == null) {
                return false;
            }
            this.cdly.aeb(qca2.cdok, string);
            nhv.acv(cdlk, "applyOwnerEvent() holding " + qca2.cdok + " -> " + this.cal(string));
            return true;
        }
        if (!this.cdly.cbb(qca2.cdok)) {
            return false;
        }
        this.cdly.aea(qca2.cdok, string);
        nhv.acv(cdlk, "applyOwnerEvent() glyph " + qca2.cdok + " -> " + this.cal(string));
        return true;
    }

    private static String add(SFGUID sFGUID, int n) {
        if (qbz.bpe(sFGUID)) {
            return qcg.can(qbz.bpn(sFGUID));
        }
        return qcg.ego(n);
    }

    private static boolean bpe(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (sFGUID.equals(SFGUID.DUMMY_GUID)) {
            return false;
        }
        if (net.boys != null && sFGUID.equals(net.boys)) {
            return false;
        }
        return sFGUID.getNodeID() != 0 || sFGUID.getObjectSpaceGUID() != 0 || sFGUID.getObjectGUID() != 0;
    }

    private static String bpn(SFGUID sFGUID) {
        return sFGUID.getNodeID() + "." + sFGUID.getObjectSpaceGUID() + "." + sFGUID.getObjectGUID();
    }

    private void aac(String string, SFGUID sFGUID, String string2) {
        if (string == null) {
            return;
        }
        if (qbz.bpe(sFGUID)) {
            this.cdma.put(string, sFGUID);
        }
        if (string2 != null && string2.length() > 0) {
            this.cdlz.put(string, string2);
        }
    }

    public void ekv() {
        this.lrt = false;
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.getGUID(), net.aagg);
        this.MessageDelegator.abd(ewp2);
    }

    private void aaa(ewq ewq2) {
        int n;
        if (this.rmt || this.cdly == null) {
            return;
        }
        this.lrt = true;
        if (ewq2.aghr == null) {
            nhv.aav(5, cdlk, "handleCityListResponseMessage() empty city list -- holdings stay unowned");
            return;
        }
        HashSet<String> hashSet = new HashSet<String>();
        int[] nArray = ewq2.cdqs;
        boolean bl = nArray != null;
        int n2 = 0;
        int n3 = 0;
        for (n = 0; n < ewq2.aghr.length; ++n) {
            String string;
            int n4;
            String string2 = ewq2.aghr[n];
            if (string2 == null || this.cdly.cay(string2) == null) continue;
            int n5 = n4 = ewq2.aghq != null && n < ewq2.aghq.length ? ewq2.aghq[n] : -1;
            if (n4 != SFCityType.ClanCity.ordinal() && n4 != SFCityType.ClanHamlet.ordinal()) {
                if (qcg.cap(this.cdly.cat(string2))) {
                    this.cdly.aeb(string2, null);
                    nhv.acv(cdlk, "handleCityListResponseMessage() " + (String)string2 + " is no longer a clan holding -- clan owner cleared");
                }
                hashSet.add(qcg.cbe(string2));
                if (!bl || n >= nArray.length) continue;
                int n6 = nArray[n];
                if (n6 > 0) {
                    string = qcg.ego(n6);
                    this.abx(string, n6);
                    this.cdly.aeb(string2, string);
                    ++n3;
                    ++n2;
                    continue;
                }
                if (!qcg.cao(this.cdly.cat(string2))) continue;
                this.cdly.aeb(string2, null);
                nhv.acv(cdlk, "handleCityListResponseMessage() " + (String)string2 + " reports no race owner -- race owner cleared");
                continue;
            }
            SFGUID sFGUID = ewq2.aghw != null && n < ewq2.aghw.length ? ewq2.aghw[n] : null;
            string = ewq2.aghv != null && n < ewq2.aghv.length ? ewq2.aghv[n] : null;
            String string3 = qbz.add(sFGUID, 0);
            this.aac(string3, sFGUID, string);
            this.cdly.aeb(string2, string3);
            hashSet.add(qcg.cbe(string2));
            ++n2;
        }
        n = 0;
        for (qch qch2 : this.cdly.getAllHoldings()) {
            if (qch2 == null || qch2.cdpn == null || qch2.isLandTower() || hashSet.contains(qcg.cbe(qch2.cdpn)) || !qcg.cap(this.cdly.cat(qch2.cdpn))) continue;
            this.cdly.aeb(qch2.cdpn, null);
            ++n;
        }
        this.cdly.urt();
        nhv.aav(2, cdlk, "handleCityListResponseMessage() seeded ownership for " + n2 + " of " + this.cdly.getHoldingCount() + " baked holdings (" + n3 + " race-owned; race column " + (bl ? "present" : "ABSENT -- lawful holdings stay as they were") + "), cleared " + n + " stale clan owner(s)");
        if (n2 > 0 || n > 0) {
            this.cdmk = true;
        }
    }

    private void abx(String string, int n) {
        if (string == null) {
            return;
        }
        if (this.cdlz.containsKey(string)) {
            return;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return;
        }
        String string2 = sFRaceAlliance.dsz();
        if (string2 == null || string2.length() == 0) {
            return;
        }
        this.cdlz.put(string, string2);
    }

    public boolean ekw() {
        return this.lrt;
    }

    public boolean isEnabled() {
        if (this.rmt || this.cdly == null) {
            return false;
        }
        this.cdly.urt();
        return true;
    }

    public boolean abk(SFGUID sFGUID, String string) {
        if (!this.isEnabled()) {
            return true;
        }
        if (sFGUID == null) {
            return false;
        }
        return this.adx(string, qbz.add(sFGUID, 0));
    }

    public boolean acg(int n, String string) {
        if (!this.isEnabled()) {
            return true;
        }
        if (n <= 0) {
            return false;
        }
        return this.adx(string, qcg.ego(n));
    }

    private boolean adx(String string, String string2) {
        return this.cdly.aec(string2, string);
    }

    public String bzy(String string) {
        SFTerritoryGlyphDef sFTerritoryGlyphDef;
        if (!this.isEnabled()) {
            return null;
        }
        String string2 = this.cdly.caz(string);
        if (string2 == null) {
            return null;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig != null && (sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(string2)) != null && sFTerritoryGlyphDef.Name != null && sFTerritoryGlyphDef.Name.length() > 0) {
            return sFTerritoryGlyphDef.Name;
        }
        return string2;
    }

    public String bzz(String string) {
        if (!this.isEnabled()) {
            return null;
        }
        return this.cdly.caz(string);
    }

    public int caa(String string) {
        if (!this.isEnabled()) {
            return 0;
        }
        return this.cdly.caa(string);
    }

    public int cab(String string) {
        if (!this.isEnabled()) {
            return 0;
        }
        return this.cdly.cab(string);
    }

    public int aaa(String string, SFGUID sFGUID, int n, Set set2) {
        if (!this.isEnabled() || string == null) {
            return 0;
        }
        String string2 = this.cdly.cax(string);
        if (string2 == null) {
            return 0;
        }
        String string3 = qcg.cao(this.cdly.cas(string2)) ? qcg.ego(n) : qbz.add(sFGUID, 0);
        ArrayList<String> arrayList = null;
        if (set2 != null && !set2.isEmpty()) {
            arrayList = new ArrayList<String>(set2.size());
            for (SFGUID sFGUID2 : set2) {
                if (sFGUID2 == null) continue;
                arrayList.add(qbz.add(sFGUID2, 0));
            }
        }
        return this.cdly.aab(string, string3, arrayList);
    }

    public qcg urk() {
        if (!this.isEnabled()) {
            return this.cdly;
        }
        return this.cdly;
    }

    public qci url() {
        qci qci2 = new qci();
        if (!this.isEnabled()) {
            return qci2;
        }
        this.xjx();
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                String string;
                String string2;
                int n = qci.akr(j, i);
                if (n < 0 || (string2 = this.cdly.cax(string = qcg.akq(j, i))) == null) continue;
                String string3 = this.cdly.cas(string2);
                if (string3 != null) {
                    String string4 = (String)this.cdlz.get(string3);
                    qci2.cdqb[n] = string4 == null ? "" : string4;
                    qci2.cdqc[n] = this.cac(string3);
                }
                qci2.cdlf[n] = this.cdly.cav(string2);
                qci2.cdqd[n] = this.cad(string2);
            }
        }
        return qci2;
    }

    private int cac(String string) {
        if (qcg.cao(string)) {
            return qci.egs(qcg.car(string));
        }
        return this.cplc.cmw(qcg.caq(string));
    }

    private void xjx() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : this.cdly.urx()) {
            String string2 = qcg.caq(string);
            if (string2 == null) continue;
            arrayList.add(string2);
        }
        int n = this.cplc.abn(arrayList);
        if (n > 0) {
            nhv.aav(4, cdlk, "refreshClanColours() " + arrayList.size() + " clans hold land but the map has 24 clan colours -- " + n + " clan(s) now share one");
        }
    }

    private String cnb(String string) {
        return "  friendly fire: " + (this.cple.aai(string, System.currentTimeMillis()) ? "ON" : "off");
    }

    private byte cad(String string) {
        Integer n = (Integer)this.cdmb.get(qcg.normalizeTileCode(string));
        if (n == null) {
            return 0;
        }
        switch (n) {
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
        }
        return 0;
    }

    private int cae(String string) {
        byte by = this.cad(string);
        if (by != 1 && by != 2) {
            return 0;
        }
        Long l = (Long)this.cdmd.get(qcg.normalizeTileCode(string));
        if (l == null || l <= 0L) {
            return 0;
        }
        long l2 = l - System.currentTimeMillis();
        if (l2 <= 0L) {
            return 0;
        }
        long l3 = (l2 + 999L) / 1000L;
        return l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
    }

    public qco urm() {
        Object object;
        qco qco2 = qco.usf();
        int n = 1024;
        qco2.cdqb = new String[n];
        qco2.cdqc = new int[n];
        qco2.cdlf = new int[n];
        qco2.cdqd = new byte[n];
        qco2.cdle = new int[n];
        qco2.cdrb = new int[n];
        Arrays.fill(qco2.cdqb, "");
        Arrays.fill(qco2.cdqc, -1);
        Arrays.fill(qco2.cdle, -1);
        qco2.cdre = new int[0];
        qco2.cdrf = new SFGUID[0];
        qco2.cjpd = new int[0];
        qco2.cjpl = new int[0];
        qco2.cjpm = new int[0];
        qco2.cjpn = new float[0];
        qco2.cjpo = new int[0];
        qco2.cjpp = new int[0];
        qco2.cqyz = new int[0];
        qco2.cqza = new int[0];
        qco2.cqzb = new int[0];
        qco2.cqzc = new int[0];
        qco2.cqzd = new int[0];
        qco2.cqze = new String[0];
        if (!this.isEnabled()) {
            qco2.cdlg = new int[0];
            qco2.cdlh = new SFGUID[0];
            qco2.cdli = new int[0];
            return qco2;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>(this.cdly.urx());
        for (qwo qwo2 : this.cjpg.values()) {
            object = this.cdly.cat(qwo2.cjph);
            if (object == null || arrayList.contains(object)) continue;
            arrayList.add(object);
        }
        HashMap hashMap = new HashMap();
        int n2 = arrayList.size();
        object = new int[n2];
        SFGUID[] sFGUIDArray = new SFGUID[n2];
        int[] nArray = new int[n2];
        for (int i = 0; i < n2; ++i) {
            String string = (String)arrayList.get(i);
            hashMap.put(string, i);
            if (qcg.cao(string)) {
                object[i] = true;
                sFGUIDArray[i] = SFGUID.DUMMY_GUID;
                nArray[i] = qcg.car(string);
                continue;
            }
            object[i] = false;
            SFGUID sFGUID = (SFGUID)this.cdma.get(string);
            if (sFGUID == null) {
                nhv.aav(5, cdlk, "buildOwnershipSnapshotMessage() no clan GUID remembered for owner key " + string + " -- row forced unmatchable");
            }
            sFGUIDArray[i] = sFGUID != null ? sFGUID : SFGUID.DUMMY_GUID;
            nArray[i] = 0;
        }
        qco2.cdlg = (int[])object;
        qco2.cdlh = sFGUIDArray;
        qco2.cdli = nArray;
        this.xjx();
        long l = System.currentTimeMillis();
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                String string;
                String string2;
                int n3 = qci.akr(j, i);
                if (n3 < 0 || (string2 = this.cdly.cax(string = qcg.akq(j, i))) == null) continue;
                String string3 = this.cdly.cas(string2);
                if (string3 != null) {
                    String string4 = (String)this.cdlz.get(string3);
                    qco2.cdqb[n3] = string4 == null ? "" : string4;
                    qco2.cdqc[n3] = this.cac(string3);
                    Integer n4 = (Integer)hashMap.get(string3);
                    qco2.cdle[n3] = n4 != null ? n4 : -1;
                }
                qco2.cdlf[n3] = rpf.apc(this.cdly.cav(string2), this.cdly.cnc(string2));
                qco2.cdqd[n3] = this.cad(string2);
                if (string2.equals(string) && this.cple.aai(string2, l)) {
                    qco2.cdqd[n3] = rpo.aaa(qco2.cdqd[n3], true);
                }
                qco2.cdrb[n3] = this.cae(string2);
            }
        }
        rou.aaa(qco2.cdqd, this.cplf, this.cdly.getAllHoldings(), l);
        this.aaa(qco2, hashMap);
        this.aaj(qco2);
        this.aak(qco2);
        this.aai(qco2);
        return qco2;
    }

    private void aaa(qco qco2, Map map2) {
        Object object;
        if (this.cjpg.isEmpty()) {
            return;
        }
        ArrayList<qwo> arrayList = new ArrayList<qwo>();
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList4 = new ArrayList<Integer>();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (qwo qwo2 : this.cjpg.values()) {
            int n;
            String string;
            qch qch2 = this.cdly.cay(qwo2.cjph);
            if (qch2 == null || (string = this.cdly.cat(qwo2.cjph)) == null) continue;
            object = (Integer)map2.get(string);
            if (object == null) {
                nhv.aav(5, cdlk, "buildObeliskCoverage() no owner row for key " + string + " ('" + qwo2.cjph + "') -- registration skipped");
                continue;
            }
            int n2 = n = this.cdly.caw(qwo2.cjph) ? this.cdly.cfk(qwo2.cjph) : -1;
            if (n != -1) {
                hashSet.add(n);
            }
            int n3 = qci.akr(qcg.cbc(qch2.cdpo), qcg.cbd(qch2.cdpo));
            arrayList.add(qwo2);
            arrayList2.add(object);
            arrayList3.add(n);
            arrayList4.add(n3);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (!hashSet.isEmpty()) {
            for (int i = 0; i < 32; ++i) {
                for (int j = 0; j < 32; ++j) {
                    Integer n;
                    int n4 = qci.akr(j, i);
                    if (n4 < 0 || (object = this.cdly.cax(qcg.akq(j, i))) == null || !hashSet.contains(n = Integer.valueOf(this.cdly.cau((String)object)))) continue;
                    ArrayList<Integer> arrayList5 = (ArrayList<Integer>)hashMap.get(n);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList<Integer>();
                        hashMap.put(n, arrayList5);
                    }
                    arrayList5.add(n4);
                }
            }
        }
        int[] nArray = new int[arrayList.size()];
        ArrayList<Integer> arrayList6 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList7 = new ArrayList<Integer>();
        object = new ArrayList();
        ArrayList<Integer> arrayList8 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList9 = new ArrayList<Integer>();
        for (int i = 0; i < arrayList.size(); ++i) {
            List list;
            qwo qwo3 = (qwo)arrayList.get(i);
            nArray[i] = (Integer)arrayList2.get(i);
            for (int j = 0; j < qwo3.cjpi.length; ++j) {
                arrayList6.add(i);
                arrayList7.add(qwo3.cjpi[j]);
                object.add(Float.valueOf(qwo3.ajlj[j]));
            }
            boolean[] blArray = new boolean[1024];
            int n = (Integer)arrayList4.get(i);
            if (n >= 0 && n < blArray.length) {
                blArray[n] = true;
                arrayList8.add(n);
                arrayList9.add(i);
            }
            if ((list = (List)hashMap.get(arrayList3.get(i))) == null) continue;
            for (int j = 0; j < list.size(); ++j) {
                int n5 = (Integer)list.get(j);
                if (blArray[n5]) continue;
                blArray[n5] = true;
                arrayList8.add(n5);
                arrayList9.add(i);
            }
        }
        qco2.cjpd = nArray;
        qco2.cjpl = qbz.aia(arrayList6);
        qco2.cjpm = qbz.aia(arrayList7);
        qco2.cjpn = qbz.aib((List)object);
        qco2.cjpo = qbz.aia(arrayList8);
        qco2.cjpp = qbz.aia(arrayList9);
    }

    private void aaj(qco qco2) {
        if (this.cplk.isEmpty()) {
            return;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return;
        }
        long l = System.currentTimeMillis();
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList4 = new ArrayList<Integer>();
        for (Map.Entry entry : this.cplk.entrySet()) {
            int[] nArray;
            SFTerritoryHoldingDef sFTerritoryHoldingDef;
            SFStructureStatus sFStructureStatus;
            rpm rpm2 = (rpm)entry.getValue();
            if (rpm2 == null || !(sFStructureStatus = SFStructureStatus.fromOrdinal(rpm2.cplm)).hasFactionVulnerabilityCountdown() || (sFTerritoryHoldingDef = sFTerritoryMapConfig.getHoldingByName((String)entry.getKey())) == null || sFTerritoryHoldingDef.Tile == null || (nArray = SFTerritoryMapConfig.gridFromTileCode(sFTerritoryHoldingDef.Tile)) == null) continue;
            int n = rpm2.cpln;
            if (n > 0 && (n -= (int)((l - rpm2.cplq) / 1000L)) < 0) {
                n = 0;
            }
            arrayList.add(qci.akr(nArray[0], nArray[1]));
            arrayList2.add(rpm2.cplm);
            arrayList3.add(n);
            arrayList4.add(qbz.apg(rpm2.cplo, rpm2.cplp));
        }
        qco2.cqyz = qbz.aia(arrayList);
        qco2.cqza = qbz.aia(arrayList2);
        qco2.cqzb = qbz.aia(arrayList3);
        qco2.cqzc = qbz.aia(arrayList4);
    }

    private void aak(qco qco2) {
        if (this.cpll.isEmpty()) {
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        for (Map.Entry entry : this.cpll.entrySet()) {
            int[] nArray;
            if (entry.getValue() == null || ((String)entry.getValue()).length() == 0 || (nArray = SFTerritoryMapConfig.gridFromTileCode((String)entry.getKey())) == null) continue;
            arrayList.add(qci.akr(nArray[0], nArray[1]));
            arrayList2.add((String)entry.getValue());
        }
        qco2.cqzd = qbz.aia(arrayList);
        qco2.cqze = arrayList2.toArray(new String[arrayList2.size()]);
    }

    private static int apg(int n, int n2) {
        if (n < 0) {
            n = 0;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n > 255) {
            n = 255;
        }
        if (n2 > 255) {
            n2 = 255;
        }
        return n << 8 | n2;
    }

    private static int[] aia(List list) {
        int[] nArray = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            nArray[i] = (Integer)list.get(i);
        }
        return nArray;
    }

    private static float[] aib(List list) {
        float[] fArray = new float[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            fArray[i] = ((Float)list.get(i)).floatValue();
        }
        return fArray;
    }

    private void caf(String string) {
        qco qco2;
        this.cdmk = false;
        try {
            qco2 = this.urm();
        }
        catch (RuntimeException runtimeException) {
            this.aaa("build", runtimeException);
            return;
        }
        try {
            qco2.aal(this.getGUID());
            qco2.bfa(net.aagg);
            this.MessageDelegator.abd(qco2);
            this.cdmm = false;
            nhv.acv(cdlk, "pushOwnershipSnapshot() sent (" + string + ")");
        }
        catch (RuntimeException runtimeException) {
            this.aaa("send", runtimeException);
        }
    }

    private void aaa(String string, RuntimeException runtimeException) {
        if (this.cdmm) {
            return;
        }
        this.cdmm = true;
        nhv.aav(5, cdlk, "pushOwnershipSnapshot() " + string + " failed -- " + String.valueOf(runtimeException) + " -- further failures suppressed until a send succeeds (see task-6b-addendum.md)");
    }

    private void urn() {
        if (!this.isEnabled()) {
            return;
        }
        long l = System.currentTimeMillis();
        if (this.cdmr <= 0L) {
            this.cdmr = l;
            this.urr();
            return;
        }
        long l2 = l - this.cdmr;
        if (l2 <= 0L) {
            if (this.cdmt) {
                this.urr();
            }
            return;
        }
        if (l2 > 86400000L) {
            l2 = 86400000L;
        }
        if (SFClanConquestConfig.wst()) {
            this.cdmu.clear();
            this.cdmr = l;
            this.urr();
            nhv.acv(cdlk, "runMaintenanceTick() glyph harvest is on: no passive glyph maintenance credit");
            return;
        }
        List list = this.cdly.urx();
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < list.size(); ++i) {
            int n3;
            String string = (String)list.get(i);
            if (!qcg.cap(string) || (n3 = this.cdly.abf(string, true)) <= 0) continue;
            Long l3 = (Long)this.cdmu.get(string);
            long l4 = 500L * (long)n3 * l2 + (l3 == null ? 0L : l3);
            long l5 = l4 / 86400000L;
            long l6 = l4 % 86400000L;
            this.cdmu.put(string, l6);
            if (l5 <= 0L) continue;
            SFGUID sFGUID = (SFGUID)this.cdma.get(string);
            if (sFGUID == null) {
                this.aaa(string, l6, l5);
                ++n2;
                nhv.aav(5, cdlk, "runMaintenanceTick() no clan GUID remembered for owner key " + string + " -- " + l5 + " points DEFERRED to the next tick");
                continue;
            }
            int n4 = this.aab(sFGUID, l5, (String)this.cdlz.get(string));
            if (n4 == 2) {
                this.aaa(string, l6, l5);
                ++n2;
                continue;
            }
            if (n4 == 0) {
                ++n;
            }
            nhv.acv(cdlk, "runMaintenanceTick() clan " + String.valueOf(sFGUID) + " " + n3 + " lawless glyph(s) -> " + l5 + " maintenance points (carrying " + l6 + " point-ms)");
        }
        this.cdmr = l;
        this.urr();
        nhv.aav(2, cdlk, "runMaintenanceTick() credited " + n + " clan(s)" + (String)(n2 > 0 ? ", DEFERRED " + n2 + " clan(s) whose credit could not be routed" : "") + " for " + l2 / 1000L + "s of territory upkeep");
    }

    private void aaa(String string, long l, long l2) {
        long l3 = l + l2 * 86400000L;
        if (l3 < 0L || l3 > 37497600000000L) {
            l3 = 37497600000000L;
        }
        this.cdmu.put(string, l3);
    }

    private int aab(SFGUID sFGUID, long l, String string) {
        if (this.cdnb == 2) {
            return 1;
        }
        try {
            Object object;
            if (this.cdnb == 0) {
                boolean bl;
                Method method;
                object = Class.forName(cdmz);
                try {
                    method = ((Class)object).getMethod("aaa", ekm.class, SFGUID.class, SFGUID.class, Long.TYPE, String.class);
                    bl = true;
                }
                catch (NoSuchMethodException noSuchMethodException) {
                    method = ((Class)object).getMethod(cdna, ekm.class, SFGUID.class, SFGUID.class, Long.TYPE);
                    bl = false;
                }
                if (!Modifier.isStatic(method.getModifiers())) {
                    this.cdnb = 2;
                    nhv.aav(5, cdlk, "creditMaintenancePoints() spenefett.gamelogic.framework.object.clantask.SFClanTaskManager.routeTerritoryCredit is not static -- this manager is the stats-node singleton and has no clan task manager in its JVM to call it on -- maintenance credit disabled this boot");
                    return 1;
                }
                this.cdnc = method;
                this.clmp = bl;
                this.cdnb = 1;
                nhv.aav(2, cdlk, "creditMaintenancePoints() #308 clan task pool detected -- territory maintenance points will be routed to each clan's own gamelogic node");
            }
            Object object2 = object = this.clmp ? this.cdnc.invoke(null, this.MessageDelegator, this.getGUID(), sFGUID, l, string) : this.cdnc.invoke(null, this.MessageDelegator, this.getGUID(), sFGUID, l);
            if (!Boolean.TRUE.equals(object)) {
                this.cag("routeTerritoryCredit() declined clan " + String.valueOf(sFGUID));
                return 2;
            }
            if (this.cdnb == 3) {
                nhv.aav(2, cdlk, "creditMaintenancePoints() credit routing recovered after " + this.cdnd + " failed attempt(s) -- the deferred points are paid from this tick on");
            }
            this.cdnb = 1;
            this.cdnd = 0;
            return 0;
        }
        catch (ClassNotFoundException classNotFoundException) {
            this.cdnb = 2;
            nhv.aav(2, cdlk, "creditMaintenancePoints() no #308 clan task pool on this lineage -- territory maintenance points are computed and logged but not credited");
            return 1;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            this.cdnb = 2;
            nhv.aav(5, cdlk, "creditMaintenancePoints() spenefett.gamelogic.framework.object.clantask.SFClanTaskManager is present but has no static routeTerritoryCredit(SFMessageDelegator,SFGUID,SFGUID,long[,String]) -- maintenance credit disabled this boot");
            return 1;
        }
        catch (Exception exception) {
            if (exception instanceof InvocationTargetException && exception.getCause() instanceof LinkageError) {
                return this.aad(exception.getCause());
            }
            this.cag("clan " + String.valueOf(sFGUID) + " -- " + String.valueOf(exception));
            return 2;
        }
        catch (LinkageError linkageError) {
            return this.aad(linkageError);
        }
        catch (Throwable throwable) {
            this.cag("clan " + String.valueOf(sFGUID) + " -- " + String.valueOf(throwable));
            return 2;
        }
    }

    private int aad(Throwable throwable) {
        this.cdnb = 2;
        nhv.aav(5, cdlk, "creditMaintenancePoints() spenefett.gamelogic.framework.object.clantask.SFClanTaskManager is present but does not link on this lineage (" + String.valueOf(throwable) + ") -- half-merged build, maintenance credit disabled this boot");
        return 1;
    }

    private void cag(String string) {
        ++this.cdnd;
        if (this.cdnb == 3) {
            return;
        }
        this.cdnb = 3;
        nhv.aav(5, cdlk, "creditMaintenancePoints() maintenance credit routing FAILED -- " + string + " -- the points are deferred to the next tick; further failures are suppressed until one succeeds");
    }

    private void urp() {
        String string = "SELECT watermark_key, last_tick_ms FROM territory_maint_watermark WHERE watermark_key = " + ebq.aoj(cdlx);
        this.aby(string, 321902);
    }

    private void urr() {
        if (!this.ccom) {
            return;
        }
        String string = "INSERT INTO territory_maint_watermark (watermark_key, last_tick_ms) VALUES (" + ebq.aoj(cdlx) + ", " + this.cdmr + ") ON DUPLICATE KEY UPDATE last_tick_ms = VALUES(last_tick_ms)";
        this.aby(string, 321903);
    }

    private void aby(String string, int n) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        block0 : switch (sFMiddlewareMessage.log()) {
            case 260: {
                man man2 = (man)sFMiddlewareMessage;
                switch (man2.qqw()) {
                    case 321902: {
                        this.acb(man2);
                        break block0;
                    }
                    case 321903: {
                        noo noo2 = man2.qrc();
                        if (noo2 == null || noo2.lrj() != 0) {
                            this.cdmt = true;
                            nhv.aav(5, cdlk, "receiveMiddlewareMessage() watermark write FAILED (" + (String)(noo2 == null ? "null result" : "error code: " + noo2.lrj()) + ") -- persisted watermark is behind the live one; retrying next tick. A restart before it sticks would re-credit at most one tick of upkeep.");
                            break block0;
                        }
                        this.cdmt = false;
                        break block0;
                    }
                }
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void acb(man man2) {
        this.cdms = true;
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, cdlk, "handleRestoreWatermarkResult() restore SELECT failed, error code: " + (noo2 != null ? noo2.lrj() : -1) + " -- schema missing or DB down; watermark writes suspended pending reboot");
            return;
        }
        this.ccom = true;
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            nhv.aav(2, cdlk, "handleRestoreWatermarkResult() no persisted watermark -- maintenance accrual starts at the first tick");
            return;
        }
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray;
            noj[] nojArray2 = nojArray = nopArray[i] == null ? null : nopArray[i].sqn();
            if (nojArray == null || nojArray.length < 2) continue;
            long l = qbz.aai(nojArray[1]);
            if (l <= 0L) break;
            this.cdmr = l;
            nhv.aav(2, cdlk, "handleRestoreWatermarkResult() restored watermark, " + (System.currentTimeMillis() - l) / 1000L + "s of upkeep accrued while down");
            break;
        }
    }

    private static long aai(noj noj2) {
        if (noj2 instanceof non) {
            return ((non)noj2).sqj();
        }
        if (noj2 instanceof nom) {
            return ((nom)noj2).getValue();
        }
        if (noj2 instanceof noi) {
            return (long)((noi)noj2).lak();
        }
        if (noj2 instanceof nol) {
            return (long)((nol)noj2).cod();
        }
        if (noj2 instanceof noq) {
            try {
                return Long.parseLong(((noq)noj2).exk());
            }
            catch (NumberFormatException numberFormatException) {
                return 0L;
            }
        }
        return 0L;
    }

    public boolean urs() {
        return this.cdms;
    }

    public List cah(String string) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (!this.isEnabled()) {
            arrayList.add("Territory control is DISABLED (no territory map loaded) -- all bonuses 0%, all siege gates open.");
            return arrayList;
        }
        if (string == null || string.trim().length() == 0) {
            arrayList.add("Territory: " + this.cdly.getGlyphCount() + " glyphs, " + this.cdly.getHoldingCount() + " holdings, holdings loaded=" + this.lrt);
            int n = 0;
            for (Object object : this.cdly.urw()) {
                if (this.cdly.cas((String)object) == null) continue;
                ++n;
            }
            arrayList.add("Owned glyphs: " + n + "; distinct owners: " + this.cdly.urx().size());
            int n2 = 0;
            for (qch qch2 : this.cdly.getAllHoldings()) {
                if (!this.cdly.caw(qch2.cdpn)) continue;
                ++n2;
            }
            arrayList.add("Linked holdings: " + n2);
            for (qch qch2 : this.cdly.getAllHoldings()) {
                if (!this.cdly.caw(qch2.cdpn)) continue;
                arrayList.add("  " + qch2.cdpn + " (" + qch2.clms + ") = " + qbz.aph(this.cdly.caa(qch2.cdpn), this.cdly.cnd(qch2.cdpn)));
            }
            return arrayList;
        }
        String string2 = string.trim();
        qch qch3 = this.cdly.cay(string2);
        if (qch3 != null) {
            arrayList.add("Holding '" + qch3.cdpn + "' (" + qch3.clms + (qch3.cdpr ? ", lawful" : ", lawless") + ") tile " + qch3.cdpo);
            arrayList.add("  owner: " + this.cal(this.cdly.cat(qch3.cdpn)));
            arrayList.add("  gateway: " + qch3.cdpp + " (" + this.bzy(qch3.cdpn) + "), owner " + this.cal(this.cdly.cas(qch3.cdpp)));
            boolean bl = this.cdly.caw(qch3.cdpn);
            arrayList.add("  linked: " + bl + ", bonus: " + qbz.aph(this.cdly.caa(qch3.cdpn), this.cdly.cnd(qch3.cdpn)));
            arrayList.add("  siege friendly fire: " + (this.cplf.aai(qch3.cdpo, System.currentTimeMillis()) ? "ON" : "off"));
            this.aaa(arrayList, this.cdly.cau(qch3.cdpp), bl ? cdoh : cdoi);
            return arrayList;
        }
        String string3 = this.caj(string2);
        if (string3 == null) {
            arrayList.add("No holding or glyph found matching '" + string2 + "'.");
            return arrayList;
        }
        arrayList.add("Glyph " + string3 + " (" + this.cak(string3) + (this.cdly.cba(string3) ? ", lawful" : ", lawless") + ")");
        arrayList.add("  owner: " + this.cal(this.cdly.cas(string3)) + ", state: " + this.cam(string3));
        arrayList.add(this.cnb(string3));
        arrayList.add("  bonus on this territory: " + qbz.aph(this.cdly.cav(string3), this.cdly.cnc(string3)));
        this.aag(arrayList, this.cdly.cau(string3));
        return arrayList;
    }

    public List cai(String string) {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (!this.isEnabled()) {
            arrayList.add("Territory control is DISABLED (no territory map loaded).");
            return arrayList;
        }
        if (string == null) {
            arrayList.add("Could not resolve your current tile.");
            return arrayList;
        }
        String string2 = this.cdly.cax(string);
        arrayList.add("Tile " + string + " -> glyph " + (string2 == null ? "(none)" : string2));
        if (string2 == null) {
            return arrayList;
        }
        arrayList.add("  glyph name: " + this.cak(string2) + (this.cdly.cba(string2) ? " (lawful)" : " (lawless)"));
        arrayList.add("  owner: " + this.cal(this.cdly.cas(string2)) + ", state: " + this.cam(string2));
        arrayList.add(this.cnb(string2));
        arrayList.add("  siege friendly fire on this tile: " + (this.cplf.aai(string, System.currentTimeMillis()) ? "ON" : "off"));
        arrayList.add("  bonus here: " + qbz.aph(this.cdly.cav(string2), this.cdly.cnc(string2)));
        this.aag(arrayList, this.cdly.cau(string2));
        return arrayList;
    }

    private void aag(List list, int n) {
        this.aaa(list, n, cdoh);
    }

    private void aaa(List list, int n, String string) {
        if (n == -1) {
            list.add("  " + string + ": (none)");
            return;
        }
        List list2 = this.cdly.egp(n);
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < list2.size(); ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append((String)list2.get(i));
        }
        list.add("  " + string + ": " + list2.size() + " glyph(s) [" + String.valueOf(stringBuilder) + "]");
        List list3 = this.cdly.egq(n);
        StringBuilder stringBuilder2 = new StringBuilder();
        for (int i = 0; i < list3.size(); ++i) {
            qch qch2 = this.cdly.cay((String)list3.get(i));
            if (qch2 == null) continue;
            if (stringBuilder2.length() > 0) {
                stringBuilder2.append(", ");
            }
            stringBuilder2.append(qch2.cdpn).append("(+" + qch2.ury() + ")");
        }
        list.add("  linked holdings: " + (stringBuilder2.length() == 0 ? "(none)" : stringBuilder2.toString()));
        list.add("  component bonus: " + qbz.aph(this.cdly.egr(n), this.cdly.fhz(n)));
    }

    private static String aph(int n, int n2) {
        float f = 1.0f;
        return n + "% (XP " + n2 + "%, double craft " + qbx.aak(4, n, f) + "%, craft time -" + qbx.aak(5, n, f) + "%, reagents " + qbx.aak(6, n, f) + "%, gear wear -" + qbx.aak(7, n, f) + "%)";
    }

    private String caj(String string) {
        if (this.cdly.cbb(string)) {
            return qcg.normalizeTileCode(string);
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return null;
        }
        for (SFTerritoryGlyphDef sFTerritoryGlyphDef : sFTerritoryMapConfig.getAllGlyphs()) {
            if (sFTerritoryGlyphDef == null || sFTerritoryGlyphDef.Name == null || !sFTerritoryGlyphDef.Name.equalsIgnoreCase(string)) continue;
            return qcg.normalizeTileCode(sFTerritoryGlyphDef.TileCode);
        }
        return null;
    }

    private String cak(String string) {
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return string;
        }
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(string);
        return sFTerritoryGlyphDef == null || sFTerritoryGlyphDef.Name == null ? string : sFTerritoryGlyphDef.Name;
    }

    private String cal(String string) {
        if (string == null) {
            return "(unowned)";
        }
        String string2 = (String)this.cdlz.get(string);
        if (string2 != null && string2.length() > 0) {
            return string2 + " [" + string + "]";
        }
        return string;
    }

    private String cam(String string) {
        String string2;
        Integer n = (Integer)this.cdmb.get(qcg.normalizeTileCode(string));
        if (n == null) {
            return "IDLE";
        }
        switch (n) {
            case 1: {
                string2 = "CHALLENGED";
                break;
            }
            case 2: {
                string2 = "IMMUNE";
                break;
            }
            default: {
                return "IDLE";
            }
        }
        int n2 = this.cae(string);
        return n2 > 0 ? string2 + " (" + n2 + "s left)" : string2 + " (no timer)";
    }
}

