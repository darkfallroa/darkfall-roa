// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sbn
extends kgd {
    private static final int ctzz = 16;
    private static final int cuaa = 8;
    private static final int cuab = 26;
    private static final int cuac = 36;
    private static final int cuad = 48;
    private static final int cuae = 88;
    private static final int cuaf = 96;
    private static final int cuag = 40;
    private static final int cuah = 68;
    private static final int cuai = 18;
    private static final int cuaj = 120;
    private static final int cuak = 10;
    private static final int cual = 110;
    private static final int cuam = 144;
    private static final int cuan = 152;
    private static final int cuao = 4;
    private static final int cuap = 8;
    private static final int cuaq = 104;
    private static final int cuar = 3;
    private static final int cuas = 8;
    private static final int cuat = 30;
    private static final int cuau = 46;
    private static final int cuav = 64;
    private static final int cuaw = 84;
    private static final int cuax = 16;
    private static final int cuay = 16;
    private static final int cuaz = 16;
    private static final int cuba = 4;
    private static final int cubb = 264;
    private static final int cubc = 272;
    private static final int cubd = 296;
    private static final int cube = 318;
    private static final int cubf = 350;
    private static final int cubg = 44;
    private static final int cubh = 120;
    private static final int cubi = 28;
    private static final int cubj = 424;
    private static final int cubk = 446;
    private static final int cubl = 0;
    private static final int cubm = 1;
    private static final int cubn = 2;
    private static final int cubo = 3;
    private static final String[] cubp = new String[]{"Mastery Orb", "Ancient Orb", "Essence"};
    private static final int[] cubq = new int[]{SFResourceConstants.conk, SFResourceConstants.conl, SFResourceConstants.cifv};
    private static final String[] cubr = new String[]{"mastery_trials_cost_mastery_orb", "mastery_trials_cost_ancient_orb", "mastery_trials_cost_souls"};
    private static final nkh cubs = new nkh(20, 20, "gui/locked_recipe.dds", true, true);
    private static final nkh cubt = new nkh(16, 16, "gui/button/checkbox/checked.dds", true, true);
    private static final int cubu = 40;
    private static final int cubv = 0;
    private static final int cubw = 1;
    private static final int cubx = 2;
    private static final int cuby = 3;
    private static final int cubz = 4;
    private static final int cuca = 5;
    private static final String[] cucb = new String[]{null, "mastery_trials_state_passed", "mastery_trials_state_ready", "mastery_trials_state_accepted", "mastery_trials_state_next", "mastery_trials_state_locked"};
    private static final SFColorRGBA cucc = new SFColorRGBA(0.08f, 0.07f, 0.05f, 1.0f);
    private static final SFColorRGBA cucd = new SFColorRGBA(0.13f, 0.11f, 0.07f, 1.0f);
    private static final SFColorRGBA cuce = new SFColorRGBA(0.3f, 0.22f, 0.12f, 1.0f);
    private static final SFColorRGBA cucf = new SFColorRGBA(0.85f, 0.72f, 0.35f, 1.0f);
    private static final SFColorRGBA cucg = sjj.cwcc;
    private static final SFColorRGBA cuch = new SFColorRGBA(0.55f, 0.78f, 0.55f, 1.0f);
    private static final SFColorRGBA cuci = sjj.cwcf;
    private static final SFColorRGBA cucj = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private static final SFColorRGBA cuck = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.45f);
    private static final SFColorRGBA[] cucl = new SFColorRGBA[]{cuce, cuch, cucf, cucf, cucf, cuce};
    private final SFGuiDarkfall cucm;
    private final int cucn;
    private final int cuco;
    private final kwy cucp;
    private final kwy cucq;
    private final kwy cucr;
    private final kwy cucs;
    private final kwy[] cuct = new kwy[cucb.length];
    private final kvo cucu;
    private final SFComponentText cucv;
    private final iuk cucw;
    private final SFComponentText aysp;
    private final kvo cucx;
    private final SFComponentText cucy;
    private final kvo[] cucz = new kvo[4];
    private final kvo[][] cuda = new kvo[4][];
    private final SFComponentText[] cudb = new SFComponentText[4];
    private final SFComponentText[] cudc = new SFComponentText[4];
    private final SFComponentText[] cudd = new SFComponentText[4];
    private final SFComponentText[] cude = new SFComponentText[4];
    private final kvo[] cudf = new kvo[4];
    private final kvp[][] cudg = new kvp[4][3];
    private final kvo[] cudh = new kvo[3];
    private final SFComponentText cudi;
    private final SFComponentText cudj;
    private final SFComponentText cudk;
    private final kvp[] cudl = new kvp[3];
    private final SFComponentText[] cudm = new SFComponentText[3];
    private final lfp cudn;
    private final SFComponentText cudo;
    private final SFComponentText cudp;
    int ajyf;
    private int cudq = -1;
    private final now cudr;
    private final now cuds;
    private final now cudt;
    private final now[] cudu = new now[7];
    private final now[] cudv = new now[7];
    private final ndk cudw = new sbo(this);

    public sbn(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        int n;
        this.cucm = sFGuiDarkfall;
        SFManagerForCharacter sFManagerForCharacter = this.lyu().aofz;
        this.cudr = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.ciot.auuh);
        this.cuds = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.cipc.auuh);
        this.cudt = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.cvin.auuh);
        for (int i = 0; i < 7; ++i) {
            this.cudu[i] = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.cipj[i].auuh);
            this.cudv[i] = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.cipk[i].auuh);
        }
        kbp kbp2 = sFGuiDarkfall.awvu.bapz;
        kbp kbp3 = new kbp("Arial", 10, 800, false);
        this.cucp = sbn.aaa(kbp3, cucf);
        this.cucq = sbn.aaa(kbp3, cuci);
        this.cucr = sbn.aaa(kbp2, cucg);
        this.cuct[0] = this.cucs = sbn.aaa(kbp2, cuci);
        this.cuct[1] = sbn.aaa(kbp2, cuch);
        this.cuct[2] = this.cuct[1];
        this.cuct[3] = sbn.aaa(kbp2, cucf);
        this.cuct[4] = this.cuct[3];
        this.cuct[5] = this.cucs;
        this.cucn = sFSize.W - 32;
        this.cuco = (this.cucn - 24) / 4;
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 8), new SFSize(this.cucn, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "Mastery Trials"));
        this.aal(new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 36), new SFSize(this.cucn, 48), new kwz(kbp2, cucg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true), hhp.akxx.aaa("mastery_trials_intro", new String[]{String.valueOf(10)})));
        this.aab(16, 88, this.cucn, 1, cuce);
        this.cucu = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(16, 96), new SFSize(40, 40), nkh.btxu);
        this.aal(this.cucu);
        this.cucv = this.aaa(68, 98, this.cucn - 40 - 12, 18, sFGuiDarkfall.awvw);
        int n2 = this.cucn - 40 - 12 - 110 - 8;
        this.cucw = new iuk(sFGuiDarkfall, null, new SFPoint(68, 120), new SFSize(n2, 10), qto.aab(sFGuiDarkfall, cucf), 0.0f, 1.0f, 0.0f, nly.bube);
        this.aal(this.cucw);
        this.aysp = this.aaa(16 + this.cucn - 110, 116, 110, 18, new kxa(kbp2, cucg, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE));
        this.aab(16, 144, this.cucn, 1, cuce);
        for (n = 0; n < 4; ++n) {
            this.arg(n, 16 + n * (this.cuco + 8));
        }
        this.aab(16, 264, this.cucn, 1, cuce);
        this.cucx = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(16, 272), new SFSize(40, 40), cubs);
        this.aal(this.cucx);
        this.cucy = this.aaa(68, 283, this.cucn - 40 - 12, 18, sFGuiDarkfall.awvu);
        this.cucx.bew(true);
        this.cucy.bew(true);
        this.cudi = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 272), new SFSize(this.cucn - 120 - 8, 24), sFGuiDarkfall.aab(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cudi);
        this.cudj = this.aaa(16, 296, this.cucn, 18, sFGuiDarkfall.awvu);
        this.cudk = this.aaa(16, 318, this.cucn, 18, sFGuiDarkfall.awvw);
        n = this.cucn / 3;
        for (int i = 0; i < 3; ++i) {
            this.cudl[i] = new kvp(sFGuiDarkfall, null, new SFPoint(16 + i * n, 350), new SFSize(44, 44), nkh.btxu, "", sFGuiDarkfall.axba);
            this.aal(this.cudl[i]);
            this.cudm[i] = this.aaa(16 + i * n, 398, n - 8, 18, sFGuiDarkfall.awvu);
            sbn.aab(this.cudl[i], cubq[i], 44);
        }
        this.cudn = new lfp((kbr)sFGuiDarkfall, "Mastery trial action", new SFPoint(sFSize.W - 16 - 120, 268), new SFSize(120, 28), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, hhp.akxx.ayf("mastery_trials_hand_in"));
        this.cudn.pti().aaa(true, new sbp(this));
        this.cudn.bew(true);
        this.aal(this.cudn);
        this.cudo = this.aaa(16, 424, this.cucn, 18, sFGuiDarkfall.awvu);
        this.cudp = this.aaa(16, 446, this.cucn, 18, sFGuiDarkfall.awvu);
    }

    private void arg(int n, int n2) {
        int n3 = n + 1;
        int n4 = n3 * 10;
        this.cucz[n] = this.aab(n2, 152, this.cuco, 104, cucc);
        this.cuda[n] = new kvo[]{this.aab(n2, 152, this.cuco, 3, cuce), this.aab(n2, 255, this.cuco, 1, cuce), this.aab(n2, 152, 1, 104, cuce), this.aab(n2 + this.cuco - 1, 152, 1, 104, cuce)};
        this.cudb[n] = this.aaa(n2, 160, this.cuco, 18, this.cucp);
        this.cudb[n].bdx(hhp.akxx.aaa("mastery_trials_rung_title", new String[]{qsz.fao(n3)}));
        this.cudf[n] = new kvo((kbr)this.cucm, null, new SFPoint(n2 + this.cuco - 16 - 4, 161), new SFSize(16, 16), cubs);
        this.aal(this.cudf[n]);
        this.cudc[n] = this.aaa(n2, 182, this.cuco, 16, this.cucr);
        this.cudc[n].bdx(hhp.akxx.aaa("mastery_trials_rung_at", new String[]{String.valueOf(n4)}));
        this.cudd[n] = this.aaa(n2, 198, this.cuco, 16, this.cucr);
        this.cudd[n].bdx(hhp.akxx.aaa("mastery_trials_rung_opens", new String[]{String.valueOf(n4 + 1), String.valueOf(n4 + 10)}));
        this.cude[n] = this.aaa(n2, 216, this.cuco, 16, this.cucr);
        for (int i = 0; i < 3; ++i) {
            this.cudg[n][i] = new kvp(this.cucm, null, new SFPoint(n2, 236), new SFSize(16, 16), nkh.btxu, hhp.akxx.ayf(cubr[i]), this.cucm.axba);
            this.aal(this.cudg[n][i]);
            sbn.aab(this.cudg[n][i], cubq[i], 16);
            this.cudg[n][i].bew(true);
        }
        if (n > 0) {
            this.cudh[n - 1] = this.aab(n2 - 8, 203, 8, 2, cuce);
        }
    }

    private static kwy aaa(kbp kbp2, SFColorRGBA sFColorRGBA) {
        return new kxa(kbp2, sFColorRGBA, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    private SFComponentText aaa(int n, int n2, int n3, int n4, kwy kwy2) {
        SFComponentText sFComponentText = new SFComponentText(this.cucm, null, new SFPoint(n, n2), new SFSize(n3, n4), kwy2, "");
        this.aal(sFComponentText);
        return sFComponentText;
    }

    private kvo aab(int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo((kbr)this.cucm, null, new SFPoint(n, n2), new SFSize(n3, n4), this.cucm.annr.awhl);
        kvo2.abw(sFColorRGBA);
        this.aal(kvo2);
        return kvo2;
    }

    private static void aab(kvo kvo2, int n, int n2) {
        if (n <= 0) {
            return;
        }
        nkh nkh2 = hry.cxk(n).fja();
        kvo2.aag(nkh2);
        if (nkh2.btxx.W > n2) {
            kvo2.abi((float)n2 / (float)nkh2.btxx.W, (float)n2 / (float)nkh2.btxx.H);
        }
    }

    void ygx() {
        int n;
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n2 = sbn.aam(this.cudr);
        boolean bl = sFPveMasteryConfig != null && qsz.elf(n2);
        int n3 = n = bl ? sbn.aam(this.cudv[n2 - 1]) : 0;
        if (!bl || n < 1) {
            boolean bl2 = false;
            for (int i = 1; i <= 7; ++i) {
                bl2 |= sbn.aam(this.cudv[i - 1]) > 0;
            }
            this.bzj(false);
            this.aaa(sFPveMasteryConfig, 0, 0, false);
            this.adj(hhp.akxx.ayf(bl2 ? "mastery_trials_activate_first" : "mastery_trials_learn_first"), 96);
            return;
        }
        String string = hhp.akxx.ayf(qsz.elj(n2));
        int n4 = sFPveMasteryConfig.getLevelForMp(sbn.aam(this.cudu[n2 - 1]));
        int[] nArray = n < 5 ? sFPveMasteryConfig.getGateCost(n) : null;
        int n5 = n * 10;
        boolean bl3 = sbn.aam(this.cudt) == qta.aoe(n2, n);
        this.bzj(true);
        this.aab(n2, string, n4, n5);
        this.aaa(sFPveMasteryConfig, n, n4, bl3);
        if (nArray != null && n4 < n5) {
            this.adj(hhp.akxx.aaa(n == 1 ? "mastery_trials_locked_first" : "mastery_trials_locked_next", new String[]{String.valueOf(n5)}), 272);
            return;
        }
        this.ygy();
        int n6 = 4;
        this.cudp.bdx(hhp.akxx.aaa("mastery_trials_done_count", new String[]{String.valueOf(Math.min(n - 1, n6)), String.valueOf(n6)}));
        if (nArray == null) {
            this.bzk(false);
            this.cudi.bdx(hhp.akxx.ayf("mastery_trials_all_done"));
            this.cudi.bew(false);
            this.cudk.bdx(hhp.akxx.aaa("mastery_trials_all_done_line", new String[]{string}));
            this.cudk.bew(false);
            this.cudo.bdx("");
            return;
        }
        this.bzk(true);
        this.cudi.bdx(hhp.akxx.aaa("mastery_trials_card_title", new String[]{string, qsz.fao(n)}));
        this.cudj.bdx(hhp.akxx.aaa("mastery_trials_card_opens", new String[]{String.valueOf(n5 + 1), String.valueOf(n5 + 10)}));
        this.cudk.aab(this.cucm.awvw);
        if (!bl3) {
            this.cudk.bdx(hhp.akxx.ayf("mastery_trials_card_ready"));
            this.adk(9, "mastery_trials_accept");
        } else {
            this.cudk.bdx(hhp.akxx.ayf("mastery_trials_card_accepted"));
            this.adk(10, "mastery_trials_hand_in");
        }
        this.aco(0, this.lyu().aogg.cye(SFResourceConstants.conk), nArray[0]);
        this.aco(1, this.lyu().aogg.cye(SFResourceConstants.conl), nArray[1]);
        this.aco(2, sbn.aam(this.cuds), nArray[2]);
        this.cudo.bdx(n + 1 < 5 ? hhp.akxx.aaa("mastery_trials_card_next", new String[]{qsz.fao(n + 1), String.valueOf(n5 + 10)}) : hhp.akxx.ayf("mastery_trials_card_last"));
    }

    private void aab(int n, String string, int n2, int n3) {
        if (n != this.cudq) {
            this.cucu.aag(new nkh(new SFSize(64, 64), qto.enj(n), true));
            this.cudq = n;
        }
        this.cucv.bdx(hhp.akxx.aaa("mastery_trials_mastery_level", new String[]{string, String.valueOf(n2)}));
        this.cucw.ahn(n3 > 0 ? Math.min(1.0, (double)n2 / (double)n3) : 0.0);
        this.aysp.bdx(hhp.akxx.aaa("mastery_trials_progress", new String[]{String.valueOf(Math.min(n2, n3)), String.valueOf(n3)}));
    }

    private void bzj(boolean bl) {
        this.cucu.bew(!bl);
        this.cucv.bew(!bl);
        this.cucw.bew(!bl);
        this.aysp.bew(!bl);
    }

    private void aaa(SFPveMasteryConfig sFPveMasteryConfig, int n, int n2, boolean bl) {
        for (int i = 0; i < 4; ++i) {
            int n3;
            int n4 = i + 1;
            int n5 = n < 1 ? 0 : (n4 < n ? 1 : (n4 > n ? 5 : (n2 < n4 * 10 ? 4 : (bl ? 3 : 2))));
            boolean bl2 = n5 == 2 || n5 == 3 || n5 == 4;
            boolean bl3 = n5 == 5 || n5 == 0;
            this.cucz[i].abw(bl2 ? cucd : cucc);
            for (kvo kvo2 : this.cuda[i]) {
                kvo2.abw(cucl[n5]);
            }
            this.cudb[i].aab(n5 == 5 ? this.cucq : this.cucp);
            this.cudc[i].aab(bl3 ? this.cucs : this.cucr);
            this.cudd[i].aab(bl3 ? this.cucs : this.cucr);
            this.cude[i].aab(this.cuct[n5]);
            this.cude[i].bdx(cucb[n5] == null ? "" : hhp.akxx.ayf(cucb[n5]));
            this.cudf[i].bew(n5 != 1 && n5 != 5);
            this.cudf[i].aag(n5 == 1 ? cubt : cubs);
            if (i > 0) {
                this.cudh[i - 1].abw(n5 == 1 ? cuch : cuce);
            }
            kvo[] kvoArray = sFPveMasteryConfig != null ? sFPveMasteryConfig.getGateCost(n4) : null;
            int n6 = 0;
            for (n3 = 0; n3 < 3; ++n3) {
                if (kvoArray == null || kvoArray[n3] <= 0) continue;
                ++n6;
            }
            n3 = 16 + i * (this.cuco + 8) + (this.cuco - (n6 * 16 + Math.max(0, n6 - 1) * 4)) / 2;
            for (int j = 0; j < 3; ++j) {
                boolean bl4 = kvoArray != null && kvoArray[j] > 0;
                this.cudg[i][j].bew(!bl4);
                if (!bl4) continue;
                this.cudg[i][j].ddu(n3);
                this.cudg[i][j].abw(bl3 ? cuck : cucj);
                n3 += 20;
            }
        }
    }

    private void aco(int n, int n2, int n3) {
        boolean bl = n3 > 0;
        this.cudl[n].bew(!bl);
        this.cudm[n].bew(!bl);
        if (!bl) {
            return;
        }
        String string = ijx.afz(n2) + " / " + ijx.afz(n3);
        this.cudm[n].aab(n2 >= n3 ? this.cucm.awvw : this.cucm.awvv);
        this.cudm[n].bdx(string);
        this.cudl[n].bdq(cubp[n] + (n == 2 ? ": you hold " : ": you carry ") + string + (n == 2 ? " (your essence pool)" : ""));
    }

    private void bzk(boolean bl) {
        this.cudi.bew(!bl);
        this.cudj.bew(!bl);
        this.cudk.bew(!bl);
        for (int i = 0; i < 3; ++i) {
            this.cudl[i].bew(!bl);
            this.cudm[i].bew(!bl);
        }
        if (!bl) {
            this.adk(0, null);
        }
    }

    private void adj(String string, int n) {
        this.bzk(false);
        this.cudo.bdx("");
        this.cudp.bdx("");
        this.cucx.ahl(16, n);
        this.cucy.ahl(68, n + 11);
        this.cucy.bdx(string);
        this.cucy.bew(false);
        this.cucx.bew(false);
    }

    private void ygy() {
        this.cucx.bew(true);
        this.cucy.bew(true);
    }

    private void adk(int n, String string) {
        this.ajyf = n;
        this.cudn.bew(n == 0);
        if (string != null) {
            this.cudn.setText(hhp.akxx.ayf(string));
        }
    }

    private static int aam(now now2) {
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    SFGuiManagerDarkfall lyu() {
        return this.cucm.mfz();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.ygx();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    private void bal(boolean bl) {
        now[] nowArray;
        for (now now2 : nowArray = new now[]{this.cudr, this.cuds, this.cudt}) {
            if (now2 == null) continue;
            now2.sqw().aaa(bl, this.cudw);
        }
        for (int i = 0; i < this.cudu.length; ++i) {
            if (this.cudu[i] != null) {
                this.cudu[i].sqw().aaa(bl, this.cudw);
            }
            if (this.cudv[i] == null) continue;
            this.cudv[i].sqw().aaa(bl, this.cudw);
        }
        this.lyu().aofz.aumq.mma().aaa(bl, this.cudw);
    }
}

