// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sbc
extends kuh {
    static final int ctwx = 16;
    static final int ctwy = 22;
    static final int ctwz = 1080;
    static final int ctxa = 6;
    static final int ctxb = 32;
    static final int ctxc = 48;
    static final int ctxd = 64;
    static final int ctxe = 72;
    static final int ctxf = 1036;
    static final int ctxg = 44;
    static final int ctxh = 32;
    static final int ctxi = 88;
    static final int ctxj = 250;
    static final int ctxk = 52;
    static final int ctxl = 6;
    static final int ctxm = 346;
    static final int ctxn = 112;
    static final int ctxo = 470;
    static final int ctxp = 112;
    static final int ctxq = 118;
    static final int ctxr = 3;
    static final int ctxs = 486;
    static final int ctxt = 32;
    static final int ctxu = 526;
    static final double ctxv = 1.25;
    static final double ctxw = 4.0;
    private static final int ctxx = -2;
    private static final int ctxy = -1;
    static final SFColorRGBA ctxz = sjj.cwbw;
    static final SFColorRGBA ctya = new SFColorRGBA(new Color(92, 76, 44));
    private static final SFSize ctyb = new SFSize(32, 32);
    private static final SFSize ctyc = new SFSize(64, 64);
    private final SFComponentText ctyd;
    private final SFComponentText ctye;
    private final sbg[] ctyf = new sbg[6];
    int crlm = 0;
    int aamw = 0;
    boolean cfak = false;
    private final sbi ctyg = new sbi(48, 1.25);
    private final int[][] ctyh = new int[8][6];
    private final double[][] ctyi = new double[8][6];
    private final now ctyj;
    private final nkq ctyk;
    private final ndk ctyl = new sbd(this);
    private final ndk ctym = new sbe(this);

    public sbc(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, sFSize, laz.bbdj);
        int n;
        for (int i = 0; i < this.ctyh.length; ++i) {
            for (n = 0; n < this.ctyh[i].length; ++n) {
                this.ctyh[i][n] = -2;
            }
        }
        SFManagerForCharacter sFManagerForCharacter = sFGuiDarkfall.mfz().aofz;
        this.ctyj = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.cvio.auuh);
        this.ctyk = new nkq(sFGuiDarkfall.axkk, false);
        this.ctyd = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(22, 6), new SFSize(1036, 32), sFGuiDarkfall.awwf, hhp.akxx.ayf("mastery_rank_tab_intro"));
        this.aal(this.ctyd);
        for (n = 0; n < this.ctyf.length; ++n) {
            this.ctyf[n] = new sbg(this, sFGuiDarkfall, n, 48 + n * 72);
        }
        this.ctye = new SFComponentText((kbr)((Object)sFGuiDarkfall), null, new SFPoint(22, 486), new SFSize(1036, 32), sFGuiDarkfall.awwf, "");
        this.aal(this.ctye);
    }

    public void aap(int n, int n2, boolean bl) {
        this.crlm = n;
        this.aamw = n2;
        this.cfak = bl;
        this.ygt();
    }

    void arb(int n, int n2) {
        int n3;
        if (!this.cfak || !qsz.elf((int)this.crlm)) {
            return;
        }
        int n4 = qsz.abu((int)this.crlm, (int)n, (int)this.aamw);
        if (n4 == -1) {
            return;
        }
        int n5 = n3 = n2 == -1 ? n4 : n2;
        if (!sbh.aab((int)this.crlm, (int)n, (int)n3, (int)this.aamw, (boolean)this.cfak)) {
            return;
        }
        int n6 = sbh.ard((int)n3, (int)n4);
        String string = this.cpy(this.ygs());
        if (qsz.aaw((String)string, (int)this.crlm, (int)n) == n6) {
            return;
        }
        this.ctyg.acn(this.crlm, n, n3);
        this.ygq();
        this.ygt();
    }

    void ygq() {
        int n;
        double d = this.axfv.axkk.btzc.ryj();
        for (n = 0; n < this.ctyh.length; ++n) {
            for (int i = 0; i < this.ctyh[n].length; ++i) {
                if (this.ctyh[n][i] == -2 || !(d - this.ctyi[n][i] >= 4.0)) continue;
                this.ctyh[n][i] = -2;
            }
        }
        n = this.ctyg.aoo(d);
        if (n >= 0) {
            this.aaq(n, d);
        }
        double d2 = this.ctyg.aop(d);
        for (int i = 0; i < this.ctyh.length; ++i) {
            for (int j = 0; j < this.ctyh[i].length; ++j) {
                if (this.ctyh[i][j] == -2) continue;
                double d3 = this.ctyi[i][j] + 4.0 - d;
                d2 = d2 < 0.0 ? d3 : Math.min(d2, d3);
            }
        }
        if (d2 < 0.0) {
            if (this.ctyk.sla()) {
                this.ctyk.slc();
            }
            return;
        }
        this.ctyk.aix(Math.max(0.05, d2));
    }

    private void aaq(int n, double d) {
        int n2 = qsz.fbc((int)n);
        int n3 = qsz.fbd((int)n);
        int n4 = qsz.fbe((int)n);
        this.lyu().aad("mastery_rank " + n2 + " " + n3 + " " + n4, null, "");
        int n5 = n2 == this.crlm ? qsz.abu((int)n2, (int)n3, (int)this.aamw) : n4;
        this.ctyh[n2][n3] = sbh.ard((int)n4, (int)n5);
        this.ctyi[n2][n3] = d;
    }

    void ygr() {
        int n;
        int n2;
        String string = this.ygs();
        double d = Double.NEGATIVE_INFINITY;
        for (n2 = 1; n2 < this.ctyh.length; ++n2) {
            for (n = 0; n < this.ctyh[n2].length; ++n) {
                if (this.ctyh[n2][n] == -2 || qsz.aaw((String)string, (int)n2, (int)n) != this.ctyh[n2][n]) continue;
                d = Math.max(d, this.ctyi[n2][n]);
            }
        }
        for (n2 = 1; n2 < this.ctyh.length; ++n2) {
            for (n = 0; n < this.ctyh[n2].length; ++n) {
                if (this.ctyh[n2][n] == -2 || !(this.ctyi[n2][n] <= d)) continue;
                this.ctyh[n2][n] = -2;
            }
        }
    }

    private String ygs() {
        return this.lyu().aofz.ylj();
    }

    private String cpy(String string) {
        String string2 = string;
        if (!qsz.elf((int)this.crlm)) {
            return string2;
        }
        for (int i = 0; i < 6; ++i) {
            int n;
            int n2 = this.ctyg.are(this.crlm, i);
            int n3 = n = n2 != -2 ? sbh.ard((int)n2, (int)qsz.abu((int)this.crlm, (int)i, (int)this.aamw)) : this.ctyh[this.crlm][i];
            if (n == -2) continue;
            string2 = qsz.aad((String)string2, (int)this.crlm, (int)i, (int)n);
        }
        return string2;
    }

    void ygt() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        boolean bl = sFPveMasteryConfig != null && qsz.elf((int)this.crlm);
        String string = bl ? this.cpy(this.ygs()) : "";
        for (int i = 0; i < this.ctyf.length; ++i) {
            boolean bl2 = bl && (i != 5 || qsz.elt((int)this.crlm));
            this.ctyf[i].bzh(bl2);
            if (!bl2) continue;
            this.ctyf[i].aac(sFPveMasteryConfig, string);
        }
        if (!bl) {
            this.ctye.bdx("");
        } else if (!this.cfak) {
            this.ctye.bdx(hhp.akxx.aaa("mastery_rank_tab_not_learned", new String[]{qto.eni(this.crlm)}));
        } else if (this.ctyg.size() > 0) {
            this.ctye.bdx(hhp.akxx.aaa("mastery_rank_tab_queued", new String[]{String.valueOf(this.ctyg.size())}));
        } else {
            this.ctye.bdx(hhp.akxx.ayf("mastery_rank_tab_hint"));
        }
    }

    static String arc(int n, int n2) {
        if (n == 5) {
            return hhp.akxx.aaa("mastery_rank_tab_tier", new String[]{String.valueOf(n2 + 1)});
        }
        if (n2 <= 0) {
            return hhp.akxx.ayf("mastery_rank_tab_rank_base");
        }
        return hhp.akxx.aaa("mastery_rank_tab_rank", new String[]{String.valueOf(n2)});
    }

    static String aad(SFPveMasteryConfig sFPveMasteryConfig, int n, int n2) {
        int n3 = sbh.aaa((int)sFPveMasteryConfig.getAuraEssenceCost(), (int[])sFPveMasteryConfig.getAuraRankCostPercent(), (int)sFPveMasteryConfig.getCapstoneEssenceCost(), (int[])sFPveMasteryConfig.getCapstoneRankCostPercent(), (int)n, (int)n2);
        if (n3 < 0) {
            return "";
        }
        if (n3 == 0) {
            return hhp.akxx.ayf("mastery_rank_tab_cost_free");
        }
        if (n == 5) {
            return hhp.akxx.aaa("mastery_rank_tab_cost_hour", new String[]{String.valueOf(n3)});
        }
        return hhp.akxx.aaa("mastery_rank_tab_cost_use", new String[]{String.valueOf(n3)});
    }

    static SFSize cek(String string) {
        return string != null && string.startsWith("gui//resources//") ? ctyc : ctyb;
    }

    public void cnd() {
        super.cnd();
        this.bal(true);
        this.ygt();
    }

    public void cne() {
        this.bal(false);
        if (this.ctyk.sla()) {
            this.ctyk.slc();
        }
        super.cne();
    }

    private void bal(boolean bl) {
        if (this.ctyj != null) {
            this.ctyj.sqw().aaa(bl, (ndm)this.ctyl);
        }
        this.ctyk.slb().aaa(bl, (ndm)this.ctym);
    }

    private SFGuiManagerDarkfall lyu() {
        return ((SFGuiDarkfall)((Object)this.axfv)).mfz();
    }
}

