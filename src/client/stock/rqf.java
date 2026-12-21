// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.physicalobject.bindstones.SFChaosStoneServer$GlyphChallengeState;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public final class rqf
extends cgf {
    public static final int cpsr = 7411000;
    public static final int cpss = 7411003;
    public static final int cpst = 7411004;
    public static final int cpsu = 7411007;
    private static final String cpsv = "SFRuneConquestHost";
    private final crf cpsw;
    private final SFTerritoryGlyphDef cpsx;
    private final rpn cpsy;
    private final String cpsz;
    private final boolean cpta;
    private final rqc cptb;
    private final rqm cptc;
    private final rqs cptd = new rqs();
    private final rpv cpte;
    private final rqi cptf = new rqi();
    private final ConcurrentLinkedQueue cptg = new ConcurrentLinkedQueue();
    private final SFGUID[] cpth = new SFGUID[3];
    private final SFGUID[] cpti = new SFGUID[3];
    private final SFGUID[] cptj = new SFGUID[6];
    private final Set cptk = new HashSet();
    private rpr cptl;
    private rqb cptm;
    private rrr cptn;
    private rqn cpto;
    private boolean bbib;
    private boolean jcl;
    private boolean cptp;
    private boolean cptq;
    private int cptr;
    private double cpts;
    private double cptt;
    private double cptu;
    private double coay;
    private double cptv = Double.NaN;
    private double cptw = Double.NaN;
    private boolean cptx;
    private boolean cpty;
    private boolean cptz;
    private SFGUID cpua;
    private boolean cpub;
    private boolean cpuc;
    private boolean cpud;
    private boolean cpue;
    private boolean cpuf;
    private String cpug;
    private SFGUID cpuh;
    private String cpui;
    private final Map cpuj = new HashMap();
    private static final double cpuk = 10.0;

    public rqf(crf crf2, SFTerritoryGlyphDef sFTerritoryGlyphDef) {
        if (crf2 == null || sFTerritoryGlyphDef == null || sFTerritoryGlyphDef.getRuneSite() == null) {
            throw new IllegalArgumentException("SFRuneConquestHost needs a stone and a rune-mode glyph");
        }
        this.cpsw = crf2;
        this.cpsx = sFTerritoryGlyphDef;
        this.cpsy = sFTerritoryGlyphDef.getRuneSite();
        this.cpsz = sFTerritoryGlyphDef.Name != null && !sFTerritoryGlyphDef.Name.trim().isEmpty() ? sFTerritoryGlyphDef.Name.trim() : sFTerritoryGlyphDef.TileCode;
        this.cpta = sFTerritoryGlyphDef.isLawful();
        this.cptb = SFGamelogicInfo.yrn();
        this.cptc = new rqm(this.cptb.xld());
        this.cpte = new rpv(this.cptb.xli());
    }

    public String bxl(SFGUID sFGUID) {
        return this.cptm == null || sFGUID == null ? null : this.cptm.bxh(sFGUID);
    }

    public List fiu(int n) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        if (this.cptl == null || this.cptn == null || n <= 0) {
            return arrayList;
        }
        for (Map.Entry entry : this.cptl.fim(0).entrySet()) {
            rrq rrq2;
            rrk rrk2 = (rrk)entry.getValue();
            if (rrk2 == null || !rrk2.bxu(this.cptb.xlk()) || (rrq2 = this.cptn.aaa(rrk2)) == null || rrq2.isClan() || rrq2.xqe() != n) continue;
            arrayList.add((SFGUID)entry.getKey());
        }
        return arrayList;
    }

    public static SFClanConquestOperationsResult acv(int n, boolean bl) {
        return rqh.acv(n, bl);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.cptl = new rpr(this.getGUID());
        this.cptl.setMessageDelegator(this.MessageDelegator);
        if (!this.cpta) {
            this.cptm = new rqb(this.cptb.xlj());
            this.cptm.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.cptm);
        }
        this.cptn = new rrr(this.cpta, this.cptm);
        this.cpto = new rqn(this.cpsw.getGUID(), this.MessageDelegator);
        nhv.aav(2, cpsv, "initialize() rune glyph '" + this.cpsz + "' (" + this.cpsx.TileCode + ", " + (this.cpta ? "lawful" : "lawless") + ") host " + String.valueOf(this.getGUID()) + " on stone " + String.valueOf(this.cpsw.getGUID()) + ": " + String.valueOf(this.cpsy) + " rules " + String.valueOf(this.cptc.xnr()));
    }

    @Override
    public void cleanUp() {
        this.shutdown();
        super.cleanUp();
    }

    public void shutdown() {
        if (this.cptp) {
            return;
        }
        this.cptp = true;
        if (this.jcl && this.cptc.xmy()) {
            this.cptd.aaa(this.cpsz, this.cptc.afw(System.currentTimeMillis()));
        }
        if (this.cptl != null) {
            this.cptl.close();
        }
        if (this.cptm != null && this.MessageDelegator != null && this.cptm.getGUID() != null) {
            this.MessageDelegator.aoi(this.cptm.getGUID());
        }
        this.xmj();
        nhv.aav(2, cpsv, "shutdown() rune glyph '" + this.cpsz + "' host " + String.valueOf(this.getGUID()));
    }

    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime == null || this.cptp || this.cptl == null) {
            return;
        }
        double d = sFGameTime.TotalTime;
        if (d < this.cptu) {
            return;
        }
        this.cptu = d + this.cptb.xlh();
        if (!this.gkp()) {
            return;
        }
        this.coay = d;
        long l = System.currentTimeMillis();
        if (!this.bbib) {
            this.ann(d);
        }
        this.xlx();
        if (this.cptp) {
            return;
        }
        this.xmi();
        if (!this.jcl) {
            this.ans(d);
            this.cptl.aej(d);
            this.anp(d);
            this.ano(d);
            this.cptv = d;
            return;
        }
        this.cptl.aej(d);
        this.anp(d);
        this.ano(d);
        boolean bl = this.xlr();
        this.afp(l);
        boolean bl2 = rqh.acx(this.cptc.ele(), bl);
        this.bxt(bl2);
        int n = this.cptc.ele();
        boolean bl3 = this.cptc.xna() > 0L;
        ArrayList arrayList = new ArrayList();
        if (rqh.abl(this.cptc.xmy(), bl)) {
            this.aad(arrayList, l);
        }
        if (this.cptc.xmy() && !bl2) {
            this.ait(arrayList);
        }
        long l2 = rqh.aar(this.cptv, d);
        this.cptv = d;
        this.xlt();
        if (!bl2) {
            arrayList.addAll(this.cptc.aaa(l, l2, this.xlu(), this.cptn));
        }
        if (!bl2) {
            this.anm(d);
        }
        this.aaa(arrayList, d, l);
        this.aaa(n, bl3, d);
        this.anq(d);
        this.aab(d, l);
        this.aac(d, l);
    }

    private void anm(double d) {
        int n = this.cptc.ele();
        if (this.cptn == null || n != 2 && n != 3) {
            this.cpuj.clear();
            return;
        }
        for (int i = 0; i < 3; ++i) {
            for (Map.Entry entry : this.cptl.fim(rpr.fii(i)).entrySet()) {
                Double d2;
                rrk rrk2 = (rrk)entry.getValue();
                if (rrk2 == null || !rrk2.bxu(this.cptb.xlk()) || !this.cptc.aac(this.cptn.aab(rrk2), this.cptn) || (d2 = (Double)this.cpuj.get(entry.getKey())) != null && d - d2 < 10.0) continue;
                this.cpuj.put((SFGUID)entry.getKey(), d);
                this.cpsw.bvz((SFGUID)entry.getKey());
            }
        }
    }

    private boolean gkp() {
        return this.MessageDelegator != null && this.MessageDelegator.kbw() != null && this.MessageDelegator.kbw().kbs() != null && this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    private boolean xlr() {
        boolean bl = this.cpsw.wzy();
        if (bl && !this.cpuc) {
            nhv.aav(2, cpsv, "'" + this.cpsz + "' the stone's glyph load is real: owner checks and declarations use its owner " + rqf.aad(this.xlv()));
        } else if (!bl && !this.cpud) {
            this.cpud = true;
            nhv.aav(4, cpsv, "'" + this.cpsz + "' the stone's glyph load is not real yet (pending, or completed by its watchdog with default state): no owner check, no protection repair, declarations refused as unavailable until it is");
        }
        this.cpuc = bl;
        return bl;
    }

    private void bxt(boolean bl) {
        if (bl == this.cpuf) {
            return;
        }
        this.cpuf = bl;
        if (bl) {
            nhv.aav(4, cpsv, "'" + this.cpsz + "' battle FROZEN in " + rqm.eww(this.cptc.ele()) + " (" + rqf.afq(this.cptc.xmz()) + " s left): the stone's glyph load is not real yet, so no capture, drain, clock or result until it is (a GM abort still works)");
            return;
        }
        if (this.cptc.xmy()) {
            nhv.aav(2, cpsv, "'" + this.cpsz + "' battle resumes in " + rqm.eww(this.cptc.ele()) + " (" + rqf.afq(this.cptc.xmz()) + " s left): the stone's glyph load is real");
            this.cpsw.uok();
        } else {
            nhv.aav(2, cpsv, "'" + this.cpsz + "' battle freeze over: no battle runs any more (" + rqm.eww(this.cptc.ele()) + ")");
        }
    }

    private void ann(double d) {
        this.bbib = true;
        SFVector3 sFVector3 = this.xls();
        if (sFVector3 == null) {
            nhv.aav(5, cpsv, "boot() '" + this.cpsz + "' stone has no mesh position yet; sensors wait");
        } else {
            this.cptl.aaz(sFVector3, this.cptb.xlf());
        }
        this.xmf();
        this.anr(d);
    }

    private SFVector3 xls() {
        return this.cpsw.gdz() == null ? null : this.cpsw.gdz().gaw();
    }

    private void ano(double d) {
        SFVector3 sFVector3 = this.xls();
        if (sFVector3 != null && !this.cptl.fik(0)) {
            this.cptl.aaz(sFVector3, this.cptb.xlf());
        }
        if (!this.cptl.xki()) {
            this.cptl.aaa(rqh.aaa(this.cpsy), this.cptb.xle());
        }
        if (!this.cpty && this.cptl.aan(0, d)) {
            this.cpty = true;
            nhv.aav(5, cpsv, "'" + this.cpsz + "' glyph sensor not confirmed after 10 s: declarations are refused as unavailable");
        }
        for (int i = 0; i < 3 && !this.cptz; ++i) {
            if (!this.cptl.aan(rpr.fii(i), d)) continue;
            this.cptz = true;
            nhv.aav(5, cpsv, "'" + this.cpsz + "' altar " + rpn.fia(i) + " sensor not confirmed after 10 s: declarations are refused as unavailable (nobody could capture it)");
        }
    }

    private void anp(double d) {
        if (this.cptm == null) {
            return;
        }
        SFGUID sFGUID = this.cpsw.wzu();
        if (sFGUID != null) {
            this.cptm.aal(sFGUID, d);
        }
        for (Comparable comparable : this.cptl.xkm()) {
            this.cptm.aal((SFGUID)comparable, d);
        }
        if (this.cptc.xmy()) {
            for (Comparable comparable : this.cptc.xnp()) {
                SFGUID sFGUID2 = rrr.aak((rrq)comparable);
                if (sFGUID2 == null) continue;
                this.cptm.aal(sFGUID2, d);
            }
        }
        this.cptm.aej(d);
    }

    private void xlt() {
        if (this.cptn == null) {
            return;
        }
        if (this.cptl == null || !this.cptc.xmy()) {
            this.cptn.xqh();
        } else {
            this.cptn.aaa(this.cptc.xno(), this.cptc.xnn(), this.cptl.xkl().values());
        }
    }

    private List xlu() {
        int n = this.cptc.ele();
        if (n != 2 && n != 3) {
            return null;
        }
        ArrayList<LinkedHashMap> arrayList = new ArrayList<LinkedHashMap>(3);
        for (int i = 0; i < 3; ++i) {
            arrayList.add(this.cptl.aaa(rpr.fii(i), this.cptn, this.cptb.xlk()));
        }
        return arrayList;
    }

    private rrq xlv() {
        return rqh.aaa(this.cpta, this.cpsw.eae(), this.cpsw.wzu(), this.cpsw.wzv());
    }

    private static String aad(rrq rrq2) {
        return rrq2 == null ? null : rrq2.xqg();
    }

    private void aad(List list, long l) {
        String string = rqf.aad(this.xlv());
        switch (rqh.afq(this.cpug, string)) {
            case 0: {
                return;
            }
            case 1: {
                rrq rrq2 = rrq.aft(this.cpug, "");
                nhv.aav(2, cpsv, "'" + this.cpsz + "' owner " + this.cpug + " lost the glyph mid-battle (clan deleted); the battle goes on with no owner side");
                this.cpug = null;
                if (rrq2 != null) {
                    this.cptk.add(rrq2.xqg());
                    list.addAll(this.cptc.aai(rrq2));
                }
                return;
            }
        }
        nhv.aav(4, cpsv, "'" + this.cpsz + "' owner changed from " + this.cpug + " to " + string + " during the battle (admin change): VOIDED");
        this.cpug = string;
        rqe rqe2 = this.cptc.afu(l);
        if (rqe2 != null) {
            list.add(rqe2);
        }
    }

    private void ait(List list) {
        if (this.cptm == null) {
            return;
        }
        ArrayList<rrq> arrayList = new ArrayList<rrq>(this.cptc.xnp());
        rrq rrq2 = this.cptc.xnn();
        if (rrq2 != null && !arrayList.contains(rrq2)) {
            arrayList.add(rrq2);
        }
        for (rrq rrq3 : arrayList) {
            SFGUID sFGUID;
            if (rrq3 == null || !rrq3.isClan() || this.cptk.contains(rrq3.xqg()) || (sFGUID = rrr.aak(rrq3)) == null || !this.cptm.bxf(sFGUID)) continue;
            this.cptk.add(rrq3.xqg());
            nhv.aav(2, cpsv, "'" + this.cpsz + "' clan " + String.valueOf(rrq3) + " is disbanded: its altars turn neutral");
            list.addAll(this.cptc.aai(rrq3));
        }
    }

    private void aaa(List list, double d, long l) {
        for (int i = 0; i < list.size(); ++i) {
            rqe rqe2 = (rqe)list.get(i);
            nhv.aav(2, cpsv, "'" + this.cpsz + "' " + String.valueOf(rqe2));
            this.cpto.aaa(rqn.aaa(rqn.aaa(this.aaa(rqe2), this.cpta, this.aah(this.cptc.xnn()), this.aah(this.cptc.xno())), this.cptk), this.xls(), this.cpsz);
            switch (rqe2.getType()) {
                case 9: {
                    this.aaa(rqe2, d, l);
                    break;
                }
                case 10: {
                    if (this.cptc.ele() == 4) {
                        this.cpsw.amk(Math.max(0.0, (double)(this.cptc.xnb() - l) / 1000.0));
                    }
                    this.aaa(rqe2, l);
                    break;
                }
            }
            this.cptx = true;
        }
    }

    private void aaa(rqe rqe2, long l) {
        if (!this.cpta || this.cptl == null) {
            return;
        }
        Map map2 = this.cptl.xkl();
        SFGUID sFGUID = rqh.aaa(this.cpta, rqe2.xlp(), this.cptn, this.cptb.xlk(), this.cptl.xkj(), map2);
        if (sFGUID == null) {
            nhv.aav(2, cpsv, "'" + this.cpsz + "' defended: no eligible defender of " + String.valueOf(rqe2.xlp()) + " at the altars or the glyph; no faction-war DEFEND score");
            return;
        }
        List list = rqh.aaa(sFGUID, rqe2.xlp(), this.cptn, this.cptb.xlk(), map2);
        if (this.cptc.xnh()) {
            boolean bl;
            long l2 = this.cptc.xnr().xnw();
            int n = (bl = rqh.aab(this.cptc.xni(), l, l2)) ? 0 : rqh.aaa(rqe2.xlp(), this.cptc.xnk(), this.cptc.xnf(), this.cptc.xnj(), this.xlw(), this.cptn, this.cptb.xlk(), map2, this.cptl.xkk());
            int n2 = rqh.aaq(bl, n);
            if (n2 == 1) {
                nhv.aav(2, cpsv, "'" + this.cpsz + "' overcharge win inside the payout window, but a real defence: DEFEND score paid to " + list.size() + " player(s) of " + String.valueOf(rqe2.xlp()) + ": " + String.valueOf(list));
                this.cpsw.aip(list);
                return;
            }
            if (n2 == 2) {
                String string = rqh.afr(rqh.aac(this.cptc.xni(), l, l2));
                nhv.aav(2, cpsv, "'" + this.cpsz + "' overcharge win by " + String.valueOf(rqe2.xlp()) + " inside the payout window (" + string + "); told " + list.size() + " player(s): " + String.valueOf(list));
                this.cpsw.aai(list, string);
                return;
            }
            this.cptc.afv(l);
            this.cptx = true;
            nhv.aav(2, cpsv, "'" + this.cpsz + "' overcharge win: faction-war DEFEND score credited to " + String.valueOf(sFGUID) + ", paid to " + list.size() + " player(s) of " + String.valueOf(rqe2.xlp()) + ": " + String.valueOf(list));
            this.cpsw.aip(list);
            return;
        }
        int n = rqh.aaa(rqe2.xlp(), this.cptc.xnk(), this.cptc.xnf(), this.cptc.xnj(), this.xlw(), this.cptn, this.cptb.xlk(), map2, this.cptl.xkk());
        if (n != 0) {
            String string = rqh.apk(n, this.cptc.xng());
            nhv.aav(2, cpsv, "'" + this.cpsz + "' defended by " + String.valueOf(rqe2.xlp()) + " but no faction-war DEFEND score (" + string + " altars taken=" + this.cptc.xnk() + " min stability=" + this.cptc.xne() + " broken drain=" + this.cptc.xnj() + "); told " + list.size() + " player(s): " + String.valueOf(list));
            this.cpsw.aai(list, string);
            return;
        }
        nhv.aav(2, cpsv, "'" + this.cpsz + "' defended: faction-war DEFEND score credited to " + String.valueOf(sFGUID) + ", paid to " + list.size() + " player(s) of " + String.valueOf(rqe2.xlp()) + " at the battle: " + String.valueOf(list));
        this.cpsw.aip(list);
    }

    private rrq[] xlw() {
        rrq[] rrqArray = new rrq[3];
        for (int i = 0; i < rrqArray.length; ++i) {
            rrqArray[i] = this.cptc.fix(i).xkq();
        }
        return rrqArray;
    }

    private List aae(rrq rrq2) {
        if (!this.cpta || this.cptl == null) {
            return new ArrayList();
        }
        List list = rqh.aaa(this.cpta, rrq2, this.cptc.xno(), this.cpuh, this.cptn, this.cptb.xlk(), this.cptl.xkj(), this.cptl.xkl());
        if (list.isEmpty()) {
            nhv.aav(2, cpsv, "'" + this.cpsz + "' conquered by " + String.valueOf(rrq2) + ": no eligible player of it at the battle to credit; no faction-war CAPTURE score");
        } else {
            nhv.aav(2, cpsv, "'" + this.cpsz + "' conquered by " + String.valueOf(rrq2) + ": faction-war CAPTURE score credited to " + String.valueOf(list.get(0)) + ", paid to " + list.size() + " player(s) of it at the battle: " + String.valueOf(list));
        }
        return list;
    }

    private void aaa(rqe rqe2, double d, long l) {
        String string;
        rrq rrq2 = rqe2.xlp();
        if (rrq2 == null) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' CONQUERED without a winner; ownership unchanged");
            return;
        }
        double d2 = Math.max(0.0, (double)(this.cptc.xnb() - l) / 1000.0);
        boolean bl = rrq2.equals(this.cptc.xno());
        SFGUID sFGUID = bl ? this.cpuh : null;
        String string2 = string = bl ? this.cpui : null;
        if (rrq2.isClan()) {
            SFGUID sFGUID2 = rrr.aak(rrq2);
            this.cpsw.aaa(sFGUID2, null, sFGUID, string, null, d2);
            if (sFGUID2 != null) {
                this.cptf.aaf(rrq2.xqg(), d);
            }
        } else {
            List list = this.aae(rrq2);
            if (sFGUID == null && !list.isEmpty()) {
                sFGUID = (SFGUID)list.get(0);
            }
            this.cpsw.aaa(null, SFRaceAlliance.getRaceAllianceFromOrdinal(rrq2.xqe()), sFGUID, string, list, d2);
        }
    }

    private void anq(double d) {
        if (!this.cptf.isActive()) {
            return;
        }
        String string = this.cptf.xmk();
        switch (this.cptf.aab(d, rqf.aad(this.xlv()))) {
            case 1: {
                nhv.aav(4, cpsv, "'" + this.cpsz + "' ownership flip to " + string + " not confirmed yet, asking again (" + this.cptf.xml() + "/3)");
                this.cpsw.bwd(rrr.aak(rrq.aft(string, "")));
                break;
            }
            case 3: {
                nhv.aav(5, cpsv, "'" + this.cpsz + "' OWNERSHIP FLIP LOST: conquered by " + string + " but the stone's owner is still " + rqf.aad(this.xlv()) + " after 3 retries; the glyph is protected with its old owner");
                break;
            }
            case 2: {
                nhv.aav(2, cpsv, "'" + this.cpsz + "' ownership flip to " + string + " confirmed");
                break;
            }
        }
    }

    private void aaa(int n, boolean bl, double d) {
        boolean bl2;
        int n2 = this.cptc.ele();
        boolean bl3 = bl2 = this.cptc.xna() > 0L;
        if (n2 != n) {
            nhv.aav(2, cpsv, "'" + this.cpsz + "' phase " + rqm.eww(n) + " -> " + rqm.eww(n2));
            this.cptx = true;
            this.ano(d);
        }
        if (n2 != n || bl2 != bl) {
            this.cpsw.uok();
        }
    }

    private void aab(double d, long l) {
        boolean bl;
        if (!this.jcl) {
            return;
        }
        boolean bl2 = bl = this.cptc.xmy() && (Double.isNaN(this.cptw) || d - this.cptw >= 10.0);
        if (!this.cptx && !bl) {
            return;
        }
        this.cptx = false;
        this.cptw = d;
        this.cptd.aaa(this.cpsz, this.cptc.afw(l));
    }

    private void anr(double d) {
        ++this.cptr;
        int n = this.cptr;
        this.cptq = true;
        this.cpts = d;
        this.cptd.aaa(this.cpsz, this.cptg, new rqg(this, n));
    }

    private void ans(double d) {
        if (this.cptq && d - this.cpts >= 60.0) {
            nhv.aav(4, cpsv, "'" + this.cpsz + "' record read unanswered after 60 s; asking again");
            this.cptq = false;
            this.cptt = d;
        }
        if (!this.cptq && d >= this.cptt) {
            this.anr(d);
        }
    }

    private void xlx() {
        Runnable runnable;
        while ((runnable = (Runnable)this.cptg.poll()) != null) {
            runnable.run();
        }
    }

    void aaa(int n, boolean bl, rqq rqq2) {
        if (n != this.cptr || this.jcl || this.cptp) {
            nhv.acv(cpsv, "'" + this.cpsz + "' stale record answer ignored");
            return;
        }
        this.cptq = false;
        if (!bl) {
            this.cptt = this.coay + 30.0;
            nhv.aav(4, cpsv, "'" + this.cpsz + "' rune record not readable; declarations refused, retry in 30 s");
            return;
        }
        this.jcl = true;
        long l = System.currentTimeMillis();
        ArrayList arrayList = rqq2 == null ? new ArrayList() : rqm.aaa(this.cptc, rqq2, l);
        this.cpug = rqf.aad(this.cptc.xnn());
        this.cpuh = null;
        this.cpui = null;
        this.cptk.clear();
        nhv.aav(2, cpsv, "'" + this.cpsz + "' rune record " + (rqq2 == null ? "empty" : "restored") + ": " + String.valueOf(this.cptc));
        this.cpue = this.cptc.ele() == 4;
        this.afp(l);
        this.aaa(arrayList, this.coay, l);
        this.cptv = this.coay;
        this.cpte.reset();
        this.ano(this.coay);
        if (this.cptc.xmy() || !arrayList.isEmpty()) {
            this.cpsw.uok();
        }
        this.aab(this.coay, l);
        this.aac(this.coay, l);
    }

    private void afp(long l) {
        if (!this.cpue) {
            return;
        }
        boolean bl = this.cpsw.wzy();
        if (!bl) {
            return;
        }
        this.cpue = false;
        if (!rqh.aaa(this.cptc.ele(), this.cptc.xnb(), l, this.cpsw.wzw(), bl)) {
            return;
        }
        double d = (double)(this.cptc.xnb() - l) / 1000.0;
        nhv.aav(4, cpsv, "'" + this.cpsz + "' record says PROTECTED for " + (long)d + " s but the stone is not immune; restoring the protection");
        this.cpsw.amk(d);
    }

    public SFClanConquestOperationsResult aac(SFGUID sFGUID, SFGUID sFGUID2, int n, String string) {
        int n2;
        boolean bl;
        boolean bl2;
        double d = this.coay;
        long l = System.currentTimeMillis();
        rrq rrq2 = this.xlv();
        if (this.cptm != null) {
            if (sFGUID != null) {
                this.cptm.aal(sFGUID, d);
            }
            if (this.cpsw.wzu() != null) {
                this.cptm.aal(this.cpsw.wzu(), d);
            }
        }
        String string2 = this.cptm != null && sFGUID != null ? this.cptm.bxh(sFGUID) : null;
        rrq rrq3 = rqh.aaa(this.cpta, sFGUID, n, string2);
        boolean bl3 = this.aaf(rrq3);
        boolean bl4 = bl2 = this.cptl != null && this.cptn != null && !this.cptc.xmy();
        if (bl2) {
            this.cptn.aaa(rrq3, rrq2, this.cptl.xkl().values());
        }
        int n3 = rqh.aaa(this.cptl == null ? null : this.cptl.aaa(0, this.cptn, this.cptb.xlk()), rrq3);
        int n4 = rqh.acw(this.cptc.ele(), this.cpsw.wzw());
        int n5 = rre.aaa(true, bl3, n4, bl = this.cpsw.uoj() == SFChaosStoneServer$GlyphChallengeState.CHALLENGED, true, rrq3, rrq2, this.cptn, n3, n2 = this.cptb.xlg());
        if (n5 == 0 && !this.cptc.aaa(rrq3, rrq2, l)) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' machine refused a checked declaration: " + String.valueOf(this.cptc));
            n5 = 10;
        }
        SFClanConquestOperationsResult sFClanConquestOperationsResult = rqf.acv(n5, this.cpta);
        nhv.aav(2, cpsv, "'" + this.cpsz + "' declaration by " + string + " (" + String.valueOf(sFGUID2) + ", clan " + String.valueOf(sFGUID) + ", race " + n + ") side " + String.valueOf(rrq3) + " vs owner " + String.valueOf(rrq2) + ": " + rre.nameOf(n5) + " -> " + String.valueOf((Object)sFClanConquestOperationsResult) + " (players " + n3 + "/" + n2 + ")");
        if (n5 != 0) {
            rrj rrj2;
            if (bl2) {
                this.cptn.xqh();
            }
            if ((rrj2 = rqn.aaa(n5, rqh.aaa(this.cptc.ele(), this.cptc.xnb(), l, this.cpsw.wzx()), n2, n3)) != null && this.cpto != null) {
                this.cpto.aaa(rrj2, sFGUID2, this.cpsz);
            }
            return sFClanConquestOperationsResult;
        }
        this.aaa(rrq3, rrq2, sFGUID2, string, d, l);
        return sFClanConquestOperationsResult;
    }

    private boolean aaf(rrq rrq2) {
        boolean bl = this.bbib && this.jcl && !this.cptp && this.cptl != null;
        boolean bl2 = this.cptl != null && rqh.aaa(this.cptl.fil(0), this.xly());
        boolean bl3 = true;
        if (this.cptm != null) {
            SFGUID sFGUID = rrr.aak(rrq2);
            SFGUID sFGUID2 = this.cpsw.wzu();
            bl3 = !(sFGUID != null && !this.cptm.bxe(sFGUID) || sFGUID2 != null && !this.cptm.bxe(sFGUID2));
        }
        return rqh.aad(bl, this.cpsw.wzy(), bl2, bl3);
    }

    private boolean[] xly() {
        boolean[] blArray = new boolean[3];
        for (int i = 0; i < blArray.length; ++i) {
            blArray[i] = this.cptl != null && this.cptl.fil(rpr.fii(i));
        }
        return blArray;
    }

    private void aaa(rrq rrq2, rrq rrq3, SFGUID sFGUID, String string, double d, long l) {
        this.cpug = rqf.aad(rrq3);
        this.cpuh = sFGUID;
        this.cpui = string;
        this.cptk.clear();
        this.cptf.jod();
        this.cptv = d;
        this.cpto.aaa(rqn.aaa(this.cpta, this.aah(rrq3), this.aah(rrq2), this.cptc.xnr().xny()), this.xls(), this.cpsz);
        this.ano(d);
        this.cptx = true;
        this.aab(d, l);
        this.aac(d, l);
        this.cpsw.uok();
        try {
            this.cpsw.bvz(sFGUID);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' could not mark declarer " + String.valueOf(sFGUID) + " for PvP combat: " + String.valueOf(runtimeException));
        }
    }

    public boolean xlz() {
        return this.jcl && this.cptc.xmy();
    }

    public double xma() {
        if (!this.xlz()) {
            return 0.0;
        }
        return (double)(this.cptc.xmz() + this.cptc.xna()) / 1000.0;
    }

    public String xmb() {
        rrq rrq2 = this.aah(this.cptc.xno());
        if (rrq2 == null) {
            return null;
        }
        String string = rrq2.getDisplayName();
        if (!string.isEmpty()) {
            return string;
        }
        return rrq2.isClan() ? "Unknown clan" : null;
    }

    public boolean xmc() {
        if (!this.jcl || this.cptp) {
            return false;
        }
        long l = System.currentTimeMillis();
        int n = this.cptc.ele();
        boolean bl = this.cptc.xna() > 0L;
        rqe rqe2 = this.cptc.afu(l);
        if (rqe2 == null) {
            return false;
        }
        nhv.aav(4, cpsv, "'" + this.cpsz + "' battle aborted by a GM");
        ArrayList<rqe> arrayList = new ArrayList<rqe>();
        arrayList.add(rqe2);
        this.aaa(arrayList, this.coay, l);
        this.aaa(n, bl, this.coay);
        this.aab(this.coay, l);
        this.aac(this.coay, l);
        return true;
    }

    public String xmd() {
        int n;
        Object object;
        long l = System.currentTimeMillis();
        StringBuilder stringBuilder = new StringBuilder();
        rqf.aaf(stringBuilder, "rune glyph '" + this.cpsz + "' tile " + this.cpsx.TileCode + (this.cpta ? " lawful" : " lawless") + ", host " + String.valueOf(this.getGUID()) + ", stone " + String.valueOf(this.cpsw.getGUID()));
        rqf.aaf(stringBuilder, "record " + (this.jcl ? "loaded" : (this.cptq ? "loading" : "NOT LOADED (declarations refused)")) + ", booted " + this.bbib + ", last save " + (String)(Double.isNaN(this.cptw) ? "never" : (long)(this.coay - this.cptw) + " s ago") + ", stone glyph load " + (this.cpsw.wzy() ? "real" : "NOT REAL (no owner check, declarations refused)") + (this.cpue ? ", protection repair pending" : ""));
        int n2 = this.cptc.ele();
        StringBuilder stringBuilder2 = new StringBuilder("phase ").append(rqm.eww(n2));
        if (this.cptc.xmy()) {
            stringBuilder2.append(", ").append(rqf.afq(this.cptc.xmz())).append(" s left");
        }
        if (this.cptc.xna() > 0L) {
            stringBuilder2.append(", regroup ").append(rqf.afq(this.cptc.xna())).append(" s");
        }
        if (rqh.acx(n2, this.cpsw.wzy())) {
            stringBuilder2.append(", FROZEN until the stone's real glyph load");
        }
        if (n2 == 4) {
            stringBuilder2.append(", protected for ").append(rqf.afq(this.cptc.xnb() - l)).append(" s");
        }
        stringBuilder2.append(", overtime used ").append(rqf.afq(this.cptc.xnc())).append(" s, last result ").append(rqm.fiy(this.cptc.xnq()));
        rqf.aaf(stringBuilder, stringBuilder2.toString());
        rqf.aaf(stringBuilder, "stability " + rqf.ant(this.cptc.xnd()) + "/" + rqf.ant(this.cptc.xnr().xoe()) + ", lowest " + rqf.ant(this.cptc.xne()) + ", rate " + rqf.ant(this.cptc.xnl()) + "/s, drainer " + this.aag(this.cptc.xnm()));
        rqf.aaf(stringBuilder, "owner " + this.aag(this.cptc.xnn()) + " (stone now " + this.aag(this.xlv()) + "), declarer " + this.aag(this.cptc.xno()) + (String)(this.cpui == null ? "" : " by " + this.cpui));
        for (int i = 0; i < 3; ++i) {
            object = this.cptc.fix(i);
            n = rpr.fii(i);
            rqf.aaf(stringBuilder, "altar " + rpn.fia(i) + ": holder " + this.aag(((rpt)object).xkq()) + ", challenger " + this.aag(((rpt)object).xkr()) + ", progress " + rqf.ant(((rpt)object).xkt()) + "/" + rqf.ant(this.cptc.xnr().xok()) + (((rpt)object).gyj() ? ", CONTESTED" : "") + ", inside " + (this.cptl == null ? 0 : this.cptl.fin(n)) + ", eligible " + (this.cptl == null ? "{}" : this.cptl.aaa(n, this.cptn, this.cptb.xlk()).toString()) + ", prop " + String.valueOf(this.cpth[i]) + (String)(this.cpsy.fig(i) ? ", platform " + String.valueOf(this.cpti[i]) + ", ladders " + String.valueOf(this.cptj[2 * i]) + " " + String.valueOf(this.cptj[2 * i + 1]) : ""));
        }
        rqf.aaf(stringBuilder, "stone mesh " + (this.cpsw.gdz() == null ? null : this.cpsw.gdz().getFileName()) + ", glyph ring prop retired (the glyph mesh carries the ring)");
        rqf.aaf(stringBuilder, "glyph sensor " + rqf.ant(this.cptb.xlf()) + " m: inside " + (this.cptl == null ? 0 : this.cptl.fin(0)) + ", eligible " + (this.cptl == null ? "{}" : this.cptl.aaa(0, this.cptn, this.cptb.xlk()).toString()) + ", declare needs " + this.cptb.xlg() + ", sensors " + (this.cptl != null && rqh.aaa(this.cptl.fil(0), this.xly()) ? "all 4 up" : "NOT ALL UP (declarations refused)"));
        StringBuilder stringBuilder3 = new StringBuilder("sides:");
        object = this.cptc.xnp();
        for (n = 0; n < object.size(); ++n) {
            stringBuilder3.append(' ').append(n + 1).append('=').append(this.aag((rrq)object.get(n)));
        }
        stringBuilder3.append("; ").append(this.cptn == null ? "no classifier" : this.cptn.xqi());
        rqf.aaf(stringBuilder, stringBuilder3.toString());
        rqf.aaf(stringBuilder, String.valueOf(this.cptl));
        if (this.cptm != null) {
            rqf.aaf(stringBuilder, this.cptm.toString());
        }
        rqf.aaf(stringBuilder, "flip " + (String)(this.cptf.isActive() ? "waiting for " + this.cptf.xmk() + ", " + this.cptf.xml() + " retr(ies)" : "none") + ", stone immune " + this.cpsw.wzw() + " (" + (long)this.cpsw.wzx() + " s)");
        rqf.aaf(stringBuilder, "rules " + String.valueOf(this.cptc.xnr()) + " tick " + this.cptb.xlh() + " s, exclude staff " + this.cptb.xlk());
        return stringBuilder.toString();
    }

    private static void aaf(StringBuilder stringBuilder, String string) {
        if (stringBuilder.length() > 0) {
            stringBuilder.append('\n');
        }
        stringBuilder.append(string);
    }

    private String aag(rrq rrq2) {
        if (rrq2 == null) {
            return "-";
        }
        rrq rrq3 = this.aah(rrq2);
        return rrq3.xqg() + (String)(rrq3.getDisplayName().isEmpty() ? "" : " '" + rrq3.getDisplayName() + "'");
    }

    private static long afq(long l) {
        return l <= 0L ? 0L : (l + 999L) / 1000L;
    }

    private static String ant(double d) {
        return String.valueOf((double)Math.round(d * 10.0) / 10.0);
    }

    private rrq aah(rrq rrq2) {
        if (rrq2 == null || !rrq2.isClan() || this.cptm == null || !rrq2.getDisplayName().isEmpty()) {
            return rrq2;
        }
        String string = this.cptm.bxh(rrr.aak(rrq2));
        return string == null || string.isEmpty() ? rrq2 : rrq.afs(rrq2.xqf(), string);
    }

    private rqe aaa(rqe rqe2) {
        return new rqe(rqe2.getType(), rqe2.xlo(), this.aah(rqe2.xlp()), this.aah(rqe2.xlq()));
    }

    private List xme() {
        List list = this.cptc.xnp();
        ArrayList<rrq> arrayList = new ArrayList<rrq>(list.size());
        for (int i = 0; i < list.size(); ++i) {
            arrayList.add(this.aah((rrq)list.get(i)));
        }
        return arrayList;
    }

    private void aac(double d, long l) {
        if (!this.jcl || this.cptp) {
            return;
        }
        rrd rrd2 = rqr.aaa(this.cptc, l);
        rrd2.cqgh = rqr.aiv(this.xme());
        if (rqh.acx(this.cptc.ele(), this.cpsw.wzy())) {
            rrd2 = rqh.aab(rrd2);
        }
        rrd rrd3 = this.cpte.aaa(rrd2, d);
        int n = this.cpte.xkx();
        if (n == 0 || rrd3 == null) {
            return;
        }
        boolean bl = true;
        if ((n & 0x40) != 0) {
            bl &= this.add(9889, rrd3.cqgh == null ? "" : rrd3.cqgh);
        }
        if ((n & 1) != 0) {
            bl &= this.apj(9883, rrd3.cdkn);
        }
        if ((n & 2) != 0) {
            bl &= this.apj(9884, rrd3.cqgc);
        }
        if ((n & 4) != 0) {
            bl &= this.apj(9885, rrd3.cqgd);
        }
        if ((n & 8) != 0) {
            bl &= this.apj(9886, rrd3.cqge);
        }
        if ((n & 0x10) != 0) {
            bl &= this.apj(9887, rrd3.cqgf);
        }
        if ((n & 0x20) != 0) {
            bl &= this.apj(9888, rrd3.cqgg);
        }
        if (!bl) {
            this.cpte.reset();
        }
    }

    private boolean apj(int n, int n2) {
        afo afo2 = this.cpsw.gvx();
        if (afo2 == null) {
            return false;
        }
        afx afx2 = afo2.adi(n);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(n);
            afx2.aae(n2);
            afo2.aab(afx2);
            return true;
        }
        if (afx2.aop() != n2) {
            afo2.aam(n, n2);
        }
        return true;
    }

    private boolean add(int n, String string) {
        afo afo2 = this.cpsw.gvx();
        if (afo2 == null) {
            return false;
        }
        agi agi2 = afo2.adl(n);
        if (agi2 == null) {
            agi2 = new agi();
            agi2.setType(n);
            agi2.ach(string);
            afo2.aab(agi2);
            return true;
        }
        if (!string.equals(agi2.aqc())) {
            afo2.aaa(n, string);
        }
        return true;
    }

    private void xmf() {
        this.xmg();
        this.xmh();
    }

    private void xmg() {
        int n = this.afp("r_Rune Altar Placeholder", "altar props");
        if (n <= 0) {
            return;
        }
        for (int i = 0; i < 3; ++i) {
            this.aab(n, 7411000 + i, rqh.aaa(this.cpsy, i), rqh.bgd(this.cpsy.fie(i)));
        }
    }

    private void xmh() {
        if (!this.cpsy.xjz()) {
            return;
        }
        int n = this.afp("r_Rune Altar Platform", "altar platforms");
        int n2 = this.afp("r_Rune Altar Ladder", "altar platforms");
        if (n <= 0 || n2 <= 0) {
            return;
        }
        for (int i = 0; i < 3; ++i) {
            if (!this.cpsy.fig(i)) continue;
            float f = this.cpsy.fie(i);
            this.aab(n, 7411004 + i, rqh.aab(this.cpsy, i), rqh.bgf(f));
            for (int j = 0; j < 2; ++j) {
                this.aab(n2, 7411007 + 2 * i + j, rqh.aaa(this.cpsy, i, j), rqh.bgg(f));
            }
        }
    }

    private void xmi() {
        if (!this.cpub) {
            // empty if block
        }
    }

    private int afp(String string, String string2) {
        int n = SFResourceConstants.aql(string);
        if (n <= 0) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' resource '" + string + "' is not in resourcetree.xml: no " + string2 + " (cosmetic only: the battle itself works without)");
            return 0;
        }
        if (net.bpaz == null) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' no generic physical object manager on this node: no " + string2);
            return 0;
        }
        return n;
    }

    private void aab(int n, int n2, SFVector3 sFVector3, nir nir2) {
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.blt(n2);
        fpa2.col(n);
        fpa2.aha(sFVector3);
        fpa2.abw(nir2);
        fpa2.ars(1.0f);
        fpa2.agw(0.0);
        fpa2.aww(true);
        fpa2.bhj(null);
        this.MessageDelegator.abd(fpa2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 25346) {
            this.aaf((fpb)sFMessageBase);
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aaf(fpb fpb2) {
        if (fpb2.hqo() == 7411003) {
            this.bxm(fpb2.lcj());
            return;
        }
        if (fpb2.hqo() >= 7411004 && fpb2.hqo() < 7411007 + this.cptj.length) {
            this.abw(fpb2.hqo(), fpb2.lcj());
            return;
        }
        int n = fpb2.hqo() - 7411000;
        SFGUID sFGUID = fpb2.lcj();
        if (n < 0 || n >= 3) {
            nhv.aav(4, cpsv, "'" + this.cpsz + "' unexpected prop answer, tag " + fpb2.hqo());
            return;
        }
        if (sFGUID == null) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' altar " + rpn.fia(n) + " prop could not be created");
            return;
        }
        if (this.cptp) {
            this.bxn(sFGUID);
            return;
        }
        this.cpth[n] = sFGUID;
        nhv.acv(cpsv, "'" + this.cpsz + "' altar " + rpn.fia(n) + " prop " + String.valueOf(sFGUID));
    }

    private void abw(int n, SFGUID sFGUID) {
        boolean bl = n >= 7411007;
        int n2 = bl ? n - 7411007 : n - 7411004;
        int n3 = bl ? n2 / 2 : n2;
        String string = (String)(bl ? rqj.fiw(n2 % 2) + " ladder" : "platform") + " of altar " + rpn.fia(n3);
        if (sFGUID == null) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' " + string + " prop could not be created");
            return;
        }
        if (this.cptp) {
            this.bxn(sFGUID);
            return;
        }
        if (bl) {
            this.cptj[n2] = sFGUID;
        } else {
            this.cpti[n2] = sFGUID;
        }
        nhv.acv(cpsv, "'" + this.cpsz + "' " + string + " prop " + String.valueOf(sFGUID));
    }

    private void bxm(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, cpsv, "'" + this.cpsz + "' glyph ring prop could not be created");
            return;
        }
        if (this.cptp) {
            this.bxn(sFGUID);
            return;
        }
        this.cpua = sFGUID;
        nhv.acv(cpsv, "'" + this.cpsz + "' glyph ring prop " + String.valueOf(sFGUID));
    }

    private void xmj() {
        int n;
        for (n = 0; n < this.cpth.length; ++n) {
            if (this.cpth[n] != null) {
                this.bxn(this.cpth[n]);
            }
            this.cpth[n] = null;
        }
        for (n = 0; n < this.cpti.length; ++n) {
            if (this.cpti[n] != null) {
                this.bxn(this.cpti[n]);
            }
            this.cpti[n] = null;
        }
        for (n = 0; n < this.cptj.length; ++n) {
            if (this.cptj[n] != null) {
                this.bxn(this.cptj[n]);
            }
            this.cptj[n] = null;
        }
        if (this.cpua != null) {
            this.bxn(this.cpua);
        }
        this.cpua = null;
    }

    private void bxn(SFGUID sFGUID) {
        if (this.MessageDelegator == null || net.bpaz == null) {
            return;
        }
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), net.bpaz);
        fpe2.awx(false);
        fpe2.bhl(sFGUID);
        this.MessageDelegator.abd(fpe2);
    }

    @Override
    public String toString() {
        return "SFRuneConquestHost['" + this.cpsz + "' " + String.valueOf(this.cptc) + "]";
    }
}

