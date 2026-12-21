// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sla
extends kgd {
    private static final int cwpt = 16;
    private static final int cwpu = 30;
    private static final int cwpv = 110;
    private static final int cwpw = 24;
    private static final int cwpx = 6;
    private static final int cwpy = 430;
    private static final int cwpz = 420;
    private static final int cwqa = 32;
    private static final String cwqb = "slayer_board.dds";
    private static final int cwqc = 512;
    private static final int cwqd = 0;
    private static final int cwqe = 192;
    private static final int cwqf = 320;
    private static final int cwqg = 0;
    private static final int cwqh = 0;
    private static final int cwqi = 380;
    private static final int cwqj = 340;
    private static final int cwqk = 62;
    private static final int cwql = 570;
    private static final int cwqm = 52;
    private static final int cwqn = 52;
    private static final int[][] cwqo = new int[][]{{8, 350, 216, 130}, {232, 350, 216, 130}, {8, 500, 216, 140}, {232, 500, 216, 140}};
    private static final int[][] cwqp = new int[][]{{46, 58}, {516, 40}, {66, 392}, {498, 404}};
    private static final float[] cwqq = new float[]{-3.0f, 2.5f, 2.0f, -2.0f};
    private static final int cwqr = 196;
    private static final int cwqs = 118;
    private static final SFColorRGBA cwqt = new SFColorRGBA(0.92f, 0.9f, 0.86f, 1.0f);
    private static final SFColorRGBA cwqu = new SFColorRGBA(0.38f, 0.35f, 0.3f, 1.0f);
    private static final int cwqv = 64;
    private static final int cwqw = 76;
    private static final SFColorRGBA cwqx = new SFColorRGBA(0.62f, 0.58f, 0.5f, 1.0f);
    private static final SFColorRGBA cwqy = new SFColorRGBA(0.85f, 0.8f, 0.7f, 1.0f);
    private static final SFColorRGBA cwqz = new SFColorRGBA(0.46f, 0.41f, 0.33f, 1.0f);
    private static final SFColorRGBA cwra = new SFColorRGBA(0.26f, 0.24f, 0.22f, 1.0f);
    private static final SFColorRGBA cwrb = new SFColorRGBA(0.32f, 0.32f, 0.34f, 1.0f);
    private static final SFColorRGBA cwrc = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private static final SFColorRGBA cwrd = new SFColorRGBA(0.55f, 0.53f, 0.5f, 1.0f);
    private static final String[] cwre = new String[]{null, "gui//resources//item_skull_normal.dds", "gui//resources//misc_skull_01.dds", "gui//resources//misc_skull_02.dds", "gui//resources//item_skull_monster.dds", "gui//resources//item_skull_evil.dds"};
    private static final String cwrf = "gui//skills//mastery_slayer01.dds";
    private static final int cwrg = 5;
    private static final int cwrh = 210;
    private static final int cwri = 34;
    private static final int cwrj = 40;
    private static final int cwrk = 70;
    private static final int cwrl = 22;
    private final SFGuiDarkfall cwrm;
    private final boolean cwrn;
    private final SFComponentText cwro;
    private final SFComponentText cwrp;
    private final SFComponentText cwrq;
    private final SFComponentText cwrr;
    private final kvo cwrs;
    private final kvo cwrt;
    private final kvo cwru;
    private final kvo[] cwrv = new kvo[6];
    private final kvo[] cwrw = new kvo[6];
    private final SFComponentText[] cwrx = new SFComponentText[6];
    private final SFComponentText[] cwry = new SFComponentText[6];
    private final SFComponentText[] cwrz = new SFComponentText[6];
    private kvo[] cwsa;
    private static final int cwsb = 44;
    private static final int cwsc = 10;
    private static final int cwsd = 40;
    private static final int cwse = 66;
    private static final int cwsf = 300;
    private static final int cwsg = 92;
    private static final int cwsh = 124;
    private static final int cwsi = 60;
    private static final int cwsj = 8;
    private static final int cwsk = 40;
    private static final int cwsl = 80;
    private static final int cwsm = 20;
    private static final int cwsn = 24;
    private static final int cwso = 4;
    private kvo cwsp;
    private final kvo[] cwsq = new kvo[3];
    private final kvo[] cwsr = new kvo[3];
    private final SFComponentText[] cwss = new SFComponentText[3];
    private final kvp[] cwst = new kvp[3];
    private final SFComponentText[] cwsu = new SFComponentText[3];
    private final SFComponentText[] cwsv = new SFComponentText[3];
    private final kvp[][] cwsw = new kvp[3][5];
    private final lfp[] cwsx = new lfp[3];
    private SFComponentText ctnl;
    private kvp ctnk;
    private kvo cwsy;
    private final kvo[] cwsz = new kvo[4];
    private kvo cwta;
    private kvo cwtb;
    private SFComponentText cwtc;
    private SFComponentText cwtd;
    private final lft[] cwte = new lft[6];
    private final SFComponentText[] cwtf = new SFComponentText[6];
    private kvo cwtg;
    private SFComponentText cijd;
    private SFComponentText cwth;
    private SFComponentText cwti;
    private final SFComponentText[] cwtj = new SFComponentText[6];
    private SFComponentText cwtk;
    private SFComponentText cwtl;
    private SFComponentText cwtm;
    private kvp cwtn;
    private static final int cwto = 20;
    private SFComponentText cwtp;
    private final kvp[] cwtq = new kvp[5];
    private final SFComponentText[] cwtr = new SFComponentText[5];
    private final SFComponentText[] cwts = new SFComponentText[5];
    private SFComponentText cwtt;
    private lfp cwtu;
    private lfp cwtv;
    int cwtw = 0;
    private SFComponentText cfbm;
    private iuk cijb;
    private SFComponentText cijc;
    int cwtx = 1;
    boolean cwty = false;
    private lfp cwtz;
    private lfp cwua;
    private lfp cwub;
    int cwuc = 0;
    private now cwud;
    private boolean cwue = true;
    private boolean cwuf = true;
    private boolean cwug = true;
    private boolean cwuh = false;
    private kvo cwui;
    private boolean cwuj = true;
    private static final SFColorRGBA cwuk = new SFColorRGBA(0.93f, 0.78f, 0.42f, 1.0f);
    private static final int cwul = 3;
    private static final int cwum = 28;
    private static final int cwun = 12;
    private static final int cwuo = 180;
    private final int cwup;
    private final SFComponentText[] cwuq = new SFComponentText[3];
    private final lfp[] cwur = new lfp[3];
    final int[] cwus = new int[3];
    final boolean[] cwut = new boolean[3];
    private final lfp[] cwuu = new lfp[3];
    final boolean[] cwuv = new boolean[3];
    static final kuw cwuw = new kuw(nfb.bqla);
    private static final kuw cwux = new kuw(nfb.bqlb);
    kdw cwuy = null;
    int cwuz = 0;
    private final ndk cwva = new slb(this);
    kdw cwvb = null;
    int cwvc = 0;
    private final ndk cwvd = new sli(this);
    private static final String cwve = "[Slayer] Hand in at a board or Slayer Master.";
    private final ndk cwvf = new slj(this);
    private final SFComponentText cwvg;
    private final int cwvh;
    private final SFComponentText cwvi;
    private final SFComponentText[] cwvj;
    private final lfp[] cwvk;
    private final int[] cwvl;
    final int[] cwvm;
    final int[] cwvn;
    private now cwvo;
    private now cscx;
    private now cscw;
    private now crsq;
    private now cwvp;
    private now cwvq;
    private sfi[] cwvr;
    private sfi cwvs;
    private final ndk cwvt = new slk(this);
    private static final String cwvu = "gui//resources//slayer_talisman_fine.dds";
    private static final rvo cwvv = new sld();
    private static final String cwvw = "+";
    private static final int cwvx = 14;
    private boolean cwvy = false;
    private boolean cwvz = false;
    private final boolean[] cwwa = new boolean[3];
    private static final String cwwb = " \u00b7 ";

    public static String aab(rof rof2) {
        int n = rof2 == null ? 0 : rof2.cpau;
        return n >= 1 && n < cwre.length ? cwre[n] : null;
    }

    public sla(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        this(sFGuiDarkfall, string, sFSize, false);
    }

    public sla(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, boolean bl) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        int n;
        int n2;
        int n3;
        int n4;
        Object object;
        this.cwrm = sFGuiDarkfall;
        this.cwrn = bl;
        if (bl) {
            object = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, new nkh(512, 0, 192, 320, cwqb, true, true));
            ((kuo)object).abw(cwqx);
            this.aal((SFComponent)object);
            this.cwrs = this.aaa(sFGuiDarkfall, 0, 0, 380, 340, cwqy, new SFPoint(10, 6), new SFSize(sFSize.W - 32 + 12, 68));
            this.cwrt = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(20, 13), new SFSize(44, 44), new nkh(32, 32, cwrf, true, true));
            this.aal(this.cwrt);
            this.cwru = this.aaa(sFGuiDarkfall, 62, 570, 52, 52, cwqz, SFPoint.ZERO, new SFSize(sFSize.W - 32 + 12, 34));
        } else {
            this.cwrs = null;
            this.cwrt = null;
            this.cwru = null;
            this.aai(sFGuiDarkfall, sFSize);
        }
        object = this.lyu().aofz;
        this.cwvo = ((SFManagerForCharacter)object).auoo.btz(SFManagerForCharacter.cvjb.auuh);
        this.cwud = ((SFManagerForCharacter)object).auoo.btz(SFManagerForCharacter.cvjc.auuh);
        this.cscx = ((SFManagerForCharacter)object).auoo.btz(SFManagerForCharacter.cviw.auuh);
        this.cscw = ((SFManagerForCharacter)object).auoo.btz(SFManagerForCharacter.cvip.auuh);
        this.crsq = ((SFManagerForCharacter)object).auoo.btz(SFManagerForCharacter.cviq.auuh);
        this.cwvp = ((SFManagerForCharacter)object).auoo.btz(SFManagerForCharacter.cviv.auuh);
        this.cwvq = ((SFManagerForCharacter)object).auoo.btz(SFManagerForCharacter.cviy.auuh);
        int n5 = 12;
        int n6 = 70;
        this.cwro = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, bl ? n5 : 10), new SFSize(sFSize.W - n6 - 16, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cwro);
        this.cwrp = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, bl ? (n5 += 30) : 40), new SFSize(sFSize.W - n6 - 16, 20), sFGuiDarkfall.awvu, "");
        this.aal(this.cwrp);
        n5 += 28;
        if (!bl) {
            this.ctnl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, 10), new SFSize(160, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
            this.aal(this.ctnl);
            this.ctnk = sfk.aaa(sFGuiDarkfall, null, 24);
            this.aal(this.ctnk);
            this.cijb = new iuk(sFGuiDarkfall, null, new SFPoint(70, 66), new SFSize(300, 12), qto.aab(sFGuiDarkfall, sFGuiDarkfall.annr.amyv), 0.0f, 1.0f, 0.0f, nly.bube);
            this.aal(this.cijb);
            this.cijc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(382, 62), new SFSize(sFSize.W - 70 - 300 - 12 - 16, 20), sFGuiDarkfall.awvu, "");
            this.aal(this.cijc);
        }
        int n7 = 168 + (bl ? 30 : 38);
        int n8 = 30;
        int n9 = sFSize.H - n5 - n7 - 30 - 12;
        this.cwvh = bl ? 24 : Math.max(4, Math.min(24, n9 / 30));
        this.cwvj = new SFComponentText[this.cwvh];
        this.cwvk = new lfp[this.cwvh];
        this.cwvl = new int[this.cwvh];
        this.cwvm = new int[this.cwvh];
        this.cwvn = new int[this.cwvh];
        int n10 = bl ? n5 + 30 + this.cwvh * 30 + 10 : n5;
        this.cwup = n4 = bl ? n5 : n5 + n7;
        n5 = n10;
        if (bl) {
            this.cwrr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, n5), new SFSize(sFSize.W - 32, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "Your contracts");
            this.aal(this.cwrr);
            n5 += 30;
        } else {
            this.cwrr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 92), new SFSize(sFSize.W - 32, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "Your contracts");
            this.aal(this.cwrr);
        }
        for (n3 = 0; n3 < 3; ++n3) {
            n2 = n3;
            n = 124 + n3 * 68;
            this.cwuq[n3] = new SFComponentText(sFGuiDarkfall, null, bl ? new SFPoint(16, n5 + 4) : new SFPoint(80, n + 8), bl ? new SFSize(sFSize.W - 70 - 16 - 220 - 8 - 12, 20) : new SFSize(sFSize.W - 80 - 16 - 220 - 36, 20), sFGuiDarkfall.awvu, "");
            this.aal(this.cwuq[n3]);
            if (!bl) {
                this.aaa(sFGuiDarkfall, sFSize, n3, n);
            }
            this.cwur[n3] = new lfp(this.axfv, "Slayer abandon " + n3, bl ? new SFPoint(sFSize.W - 16 - 110, n5) : new SFPoint(sFSize.W - 16 - 10 - 110, n + 18), new SFSize(110, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Abandon");
            this.cwur[n3].pti().aaa(true, new sll(this, n2));
            this.aal(this.cwur[n3]);
            this.cwuu[n3] = new lfp(this.axfv, "Slayer hand in " + n3, bl ? new SFPoint(sFSize.W - 16 - 220 - 8, n5) : new SFPoint(sFSize.W - 16 - 10 - 110, n + 4), new SFSize(110, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Hand in");
            this.cwuu[n3].pti().aaa(true, new slm(this, n2));
            this.aal(this.cwuu[n3]);
            this.cwuu[n3].bew(true);
            if (!bl) {
                this.cwsx[n3] = new lfp(this.axfv, "Slayer details " + n3, new SFPoint(sFSize.W - 16 - 10 - 220 - 8, n + 18), new SFSize(110, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Details");
                this.cwsx[n3].pti().aaa(true, new sln(this, n2));
                this.aal(this.cwsx[n3]);
            }
            n5 += 30;
        }
        this.cwrq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, n5 + 6), new SFSize(sFSize.W - 32, 20), sFGuiDarkfall.awvu, "");
        this.aal(this.cwrq);
        this.cwvg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, (n5 += 40) + 4), new SFSize(sFSize.W - 32, 20), sFGuiDarkfall.awvu, "Contract slots, orbs and keys are sold by Slayer Master Aero.");
        this.cwvg.bew(true);
        this.aal(this.cwvg);
        this.aah(sFGuiDarkfall, sFSize);
        if (bl) {
            this.aak(sFGuiDarkfall, sFSize);
            this.aaj(sFGuiDarkfall, sFSize);
        }
        n5 = n4;
        this.cwvi = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, n5), new SFSize(sFSize.W - 32, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "Contracts");
        this.aal(this.cwvi);
        n5 += 30;
        this.cwsa = bl ? new kvo[this.cwvh] : null;
        n3 = bl ? 64 : 16;
        for (n2 = 0; n2 < this.cwvh; ++n2) {
            n = n2;
            if (bl) {
                this.cwsa[n2] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(22, n5 + 5), new SFSize(18, 18), new nkh(32, 32, cwrf, true, true));
                this.aal(this.cwsa[n2]);
            }
            this.cwvj[n2] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n3, n5 + 4), new SFSize(sFSize.W - n3 - 16 - 110 - 12, 20), sFGuiDarkfall.awvu, "");
            this.aal(this.cwvj[n2]);
            this.cwvk[n2] = new lfp(this.axfv, "Slayer take " + n2, new SFPoint(sFSize.W - 16 - 110, n5), new SFSize(110, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "View");
            this.cwvk[n2].pti().aaa(true, new slo(this, n));
            this.aal(this.cwvk[n2]);
            n5 += 30;
        }
        this.ypw();
    }

    private void aah(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        int n;
        int n2;
        int n3 = Math.max(16, (sFSize.W - 430) / 2);
        int n4 = Math.max(16, (sFSize.H - 420) / 2 - 20);
        this.cwtg = this.aaa(sFGuiDarkfall, 62, 570, 52, 52, cwqz, SFPoint.ZERO, new SFSize(sFSize.W, sFSize.H));
        int n5 = n3 + 18;
        int n6 = n4 + 14;
        this.cijd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6), new SFSize(394, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cijd);
        this.cwth = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6 += 30), new SFSize(394, 20), sFGuiDarkfall.awvu, "");
        this.aal(this.cwth);
        this.cwti = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6 += 26), new SFSize(394, 20), sFGuiDarkfall.aab(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "What counts");
        this.aal(this.cwti);
        n6 += 22;
        for (n2 = 0; n2 < 6; ++n2) {
            this.cwtj[n2] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6), new SFSize(394, 18), sFGuiDarkfall.awvu, "");
            this.aal(this.cwtj[n2]);
            n6 += 18;
        }
        this.cwtk = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6 += 8), new SFSize(394, 20), sFGuiDarkfall.aab(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "Reward");
        this.aal(this.cwtk);
        this.cwtl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6 += 22), new SFSize(394, 18), sFGuiDarkfall.awvu, "");
        this.aal(this.cwtl);
        this.cwtm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6 += 20), new SFSize(394, 18), sFGuiDarkfall.awvu, "");
        this.aal(this.cwtm);
        this.cwtn = sfk.aaa(sFGuiDarkfall, null, 20);
        this.aal(this.cwtn);
        this.cwtp = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6 += 20), new SFSize(394, 18), sFGuiDarkfall.awvu, "");
        this.aal(this.cwtp);
        n6 += 22;
        n2 = 394 / this.cwtq.length;
        for (n = 0; n < this.cwtq.length; ++n) {
            int n7 = n5 + n * n2;
            this.cwtq[n] = sla.aaa(sFGuiDarkfall, new SFPoint(n7 + (n2 - 32) / 2, n6), 32);
            this.aal(this.cwtq[n]);
            this.cwtr[n] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n7, n6 + 32 + 1), new SFSize(n2, 14), sFGuiDarkfall.awwd, "");
            this.aal(this.cwtr[n]);
            this.cwts[n] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n7, n6 + 32 + 15), new SFSize(n2, 14), sFGuiDarkfall.awwd, "");
            this.aal(this.cwts[n]);
        }
        this.cwtt = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5, n6 + 32 + 32), new SFSize(394, 18), sFGuiDarkfall.awvu, "");
        this.aal(this.cwtt);
        n = n4 + 420 - 24 - 14;
        this.cwtu = new lfp(this.axfv, "Slayer detail accept", new SFPoint(n3 + 430 - 16 - 220 - 10, n), new SFSize(110, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Accept");
        this.cwtu.pti().aaa(true, new slp(this));
        this.aal(this.cwtu);
        this.cwtv = new lfp(this.axfv, "Slayer detail close", new SFPoint(n3 + 430 - 16 - 110, n), new SFSize(110, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Close");
        this.cwtv.pti().aaa(true, new slc(this));
        this.aal(this.cwtv);
        this.yps();
    }

    private static String fri(int n) {
        return "r_Slayer Talisman Unidentified " + rnv.cosx[Math.max(1, Math.min(5, n))];
    }

    private static String crm(String string) {
        String string2;
        ngx ngx2;
        ngx ngx3 = ngx2 = SFGamelogicInfo.sby() == null ? null : SFGamelogicInfo.sby().brf(string);
        if (ngx2 instanceof njb && (string2 = ((njb)ngx2).sav()) != null && string2.length() > 0) {
            return string2;
        }
        return cwvu;
    }

    private List aac(rof rof2) {
        ArrayList arrayList = new ArrayList();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null || rof2 == null) {
            return new ArrayList();
        }
        for (String string : rof2.xis()) {
            ngx ngx2;
            ngx ngx3 = ngx2 = string == null ? null : sFListItemTree.brf(string);
            if (ngx2 == null) continue;
            this.aaa(sFListItemTree, ngx2, arrayList);
        }
        return rvm.aaa(arrayList, cwvv);
    }

    private void aaa(SFListItemTree sFListItemTree, ngx ngx2, List list) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        if (ngx3 == null) {
            String string = ngx2.getName();
            if (string == null || string.length() == 0) {
                return;
            }
            list.add(new rvn(string, sla.aar(ngx2.fnw())));
            return;
        }
        while (ngx3 != null) {
            this.aaa(sFListItemTree, ngx3, list);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private static String aar(nlg nlg2) {
        return nlg2 instanceof nmc ? ((nmc)nlg2).ysb() : null;
    }

    void frj(int n) {
        List list = this.crn(this.aan(this.cwvo));
        for (int i = 0; i < list.size(); ++i) {
            if (((slq)list.get((int)i)).cozg != n) continue;
            this.aaa(n, ((slq)list.get((int)i)).cozk, (slq)list.get(i));
            return;
        }
        this.aaa(n, 0, null);
    }

    void aaa(int n, int n2, slq slq2) {
        int n3;
        Object object;
        int n4;
        int n5;
        int[] nArray;
        rof rof2;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof3 = rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(n);
        if (rof2 == null || this.cwtg == null) {
            return;
        }
        this.cwtw = n;
        float f = slq2 != null ? (slq2.cozj ? sFSlayerConfig.getAnywherePointsBonus() : 0.0f) : (this.cwrn && this.aaa(sFSlayerConfig, rof2) ? sFSlayerConfig.getAnywherePointsBonus() : 0.0f);
        this.cijd.bdx(sfl.adk(rof2.DisplayName, n2) + (String)(f > 0.0f ? "  (+" + Math.round(f * 100.0f) + "% points)" : ""));
        Object object2 = slq2 != null ? sla.aaa(sFSlayerConfig, slq2) : (nArray = (Object)(this.aae(sFSlayerConfig, rof2) ? sFSlayerConfig.getContractStageKills(rof2.jrv) : null));
        int n6 = slq2 != null ? sla.aab(nArray, slq2) : (n5 = nArray != null ? 1 : 0);
        this.cwth.bdx("Kill " + (String)(slq2 != null && nArray != null ? sla.aen(nArray) + "   (" + Math.max(0, slq2.cozi - slq2.cozh) + " slain)" : (slq2 != null ? String.valueOf(slq2.cozi) : this.aab(rof2, n2).replace("-", " to "))));
        List list = this.aac(rof2);
        int n7 = 0;
        int n8 = 0;
        StringBuilder stringBuilder = new StringBuilder();
        for (n4 = 0; n4 < list.size() && n7 < this.cwtj.length; ++n4) {
            object = (String)list.get(n4);
            if (stringBuilder.length() > 0 && stringBuilder.length() + ((String)object).length() + 2 > 46) {
                this.cwtj[n7++].bdx(stringBuilder.toString());
                stringBuilder.setLength(0);
            }
            if (n7 >= this.cwtj.length) break;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append((String)object);
            ++n8;
        }
        if (n7 < this.cwtj.length && stringBuilder.length() > 0) {
            this.cwtj[n7++].bdx(stringBuilder.toString());
        }
        if (n8 < list.size() && n7 > 0) {
            this.cwtj[n7 - 1].bdx(this.cwtj[n7 - 1].pqo() + "  (+" + (list.size() - n8) + " more)");
        }
        for (n4 = n7; n4 < this.cwtj.length; ++n4) {
            this.cwtj[n4].bdx("");
        }
        if (list.isEmpty()) {
            this.cwtj[0].bdx(rof2.DisplayName);
        }
        if (nArray != null) {
            this.cwtl.bdx(sla.aab(sFSlayerConfig, rof2, nArray, n2, -1.0f, slq2) + " Slayer XP");
        } else {
            this.cwtl.bdx(this.aaa(sFSlayerConfig, rof2, n2, slq2) + " Slayer XP");
        }
        if (nArray != null) {
            this.cwtm.bdx(sla.aab(sFSlayerConfig, rof2, nArray, n2, f, slq2));
        } else if (slq2 == null && this.aad(sFSlayerConfig, rof2)) {
            this.cwtm.bdx(sla.aab(sFSlayerConfig, rof2, f, n2));
        } else {
            this.cwtm.bdx(slq2 != null ? sla.aaa(sFSlayerConfig, rof2, slq2) : sla.aaa(sFSlayerConfig, rof2, f, n2));
        }
        if (nArray != null && this.cwtm.pqk() + 20 + 4 > 394) {
            this.cwtm.bdx(sla.aac(sFSlayerConfig, rof2, nArray, n2, f, slq2));
        }
        if (nArray != null && this.cwtl.pqk() > 394) {
            this.cwtl.bdx(sla.aac(sFSlayerConfig, rof2, nArray, n2, -1.0f, slq2) + " Slayer XP");
        }
        this.cwtn.ahl(this.cwtm.ovm().X + this.cwtm.pqk() + 4, sfk.aaa(this.cwrm, this.cwtm, 20));
        n4 = slq2 != null ? slq2.cozi : 0;
        this.cwtp.bdx((String)(n5 > 0 ? "A sealed talisman, better each stage - stage " + n5 + ":" : "A sealed talisman:"));
        object = n5 > 0 ? sFSlayerConfig.getHandInTalismanOdds(rof2.cpam, n2, rof2.jrv, n4, n5, slq2 != null && slq2.cozm) : sFSlayerConfig.getContractTalismanOdds(rof2.cpam, n2);
        int n9 = 0;
        for (int i = 1; i <= ((Object)object).length && n9 < this.cwtq.length; ++i) {
            if (object[i - 1] <= 0.0f) continue;
            float f2 = sla.bhf((float)object[i - 1]);
            sla.aaa(this.cwtq[n9], i, f2);
            this.cwtq[n9].bew(false);
            this.cwtr[n9].bdx(rnv.cosx[i]);
            this.cwts[n9].bdx(f2 + "%");
            ++n9;
        }
        String string = nArray == null ? null : sla.aaa(sFSlayerConfig, rof2, n4, n2);
        this.cwtt.bdx(string == null ? "" : string);
        this.ypr();
        this.cak(false);
        this.cal(true);
        for (n3 = n9; n3 < this.cwtq.length; ++n3) {
            this.cwtq[n3].bew(true);
            this.cwtr[n3].bew(true);
            this.cwts[n3].bew(true);
        }
        this.cwtt.bew(string == null);
        n3 = 0;
        for (int i = 0; this.cwrn && i < this.cwvl.length; ++i) {
            if (this.cwvl[i] != n) continue;
            n3 = 1;
        }
        this.cwtu.bew(n3 == 0);
        if (this.cwrn) {
            this.aad(this.aae(sFSlayerConfig));
        }
    }

    private static String aac(SFSlayerConfig sFSlayerConfig, rof rof2) {
        return sla.aaa(sFSlayerConfig, rof2, 0.0f);
    }

    private static String aaa(SFSlayerConfig sFSlayerConfig, rof rof2, float f) {
        return sla.aaa(sFSlayerConfig, rof2, f, 0);
    }

    private static String aaa(SFSlayerConfig sFSlayerConfig, rof rof2, float f, int n) {
        int n2 = sla.aaa(sFSlayerConfig, rof2, rof2.cpaq, f, n, 0, 0);
        int n3 = sla.aaa(sFSlayerConfig, rof2, rof2.cpar, f, n, 0, 0);
        String string = sla.aaa(sFSlayerConfig, rof2, true);
        return n2 == n3 ? n2 + string : n2 + string + " to " + n3 + string;
    }

    private boolean aad(SFSlayerConfig sFSlayerConfig, rof rof2) {
        rof rof3 = this.aae(sFSlayerConfig);
        return rof3 != null && rof3.jrv == rof2.jrv;
    }

    private static String aab(SFSlayerConfig sFSlayerConfig, rof rof2, float f, int n) {
        return sla.aaa(sFSlayerConfig, rof2, sFSlayerConfig.getCommonKills(rof2, sFSlayerConfig.getGuideKills(), n), f, n, 0, 0) + sla.aaa(sFSlayerConfig, rof2, true);
    }

    private static String aaa(SFSlayerConfig sFSlayerConfig, rof rof2, slq slq2) {
        return String.valueOf(sla.aaa(sFSlayerConfig, rof2, sFSlayerConfig.getCommonKills(rof2, slq2.cozi, slq2.cozk), slq2.cozj ? sFSlayerConfig.getAnywherePointsBonus() : 0.0f, slq2.cozk, slq2.xip(), slq2.cozn));
    }

    private static int aaa(SFSlayerConfig sFSlayerConfig, rof rof2, int n, float f, int n2, int n3, int n4) {
        int n5 = sFSlayerConfig.getContractSinglePoints(sFSlayerConfig.getTargetPricingHealth(rof2.cpap), rof2, n, 0.0f, n3, n4);
        return sFSlayerConfig.applyContractRarityToPoints(Math.round((float)n5 * (1.0f + f)), n2);
    }

    private static String aaa(SFSlayerConfig sFSlayerConfig, rof rof2, boolean bl) {
        return bl && sFSlayerConfig.canPayAbovePrice(rof2) ? cwvw : "";
    }

    private boolean aaa(SFSlayerConfig sFSlayerConfig, rof rof2) {
        if (sFSlayerConfig == null || this.aae(sFSlayerConfig) != null) {
            return false;
        }
        rnw rnw2 = rnw.cmg(this.aan(this.cwud));
        return rnw2 != null && rnw2.aab(sFSlayerConfig, rof2.cpau, rof2.jrv);
    }

    private static List aas(float[] fArray) {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i = 1; fArray != null && i <= fArray.length; ++i) {
            if (!(fArray[i - 1] > 0.0f)) continue;
            arrayList.add(i);
        }
        return arrayList;
    }

    private static String aaa(SFSlayerConfig sFSlayerConfig, rof rof2, int n, int n2) {
        if (sFSlayerConfig == null || rof2 == null) {
            return null;
        }
        int n3 = sFSlayerConfig.getContractBonusStage(rof2.jrv, n, sFSlayerConfig.getContractStageCount(rof2.jrv, n));
        if (!sFSlayerConfig.isTopBonusStage(n3)) {
            return null;
        }
        float f = sFSlayerConfig.getHandInImmaculateChance(rof2.cpam, n2, n3, 1.0f);
        if (f <= 0.0f) {
            return null;
        }
        return f >= 100.0f ? "Last stage: Immaculate guaranteed" : "Last stage: Immaculate " + sla.bhf(f / 100.0f) + "%";
    }

    private static float bhf(float f) {
        return f >= 0.01f ? (float)Math.round(f * 1000.0f) / 10.0f : (float)Math.round(f * 10000.0f) / 100.0f;
    }

    private void aai(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        this.cwsp = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(16, 12), new SFSize(44, 44), new nkh(32, 32, cwrf, true, true));
        this.aal(this.cwsp);
        for (int i = 0; i < 3; ++i) {
            int n = 124 + i * 68;
            this.cwsq[i] = this.aaa(sFGuiDarkfall, 62, 570, 52, 52, cwqz, new SFPoint(16, n), new SFSize(sFSize.W - 32, 60));
            this.cwsr[i] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(26, n + 10), new SFSize(40, 40), new nkh(32, 32, cwrf, true, true));
            this.aal(this.cwsr[i]);
        }
    }

    private void aaa(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize, int n, int n2) {
        int n3 = n2 + 32;
        this.cwss[n] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(80, n3), new SFSize(sFSize.W - 80 - 16 - 220 - 36, 20), sFGuiDarkfall.awvu, "");
        this.aal(this.cwss[n]);
        this.cwst[n] = sfk.aaa(sFGuiDarkfall, null, 20);
        this.aal(this.cwst[n]);
        this.cwsu[n] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(80, n3), new SFSize(200, 20), sFGuiDarkfall.awvu, "");
        this.aal(this.cwsu[n]);
        for (int i = 0; i < this.cwsw[n].length; ++i) {
            this.cwsw[n][i] = sla.aaa(sFGuiDarkfall, new SFPoint(80, n3), 20);
            this.aal(this.cwsw[n][i]);
        }
        this.cwsv[n] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(80, n3), new SFSize(240, 20), sFGuiDarkfall.awvu, "");
        this.aal(this.cwsv[n]);
    }

    private void aaa(SFSlayerConfig sFSlayerConfig, int n, List list, int n2, boolean bl) {
        int n3;
        this.cwsp.bew(false);
        this.cwro.bew(false);
        this.cwrp.bew(false);
        this.ctnl.bew(!bl);
        this.cwro.bdx((String)(bl ? "Slayer - level " + n : "Slayer - not enrolled"));
        this.ctnl.bdx(bl ? String.valueOf(this.aam(this.crsq)) : "");
        this.ctnl.ahl(70 + this.cwro.pqk() + 24, 10);
        this.ctnk.ahl(70 + this.cwro.pqk() + 24 + this.ctnl.pqk() + 6, sfk.aaa(this.cwrm, this.ctnl, 24));
        this.ctnk.bew(!bl);
        if (bl) {
            this.aah(sFSlayerConfig, n);
        } else {
            this.cijb.bew(true);
            this.cijc.bew(true);
        }
        this.cwrr.bdx("Your contracts   " + list.size() + " / " + n2);
        this.cwrr.bew(!bl);
        for (n3 = 0; n3 < 3; ++n3) {
            boolean bl2 = bl && n3 < list.size();
            boolean bl3 = bl && !bl2 && n3 < n2;
            this.cwus[n3] = 0;
            this.cwut[n3] = false;
            this.cwuv[n3] = false;
            this.frk(n3);
            this.cwsq[n3].bew(!bl);
            this.cwsr[n3].bew(!bl);
            this.cwuq[n3].bew(!bl);
            this.cwss[n3].bew(!bl);
            this.cwsx[n3].bew(!bl2);
            this.cwur[n3].bew(!bl2);
            this.cwuu[n3].bew(true);
            this.adm(n3, false);
            if (!bl) continue;
            if (!bl2) {
                this.cwsq[n3].abw(cwra);
                this.cwsr[n3].aag(new nkh(32, 32, cwrf, true, true));
                this.cwsr[n3].abw(bl3 ? cwrd : cwrb);
                this.cwuq[n3].bdx(bl3 ? "Free slot" : "Locked slot");
                this.cwss[n3].bdx(bl3 ? "Take a contract at a Slayer contract board." : "Extra contract slots are sold by Slayer Master Aero.");
                continue;
            }
            slq slq2 = (slq)list.get(n3);
            rof rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(slq2.cozg);
            this.cwus[n3] = slq2.cozg;
            this.cwut[n3] = slq2.cozh <= 0;
            int n4 = Math.max(0, slq2.cozi - slq2.cozh);
            String string = rof2 == null ? "Contract #" + slq2.cozg : sfl.adk(rof2.DisplayName, slq2.cozk);
            this.cwsq[n3].abw(cwqz);
            int n5 = rof2 == null ? 0 : rof2.cpau;
            boolean bl4 = n5 >= 1 && n5 < cwre.length && cwre[n5] != null;
            this.cwsr[n3].aag(bl4 ? new nkh(64, 64, cwre[n5], true, true) : new nkh(32, 32, cwrf, true, true));
            this.cwsr[n3].abw(cwrc);
            int[] nArray = sla.aaa(sFSlayerConfig, slq2);
            sla.aaa(this.cwuq[n3], (this.cwut[n3] ? string + "  -  done, " + slq2.cozi + " slain" : (nArray != null ? string + "  -  " + sla.aaa(nArray, slq2) : string + "  -  " + n4 + " of " + slq2.cozi + " slain")) + sla.aaa(slq2), string + "  -  " + sla.aaa(nArray, slq2, true), string + "  -  " + sla.aaa(nArray, slq2, false));
            this.cwur[n3].bew(this.cwut[n3]);
            this.cwsx[n3].bew(rof2 == null);
            this.cwuv[n3] = rof2 != null && nArray != null && !this.cwut[n3] && SFSlayerConfig.stageAt(nArray, n4) > 0;
            boolean bl5 = this.cwuv[n3] && this.ypu();
            this.cwuu[n3].bew(!bl5);
            this.adm(n3, bl5);
            if (rof2 == null) {
                this.cwss[n3].bdx("");
                continue;
            }
            this.aaa(n3, sFSlayerConfig, rof2, slq2, this.cwut[n3]);
        }
        this.cwrq.ahl(70, 92);
        this.cwrq.bew(bl);
        this.cwrq.bdx(bl ? "" : "You are not a Slayer yet - a Slayer Master signs up new Slayers.");
        this.cwvg.ahl(16, 332);
        this.cwvg.bew(!bl);
        this.cwvi.bew(true);
        for (n3 = 0; n3 < this.cwvh; ++n3) {
            this.cwvj[n3].bdx("");
            this.cwvj[n3].bew(true);
            this.cwvk[n3].bew(true);
            this.cwvl[n3] = 0;
            this.cwvm[n3] = 0;
        }
        if (this.cwtw != 0) {
            this.caj(false);
        }
    }

    private void aaa(int n, SFSlayerConfig sFSlayerConfig, rof rof2, slq slq2, boolean bl) {
        boolean bl2;
        float[] fArray;
        List list;
        String string;
        int[] nArray = sla.aaa(sFSlayerConfig, slq2);
        int n2 = sla.aab(nArray, slq2);
        String string2 = bl ? "Collect from Slayer Master Aero:   " : (n2 <= 0 ? "Reward:   " : (string = SFSlayerConfig.stageAt(nArray, Math.max(0, slq2.cozi - slq2.cozh)) > 0 ? "Stage " + n2 + " ready:   " : "Stage " + n2 + ":   "));
        if (n2 > 0) {
            this.cwss[n].bdx(string + sla.aaa(sFSlayerConfig, rof2, nArray, n2, slq2) + " XP     " + sla.aaa(sFSlayerConfig, rof2, slq2.cozi, n2, slq2.cozj ? sFSlayerConfig.getAnywherePointsBonus() : 0.0f, slq2.cozk, slq2));
        } else {
            this.cwss[n].bdx(string + sla.aab(sFSlayerConfig, rof2, slq2) + " XP     " + sla.aaa(sFSlayerConfig, rof2, slq2));
        }
        if (this.cwss[n].pqk() > this.cwss[n].ovl().W) {
            this.cwss[n].bdx(this.cwss[n].pqo().substring(string.length()));
        }
        int n3 = this.cwss[n].ovm().X + this.cwss[n].ovl().W;
        int n4 = 80 + this.cwss[n].pqk() + 4;
        if (n4 + 20 > n3) {
            return;
        }
        this.cwst[n].ahl(n4, sfk.aaa(this.cwrm, this.cwss[n], 20));
        this.cwst[n].bew(false);
        n4 += 34;
        String string3 = nArray == null ? null : sla.aaa(sFSlayerConfig, rof2, slq2.cozi, slq2.cozk);
        int n5 = 0;
        if (string3 != null) {
            this.cwsv[n].bdx(string3);
            n5 = 14 + this.cwsv[n].pqk();
        }
        if ((list = sla.aas(fArray = n2 > 0 ? sFSlayerConfig.getHandInTalismanOdds(rof2.cpam, slq2.cozk, rof2.jrv, slq2.cozi, n2, slq2.cozm) : sFSlayerConfig.getContractTalismanOdds(rof2.cpam, slq2.cozk))).isEmpty()) {
            return;
        }
        int n6 = Math.min(list.size(), this.cwsw[n].length);
        int n7 = n6 * 24 - 4;
        this.cwsu[n].bdx("+ sealed talisman");
        int n8 = this.cwsu[n].pqk() + 6;
        boolean bl3 = bl2 = n4 + n8 + n7 + n5 <= n3 || n4 + n7 + n5 > n3 && n4 + n8 + n7 <= n3;
        if (!bl2 && n4 + n7 > n3) {
            return;
        }
        if (bl2) {
            this.cwsu[n].ahl(n4, this.cwss[n].ovm().Y);
            this.cwsu[n].bew(false);
            n4 += n8;
        }
        int n9 = this.cwss[n].ovm().Y;
        for (int i = 0; i < n6; ++i) {
            int n10 = (Integer)list.get(i);
            sla.aaa(this.cwsw[n][i], n10, sla.bhf(fArray[n10 - 1]));
            this.cwsw[n][i].ahl(n4 + i * 24, n9);
            this.cwsw[n][i].bew(false);
        }
        if (string3 != null) {
            this.abr(n, n4 + n7, n5, n3);
        }
    }

    private void abr(int n, int n2, int n3, int n4) {
        if (n2 + n3 > n4) {
            return;
        }
        this.cwsv[n].ahl(n2 + 14, this.cwss[n].ovm().Y);
        this.cwsv[n].bew(false);
    }

    private void adm(int n, boolean bl) {
        int n2 = 124 + n * 68;
        int n3 = this.cwur[n].ovm().X;
        this.cwuu[n].ahl(n3, n2 + 4);
        this.cwur[n].ahl(n3, bl ? n2 + 60 - 4 - 24 : n2 + 18);
    }

    private static void aaa(SFComponentText sFComponentText, String ... stringArray) {
        for (int i = 0; i < stringArray.length; ++i) {
            sFComponentText.bdx(stringArray[i]);
            if (sFComponentText.pqk() > sFComponentText.ovl().W) continue;
            return;
        }
    }

    private static String aaa(int[] nArray, slq slq2, boolean bl) {
        int n = slq2.xip();
        if (slq2.cozh <= 0) {
            return "done";
        }
        if (nArray == null) {
            return n + "/" + slq2.cozi;
        }
        int n2 = SFSlayerConfig.stageAt(nArray, n);
        return bl && n2 > 0 ? "Stage " + n2 + " ready" : n + "/" + nArray[Math.min(n2, nArray.length - 1)];
    }

    private void frk(int n) {
        this.cwst[n].bew(true);
        this.cwsu[n].bew(true);
        this.cwsv[n].bew(true);
        for (int i = 0; i < this.cwsw[n].length; ++i) {
            this.cwsw[n][i].bew(true);
        }
    }

    private void caj(boolean bl) {
        if (bl) {
            this.ypw();
            return;
        }
        this.cwsp.bew(true);
        this.cwro.bew(true);
        this.cwrp.bew(true);
        this.ctnl.bew(true);
        this.ctnk.bew(true);
        this.cijb.bew(true);
        this.cijc.bew(true);
        this.cwrr.bew(true);
        this.cwrq.bew(true);
        this.cwvg.bew(true);
        for (int i = 0; i < 3; ++i) {
            this.cwsq[i].bew(true);
            this.cwsr[i].bew(true);
            this.cwuq[i].bew(true);
            this.cwss[i].bew(true);
            this.frk(i);
            this.cwsx[i].bew(true);
            this.cwur[i].bew(true);
            this.cwuu[i].bew(true);
        }
    }

    private static kvp aaa(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, int n) {
        nkh nkh2 = new nkh(new SFSize(64, 64), cwvu, true);
        return new kvp(sFGuiDarkfall, null, sFPoint, new SFSize(n, n), nkh2, "Sealed talisman", sFGuiDarkfall.axbd, "", nkh2, sFGuiDarkfall.axba);
    }

    private static void aaa(kvp kvp2, int n, float f) {
        String[] stringArray;
        nlg nlg2;
        int n2;
        String string = sla.fri(n);
        nkh nkh2 = new nkh(new SFSize(64, 64), sla.crm(string), true);
        kvp2.aag(nkh2);
        kvp2.aah(nkh2);
        Object object = rnv.cosx[Math.max(1, Math.min(5, n))] + " Slayer Talisman (sealed)";
        int n3 = n2 = SFGamelogicInfo.sby() == null ? 0 : SFGamelogicInfo.sby().arm(string);
        if (n2 > 0 && (nlg2 = SFResourceConstants.brs(n2)) != null && nlg2.fjh() != null && nlg2.fjh().length() > 0) {
            object = nlg2.fjh();
        }
        kvp2.bdp((String)object);
        if (f >= 0.0f) {
            String[] stringArray2 = new String[2];
            stringArray2[0] = "Sealed. Identify it to roll its stats.";
            stringArray = stringArray2;
            stringArray2[1] = f + "% chance from this contract";
        } else {
            String[] stringArray3 = new String[1];
            stringArray = stringArray3;
            stringArray3[0] = "Sealed. Identify it to roll its stats.";
        }
        kvp2.abq(stringArray);
    }

    private void cak(boolean bl) {
        int n;
        if (!this.cwrn) {
            this.caj(bl);
            return;
        }
        for (n = 0; n < this.cwvh; ++n) {
            this.cwvj[n].bew(!bl || this.cwvm[n] == 0);
            this.cwvk[n].bew(!bl || this.cwvm[n] == 0);
            if (this.cwsa == null || this.cwsa[n] == null) continue;
            this.cwsa[n].bew(!bl || this.cwvm[n] == 0);
        }
        for (n = 1; n <= 5; ++n) {
            if (this.cwte[n] != null) {
                this.cwte[n].bew(!bl);
            }
            if (this.cwtf[n] == null) continue;
            this.cwtf[n].bew(!bl);
        }
        if (this.cwrv[1] != null) {
            this.cwrv[1].bew(!bl);
        }
        if (this.cwrx[1] != null) {
            this.cwrx[1].bew(!bl);
        }
        if (this.cwry[1] != null) {
            this.cwry[1].bew(!bl);
        }
        if (this.cwrz[1] != null) {
            this.cwrz[1].bew(!bl || this.cwvy);
        }
        if (this.cwtz != null) {
            this.cwtz.bew(!bl || this.cwue);
        }
        if (this.cwua != null) {
            this.cwua.bew(!bl || this.cwuf);
        }
        if (this.cwui != null) {
            this.cwui.bew(!bl || this.cwuj);
        }
        if (this.cwub != null) {
            this.cwub.bew(!bl || this.cwug);
        }
        if (this.cwvi != null) {
            this.cwvi.bew(true);
        }
        if (this.cfbm != null) {
            this.cfbm.bew(!bl);
        }
        if (this.cijb != null) {
            this.cijb.bew(!bl);
        }
        if (this.cijc != null) {
            this.cijc.bew(!bl);
        }
        if (this.cwrs != null) {
            this.cwrs.bew(!bl);
        }
        if (this.cwrt != null) {
            this.cwrt.bew(!bl);
        }
        if (this.cwru != null) {
            this.cwru.bew(!bl);
        }
        if (this.cwrr != null) {
            this.cwrr.bew(!bl);
        }
        if (this.cwrq != null) {
            this.cwrq.bew(!bl || this.cwvz);
        }
        for (n = 0; n < 3; ++n) {
            if (this.cwuq[n] != null) {
                this.cwuq[n].bew(!bl || this.cwwa[n]);
            }
            if (this.cwur[n] != null) {
                this.cwur[n].bew(!bl || this.cwwa[n] || this.cwut[n]);
            }
            if (this.cwuu[n] == null) continue;
            this.cwuu[n].bew(!bl || this.cwwa[n] || !this.cwuv[n] || !this.ypu());
        }
    }

    private void ypr() {
        if (!this.cwrn) {
            return;
        }
        this.cwvy = this.cwrz[1] == null || this.cwrz[1].ovr();
        this.cwue = this.cwtz == null || this.cwtz.ovr();
        this.cwuf = this.cwua == null || this.cwua.ovr();
        this.cwuj = this.cwui == null || this.cwui.ovr();
        this.cwug = this.cwub == null || this.cwub.ovr();
        this.cwvz = this.cwrq == null || this.cwrq.ovr();
        for (int i = 0; i < 3; ++i) {
            this.cwwa[i] = this.cwuq[i] == null || this.cwuq[i].ovr();
        }
    }

    private void cal(boolean bl) {
        int n;
        if (this.cwtg == null) {
            return;
        }
        this.cwtg.bew(!bl);
        this.cijd.bew(!bl);
        this.cwth.bew(!bl);
        this.cwti.bew(!bl);
        for (n = 0; n < this.cwtj.length; ++n) {
            this.cwtj[n].bew(!bl);
        }
        this.cwtk.bew(!bl);
        this.cwtl.bew(!bl);
        this.cwtm.bew(!bl);
        this.cwtn.bew(!bl);
        this.cwtp.bew(!bl);
        for (n = 0; n < this.cwtq.length; ++n) {
            this.cwtq[n].bew(!bl);
            this.cwtr[n].bew(!bl);
            this.cwts[n].bew(!bl);
        }
        this.cwtt.bew(!bl);
        this.cwtu.bew(!bl);
        this.cwtv.bew(!bl);
    }

    void yps() {
        boolean bl = this.cwtw != 0;
        this.cwtw = 0;
        this.cal(false);
        if (this.cwrn) {
            this.aad(this.aae(SFGamelogicInfo.yrl()));
        }
        if (bl) {
            this.cak(true);
            if (this.cwrn) {
                this.ypw();
            }
        }
    }

    private kvo aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA, SFPoint sFPoint, SFSize sFSize) {
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, sFPoint, sFSize, new nkh(n, n2, n3, n4, cwqb, true, true));
        kvo2.abw(sFColorRGBA);
        this.aal(kvo2);
        return kvo2;
    }

    private void aaj(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        int n;
        this.cwsy = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, new nkh(512, 0, 192, 320, cwqb, false, false));
        this.cwsy.abw(cwqx);
        this.aal(this.cwsy);
        for (n = 0; n < this.cwsz.length; ++n) {
            int[] nArray = cwqo[n];
            int[] nArray2 = cwqp[n];
            this.cwsz[n] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(nArray2[0], nArray2[1]), new SFSize(196, 118), new nkh(nArray[0], nArray[1], nArray[2], nArray[3], cwqb, true, true));
            this.cwsz[n].abw(cwqt);
            this.cwsz[n].ats(cwqq[n]);
            this.aal(this.cwsz[n]);
        }
        n = 118;
        int n2 = 520;
        int n3 = (sFSize.W - n2) / 2;
        int n4 = (sFSize.H - n) / 2;
        this.cwta = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n3, n4), new SFSize(n2, n), new nkh(0, 0, 380, 340, cwqb, true, true));
        this.cwta.abw(cwqu);
        this.aal(this.cwta);
        int n5 = 48;
        this.cwtb = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n3 + 22, n4 + (n - n5) / 2), new SFSize(n5, n5), new nkh(32, 32, cwrf, true, true));
        this.aal(this.cwtb);
        int n6 = n3 + 22 + n5 + 14;
        int n7 = n3 + n2 - 22 - n6;
        this.cwtc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n4 + 30), new SFSize(n7, 30), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "Slayer - not enrolled");
        this.aal(this.cwtc);
        this.cwtd = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n6, n4 + 66), new SFSize(n7, 26), sFGuiDarkfall.awwd, "A Slayer Master signs up new Slayers and teaches the skill.");
        this.aal(this.cwtd);
        this.cfbm = new SFComponentText(sFGuiDarkfall, null, new SFPoint(70, 10), new SFSize(sFSize.W - 70 - 16, 24), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
        this.aal(this.cfbm);
        int n8 = sFSize.W - 70 - 16;
        this.cijb = new iuk(sFGuiDarkfall, null, new SFPoint(70, 38), new SFSize(n8, 12), qto.aab(sFGuiDarkfall, sFGuiDarkfall.annr.amyv), 0.0f, 1.0f, 0.0f, nly.bube);
        this.aal(this.cijb);
        this.cijc = new SFComponentText(sFGuiDarkfall, null, new SFPoint(70, 52), new SFSize(n8, 18), sFGuiDarkfall.awvu, "");
        this.aal(this.cijc);
        int n9 = (sFSize.W - 32) / 5;
        for (int i = 1; i <= 5; ++i) {
            int n10 = i;
            int n11 = 16 + (i - 1) * n9;
            this.cwte[i] = new lft((kbr)sFGuiDarkfall, rnv.ffb(i) + " contracts - Slayer level " + rnv.fez(i), new SFPoint(n11 + (n9 - 64) / 2, 76), new SFSize(64, 64), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, new nki(64, 64, cwre[i], cwre[i]));
            this.cwte[i].pti().aaa(true, new sle(this, n10));
            this.aal(this.cwte[i]);
            this.cwtf[i] = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n11, 142), new SFSize(n9, 20), sFGuiDarkfall.awwd, rnv.ffb(i));
            this.aal(this.cwtf[i]);
        }
    }

    private void aak(SFGuiDarkfall sFGuiDarkfall, SFSize sFSize) {
        int n = sFSize.W - 32;
        for (int i = 1; i <= 5; ++i) {
            this.cwrv[i] = this.aaa(sFGuiDarkfall, 62, 570, 52, 52, cwqz, SFPoint.ZERO, new SFSize(n + 12, 34));
            this.cwrw[i] = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(40, 40), new nkh(64, 64, cwre[i], true, true));
            this.aal(this.cwrw[i]);
            this.cwrx[i] = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n - 40 - 16 - 210, 34), sFGuiDarkfall.aab(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), "");
            this.aal(this.cwrx[i]);
            this.cwry[i] = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(210, 34), sFGuiDarkfall.awwc, "");
            this.aal(this.cwry[i]);
            this.cwrz[i] = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n - 12, 22), sFGuiDarkfall.awvu, "");
            this.aal(this.cwrz[i]);
        }
        this.aai(sFGuiDarkfall, n);
    }

    private void aai(SFGuiDarkfall sFGuiDarkfall, int n) {
        int n2 = (n - 12) / 2;
        this.cwtz = new lfp(this.axfv, "Slayer scope near", SFPoint.ZERO, new SFSize(n2, 28), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyx, "NEARBY  -  closest to this camp");
        this.cwtz.pti().aaa(true, new slf(this));
        this.aal(this.cwtz);
        this.cwua = new lfp(this.axfv, "Slayer scope anywhere", SFPoint.ZERO, new SFSize(n2, 28), SFControlButton$Mode.Toggle, sFGuiDarkfall.awyx, "ANYWHERE  -  +30% Slayer points");
        this.cwua.pti().aaa(true, new slg(this));
        this.aal(this.cwua);
        this.cwui = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n2, 3), sFGuiDarkfall.annr.awhl);
        this.cwui.abw(cwuk);
        this.aal(this.cwui);
        this.cwui.bew(true);
        this.cwub = new lfp(this.axfv, "Slayer new postings", SFPoint.ZERO, new SFSize(180, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "New postings");
        this.cwub.pti().aaa(true, new slh(this));
        this.aal(this.cwub);
        this.cwtz.bew(true);
        this.cwua.bew(true);
        this.cwui.bew(true);
        this.cwub.bew(true);
    }

    void cam(boolean bl) {
        this.cwuh = bl;
        this.ypw();
    }

    private static String aad(SFSlayerConfig sFSlayerConfig) {
        int n = sFSlayerConfig == null ? 0 : Math.round(sFSlayerConfig.getAnywherePointsBonus() * 100.0f);
        return n > 0 ? "ANYWHERE  -  +" + n + "% Slayer points" : "ANYWHERE";
    }

    private static String bhg(float f) {
        if (f < 0.0f) {
            return "";
        }
        if (f < 1000.0f) {
            return Math.round(f / 50.0f) * 50 + " m";
        }
        return (float)Math.round(f / 100.0f) / 10.0f + " km";
    }

    private void ypt() {
        this.cwtz.bew(true);
        this.cwua.bew(true);
        this.cwui.bew(true);
        this.cwub.bew(true);
    }

    private static String aaa(slq slq2) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        if (!slq2.cozj || sFSlayerConfig == null || sFSlayerConfig.getAnywherePointsBonus() <= 0.0f) {
            return "";
        }
        return "  (+" + Math.round(sFSlayerConfig.getAnywherePointsBonus() * 100.0f) + "% points)";
    }

    private static int[] aaa(SFSlayerConfig sFSlayerConfig, slq slq2) {
        return slq2.cozl && sFSlayerConfig != null ? sFSlayerConfig.getStageThresholds(slq2.cozg, slq2.cozi) : null;
    }

    private static String aaa(int[] nArray, slq slq2) {
        int n = Math.max(0, slq2.cozi - slq2.cozh);
        int n2 = SFSlayerConfig.stageAt(nArray, n);
        if (slq2.cozh <= 0 || n2 >= nArray.length) {
            return "";
        }
        String string = n + "/" + nArray[n2] + " to stage " + (n2 + 1);
        return n2 > 0 ? "Stage " + n2 + " ready, " + string : string;
    }

    private static int aab(int[] nArray, slq slq2) {
        return nArray == null ? 0 : Math.max(1, SFSlayerConfig.stageAt(nArray, Math.max(0, slq2.cozi - slq2.cozh)));
    }

    private static int aaa(SFSlayerConfig sFSlayerConfig, rof rof2, int n, int n2, float f, int n3, slq slq2) {
        int n4 = sFSlayerConfig.getContractStagePoints(sFSlayerConfig.getTargetPricingHealth(rof2.cpap), rof2, n, n2, 0.0f, slq2 != null ? slq2.xip() : 0, slq2 != null ? slq2.cozn : 0, slq2 != null && slq2.cozm);
        return sFSlayerConfig.applyContractRarityToStagedPay(Math.round((float)n4 * (1.0f + f)), n3);
    }

    private static int aaa(SFSlayerConfig sFSlayerConfig, rof rof2, int[] nArray, int n, int n2) {
        return sFSlayerConfig.getStagedHandInXp(rof2, nArray, n, n2);
    }

    private static int aaa(SFSlayerConfig sFSlayerConfig, rof rof2, int[] nArray, int n, slq slq2) {
        return sFSlayerConfig.getStagedHandInXp(rof2, nArray, n, slq2.cozk, slq2.xip(), slq2.cozn);
    }

    private static int aab(SFSlayerConfig sFSlayerConfig, rof rof2, slq slq2) {
        return sFSlayerConfig.getContractHandInXp(rof2, slq2.cozi, 0, slq2.cozk, slq2.xip(), slq2.cozn);
    }

    private String aaa(SFSlayerConfig sFSlayerConfig, rof rof2, int n, slq slq2) {
        if (slq2 != null) {
            return String.valueOf(sla.aab(sFSlayerConfig, rof2, slq2));
        }
        rof rof3 = this.aae(sFSlayerConfig);
        if (rof3 != null && rof3.jrv == rof2.jrv) {
            return String.valueOf(sFSlayerConfig.getContractHandInXp(rof2, sFSlayerConfig.getGuideKills(), 0, n));
        }
        int n2 = sFSlayerConfig.getContractHandInXp(rof2, sFSlayerConfig.getContractKills(rof2, rof2.cpaq, n), 0, n);
        int n3 = sFSlayerConfig.getContractHandInXp(rof2, sFSlayerConfig.getContractKills(rof2, rof2.cpar, n), 0, n);
        return n3 > n2 ? n2 + " to " + n3 : String.valueOf(n2);
    }

    private static String aen(int[] nArray) {
        return sla.aab(nArray, "");
    }

    private static String aab(int[] nArray, String string) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < nArray.length; ++i) {
            stringBuilder.append(i == 0 ? "" : cwwb).append(nArray[i]).append(string);
        }
        return stringBuilder.toString();
    }

    private static int[] aaa(SFSlayerConfig sFSlayerConfig, rof rof2, int[] nArray, int n, float f, slq slq2) {
        int n2 = nArray.length;
        int[] nArray2 = new int[n2];
        for (int i = 1; i <= n2; ++i) {
            nArray2[i - 1] = f >= 0.0f ? sla.aaa(sFSlayerConfig, rof2, slq2 != null ? slq2.cozi : 0, i, f, n, slq2) : (slq2 != null ? sla.aaa(sFSlayerConfig, rof2, nArray, i, slq2) : sla.aaa(sFSlayerConfig, rof2, nArray, i, n));
        }
        return nArray2;
    }

    private static String aab(SFSlayerConfig sFSlayerConfig, rof rof2, int[] nArray, int n, float f, slq slq2) {
        return sla.aab(sla.aaa(sFSlayerConfig, rof2, nArray, n, f, slq2), sla.aaa(sFSlayerConfig, rof2, f >= 0.0f && slq2 == null));
    }

    private static String aac(SFSlayerConfig sFSlayerConfig, rof rof2, int[] nArray, int n, float f, slq slq2) {
        int[] nArray2 = sla.aaa(sFSlayerConfig, rof2, nArray, n, f, slq2);
        String string = sla.aaa(sFSlayerConfig, rof2, f >= 0.0f && slq2 == null);
        return nArray2[0] + string + " to " + nArray2[nArray2.length - 1] + string;
    }

    private List crn(String string) {
        ArrayList<slq> arrayList = new ArrayList<slq>();
        int[][] nArray = rnv.cmd(string);
        for (int i = 0; i < nArray.length; ++i) {
            slq slq2 = new slq();
            slq2.cozg = nArray[i][0];
            slq2.cozh = nArray[i][1];
            slq2.cozi = nArray[i][2];
            slq2.cozj = nArray[i].length > 3 && nArray[i][3] == 1;
            slq2.cozk = rnv.aec(nArray[i]);
            slq2.cozl = rnv.aed(nArray[i]);
            slq2.cozn = rnv.aee(nArray[i]);
            slq2.cozm = rnv.aef(nArray[i]);
            arrayList.add(slq2);
        }
        return arrayList;
    }

    void frl(int n) {
        slq slq2 = null;
        List list = this.crn(this.aan(this.cwvo));
        for (int i = 0; i < list.size(); ++i) {
            if (((slq)list.get((int)i)).cozg != n) continue;
            slq2 = (slq)list.get(i);
        }
        if (slq2 == null) {
            nhv.aav(3, "SFComponentJournalSlayerPanel", "confirmAbandon() contract " + n + " is no longer held - nothing to abandon");
            return;
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(n);
        String string = rof2 == null ? "Contract #" + n : sfl.adk(rof2.DisplayName, slq2.cozk);
        int n2 = Math.max(0, slq2.cozi - slq2.cozh);
        String string2 = hhp.akxx.aaa("slayer_abandon_confirm", new String[]{string, String.valueOf(n2), String.valueOf(slq2.cozi)});
        this.cwuz = n;
        this.cwuy = this.cwrm.aaa(string2, null, new kuw[]{cwuw, cwux}, null, cwuw, cwux, this.cwva);
    }

    private boolean ypu() {
        if (this.cwrn) {
            return true;
        }
        return this.lyu().aofx.ojx() && this.lyu().aofx.ylo() != null;
    }

    SFGUID ypv() {
        jok jok2 = this.lyu().aofx;
        return jok2.ojx() ? jok2.ylo() : null;
    }

    void cro(String string) {
        if (this.cwrm.anur != null && this.cwrm.anur.anyj != null) {
            this.cwrm.anur.anyj.cgz(string);
        } else {
            nhv.aav(3, "SFComponentJournalSlayerPanel", "printSlayerLine() no chat to print to: " + string);
        }
    }

    void frm(int n) {
        int n2;
        slq slq2 = null;
        List list = this.crn(this.aan(this.cwvo));
        for (int i = 0; i < list.size(); ++i) {
            if (((slq)list.get((int)i)).cozg != n) continue;
            slq2 = (slq)list.get(i);
        }
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(n);
        int[] nArray = slq2 == null || rof2 == null ? null : sla.aaa(sFSlayerConfig, slq2);
        int n3 = slq2 == null ? 0 : Math.max(0, slq2.cozi - slq2.cozh);
        int n4 = n2 = nArray == null ? 0 : SFSlayerConfig.stageAt(nArray, n3);
        if (nArray == null || n2 < 1 || n2 >= nArray.length || slq2.cozh <= 0) {
            nhv.aav(3, "SFComponentJournalSlayerPanel", "confirmHandIn() contract " + n + " has no stage to hand in now - nothing asked");
            return;
        }
        String string = sfl.adk(rof2.DisplayName, slq2.cozk);
        String string2 = hhp.akxx.aaa("slayer_handin_confirm", new String[]{string, String.valueOf(n2), String.valueOf(n3), String.valueOf(sla.aaa(sFSlayerConfig, rof2, nArray, n2, slq2)), String.valueOf(sla.aaa(sFSlayerConfig, rof2, slq2.cozi, n2, slq2.cozj ? sFSlayerConfig.getAnywherePointsBonus() : 0.0f, slq2.cozk, slq2)), String.valueOf(nArray[n2])});
        this.cwvc = n;
        this.cwvb = this.cwrm.aaa(string2, null, new kuw[]{cwuw, cwux}, null, cwuw, cwux, this.cwvd);
    }

    void ypw() {
        int n;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        int n2 = this.aam(this.cscw);
        int n3 = sFSlayerConfig == null ? 0 : sFSlayerConfig.getLevelForXp(n2);
        int n4 = rnv.aaa(this.aam(this.cscx), sFSlayerConfig);
        boolean bl = this.xhe();
        this.cwro.bdx((String)(bl ? "Slayer - level " + n3 + " - " + this.aam(this.crsq) + " points" : "Slayer - not enrolled"));
        this.cwrp.bdx((String)(bl ? this.aam(this.cwvp) + " contracts completed" : "A Slayer Master signs up new Slayers and teaches the skill."));
        List list = this.crn(this.aan(this.cwvo));
        if (!this.cwrn) {
            this.aaa(sFSlayerConfig, n3, list, n4, bl);
            return;
        }
        for (n = 0; n < 3; ++n) {
            boolean bl2 = n < list.size();
            this.cwus[n] = bl2 ? ((slq)list.get((int)n)).cozg : 0;
            this.cwut[n] = false;
            this.cwuv[n] = false;
            this.cwuq[n].bew(!bl2);
            this.cwur[n].bew(!bl2);
            this.cwuu[n].bew(true);
            if (!bl2) {
                this.cwuq[n].bdx("");
                continue;
            }
            slq slq2 = (slq)list.get(n);
            rof rof2 = sFSlayerConfig == null ? null : sFSlayerConfig.getTaskById(slq2.cozg);
            String string = rof2 == null ? "Contract #" + slq2.cozg : sfl.adk(rof2.DisplayName, slq2.cozk);
            int n5 = Math.max(0, slq2.cozi - slq2.cozh);
            this.cwut[n] = slq2.cozh <= 0;
            int[] nArray = sla.aaa(sFSlayerConfig, slq2);
            this.cwuv[n] = nArray != null && !this.cwut[n] && SFSlayerConfig.stageAt(nArray, n5) > 0;
            this.cwuq[n].bdx((this.cwut[n] ? string + "  -  DONE (" + slq2.cozi + " slain). Hand in at a board or Slayer Master." : (nArray != null ? string + "  -  " + sla.aaa(nArray, slq2) : string + "  -  " + n5 + " of " + slq2.cozi + " slain")) + sla.aaa(slq2));
            if (nArray != null && !this.cwut[n] && this.cwuq[n].pqk() > this.cwuq[n].ovl().W) {
                int n6 = SFSlayerConfig.stageAt(nArray, n5);
                this.cwuq[n].bdx(string + "  -  " + (n6 > 0 ? "Stage " + n6 + " ready" : n5 + "/" + nArray[Math.min(n6, nArray.length - 1)]));
            }
            this.cwur[n].setText("Abandon");
            this.cwur[n].bew(this.cwut[n]);
            this.cwuu[n].bew(!this.cwuv[n] || !this.ypu());
        }
        n = list.isEmpty() ? 1 : 0;
        this.cwrq.bew(n == 0);
        this.cwrq.bdx(n != 0 ? (!bl ? "No contracts - you are not a Slayer yet." : (this.cwrn ? "No contracts. Take one from the postings above." : "No contracts. Take one at a Slayer contract board.")) : "");
        this.cwvg.bew(this.cwrn || !bl);
        if (this.cwrn && this.cwrr != null) {
            this.cwrr.bdx("Your contracts   " + list.size() + " / " + n4);
        }
        this.aaa(sFSlayerConfig, n3, list, n4);
    }

    private void aaa(SFSlayerConfig sFSlayerConfig, int n, List list, int n2) {
        int n3;
        int n4;
        int n5;
        rof rof2;
        boolean bl = list.size() >= n2;
        boolean bl2 = this.xhe();
        if (!this.cwrn) {
            return;
        }
        this.cwvi.bew(true);
        this.can(!bl2);
        if (!bl2) {
            for (int i = 0; i < this.cwvh; ++i) {
                this.aaa(i, null, 0, list, bl, false);
            }
            this.ypt();
            return;
        }
        if (!this.cwty) {
            this.cwtx = rnv.fey(n);
        }
        if ((rof2 = this.aae(sFSlayerConfig)) != null) {
            this.cwtx = rof2.cpau;
        }
        this.cfbm.bdx("Slayer   level " + n + "   -   " + this.aam(this.crsq) + " points");
        this.aah(sFSlayerConfig, n);
        for (n5 = 1; n5 <= 5; ++n5) {
            n4 = n5 == this.cwtx ? 1 : 0;
            boolean bl3 = rnv.aox(n, n5);
            this.cwte[n5].acd(bl3 ? (n4 != 0 ? cwrc : cwrd) : cwrb);
            this.cwtf[n5].bdx(rnv.ffb(n5));
            this.cwtf[n5].abw(n4 != 0 ? cwrc : cwrd);
        }
        n5 = 166;
        n4 = this.ovl().H - 174;
        this.cwrv[1].ahl(10, n5);
        this.cwrv[1].abw(cwqz);
        this.cwrv[1].bew(false);
        this.cwrw[1].bew(true);
        this.cwrx[1].ahl(46, n5);
        this.cwrx[1].bdx(rnv.ffb(this.cwtx) + " contracts");
        this.cwrx[1].bew(false);
        this.cwry[1].ahl(16 + this.ovl().W - 32 - 210 - 6, n5);
        this.cwry[1].bdx("");
        this.cwry[1].bew(true);
        rnw rnw2 = rnw.cmg(this.aan(this.cwud));
        boolean bl4 = rof2 == null && rnw2 != null;
        for (n3 = 2; n3 <= 5; ++n3) {
            this.cwrv[n3].bew(true);
            this.cwrw[n3].bew(true);
            this.cwrx[n3].bew(true);
            this.cwry[n3].bew(true);
            this.cwrz[n3].bew(true);
        }
        n5 += 38;
        n3 = 0;
        this.cwub.bew(true);
        this.cwtz.bew(true);
        this.cwua.bew(true);
        this.cwui.bew(true);
        if (rof2 == null && !rnv.aox(n, this.cwtx)) {
            this.cwry[1].bdx("opens at Slayer level " + rnv.fez(this.cwtx));
            this.cwry[1].bew(false);
            this.cwrz[1].ahl(46, n5 + 1);
            this.cwrz[1].bdx(this.aaa(sFSlayerConfig == null ? null : sFSlayerConfig.getTasks(), this.cwtx));
            this.cwrz[1].bew(false);
        } else if (rnw2 == null) {
            this.cwrz[1].ahl(46, n5 + 1);
            this.cwrz[1].bdx("the postings are going up - a moment");
            this.cwrz[1].bew(false);
        } else {
            Object object;
            int[] nArray;
            String string;
            if (bl4) {
                int n6 = (this.ovl().W - 32 - 12) / 2;
                this.cwtz.ahl(16, n5);
                this.cwua.ahl(16 + n6 + 12, n5);
                this.cwua.setText(sla.aad(sFSlayerConfig));
                this.cwtz.bgn(!this.cwuh);
                this.cwua.bgn(this.cwuh);
                this.cwtz.acc(this.cwuh ? cwrd : cwrc);
                this.cwua.acc(this.cwuh ? cwrc : cwrd);
                this.cwui.ahl(this.cwuh ? 16 + n6 + 12 : 16, n5 + 28 + 1);
                this.cwtz.bew(false);
                this.cwua.bew(false);
                this.cwui.bew(false);
                n5 += 34;
            }
            String string2 = string = rnw2.coxv.length() > 0 ? rnw2.coxv : null;
            if (rof2 != null) {
                int[] nArray2 = new int[1];
                nArray = nArray2;
                nArray2[0] = rof2.jrv;
            } else {
                nArray = this.cwuh ? rnw2.aab(sFSlayerConfig, this.cwtx) : rnw2.aaa(sFSlayerConfig, this.cwtx);
            }
            int[] nArray3 = nArray;
            for (int i = 0; i < nArray3.length && n3 < this.cwvh && n5 + 30 <= n4; ++i) {
                int n7 = rof2 != null ? 0 : rnw2.aac(sFSlayerConfig, nArray3[i], n);
                this.aaa(n3, sFSlayerConfig.getTaskById(nArray3[i]), n5, list, bl, true, (String)(string == null ? "" : "   " + sla.bhg(sFSlayerConfig.getCampDistance(string, nArray3[i]))), n7);
                ++n3;
                n5 += 30;
            }
            if (rof2 != null) {
                object = "your first contract - View it, then Accept";
            } else if (bl) {
                object = "Your contract slots are full - finish or abandon a contract to take another.";
            } else if (n3 == 0) {
                object = this.cwuh ? "nothing else is posted at this tier - see the Nearby tab" : (string == null ? "no Slayer camp found near this board - see the Anywhere tab" : "nothing at this tier is hunted near this camp - see the Anywhere tab");
            } else {
                long l = Math.max(1L, (rnw2.xhc() - System.currentTimeMillis()) / 60000L);
                object = "free new postings in " + l + " min";
            }
            this.cwrz[1].ahl(46, n5 + 1);
            this.cwrz[1].bdx((String)object);
            this.cwrz[1].bew(false);
            this.cwuc = rnw2.xhd();
            this.cwub.setText((String)(this.cwuc == 0 ? "New postings (free)" : "New postings (" + this.cwuc + " points)"));
            this.cwub.ahl(this.ovl().W - 16 - 180, n5);
            this.cwub.bew(!this.xhe() || rof2 != null || bl);
        }
        for (int i = n3; i < this.cwvh; ++i) {
            this.aaa(i, null, 0, list, bl, false);
        }
        this.frn(n4 + 30 + 4);
        if (this.cwtw != 0) {
            this.cak(false);
        }
        this.aad(rof2);
    }

    private int ypx() {
        return this.cwvq == null ? 0 : this.aam(this.cwvq);
    }

    private rof aae(SFSlayerConfig sFSlayerConfig) {
        if (sFSlayerConfig == null || !sFSlayerConfig.isGuideEnabled() || this.ypx() != 2) {
            return null;
        }
        return sFSlayerConfig.getTaskById(sFSlayerConfig.getGuideTaskId());
    }

    private String aab(rof rof2, int n) {
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        rof rof3 = this.aae(sFSlayerConfig);
        if (rof3 != null && rof3.jrv == rof2.jrv) {
            return String.valueOf(sFSlayerConfig.getGuideKills());
        }
        if (this.aae(sFSlayerConfig, rof2)) {
            return sla.aen(sFSlayerConfig.getContractStageKills(rof2.jrv));
        }
        int n2 = sFSlayerConfig.getContractKills(rof2, rof2.cpaq, n);
        int n3 = sFSlayerConfig.getContractKills(rof2, rof2.cpar, n);
        return n3 > n2 ? n2 + "-" + n3 : String.valueOf(n2);
    }

    private boolean aae(SFSlayerConfig sFSlayerConfig, rof rof2) {
        rof rof3 = this.aae(sFSlayerConfig);
        return sFSlayerConfig != null && sFSlayerConfig.isStagedContract(rof2) && (rof3 == null || rof3.jrv != rof2.jrv);
    }

    private void aad(rof rof2) {
        try {
            int n;
            if (this.cwtu == null || this.cwvk == null) {
                return;
            }
            for (n = 0; n < this.cwvh; ++n) {
                if (this.cwvk[n] != null) continue;
                return;
            }
            if (this.cwvr == null) {
                this.cwvr = new sfi[this.cwvh];
                for (n = 0; n < this.cwvh; ++n) {
                    this.cwvr[n] = new sfi(this.axfv, this.cwvk[n], ((SFGuiDarkfall)this.axfv).awyx.bbug);
                }
                this.cwvs = new sfi(this.axfv, this.cwtu, ((SFGuiDarkfall)this.axfv).awyx.bbug);
            }
            n = this.cwtw != 0 ? 1 : 0;
            for (int i = 0; i < this.cwvh; ++i) {
                this.cwvr[i].setActive(rof2 != null && n == 0 && this.cwvm[i] == rof2.jrv);
            }
            this.cwvs.setActive(rof2 != null && n != 0 && this.cwtw == rof2.jrv);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFComponentJournalSlayerPanel", "refreshGuideFlashers() the guide pulse failed and is skipped - the board is unaffected: " + String.valueOf(runtimeException));
        }
    }

    private void ypy() {
        if (this.cwvr != null && this.cwvs != null) {
            for (int i = 0; i < this.cwvr.length; ++i) {
                this.cwvr[i].setActive(false);
            }
        }
        if (this.cwvs != null) {
            this.cwvs.setActive(false);
        }
    }

    private void aah(SFSlayerConfig sFSlayerConfig, int n) {
        boolean bl;
        int[] nArray;
        int n2 = this.aam(this.cscw);
        int[] nArray2 = nArray = sFSlayerConfig == null ? null : sFSlayerConfig.getXpTable();
        if (nArray == null || nArray.length == 0) {
            this.cijb.bew(true);
            this.cijc.bew(true);
            return;
        }
        this.cijb.bew(false);
        this.cijc.bew(false);
        int n3 = n <= 1 ? 0 : nArray[Math.min(n - 1, nArray.length) - 1];
        boolean bl2 = bl = n > nArray.length || n >= 100;
        if (bl) {
            qto.aaa(this.cijb, 1.0, 1.0);
            this.cijc.bdx(n2 + " slayer XP   -   fully ranked");
            return;
        }
        int n4 = nArray[n - 1];
        int n5 = Math.max(1, n4 - n3);
        qto.aaa(this.cijb, (double)(n2 - n3), n5);
        this.cijc.bdx(n2 - n3 + " / " + n5 + " to level " + (n + 1));
    }

    private void can(boolean bl) {
        int n;
        if (!this.cwrn) {
            return;
        }
        this.cwsy.bew(!bl);
        for (n = 0; n < this.cwsz.length; ++n) {
            this.cwsz[n].bew(!bl);
        }
        this.cwta.bew(!bl);
        this.cwtb.bew(!bl);
        this.cwtc.bew(!bl);
        this.cwtd.bew(!bl);
        this.cwrs.bew(bl);
        this.cwrt.bew(bl);
        this.cwro.bew(true);
        this.cwrp.bew(true);
        this.cfbm.bew(bl);
        this.cijb.bew(bl);
        this.cijc.bew(bl);
        this.cwru.bew(bl);
        this.cwrr.bew(bl);
        this.cwrq.bew(bl);
        this.cwvg.bew(true);
        for (n = 1; n <= 5; ++n) {
            this.cwte[n].bew(bl);
            this.cwtf[n].bew(bl);
            if (!bl) continue;
            this.cwrv[n].bew(true);
            this.cwrw[n].bew(true);
            this.cwrx[n].bew(true);
            this.cwry[n].bew(true);
            this.cwrz[n].bew(true);
        }
        if (bl) {
            for (n = 0; n < 3; ++n) {
                this.cwuq[n].bew(true);
                this.cwur[n].bew(true);
                this.cwuu[n].bew(true);
            }
        }
    }

    private String aaa(rof[] rofArray, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        for (int i = 0; rofArray != null && i < rofArray.length; ++i) {
            if (rofArray[i].cpau != n) continue;
            if (n2 == 4) {
                stringBuilder.append(", and more");
                break;
            }
            if (n2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(rofArray[i].DisplayName);
            ++n2;
        }
        return n2 == 0 ? "nothing is posted here yet" : stringBuilder.toString();
    }

    private void aaa(int n, rof rof2, int n2, List list, boolean bl, boolean bl2) {
        this.aaa(n, rof2, n2, list, bl, bl2, "");
    }

    private void aaa(int n, rof rof2, int n2, List list, boolean bl, boolean bl2, String string) {
        this.aaa(n, rof2, n2, list, bl, bl2, string, 0);
    }

    private void aaa(int n, rof rof2, int n2, List list, boolean bl, boolean bl2, String string, int n3) {
        boolean bl3;
        this.cwvl[n] = 0;
        this.cwvm[n] = 0;
        this.cwvn[n] = 0;
        if (!bl2 || rof2 == null) {
            this.cwvj[n].bew(true);
            this.cwvk[n].bew(true);
            if (this.cwsa != null && this.cwsa[n] != null) {
                this.cwsa[n].bew(true);
            }
            return;
        }
        boolean bl4 = false;
        for (int i = 0; i < list.size(); ++i) {
            if (((slq)list.get((int)i)).cozg != rof2.jrv) continue;
            bl4 = true;
        }
        String string2 = this.aab(rof2, n3);
        long l = System.currentTimeMillis();
        boolean bl5 = bl3 = !bl4 && this.aaa(rof2, l);
        String string3 = bl4 ? "   (held)" : (bl3 ? "   (handed in - back in " + rnw.afe(l) + " min)" : (bl ? "   (no free slot)" : ""));
        int n4 = 70;
        if (this.cwsa != null && this.cwsa[n] != null) {
            this.cwsa[n].ahl(30, n2 + 5);
            this.cwsa[n].abw(sfl.fpv(n3));
            this.cwsa[n].bew(false);
        }
        this.cwvj[n].ahl(n4, n2 + 4);
        String string4 = sfl.adk(rof2.DisplayName, n3) + (this.aae(SFGamelogicInfo.yrl(), rof2) ? "   " : "   x") + string2;
        sla.aaa(this.cwvj[n], string4 + string + string3, string4 + string3);
        this.cwvj[n].bew(false);
        boolean bl6 = this.xhe() && !bl4 && !bl3 && !bl;
        this.cwvk[n].ahl(this.ovl().W - 16 - 110, n2);
        this.cwvk[n].bew(!bl6);
        this.cwvl[n] = bl6 ? rof2.jrv : 0;
        this.cwvm[n] = rof2.jrv;
        this.cwvn[n] = rnv.ffe(n3);
    }

    private boolean aaa(rof rof2, long l) {
        if (this.aad(SFGamelogicInfo.yrl(), rof2)) {
            return false;
        }
        rnw rnw2 = rnw.cmg(this.aan(this.cwud));
        return rnw2 != null && rnw2.aak(rof2.jrv, l);
    }

    private void frn(int n) {
        int n2 = this.ovl().W - 32;
        this.cwru.ahl(10, n);
        this.cwru.bew(false);
        this.cwrr.ahl(70, n);
        n += 38;
        for (int i = 0; i < 3; ++i) {
            this.cwuq[i].ahl(70, n + 4);
            this.cwur[i].ahl(16 + n2 - 110, n);
            this.cwuu[i].ahl(16 + n2 - 220 - 8, n);
            if (this.cwuq[i].ovr()) continue;
            n += 30;
        }
        this.cwrq.ahl(70, n + 4);
        if (!this.cwrq.ovr()) {
            n += 30;
        }
        this.cwvg.bew(true);
    }

    private boolean xhe() {
        if (SFGamelogicInfo.sbz() == null) {
            return true;
        }
        int n = SFGamelogicInfo.sbz().arm("s_Slayer");
        if (n <= 0) {
            return true;
        }
        hsa hsa2 = hsa.cxo(n);
        return hsa2 != null && this.lyu().aofz.aag(hsa2) != null;
    }

    private int aam(now now2) {
        if (!(now2 instanceof nra)) {
            return 0;
        }
        return ((nra)now2).sti();
    }

    private String aan(now now2) {
        if (!(now2 instanceof nrt)) {
            return null;
        }
        return ((nrt)now2).suf();
    }

    SFGuiManagerDarkfall lyu() {
        return ((SFGuiDarkfall)this.axfv).mfz();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.ypw();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    private void bal(boolean bl) {
        now[] nowArray = new now[]{this.cwvo, this.cscx, this.cscw, this.crsq, this.cwvp, this.cwud, this.cwvq};
        if (!bl) {
            this.ypy();
        }
        for (int i = 0; i < nowArray.length; ++i) {
            if (nowArray[i] == null) continue;
            nowArray[i].sqw().aaa(bl, this.cwvt);
        }
        if (!this.cwrn) {
            this.lyu().aofx.oju().aaa(bl, this.cwvf);
        }
    }
}

