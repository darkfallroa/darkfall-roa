// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class qyy
extends qyi {
    private static final int cunx = 400;
    private static final int cuny = 50;
    private int ckel = 400;
    private int cunz = 50;
    private int ckem = 15;
    private int cken = 8;
    private int ckeo = 7;
    private int ckep = 10;
    private static final String cuoa = "^Cdarkfall^";
    private static final String ckeq = "FFB43C";
    private static final String cker = "6ABF6A";
    private static final String ckes = "E0D2B0";
    private static final SFColorRGBA cket = sjj.cwcg;
    private static final float ckeu = 4096.0f;
    private int ckev = 22;
    private int ckew = 22;
    private final List ckey = new ArrayList();
    private static int cuob = 0;
    private static SFColorRGBA cuoc = SFColorRGBA.BRIGHT_WHITE;
    private static int cuod = 0;
    private int cuoe = 48;
    private static final String cuof = "Track";
    private static final String cuog = "Untrack";
    private static final SFColorRGBA cuoh = sjj.cwby;
    private static final SFColorRGBA cuoi = sjj.cwcg;
    private final List cuoj = new ArrayList();
    private final List cuok = new ArrayList();
    private final List cuol = new ArrayList();
    private final List cuom = new ArrayList();
    private static final SFColorRGBA cuon = new SFColorRGBA(0.85f, 0.72f, 0.35f, 0.1f);
    private kvo cuoo = null;
    private SFRectangle cuop = null;
    private final List ckez = new ArrayList();
    private final List ckfa = new ArrayList();
    private final List ckfb = new ArrayList();
    private final List ckfc = new ArrayList();
    private final List cuoq = new ArrayList();
    private final List cuor = new ArrayList();
    private int cuos = Integer.MIN_VALUE;
    private final List cuot = new ArrayList();
    private int cuou = -1;
    private static final float cuov = 0.5f;
    private static final int cuow = 32;
    private static final SFColorRGBA[] cuox = qyy.yif();
    private static final SFColorRGBA cuoy = sjj.cwby;
    private static final int cuoz = 3;
    private int cupa = -1;
    private int cupb = -1;
    private int cupc = 28;
    private int cupd = 16;
    private int cupe = 4;
    private final ndk cupf = new sda(this);
    private boolean cupg = false;
    private boolean cuph = false;
    private float csqo;
    private float cnun;
    private float cnuo;
    private double csdr = 0.0;
    private kbp cupi;
    private kbp cupj;
    private static final String cupk = "start_text_quest_";
    private static final String cupl = "quest_marker_";

    public qyy(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string, 400);
        this.cupi = sFGuiDarkfall.awtk.awim;
        this.cupj = sFGuiDarkfall.awtk.awil;
    }

    @Override
    public int vxv() {
        return this.ckel;
    }

    @Override
    protected boolean ydl() {
        return true;
    }

    @Override
    protected int ydm() {
        return 400;
    }

    @Override
    protected void bgw(float f) {
        this.ckel = this.fof(400);
        this.cunz = this.fof(50);
        this.ckem = this.fof(15);
        this.cken = this.fof(8);
        this.ckeo = this.fof(7);
        this.ckep = this.fof(10);
        this.ckev = this.fof(22);
        this.ckew = this.fof(22);
        this.cuoe = this.fof(48);
        this.cupc = this.fof(28);
        this.cupd = this.fof(16);
        this.cupe = this.fof(4);
        this.cupi = this.aai(this.ckbo.awtk.awim);
        this.cupj = this.aai(this.ckbo.awtk.awil);
    }

    @Override
    protected void ydn() {
        if (this.ckbo.cjxg != null) {
            this.ckbo.cjxg.vxp();
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        if (!this.cupg) {
            this.ckbo.axkj.rym().aaa(true, this.cupf);
            this.cupg = true;
        }
    }

    @Override
    public void cne() {
        if (this.cupg) {
            this.ckbo.axkj.rym().aaa(false, this.cupf);
            this.cupg = false;
        }
        super.cne();
    }

    void yie() {
        block8: {
            if (!this.ouu()) {
                return;
            }
            try {
                int n;
                rva rva2 = this.ckbo.crie;
                int n2 = n = rva2 == null ? 0 : rva2.xwg();
                if (n != this.cuos) {
                    this.cuos = n;
                    if (!this.ovr()) {
                        if (this.ckbo.cjxg != null) {
                            this.ckbo.cjxg.vxp();
                        } else {
                            this.vxx();
                        }
                    }
                    return;
                }
                if (!this.ovr()) {
                    this.yig();
                    this.vyx();
                }
            }
            catch (RuntimeException runtimeException) {
                if (this.cuph) break block8;
                this.cuph = true;
                nhv.aav(5, "SFComponentQuestTrackerPanel", "onArrowTick() the tracker arrows failed and are skipped - the HUD is unaffected: " + String.valueOf(runtimeException));
            }
        }
    }

    @Override
    protected int vxu() {
        boolean bl;
        boolean bl2;
        boolean bl3;
        int n;
        this.ckez.clear();
        this.ckfa.clear();
        this.ckfb.clear();
        this.ckfc.clear();
        this.cuoj.clear();
        this.cuok.clear();
        this.cuol.clear();
        this.cuom.clear();
        this.ckey.clear();
        this.cuoq.clear();
        this.cuor.clear();
        this.cuot.clear();
        this.cuou = -1;
        this.cupa = -1;
        this.cupb = -1;
        this.cuop = null;
        this.cuoo = new kvo((kbr)this.ckbo, null, SFPoint.ZERO, SFSize.btwg, this.ckbo.annr.awhl);
        this.cuoo.abw(cuon);
        this.cuoo.bew(true);
        this.aal(this.cuoo);
        this.ckbr.add(this.cuoo);
        int n2 = n = 10;
        n = this.fpa(n);
        boolean bl4 = bl3 = n != n2;
        if (bl3) {
            n += this.cken;
        }
        n2 = n;
        boolean bl5 = bl2 = (n = this.epx(n)) != n2;
        if (bl2) {
            n += this.cken;
        }
        n2 = n;
        n = this.epy(n);
        boolean bl6 = bl = (n = this.fpb(n)) != n2;
        if (!(bl3 || bl2 || bl)) {
            return this.eqb(10);
        }
        int n3 = this.cuoq.size() + this.ckez.size() + this.ckfb.size() + this.cuol.size();
        if (this.cupa >= 0 && n3 > 1) {
            this.ark(this.cupa, this.cupb);
        }
        if (this.ouu() && this.own()) {
            this.aaw(this.acw(this.ovk()));
        }
        return n + 4;
    }

    private int fpa(int n) {
        rva rva2 = this.ckbo.crie;
        if (rva2 == null) {
            return n;
        }
        int n2 = n;
        for (int i = 1; i <= rva2.xwq(); ++i) {
            int n3 = n2 == n ? n : n2 + this.cken;
            int n4 = this.aaa(rva2, i, n3);
            if (n4 == n3) continue;
            n2 = n4;
        }
        return n2;
    }

    private int aaa(rva rva2, int n, int n2) {
        if (!rva2.fma(n)) {
            return n2;
        }
        String string = rva2.fmb(n);
        String string2 = rva2.fmc(n);
        if (string == null || string2 == null) {
            return n2;
        }
        boolean bl = rva2.fmr(n);
        int n3 = n2;
        int n4 = n2 = this.aaa(string, rva2.fme(n), rva2.fmf(n), n2, bl);
        n2 = this.aaa(string2, rva2.fmd(n), n2, bl);
        String string3 = rva2.fmg(n);
        if (string3 != null) {
            n2 = this.aaf(n, string3, n2);
        }
        this.cuoq.add(new SFRectangle(10, n4, this.ckel - 20, n2 - n4));
        this.cuor.add(n);
        if (rva2.fmm(n)) {
            this.ari(n3, n2);
        }
        return n2;
    }

    private int aaa(String string, String string2, int n, int n2, boolean bl) {
        if (string2 == null || n <= 0) {
            return this.aaf(string, 0, n2, bl);
        }
        kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(10, n2), new SFSize(this.cupd, this.cupd), new nkh(n, n, string2, true, true));
        this.aal(kvo2);
        this.ckbr.add(kvo2);
        return this.aaf(string, this.cupd + this.cupe, n2, bl);
    }

    private void ari(int n, int n2) {
        this.cupa = n;
        this.cupb = n2;
    }

    private boolean arj(int n, int n2) {
        return this.ckbo.crie != null && this.ckbo.crie.aqh(n, n2);
    }

    private boolean aqi(int n, int n2) {
        return this.ckbo.crie != null && this.ckbo.crie.aqi(n, n2);
    }

    private void ark(int n, int n2) {
        kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(3, n), new SFSize(3, n2 - n), this.ckbo.annr.awhl);
        kvo2.abw(cuoy);
        this.aal(kvo2);
        this.ckbr.add(kvo2);
    }

    private static SFColorRGBA[] yif() {
        SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[33];
        for (int i = 0; i <= 32; ++i) {
            sFColorRGBAArray[i] = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.5f + 0.5f * (float)i / 32.0f);
        }
        return sFColorRGBAArray;
    }

    private void yig() {
        if (this.cuot.isEmpty()) {
            return;
        }
        float f = Math.max(0.5f, Math.min(1.0f, sfh.aaa(this.ckbo.axkj)));
        int n = Math.round((f - 0.5f) / 0.5f * 32.0f);
        if (n == this.cuou) {
            return;
        }
        this.cuou = n;
        for (int i = 0; i < this.cuot.size(); ++i) {
            ((SFComponentText)this.cuot.get(i)).abw(cuox[n]);
        }
    }

    private int aaf(int n, String string, int n2) {
        kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(10 + this.ckep + this.cupc / 2, n2 + this.cupc / 2), new SFSize(this.cupc, this.cupc), this.ckbo.annr.ckgu);
        kvo2.abw(cket);
        kvo2.bew(true);
        this.aal(kvo2);
        this.ckbr.add(kvo2);
        int n3 = 10 + this.ckep + this.cupc + 6;
        kxa kxa2 = new kxa(this.cupi, cket, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(n3, n2), new SFSize(this.ckel - 10 - n3, this.cupc), kxa2, "");
        sFComponentText.bew(true);
        this.aal(sFComponentText);
        this.ckbr.add(sFComponentText);
        this.ckey.add(new qyz(kvo2, sFComponentText, new SFVector3(0.0f, 0.0f, 0.0f), string + "  -  ", n, false));
        this.bzs(true);
        return n2 + this.cupc;
    }

    private int epx(int n) {
        int n2;
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckbo.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogb == null) {
            return n;
        }
        are[] areArray = sFGuiManagerDarkfall.aogb.vzd();
        if (areArray == null || areArray.length == 0) {
            return n;
        }
        int n3 = 0;
        for (n2 = 0; n2 < areArray.length; ++n2) {
            if (areArray[n2] == null || !this.ckbo.ckpr.erf(areArray[n2].gcr)) continue;
            ++n3;
        }
        n = this.ach(nfb.ckiv.fjh() + "  " + n3 + "/4", n);
        for (n2 = 0; n2 < areArray.length; ++n2) {
            are are2 = areArray[n2];
            if (!this.ckbo.ckpr.erf(are2.gcr)) continue;
            int n4 = n;
            String string = are2.gcw ? String.format("%.0f%%", Float.valueOf(are2.gda)) : "";
            n = this.aaa(new nmc(are2.gcs).fjh(), string, n, this.aqi(3, are2.gcr));
            String string2 = qyy.aaf(are2.gcu);
            if (string2 != null && !this.wby()) {
                n = this.aci(string2, n);
            }
            if (are2.gcz) {
                n = this.aci(qyy.ael(cker, are2.gct != null && are2.gct.trim().length() > 0 ? nfb.ckjg.aad(new nly(are2.gct.trim())).fjh() : nfb.ckjh.fjh()), n);
            }
            if (are2.gdb != null) {
                for (int i = 0; i < are2.gdb.length; ++i) {
                    String string3 = qyy.aaf(are2.gdb[i]);
                    if (string3 == null) continue;
                    n = this.aci(qyy.cqh(string3), n);
                }
            }
            n = this.aaa(are2, n);
            this.ckez.add(new SFRectangle(10, n4, this.ckel - 20, n - n4));
            this.ckfa.add(are2.gcr);
            if (this.arj(3, are2.gcr)) {
                this.ari(n4, n);
            }
            n += this.ckeo;
        }
        return n;
    }

    private static String cqh(String string) {
        if (string == null || string.indexOf("^C") >= 0) {
            return string;
        }
        return cuoa + string;
    }

    private static String aaf(cbk cbk2) {
        if (cbk2 == null || cbk2.fjj()) {
            return null;
        }
        String string = cbk2.fjh();
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        return string;
    }

    private int fpb(int n) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckbo.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return n;
        }
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
        String string = now2 instanceof nrt ? ((nrt)now2).suf() : null;
        int[][] nArray = rnv.cmd(string);
        qyy.aaa(sFGuiManagerDarkfall.aofz.aumo, string, nArray);
        if (nArray.length == 0) {
            return n;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (sFSlayerConfig == null) {
            return n;
        }
        now now3 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cviw.auuh);
        int n2 = now3 instanceof nra ? ((nra)now3).sti() : 0;
        n = this.ach("Slayer Contracts  " + nArray.length + "/" + rnv.aaa(n2, sFSlayerConfig), n);
        boolean bl = false;
        for (int i = 0; i < nArray.length; ++i) {
            rof rof2 = sFSlayerConfig.getTaskById(nArray[i][0]);
            int n3 = rnv.aec(nArray[i]);
            String string2 = (String)(rof2 == null ? "Contract " + nArray[i][0] : sfl.adk(rof2.DisplayName, n3)) + qyy.aaa(sFSlayerConfig, nArray[i]);
            int n4 = nArray[i][1];
            int n5 = nArray[i][2];
            int n6 = Math.max(0, n5 - n4);
            int[] nArray2 = rnv.aed(nArray[i]) ? sFSlayerConfig.getStageThresholds(nArray[i][0], n5) : null;
            int n7 = nArray2 == null ? 0 : SFSlayerConfig.stageAt(nArray2, n6);
            boolean bl2 = nArray2 != null && n4 > 0 && n7 < nArray2.length;
            int n8 = nArray[i][0];
            boolean bl3 = n4 > 0 ? sFSlayerConfig.hasQuarrySpawns(n8) : rof2 != null;
            boolean bl4 = bl3 && n8 == cuob && !bl;
            int n9 = n;
            boolean bl5 = rof2 != null && this.aqi(1, n8);
            cuoc = sfl.aaa(n3, SFColorRGBA.BRIGHT_WHITE);
            n = this.aaa(string2, (String)(n4 <= 0 ? "done" : (bl2 && n7 > 0 && this.wby() ? "Stage " + n7 + " ready" : n6 + "/" + (bl2 ? nArray2[n7] : n5))), bl3, bl4, n8, n, bl5);
            cuoc = SFColorRGBA.BRIGHT_WHITE;
            if (!this.wby()) {
                n = this.aci((String)(n4 <= 0 ? "Hand in at a board or Slayer Master" : (bl2 && n7 > 0 ? "Stage " + n7 + " ready - " + (nArray2[n7] - n6) + " more for stage " + (n7 + 1) : (bl2 ? "Cull " + (nArray2[n7] - n6) + " more for stage 1" : "Cull " + n4 + " more"))), n);
            }
            if (bl4) {
                n = this.fpc(n);
                bl = true;
            }
            if (rof2 == null) continue;
            this.cuol.add(new SFRectangle(10, n9, this.ckel - 20, n - n9));
            this.cuom.add(n8);
            if (!this.arj(1, n8)) continue;
            this.ari(n9, n);
        }
        return n;
    }

    public static String aaa(SFSlayerConfig sFSlayerConfig, int[] nArray) {
        if (sFSlayerConfig == null || nArray == null || nArray.length <= 3 || nArray[3] != 1 || sFSlayerConfig.getAnywherePointsBonus() <= 0.0f) {
            return "";
        }
        return "  (+" + Math.round(sFSlayerConfig.getAnywherePointsBonus() * 100.0f) + "% points)";
    }

    public static int abl(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return 0;
        }
        return cuod == sFGuiManagerDarkfall.aofz.aumo ? cuob : 0;
    }

    private static void aaa(int n, String string, int[][] nArray) {
        if (cuod != n) {
            cuob = 0;
            cuod = n;
        }
        if (string != null) {
            cuob = qyy.aaa(nArray, cuob);
        }
    }

    public static void abm(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return;
        }
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
        String string = now2 instanceof nrt ? ((nrt)now2).suf() : null;
        qyy.aaa(sFGuiManagerDarkfall.aofz.aumo, string, rnv.cmd(string));
    }

    private static int aaa(int[][] nArray, int n) {
        if (n <= 0) {
            return 0;
        }
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i].length <= 1 || nArray[i][0] != n) continue;
            return n;
        }
        return 0;
    }

    private int aaa(String string, String string2, boolean bl, boolean bl2, int n, int n2, boolean bl3) {
        if (!bl) {
            return this.aaa(string, string2, n2, bl3);
        }
        int n3 = this.ckel - 10 - 52 - this.cuoe;
        kxa kxa2 = new kxa(this.cupi, bl3 ? sfh.cveq : cuoc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10, n2), new SFSize(n3 - 10 - 4, this.ckem), kxa2, string);
        this.aal(sFComponentText);
        this.ckbr.add(sFComponentText);
        if (bl3) {
            this.cuot.add(sFComponentText);
        }
        kxa kxa3 = new kxa(this.cupj, bl2 ? cuoi : cuoh, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText2 = new SFComponentText(this.ckbo, null, new SFPoint(n3, n2), new SFSize(this.cuoe, this.ckem), kxa3, bl2 ? cuog : cuof);
        this.aal(sFComponentText2);
        this.ckbr.add(sFComponentText2);
        this.cuoj.add(new SFRectangle(n3, n2, this.cuoe, this.ckem));
        this.cuok.add(n);
        kxa kxa4 = new kxa(this.cupj, sjj.cwbz, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText3 = new SFComponentText(this.ckbo, null, new SFPoint(this.ckel - 10 - this.cunz, n2), new SFSize(this.cunz, this.ckem), kxa4, string2);
        this.aal(sFComponentText3);
        this.ckbr.add(sFComponentText3);
        return n2 + this.ckem;
    }

    private int fpc(int n) {
        String string;
        rva rva2 = this.ckbo.crie;
        String string2 = string = rva2 == null ? null : rva2.xwx();
        if (string == null) {
            return n;
        }
        kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(10 + this.ckep + this.ckev / 2, n + this.ckew / 2), new SFSize(this.ckev, this.ckew), this.ckbo.annr.ckgu);
        kvo2.abw(cket);
        kvo2.bew(true);
        this.aal(kvo2);
        this.ckbr.add(kvo2);
        int n2 = 10 + this.ckep + this.ckev + 4;
        kxa kxa2 = new kxa(this.cupj, cket, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(n2, n), new SFSize(this.ckel - 10 - n2, this.ckew), kxa2, "");
        sFComponentText.bew(true);
        this.aal(sFComponentText);
        this.ckbr.add(sFComponentText);
        this.ckey.add(new qyz(kvo2, sFComponentText, new SFVector3(0.0f, 0.0f, 0.0f), string + "  -  ", 0, true));
        this.bzs(true);
        return n + this.ckew;
    }

    private boolean aaa(qyz qyz2) {
        rva rva2 = this.ckbo.crie;
        boolean bl = rva2 != null && rva2.xwy();
        qyy.aaa(qyz2, bl);
        if (!bl) {
            return false;
        }
        qyz2.ckff.x = rva2.xwz();
        qyz2.ckff.y = rva2.xxa();
        qyz2.ckff.z = rva2.xxb();
        qyy.aaa(qyz2, rva2.xxc());
        return true;
    }

    private boolean aab(qyz qyz2) {
        rva rva2 = this.ckbo.crie;
        boolean bl = rva2 != null && rva2.fmh(qyz2.cupw);
        qyy.aaa(qyz2, bl);
        if (!bl) {
            return false;
        }
        qyz2.ckff.x = rva2.fmi(qyz2.cupw);
        qyz2.ckff.y = rva2.fmj(qyz2.cupw);
        qyz2.ckff.z = rva2.fmk(qyz2.cupw);
        qyy.aaa(qyz2, rva2.fml(qyz2.cupw));
        return true;
    }

    private static void aaa(qyz qyz2, String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string;
        if (string2.equals(qyz2.cupy)) {
            return;
        }
        qyz2.cupy = string2;
        qyz2.csqm = -1;
    }

    private static void aaa(qyz qyz2, boolean bl) {
        if (qyz2.ckfd.ovr() == bl) {
            qyz2.ckfd.bew(!bl);
        }
        if (qyz2.ckfe.ovr() == bl) {
            qyz2.ckfe.bew(!bl);
        }
    }

    void fpd(int n) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckbo.mfz();
        int n2 = sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null ? 0 : sFGuiManagerDarkfall.aofz.aumo;
        cuob = cuob == n && cuod == n2 ? 0 : n;
        cuod = n2;
        if (this.ckbo.crie != null) {
            this.ckbo.crie.fmw(cuob);
        }
        if (this.ckbo.cjxg != null) {
            this.ckbo.cjxg.vxp();
        } else {
            this.vxx();
        }
    }

    private int epy(int n) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckbo.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogo == null) {
            return n;
        }
        Set set2 = sFGuiManagerDarkfall.aogo.ont();
        if (set2 == null || set2.isEmpty()) {
            return n;
        }
        Map map2 = sFGuiManagerDarkfall.aogo.ons();
        ArrayList<cce> arrayList = new ArrayList<cce>();
        for (cce cce2 : set2) {
            cce cce3;
            if (cce2 == null) continue;
            cce cce4 = cce3 = map2 == null ? null : (cce)map2.get(cce2.ID);
            if (cce3 == null) {
                cce3 = cce2;
            }
            if (cce3.fft) continue;
            arrayList.add(cce3);
        }
        if (arrayList.isEmpty()) {
            return n;
        }
        n = this.ach(nfb.ckiw.fjh() + "  " + set2.size() + "/" + sFGuiManagerDarkfall.aogo.wbm(), n);
        for (int i = 0; i < arrayList.size(); ++i) {
            cce cce2;
            cce2 = (cce)arrayList.get(i);
            int n2 = n;
            String string = cce2.ofk > 1 ? cce2.CurrentStage + 1 + "/" + cce2.ofk : "";
            n = this.aaa(cce2.fkl(), string, n, this.aqi(2, cce2.ID));
            String string2 = cce2.fkm();
            if (string2 != null && string2.trim().length() > 0 && !this.wby()) {
                n = this.aci(string2, n);
            }
            n = this.aaa(cce2, n);
            this.ckfb.add(new SFRectangle(10, n2, this.ckel - 20, n - n2));
            this.ckfc.add(cce2.ID);
            if (this.arj(2, cce2.ID)) {
                this.ari(n2, n);
            }
            n += this.ckeo;
        }
        return n;
    }

    private int aaa(cce cce2, int n) {
        if (cce2.ofp == null || cce2.ofq == null || cce2.ofr == null) {
            return n;
        }
        int n2 = Math.min(cce2.ofp.length, Math.min(cce2.ofq.length, cce2.ofr.length));
        for (int i = 0; i < n2; ++i) {
            String string = qyy.fpe(cce2.ofp[i]);
            if (string == null) continue;
            boolean bl = cce2.ofr[i] >= cce2.ofq[i];
            String string2 = cce2.ofr[i] + "/" + cce2.ofq[i];
            String string3 = bl ? qyy.ael(cker, string2 + "  " + string) : qyy.ael(ckeq, string2) + "  " + qyy.ael(ckes, string);
            n = this.aci(string3, n);
        }
        return n;
    }

    private boolean wby() {
        return this.ckbo.cjxj.wbw();
    }

    private static String ael(String string, String string2) {
        return "^C" + string + "^" + string2 + "^N^";
    }

    private static String cfu(String string) {
        int n = string.indexOf(95);
        return n >= 0 && n < string.length() - 1 ? string.substring(n + 1) : string;
    }

    private static String fpe(int n) {
        String string = SFResourceConstants.brt(n);
        if (string != null && string.length() > 0 && !string.startsWith("r_")) {
            return string;
        }
        string = SFGamelogicInfo.sby() == null ? null : SFGamelogicInfo.sby().dww(n);
        return string == null ? null : qyy.cfu(string);
    }

    private int ach(String string, int n) {
        return this.aae(string, n, false);
    }

    private int aae(String string, int n, boolean bl) {
        return this.aaf(string, 0, n, bl);
    }

    private int aaf(String string, int n, int n2, boolean bl) {
        kxa kxa2 = new kxa(this.cupi, bl ? sfh.cveq : sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10 + n, n2), new SFSize(this.ckel - 20 - n, this.ckem + 2), kxa2, string);
        this.aal(sFComponentText);
        this.ckbr.add(sFComponentText);
        if (bl) {
            this.cuot.add(sFComponentText);
        }
        kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(10, n2 += this.ckem + 3), new SFSize(this.ckel - 20, 1), this.ckbo.annr.awhl);
        kvo2.abw(sjj.cwbu);
        this.aal(kvo2);
        this.ckbr.add(kvo2);
        return n2 + 5;
    }

    private int aaa(String string, String string2, int n, boolean bl) {
        kxa kxa2 = new kxa(this.cupi, bl ? sfh.cveq : cuoc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10, n), new SFSize(this.ckel - 20 - this.cunz - 2, this.ckem), kxa2, string);
        this.aal(sFComponentText);
        this.ckbr.add(sFComponentText);
        if (bl) {
            this.cuot.add(sFComponentText);
        }
        if (string2 != null && string2.length() > 0) {
            kxa kxa3 = new kxa(this.cupj, sjj.cwbz, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
            SFComponentText sFComponentText2 = new SFComponentText(this.ckbo, null, new SFPoint(this.ckel - 10 - this.cunz, n), new SFSize(this.cunz, this.ckem), kxa3, string2);
            this.aal(sFComponentText2);
            this.ckbr.add(sFComponentText2);
        }
        return n + this.ckem;
    }

    private int aaa(String string, SFColorRGBA sFColorRGBA, int n, int n2) {
        int n3 = this.ckel - 20 - n;
        hkc hkc2 = new hkc(this.ckbo.anur.anyk, "", this.cupj, sFColorRGBA, false, 0L);
        hkc2.aah(string, n3, n3 / 2);
        icc icc2 = new icc(this.ckbo, null, new SFPoint(10 + n, n2), SFSize.btwg, hkc2, true);
        this.aal(icc2);
        this.ckbr.add(icc2);
        int n4 = hkc2.lzt();
        icc2.aaj(10 + n, n2, n3, n4);
        return n2 + n4 + 1;
    }

    private int aci(String string, int n) {
        return this.aaa(string, sjj.cwcc, this.ckep, n);
    }

    private int aaa(are are2, int n) {
        boolean bl = are2.aah != null && are2.aah.trim().length() > 0;
        huc huc2 = qyy.aab(this.ckbo.mfz(), are2);
        if (huc2 == null) {
            if (!bl || this.cqi(are2.aah)) {
                return n;
            }
            return this.aaa(nfb.ckiy.aad(new nly(are2.aah)).fjh(), cket, this.ckep, n);
        }
        kvo kvo2 = new kvo((kbr)this.ckbo, null, new SFPoint(10 + this.ckep + this.ckev / 2, n + this.ckew / 2), new SFSize(this.ckev, this.ckew), this.ckbo.annr.ckgu);
        kvo2.abw(cket);
        this.aal(kvo2);
        this.ckbr.add(kvo2);
        int n2 = 10 + this.ckep + this.ckev + 4;
        kxa kxa2 = new kxa(this.cupj, cket, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(n2, n), new SFSize(this.ckel - 10 - n2, this.ckew), kxa2, "");
        this.aal(sFComponentText);
        this.ckbr.add(sFComponentText);
        String string = qyy.aaa(huc2, are2);
        Object object = string.length() == 0 ? "" : string + "  -  ";
        this.ckey.add(new qyz(kvo2, sFComponentText, huc2.getWorldPosition(), (String)object));
        this.bzs(true);
        return n + this.ckew;
    }

    private static String aaa(huc huc2, are are2) {
        String string;
        String string2;
        String string3 = string2 = huc2.mnl() == null ? null : huc2.mnl().fjh();
        if (are2.gcz && are2.gct != null && are2.gct.trim().length() > 0) {
            string2 = are2.gct;
        }
        if (!are2.gcz && (string = qyy.aae(are2)) != null) {
            return string;
        }
        if (string2 == null || string2.trim().length() == 0) {
            return "";
        }
        return qyy.eqa(huc2.aonn.Type).aad(new nly(string2.trim())).fjh();
    }

    private static String aae(are are2) {
        if (are2.gcu == null || !(are2.gcu.fjk() instanceof nmc)) {
            return null;
        }
        String string = ((nmc)are2.gcu.fjk()).ysb();
        if (string == null || !string.startsWith(cupk)) {
            return null;
        }
        String string2 = ntu.bus(cupl + string.substring(cupk.length()));
        return string2 == null || string2.trim().length() == 0 ? null : string2.trim();
    }

    private static huc aab(SFGuiManagerDarkfall sFGuiManagerDarkfall, are are2) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogj == null || sFGuiManagerDarkfall.aofz == null) {
            return null;
        }
        String string = qyy.aac(are2);
        if (string.length() == 0 && are2.gcr == -1) {
            return null;
        }
        SFVector3 sFVector3 = sFGuiManagerDarkfall.aofz.obb();
        huc huc2 = null;
        float f = 0.0f;
        for (huc huc3 : sFGuiManagerDarkfall.aogj.olo()) {
            float f2;
            String string2;
            Object object;
            if (huc3 == null || huc3.aonn == null || !huc3.aonn.aab(hry.aocz) || huc3.aonn.Type == SFResourceConstants.cebo || qyy.epz(huc3.aonn.Type) != are2.gcz || (huc3.aigi == 0 || are2.gcr == -1 ? (object = huc3.mnl()) == null || (string2 = ((nlg)object).fjh()) == null || (string2 = string2.trim().toLowerCase()).length() < 3 || !qyy.aem(string2, string) : huc3.aigi != are2.gcr)) continue;
            object = huc3.getWorldPosition();
            if (object == null || !qyy.aad((SFVector3)object, are2.aah)) continue;
            float f3 = f2 = sFVector3 == null ? 0.0f : sFVector3.distanceLength((SFVector3)object);
            if (huc2 != null && !(f2 < f)) continue;
            huc2 = huc3;
            f = f2;
        }
        return huc2;
    }

    private static boolean epz(int n) {
        return n == SFResourceConstants.uqj || n == SFResourceConstants.cebp;
    }

    private static nhl eqa(int n) {
        if (n == SFResourceConstants.uqi) {
            return nfb.ckiz;
        }
        if (n == SFResourceConstants.uqk) {
            return nfb.ckja;
        }
        if (n == SFResourceConstants.uqg) {
            return nfb.ckjb;
        }
        if (n == SFResourceConstants.uqh) {
            return nfb.ckjc;
        }
        if (n == SFResourceConstants.uql) {
            return nfb.ckjd;
        }
        if (n == SFResourceConstants.uqm) {
            return nfb.ckje;
        }
        if (n == SFResourceConstants.uqj || n == SFResourceConstants.cebp) {
            return nfb.ckjf;
        }
        return nfb.ckiy;
    }

    private static boolean aad(SFVector3 sFVector3, String string) {
        SFVector3 sFVector32 = qyy.cfv(string);
        if (sFVector32 == null) {
            return true;
        }
        return sFVector32.distanceLength(sFVector3) <= 4096.0f;
    }

    private boolean cqi(String string) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckbo.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return false;
        }
        SFVector3 sFVector3 = sFGuiManagerDarkfall.aofz.obb();
        if (sFVector3 == null) {
            return false;
        }
        String string2 = SFGamelogicInfo.ajs(sFVector3);
        return string2 != null && string2.trim().length() > 0 && string2.trim().equalsIgnoreCase(string.trim());
    }

    private static SFVector3 cfv(String string) {
        Object object;
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        String string2 = string.trim();
        if (string2.matches("[A-Za-z]{1,2}[0-9]+") && (object = SFDarkfallConfig.bqr(string2)) != null) {
            return object;
        }
        object = SFGamelogicInfo.sdw();
        if (object == null) {
            return null;
        }
        if (string2.equalsIgnoreCase((String)object.get("ff32"))) {
            return SFDarkfallConfig.bqr("ff32");
        }
        for (Map.Entry entry : object.entrySet()) {
            if (!string2.equalsIgnoreCase((String)entry.getValue())) continue;
            return SFDarkfallConfig.bqr((String)entry.getKey());
        }
        return null;
    }

    private static boolean aem(String string, String string2) {
        if (string2.indexOf(string) >= 0) {
            return true;
        }
        String[] stringArray = string.split("[^a-z0-9]+");
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].length() < 4) continue;
            ++n;
            if (!qyy.aen(string2, stringArray[i])) continue;
            ++n2;
        }
        return n > 0 && n2 * 2 >= n;
    }

    private static boolean aen(String string, String string2) {
        int n = 0;
        int n2;
        while ((n2 = string.indexOf(string2, n)) >= 0) {
            boolean bl;
            boolean bl2 = n2 == 0 || !Character.isLetterOrDigit(string.charAt(n2 - 1));
            int n3 = n2 + string2.length();
            boolean bl3 = bl = n3 >= string.length() || !Character.isLetterOrDigit(string.charAt(n3));
            if (bl2 && bl) {
                return true;
            }
            n = n2 + 1;
        }
        return false;
    }

    private static String aac(are are2) {
        StringBuilder stringBuilder = new StringBuilder();
        qyy.aac(stringBuilder, qyy.aaf(are2.gcu));
        if (are2.gdb != null) {
            for (int i = 0; i < are2.gdb.length; ++i) {
                qyy.aac(stringBuilder, qyy.aaf(are2.gdb[i]));
            }
        }
        qyy.aac(stringBuilder, are2.gct);
        if (are2.gcs != null) {
            qyy.aac(stringBuilder, new nmc(are2.gcs).fjh());
        }
        return stringBuilder.toString();
    }

    private static void aac(StringBuilder stringBuilder, String string) {
        if (string == null) {
            return;
        }
        stringBuilder.append(qyy.cfw(string).toLowerCase()).append(' ');
    }

    private static String cfw(String string) {
        if (string.indexOf(94) < 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        int n = 0;
        while (n < string.length()) {
            char c = string.charAt(n);
            if (c != '^') {
                stringBuilder.append(c);
                ++n;
                continue;
            }
            int n2 = string.indexOf(94, n + 1);
            if (n2 < 0) {
                stringBuilder.append(string.substring(n));
                break;
            }
            n = n2 + 1;
        }
        return stringBuilder.toString();
    }

    public void vyx() {
        this.bzs(false);
    }

    private void bzs(boolean bl) {
        boolean bl2;
        if (this.ckey.isEmpty()) {
            return;
        }
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ckbo.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return;
        }
        SFVector3 sFVector3 = SFManagerForCharacter.cbw();
        float f = rvk.abh(sFGuiManagerDarkfall);
        if (sFVector3 == null || Float.isNaN(f)) {
            return;
        }
        double d = this.ckbo.axkj.ryj();
        boolean bl3 = bl2 = bl || d >= this.csdr;
        if (!bl2 && f == this.csqo && sFVector3.x == this.cnun && sFVector3.z == this.cnuo) {
            return;
        }
        if (bl2) {
            this.csdr = d + 1.0;
        }
        this.csqo = f;
        this.cnun = sFVector3.x;
        this.cnuo = sFVector3.z;
        for (int i = 0; i < this.ckey.size(); ++i) {
            qyz qyz2 = (qyz)this.ckey.get(i);
            if (qyz2.cupw != 0 && (!bl2 ? qyz2.ckfd.ovr() : !this.aab(qyz2)) || qyz2.cupx && (bl2 ? !this.aaa(qyz2) : qyz2.ckfd.ovr())) continue;
            float f2 = qyz2.ckff.x - sFVector3.x;
            float f3 = qyz2.ckff.z - sFVector3.z;
            qyz2.ckfd.ats(rvk.abu(f2, f3, f));
            int n = (int)sFVector3.distanceLength(qyz2.ckff);
            if (n == qyz2.csqm) continue;
            qyz2.csqm = n;
            qyz2.ckfe.bdx((qyz2.cupy.length() == 0 ? qyz2.ckfg : qyz2.cupy) + n + " m");
        }
    }

    private int eqb(int n) {
        kxa kxa2 = new kxa(this.cupi, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        SFComponentText sFComponentText = new SFComponentText(this.ckbo, null, new SFPoint(10, n), new SFSize(this.ckel - 20, 20), kxa2, nfb.ckix.fjh());
        this.aal(sFComponentText);
        this.ckbr.add(sFComponentText);
        return n + 24;
    }

    @Override
    public void lyq() {
        if (this.ydp()) {
            return;
        }
        SFPoint sFPoint = this.ovk();
        int n = qyy.aaa(this.cuoq, sFPoint);
        if (n >= 0 && this.ckbo.crie != null) {
            if (!this.ckbo.paf()) {
                this.ckbo.crie.fms((Integer)this.cuor.get(n));
            }
            return;
        }
        int n2 = qyy.aaa(this.cuoj, sFPoint);
        if (n2 >= 0) {
            this.fpd((Integer)this.cuok.get(n2));
            return;
        }
        if (this.ckbo.paf() && this.acw(sFPoint) != null) {
            return;
        }
        int n3 = qyy.aaa(this.cuol, sFPoint);
        if (n3 >= 0) {
            this.aqk(1, (Integer)this.cuom.get(n3));
            return;
        }
        int n4 = qyy.aaa(this.ckez, sFPoint);
        if (n4 >= 0) {
            this.aqk(3, (Integer)this.ckfa.get(n4));
            return;
        }
        int n5 = qyy.aaa(this.ckfb, sFPoint);
        if (n5 >= 0) {
            this.aqk(2, (Integer)this.ckfc.get(n5));
            return;
        }
        super.lyq();
    }

    @Override
    public void lzj() {
        SFPoint sFPoint = this.ovk();
        ndk ndk2 = null;
        String string = nfb.ckir.fjh();
        int n = qyy.aaa(this.cuoq, sFPoint);
        int n2 = qyy.aaa(this.cuol, sFPoint);
        int n3 = qyy.aaa(this.ckez, sFPoint);
        int n4 = qyy.aaa(this.ckfb, sFPoint);
        if (n >= 0 && this.ckbo.crie != null) {
            ndk2 = this.fpf((Integer)this.cuor.get(n));
        } else if (n2 >= 0 && this.cuok.contains(this.cuom.get(n2))) {
            boolean bl;
            int n5 = (Integer)this.cuom.get(n2);
            boolean bl2 = bl = n5 == qyy.abl(this.ckbo.mfz());
            if (!bl) {
                string = nfb.ckiq.fjh();
            }
            ndk2 = new sdb(this, n5, bl);
        } else if (n3 >= 0) {
            int n6 = (Integer)this.ckfa.get(n3);
            ndk2 = new sdc(this, n6);
        } else if (n4 >= 0) {
            int n7 = (Integer)this.ckfc.get(n4);
            ndk2 = new sdd(this, n7);
        }
        if (ndk2 == null) {
            super.lzj();
            return;
        }
        this.ckbo.aaa(new String[]{string}, new ndk[]{ndk2});
    }

    private ndk fpf(int n) {
        return new sde(this, n);
    }

    private void aqk(int n, int n2) {
        if (this.ckbo.crie != null) {
            this.ckbo.crie.aqk(n, n2);
        } else if (n == 3) {
            qyy.aae(this.ckbo, n2);
        } else if (n == 2) {
            qyy.aad(this.ckbo, n2);
        }
    }

    private SFRectangle acw(SFPoint sFPoint) {
        int n = qyy.aaa(this.cuoq, sFPoint);
        if (n >= 0) {
            return (SFRectangle)this.cuoq.get(n);
        }
        n = qyy.aaa(this.cuol, sFPoint);
        if (n >= 0) {
            return (SFRectangle)this.cuol.get(n);
        }
        n = qyy.aaa(this.ckez, sFPoint);
        if (n >= 0) {
            return (SFRectangle)this.ckez.get(n);
        }
        n = qyy.aaa(this.ckfb, sFPoint);
        return n >= 0 ? (SFRectangle)this.ckfb.get(n) : null;
    }

    @Override
    public void lxy() {
        super.lxy();
        this.aaw(this.acw(this.ovk()));
    }

    @Override
    public void muh() {
        this.aaw(null);
        super.muh();
    }

    @Override
    public SFCursor mpq() {
        SFPoint sFPoint = this.ovk();
        if (this.acw(sFPoint) != null || qyy.aaa(this.cuoj, sFPoint) >= 0) {
            return this.ckbo.axkp;
        }
        return super.mpq();
    }

    private void aaw(SFRectangle sFRectangle) {
        int n;
        int n2;
        int n3;
        if (sFRectangle == this.cuop || this.cuoo == null || this.cuoo.ovj() == null) {
            return;
        }
        this.cuop = sFRectangle;
        if (sFRectangle == null) {
            this.cuoo.bew(true);
            return;
        }
        this.cuoo.aaj(sFRectangle.X - 4, sFRectangle.Y - 1, sFRectangle.W + 8, sFRectangle.H + 2);
        this.cuoo.bew(false);
        int n4 = this.cuoq.indexOf(sFRectangle);
        if (n4 >= 0 && this.ckbo.crie != null && this.ckbo.mgd()) {
            this.ckbo.crie.fmt((Integer)this.cuor.get(n4));
        }
        if ((n3 = this.cuol.indexOf(sFRectangle)) >= 0 && this.ckbo.crie != null && this.ckbo.mgd()) {
            this.ckbo.crie.aqj(1, (Integer)this.cuom.get(n3));
        }
        if ((n2 = this.ckez.indexOf(sFRectangle)) >= 0 && this.ckbo.crie != null && this.ckbo.mgd()) {
            this.ckbo.crie.aqj(3, (Integer)this.ckfa.get(n2));
        }
        if ((n = this.ckfb.indexOf(sFRectangle)) >= 0 && this.ckbo.crie != null && this.ckbo.mgd()) {
            this.ckbo.crie.aqj(2, (Integer)this.ckfc.get(n));
        }
    }

    private static int aaa(List list, SFPoint sFPoint) {
        for (int i = 0; i < list.size(); ++i) {
            SFRectangle sFRectangle = (SFRectangle)list.get(i);
            if (sFPoint.X < sFRectangle.X || sFPoint.X >= sFRectangle.X + sFRectangle.W || sFPoint.Y < sFRectangle.Y || sFPoint.Y >= sFRectangle.Y + sFRectangle.H) continue;
            return i;
        }
        return -1;
    }

    public static void aad(SFGuiDarkfall sFGuiDarkfall, int n) {
        if (sFGuiDarkfall.antu == null) {
            return;
        }
        sFGuiDarkfall.antu.ddr(n);
    }

    public static void aae(SFGuiDarkfall sFGuiDarkfall, int n) {
        kgi.aah(sFGuiDarkfall, n);
    }

    public static rux aab(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        int n2;
        cce cce2 = qyy.aaf(sFGuiManagerDarkfall, n);
        if (cce2 == null) {
            return null;
        }
        int[] nArray = cce2.ofp == null ? new int[]{} : cce2.ofp;
        boolean[] blArray = new boolean[nArray.length];
        for (n2 = 0; n2 < nArray.length; ++n2) {
            blArray[n2] = rvk.buk(nArray[n2]);
        }
        n2 = ruw.aaa(cce2.ofr, cce2.ofq, blArray);
        String string = n2 < 0 ? null : nfb.cydr.aad(new nly(qyy.fpg(nArray[n2]))).fjh();
        int n3 = ruw.aag(cce2.ofr, cce2.ofq);
        int n4 = ruw.aah(cce2.ofr, cce2.ofq);
        if (n4 == 0 && cce2.ofk > 1) {
            n3 = cce2.CurrentStage + 1;
            n4 = cce2.ofk;
        }
        return new rux(2, n, nfb.cydp.fjh(), cce2.fkl(), ruw.adg(cce2.fkm(), 110), "gui/icons/quest_icon_task.dds", 1, n2 < 0 ? 0 : nArray[n2], string, n3, n4, false, nfb.ciwp.fjh());
    }

    public static rux aaf(SFGuiDarkfall sFGuiDarkfall, int n) {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = sFGuiDarkfall.mfz();
        are are2 = qyy.aae(sFGuiManagerDarkfall, n);
        if (are2 == null || sFGuiDarkfall.ckpr == null || !sFGuiDarkfall.ckpr.erf(n)) {
            return null;
        }
        String string = are2.gcz ? qyy.ael(cker, qyy.aaf(are2)) : qyy.aaf(are2.gcu);
        huc huc2 = qyy.aab(sFGuiManagerDarkfall, are2);
        String string2 = huc2 == null ? null : qyy.aaa(huc2, are2);
        return new rux(3, n, nfb.cydq.fjh(), new nmc(are2.gcs).fjh(), ruw.adg(string, 110), "gui/icons/quest_icon_quests.dds", 2, n, string2, Math.round(are2.gda), 0, are2.gcw, nfb.bqtb.fjh());
    }

    public static void aaa(SFGuiDarkfall sFGuiDarkfall, SFGuiManagerDarkfall sFGuiManagerDarkfall, Map map2) {
        Object object;
        Object object2;
        if (sFGuiManagerDarkfall == null) {
            return;
        }
        if (sFGuiManagerDarkfall.aogb != null && sFGuiDarkfall.ckpr != null) {
            object2 = sFGuiManagerDarkfall.aogb.vzd();
            for (int i = 0; object2 != null && i < ((are[])object2).length; ++i) {
                object = object2[i];
                if (object == null || ((are)object).gcv < 0 || !sFGuiDarkfall.ckpr.erf(((are)object).gcr)) continue;
                map2.put(ruw.aqf(3, ((are)object).gcr), ((are)object).gcv + (((are)object).gcz ? "|ready" : "|work"));
            }
        }
        if (sFGuiManagerDarkfall.aogo != null && sFGuiManagerDarkfall.aogo.ont() != null) {
            object2 = sFGuiManagerDarkfall.aogo.ont().iterator();
            while (object2.hasNext()) {
                cce cce2 = (cce)object2.next();
                object = cce2 == null ? null : qyy.aaf(sFGuiManagerDarkfall, cce2.ID);
                if (object == null) continue;
                map2.put(ruw.aqf(2, ((cce)object).ID), String.valueOf(((cce)object).CurrentStage));
            }
        }
        if ((object2 = SFGamelogicInfo.yrl()) != null && sFGuiManagerDarkfall.aofz != null && sFGuiManagerDarkfall.aofz.auoo != null) {
            now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
            object = rnv.cmd(now2 instanceof nrt ? ((nrt)now2).suf() : null);
            for (int i = 0; i < ((Object)object).length; ++i) {
                if (((Object)object[i]).length <= 2 || ((SFSlayerConfig)object2).getTaskById((int)object[i][0]) == null) continue;
                map2.put(ruw.aqf(1, (int)object[i][0]), object[i][1] <= 0 ? "done" : "hunt");
            }
        }
    }

    public static SFVector3 aac(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        are are2 = qyy.aae(sFGuiManagerDarkfall, n);
        huc huc2 = are2 == null ? null : qyy.aab(sFGuiManagerDarkfall, are2);
        return huc2 == null ? null : huc2.getWorldPosition();
    }

    public static huc aad(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        are are2 = qyy.aae(sFGuiManagerDarkfall, n);
        return are2 == null ? null : qyy.aab(sFGuiManagerDarkfall, are2);
    }

    private static are aae(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogb == null) {
            return null;
        }
        are[] areArray = sFGuiManagerDarkfall.aogb.vzd();
        for (int i = 0; areArray != null && i < areArray.length; ++i) {
            if (areArray[i] == null || areArray[i].gcr != n) continue;
            return areArray[i];
        }
        return null;
    }

    private static cce aaf(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        cce cce22;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogo == null) {
            return null;
        }
        Set set2 = sFGuiManagerDarkfall.aogo.ont();
        cce cce3 = null;
        if (set2 != null) {
            for (cce cce22 : set2) {
                if (cce22 == null || cce22.ID != n) continue;
                cce3 = cce22;
            }
        }
        if (cce3 == null) {
            return null;
        }
        Map map2 = sFGuiManagerDarkfall.aogo.ons();
        cce cce4 = cce22 = map2 == null ? null : (cce)map2.get(n);
        if (cce22 == null) {
            cce22 = cce3;
        }
        return cce22.fft ? null : cce22;
    }

    private static String fpg(int n) {
        String string = qyy.fpe(n);
        return string == null ? "" : string;
    }

    private static String aaf(are are2) {
        return are2.gct != null && are2.gct.trim().length() > 0 ? nfb.ckjg.aad(new nly(are2.gct.trim())).fjh() : nfb.ckjh.fjh();
    }
}

