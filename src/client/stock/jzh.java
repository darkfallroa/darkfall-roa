// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.InvalidObjectException;
import java.util.Objects;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$ItemTier;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.SFComponentViewport$TypeOfBackgroundEnum;
import spenefett.gui.framework.components.SFComponentViewslit$TypeOfBackgroundEnum;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class jzh
extends lhy {
    static final kuw awth = new kuw(nfb.bqla);
    private static final kuw awti = new kuw(nfb.bqlb);
    private static final SFColorRGBA awtj = new SFColorRGBA(0.8f, 0.8f, 0.8f, 1.0f);
    public final jze awtk = new jze();
    private final ndk awtl = new jzi(this);
    private final lmh awtm = new jzj(this);
    public final kwy awtn = new kwz(hii.aldo, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public final kwy awto = new kwz(hii.aldh, hii.aldf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public final kyt awtp = new kyt(this.awto, hib.alad);
    public final kwy awtq;
    public final kwy awtr;
    public final kwy awts;
    public final kwy awtt;
    public final kwy awtu;
    public final kwy awtv;
    public final kwy awtw;
    public final kwy awtx;
    public final kwy awty;
    public final kwy awtz;
    public final kwy awua;
    public final kwy awub;
    public final kwy awuc;
    public final kwy awud;
    public final kwy awue;
    public final kwy awuf;
    public final kwy awug;
    public final kwy awuh;
    public final kwy awui;
    public final kwy awuj;
    public final kwy awuk;
    public final kwy awul;
    public final kwy awum;
    public final kwy awun;
    public final kwy awuo;
    public final kwy awup;
    public final kwy awuq;
    public final kwy awur;
    public final kwy awus;
    public final lbb awut;
    public final lbb awuu;
    public final lbb awuv;
    public final kyp awuw;
    public final kyp awux;
    public final kyp awuy;
    public final kyp awuz;
    public final kyp awva;
    public final kyp awvb;
    public final kyp awvc;
    public final kyp awvd;
    public final kyp awve;
    public final kyp awvf;
    public final kyp awvg;
    public final kyp cwel;
    public final kyp cwem;
    public final kyp cwen;
    public final kyp cweo;
    public final kyp cwep;
    public final kwy cweq;
    public final kyp cwer;
    public final kyp cwes;
    public final kyp cwet;
    public final kyp awvh;
    public final kyp cweu;
    public final kyp cwev;
    public final kyp cwew;
    public final kyp awvi;
    public final kyp awvj;
    public final kyp awvk;
    public final kyp awvl;
    public final kwy awvm;
    public final kwy awvn;
    public final kwy awvo;
    public final kwy awvp;
    public final kwy awvq;
    public final kwy awvr;
    public final kwy awvs;
    public final kwy awvt;
    public final kwy awvu;
    public final kwy awvv;
    public final kwy awvw;
    public final kwy awvx;
    public final kwy awvy;
    public final kwy awvz;
    public final kwy awwa;
    public final kwy awwb;
    public final kwy awwc;
    public final kwy awwd;
    public final kwy awwe;
    public final kwy awwf;
    public final kwy awwg;
    public final kwy awwh;
    public final kwy awwi;
    public final kwy awwj;
    public final kwy awwk;
    public final kwy awwl;
    public final kwy awwm;
    public final kwy awwn;
    public final kwy awwo;
    public final kwy awwp;
    public final kwy cftw;
    public final kwy awwq;
    public final kwy awwr;
    public final kwy awws;
    public final kwy awwt;
    public final kwy awwu;
    public final kwy awwv;
    public final kwy awww;
    public final kwy awwx;
    public final kwy cwex;
    public final kwy cwey;
    public final kwy cwez;
    public final kwy awwy;
    public final kwy awwz;
    public final kwy awxa;
    public final kwy awxb;
    public final kwy cftx;
    public final kwy cfty;
    public final kwy cftz;
    public final kwy cfua;
    public final kwy cfub;
    public final kwy cfuc;
    public final kwy awxc;
    public final kwy awxd;
    public final kwy awxe;
    public final kwy cfud;
    public final kwy cfue;
    public final kwy cfuf;
    public final kwy awxf;
    public final kwy awxg;
    public final kwy awxh;
    public final kwy awxi;
    public final kwy awxj;
    public final kwy awxk;
    public final kwy awxl;
    public final kwy awxm;
    public final kwy awxn;
    public final kwy awxo;
    public final kwy awxp;
    public final kwy awxq;
    public final kwy awxr;
    public final kwy awxs;
    public final kwy awxt;
    public final kwy awxu;
    public final kwy awxv;
    public final kwy awxw;
    public final kwy awxx;
    public final kwy awxy;
    public final kwy awxz;
    public final kwy awya;
    public final kwy awyb;
    public final kwy awyc;
    public final kwy awyd;
    public final kwy awye;
    public final kwy awyf;
    public final kwy awyg;
    public final kwy awyh;
    public final kwy awyi;
    public final kwy awyj;
    public final kwy awyk;
    public final kwy awyl;
    public final kod awym;
    public final kkv awyn;
    public final kkv awyo;
    public final kkv awyp;
    public final kkv awyq;
    public final lcp awyr;
    public final lfa awys;
    public final lfa awyt;
    public final lfa awyu;
    public final lfg awyv;
    public final lfg awyw;
    public final lfq awyx;
    public final lfg cwfa;
    public final lfq cwfb;
    public final lfq awyy;
    public final izd awyz;
    public final izd awza;
    public final izd awzb;
    public final izd awzc;
    public final icb awzd;
    public final kyn awze;
    public final kwy cipq;
    public final kwy awzf;
    public final kwy cwfc;
    public final kyp awzg;
    public final kyp awzh;
    public final kyp awzi;
    public final kwy awzj;
    public final kwy awzk;
    public final kwy awzl;
    public final kwy awzm;
    public final kwy awzn;
    public final kyn awzo;
    public final kyn awzp;
    public final kyn awzq;
    public final kyn awzr;
    public final kyn awzs;
    public final kyn awzt;
    public final kyn awzu;
    public final ldn awzv;
    public final ldn awzw;
    public final lap awzx;
    public final lap awzy;
    public final lap awzz;
    public final ley axaa;
    public final ley axab;
    public final lbb axac;
    public final lew axad;
    public final lew cwfd;
    public final lew axae;
    public final lew axaf;
    public final leu axag;
    public final leu axah;
    public final lcr axai;
    lfg axaj;
    lfg cwfe;
    lfg axak;
    public final lfq axal;
    public final lfq cwff;
    public final lfq axam;
    public final lfv axan;
    public final lfv axao;
    public final ldx axap;
    public final ldg axaq;
    public final lbb axar;
    public final lbb axas;
    public final kpe axat;
    public final kpe axau;
    public final koy axav;
    public final kpa axaw;
    public final kdv axax;
    public final kdv axay;
    public final kdv axaz;
    public final kdv axba;
    public final kdv cfug;
    public final kdv axbb;
    public final kdv axbc;
    public final kdv axbd;
    public final kdv axbe;
    public final kdv axbf;
    public final kdv axbg;
    public final kdv axbh;
    public final kdv axbi;
    public final kdv cwfg;
    public final kdv cwfh;
    public final kdv cwfi;
    public final kdv axbj;
    public final kdv axbk;
    public final kdv axbl;
    public final kdv axbm;
    public final kdv axbn;
    public final kdv axbo;
    public final kdv axbp;
    public final kdv cfuh;
    public final kdv cfui;
    public final kdv cfuj;
    public final kdv axbq;
    public final kdv axbr;
    public final kdv cfuk;
    public final kdv cful;
    public final kdv cfum;
    public final kdv cfun;
    public final kdv cfuo;
    public final kdv cfup;
    public final kdv axbs;
    public final kdv axbt;
    public final kdv axbu;
    public final kdv axbv;
    public kbb axbw;
    public final kpz axbx;
    public final lbb axby;
    public final lem axbz;
    public final ldx axca;
    public final krf axcb;
    public final kri axcc;
    public final kri axcd;
    public final lbb axce;
    public final krf axcf;
    public final kzx axcg;
    public final kze axch;
    public final krj axci;
    public final krj axcj;
    public final kzv axck;
    public final kuy axcl;
    public final kwy clrc;
    public final kwy clrd;
    public final kuy clre;
    public final kwy clrf;
    public final kwy clrg;
    public final kwy clrh;
    public final kwy clri;
    public final lda axcm;
    public final lda axcn;
    public final ixl axco;
    public final kwo cwfj;
    public final ixl axcp;
    public final kkv axcq;
    public final kkv chis;
    public final kkv axcr;
    public final kkv axcs;
    public final kkv axct;
    public final kee axcu;
    public final jzr axcv;
    public final jzr chit;
    public final jzr axcw;
    public final kkv axcx;
    public final kee axcy;
    private final ndk axcz;
    private final ndk axda;
    public final kqf axdb;
    public final ldk axdc;
    private hvg axdd;
    boolean Initialized;
    kdw axde;
    public final kkv axdf;

    public static final SFColorRGBA[] bcr(String string) {
        try {
            byte[] byArray = lqq.bev("bitmap/" + string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            lqm lqm2 = new lqm();
            lqm2.aaa(byteArrayInputStream);
            if (lqm2.qlq() != 24) {
                throw new InvalidObjectException("expected 24 bits per pixel");
            }
            if (lqm2.ovu() != 1) {
                throw new InvalidObjectException("expected 1 pixel height");
            }
            byteArrayInputStream.close();
            byte[] byArray2 = lqm2.qlr();
            SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[lqm2.ovt()];
            int n = 0;
            for (int i = 0; i < sFColorRGBAArray.length; ++i) {
                int n2 = byArray2[n++] & 0xFF;
                int n3 = byArray2[n++] & 0xFF;
                int n4 = byArray2[n++] & 0xFF;
                sFColorRGBAArray[i] = new SFColorRGBA((float)n4 / 255.0f, (float)n3 / 255.0f, (float)n2 / 255.0f, 1.0f);
            }
            return sFColorRGBAArray;
        }
        catch (Exception exception) {
            return new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE};
        }
    }

    private kyp aab(kbp kbp2, SFColorRGBA sFColorRGBA) {
        return new kyp(kbp2, sFColorRGBA, sFColorRGBA.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false, new SFSize(1, 1));
    }

    private static nki aag(String string, int n, int n2, boolean bl) {
        String string2 = "gui/button/row/" + string + ".dds";
        return bl ? new nki(n, n2, string2, string2, true, false) : new nki(n, n2, string2, string2);
    }

    public final kdv atl(float f) {
        return new kdv(new kwz(this.awtk.awit, jze.aaa(SFResourceConstants$ItemTier.byRank(f)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true));
    }

    public final kdv abm(SFColorRGBA sFColorRGBA) {
        return new kdv(new kxa(this.awtk.awit, sFColorRGBA, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
    }

    public jzh(lhs lhs2, lid lid2, SFSize sFSize) {
        super(lhs2, new kby(awtj), lid2, sFSize);
        this.awtq = new kwz(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awtr = new kwz(this.awtk.awin, jze.awkv, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awts = new kwz(this.awtk.awic, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awtt = new kxa(this.awtk.awin, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awtu = new kxa(this.awtk.awin, jze.awku, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awtv = new kxa(this.awtk.awin, jze.awku, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awtw = new kxa(this.awtk.awit, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awtx = new kxa(this.awtk.awin, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awty = new kxa(this.awtk.awin, new SFColorRGBA(0.78431374f, 0.78431374f, 0.78431374f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awtz = new kxa(this.awtk.awin, new SFColorRGBA(1.0f, 1.0f, 0.0f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awua = new kxa(this.awtk.awin, new SFColorRGBA(1.0f, 0.0f, 0.0f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awub = new kxa(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awuc = new kxa(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awud = new kxa(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.awue = new kxa(this.awtk.awin, jze.awkv, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awuf = new kxa(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awug = new kwz(new kbp("Arial", 11, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awuh = new kwz(new kbp("Arial", 10, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awui = new kwz(new kbp("Ariel", 8, 600, false), jze.awkt, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awuj = new kwz(new kbp("Arial", 9, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awuk = new kwz(new kbp("Arial", 9, 800, false), SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awul = new kwz(new kbp("Arial", 10, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awum = new kwz(new kbp("Arial", 10, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awun = new kwz(new kbp("Arial", 9, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awuo = new kwz(new kbp("Arial", 9, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awup = new kwz(new kbp("Arial", 9, 800, false), jze.awkt, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awuq = new kwz(new kbp("Ariel", 8, 500, false), jze.awkt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awur = new kwz(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awus = new kwz(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awut = new lbb(this.awtk.awmg, this.awtk.awnd);
        this.awuu = new lbb(new nkh(512, 512, "gui/background/edit_background.dds", true, true), new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f));
        this.awuv = new lbb(this.awtk.awmi, this.awtk.awnd);
        this.awuw = new kyp(this.awtk.awin, new SFColorRGBA(new Color(255, 255, 255)), jze.awkw.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awni);
        this.awux = new kyp(this.awtk.awin, new SFColorRGBA(new Color(0, 93, 255)), jze.awkw.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awni);
        this.awuy = new kyp(this.awtk.awin, new SFColorRGBA(new Color(255, 0, 250)), jze.awkw.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awni);
        this.awuz = new kyp(this.awtk.awin, new SFColorRGBA(new Color(255, 0, 0)), sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awni);
        this.awva = new kyp(this.awtk.awin, sjj.cwcb, sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awni);
        this.awvb = new kyp(this.awtk.awie, sjj.cwcr, sjj.cwct, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.awvc = new kyp(this.awtk.awif, sjj.cwcr, sjj.cwct, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.awvd = new kyp(this.awtk.awig, sjj.cwcr, sjj.cwct, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.awve = new kyp(this.awtk.awih, sjj.cwcr, sjj.cwct, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.awvf = new kyp(this.awtk.awin, sjj.cwcb, sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, this.awtk.awni);
        this.awvg = new kyp(this.awtk.awin, sjj.cwcb, sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, true, this.awtk.awni);
        this.cwel = this.aab(this.awtk.awin, sjj.cwcb);
        this.cwem = this.aab(this.awtk.awin, sjj.cwby);
        this.cwen = this.aab(this.awtk.awim, sjj.cwce);
        this.cweo = this.aab(this.awtk.awin, sjj.cwcb);
        this.cwep = this.aab(this.awtk.awim, sjj.cwcb);
        this.cweq = new kwz(this.awtk.awin, sjj.cwcj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.cwer = new kyp(this.awtk.awin, jze.awlm, jze.awlm.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.cwes = new kyp(this.awtk.awin, sjj.cwcj, sjj.cwcj.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.BOTTOM, true, new SFSize(1, 1));
        this.cwet = new kyp(this.awtk.awip, sjj.cwcb, sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.awvh = new kyp(this.awtk.awiz, jze.awlm, sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awnk);
        this.cweu = new kyp(this.awtk.awiz, sjj.cwcq, sjj.cwct, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.cwev = new kyp(this.awtk.awim, sjj.cwcr, sjj.cwct, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.cwew = new kyp(this.awtk.awin, sjj.cwcr, sjj.cwct, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, new SFSize(1, 1));
        this.awvi = new kyp(this.awtk.awiz, sjj.cwcb, sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awnk);
        this.awvj = new kyp(this.awtk.awiz, jze.awlp, jze.awlp.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awnk);
        this.awvk = new kyp(this.awtk.awja, sjj.cwcb, sjj.cwcb.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, this.awtk.awnk);
        this.awvl = new kyp(this.awtk.awjb, jze.awku, jze.awku.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.awtk.awnk);
        this.awvm = new kxa(new kbp("Arial", 7, 400, false), jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awvn = new kxa(new kbp("Arial", 7, 400, false), jze.awle, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awvo = new kxa(new kbp("Arial", 7, 400, false), jze.awku, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.BOTTOM);
        this.awvp = new kxa(new kbp("Arial", 7, 400, false), jze.awle, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.BOTTOM);
        this.awvq = new kxa(new kbp("Tahoma", 6, 1200, false), jze.awlz, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awvr = new kxa(this.awtk.awiq, jze.awku, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awvs = new kwz(this.awtk.awip, jze.awku, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awvt = new kwz(this.awtk.awip, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awvu = new kxa(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awvv = new kxa(this.awtk.awin, jze.awly, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awvw = new kxa(this.awtk.awin, jze.awlk, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awvx = new kxa(this.awtk.awiv, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awvy = new kxa(this.awtk.awiv, jze.awku, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awvz = new kxa(this.awtk.cwee, jze.awks, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awwa = new kxa(this.awtk.cwee, jze.awkr, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awwb = new kwz(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awwc = new kxa(this.awtk.awit, jze.awkw, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awwd = new kxa(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awwe = new kwz(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awwf = new kwz(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awwg = new kwz(this.awtk.awid, jze.awkv, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.awwh = new kxa(this.awtk.awim, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.BOTTOM);
        this.awwi = new kxa(this.awtk.awiu, jze.awls, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwj = new kxa(this.awtk.awin, jze.awlw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwk = new kxa(this.awtk.awin, jze.awlv, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwl = new kxa(this.awtk.awin, jze.awly, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwm = new kxa(this.awtk.awin, jze.awls, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwn = new kxa(this.awtk.awit, jze.awls, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwo = new kxa(this.awtk.awil, jze.awlt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwp = new kxa(this.awtk.awin, jze.awlt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cftw = new kxa(this.awtk.awin, jze.awlt, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwq = new kxa(this.awtk.awin, jze.awlx, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwr = new kxa(this.awtk.awin, jze.awlt, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awws = new kxa(this.awtk.awin, jze.awlv, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwt = new kxa(this.awtk.awin, jze.awlx, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwu = new kxa(this.awtk.awin, jze.awly, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwv = new kxa(this.awtk.awin, jze.awlx, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awww = new kxa(this.awtk.awin, jze.awly, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwx = new kxa(this.awtk.awin, jze.awlv, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cwex = new kxa(this.awtk.awin, new SFColorRGBA(0.8f, 0.52f, 1.0f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cwey = new kxa(this.awtk.awin, new SFColorRGBA(0.45f, 0.9f, 0.4f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cwez = new kxa(this.awtk.awin, new SFColorRGBA(0.85f, 0.62f, 0.4f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwy = new kxa(this.awtk.awij, jze.awls, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awwz = new kwz(this.awtk.awin, jze.awlr, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awxa = new kwz(this.awtk.awin, jze.awlt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awxb = new kxa(this.awtk.awin, jze.awly, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.cftx = new kxa(this.awtk.awin, jze.cfts, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.cfty = new kxa(this.awtk.awin, jze.cftt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cftz = new kxa(this.awtk.awin, jze.cftt, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cfua = new kxa(this.awtk.awil, jze.cftt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cfub = new kwz(this.awtk.awil, jze.cftt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.cfuc = new kwz(this.awtk.awin, jze.cftt, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awxc = new kxa(new kbp("Arial", 8, 600, false), jze.awly, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awxd = new kxa(this.awtk.awit, jze.awlu, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awxe = new kxa(this.awtk.awiu, jze.awlu, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cfud = new kxa(this.awtk.awit, jze.cftu, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cfue = new kxa(this.awtk.awiu, jze.cftu, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cfuf = new kxa(new kbp("Arial", 9, 600, true), jze.cftv, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.awxf = new kxa(this.awtk.awis, jze.awlq, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awxg = new kxa(new kbp("Arial", 3, 400, false), jze.awll, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awxh = new kxa(new kbp("Arial", 3, 400, false), jze.awll, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awxi = new kxa(this.awtk.awjh, jze.awlf, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxj = new kxa(this.awtk.awjh, jze.awlf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxk = new kxa(this.awtk.awjf, jze.awlg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxl = new kxa(this.awtk.awjf, jze.awlh, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxm = new kxa(this.awtk.awjf, jze.awli, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxn = new kxa(this.awtk.awjf, jze.awlj, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxo = new kxa(this.awtk.awjf, jze.awlk, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxp = new kxa(this.awtk.awjf, jze.awlf, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxq = new kxa(this.awtk.awjf, jze.awli, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxr = new kxa(this.awtk.awjf, jze.awlj, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxs = new kxa(this.awtk.awjf, jze.awlf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxt = new kxa(this.awtk.awjf, jze.awli, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxu = new kxa(this.awtk.awjf, jze.awlj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxv = new kxa(this.awtk.awji, jze.awli, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxw = new kxa(this.awtk.awji, jze.awlf, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxx = new kxa(this.awtk.awjj, jze.awlf, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxy = new kxa(this.awtk.awjg, jze.awlh, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awxz = new kxa(this.awtk.awjf, jze.awlg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awya = new kxa(this.awtk.awjg, jze.awlh, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awyb = new kxa(this.awtk.awjg, jze.awlk, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awyc = new kxa(this.awtk.awjf, jze.awlg, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awyd = new kxa(this.awtk.awiq, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awye = new kxa(new kbp("Arial", 14, 800, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awyf = new kxa(this.awtk.awiq, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awyg = new kwz(this.awtk.awiq, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awyh = new kwz(this.awtk.awiq, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awyi = new kxa(new kbp("Arial", 11, 800, true), new SFColorRGBA(new Color(100, 146, 255)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.awyj = new kwz(new kbp("Arial", 11, 800, true), SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awyk = new kxa(new kbp("Arial", 12, 800, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awyl = new kxa(this.awtk.awiq, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.awym = new kod(this.awtk.awkj, this.awtk.awkl, this.awtk.awkc);
        this.awyn = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 4, 4, "gui/border/control/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 4, "gui/border/control/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 4, 4, "gui/border/control/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 4, 4, "gui/border/control/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 4, 4, "gui/border/control/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 4, "gui/border/control/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 4, 4, "gui/border/control/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 4, 4, "gui/border/control/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.awyo = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 4, 4, "gui/border/control/corner_top_left_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 4, "gui/border/control/edge_top_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 4, 4, "gui/border/control/corner_top_right_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 4, 4, "gui/border/control/edge_right_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 4, 4, "gui/border/control/corner_bottom_right_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 4, "gui/border/control/edge_bottom_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 4, 4, "gui/border/control/corner_bottom_left_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 4, 4, "gui/border/control/edge_left_active", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.awyp = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 4, "gui/border/hud/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 4, "gui/border/hud/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 4, "gui/border/hud/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 24, "gui/border/hud/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 4, "gui/border/hud/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 4, "gui/border/hud/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 4, "gui/border/hud/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 24, "gui/border/hud/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.awyq = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_TOP, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None), new SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection.EDGE_LEFT, nkh.btxu, null, SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.awyr = new lcp(this.awym, this.awtk.awko, this.awtk.awkb, this.awtk.awkd, this.awtk.awke, this.awtk.awkf);
        this.awys = new lfa(this.awyr, this.awtk.awnn, this.awtk.awnp, this.awvu);
        this.awyt = new lfa(this.awyr, this.awtk.awno, this.awtk.awnp, this.awvu);
        this.awyu = new lfa(this.awyr, new nki(16, 16, "gui/button/checkbox/unchecked.dds", "gui/button/checkbox/checked.dds"), this.awtk.awnp, this.awuj);
        this.awyv = new lfg(this.awyr, new lfh[]{new lfh(new int[]{5, 64, 5}), new lfh(new int[]{5, 32, 5})}, new nki[][]{{this.awtk.awoc, this.awtk.awod, this.awtk.awoe}, {this.awtk.awof, this.awtk.awog, this.awtk.awoh}, {this.awtk.awoi, this.awtk.awoj, this.awtk.awok}}, new SFPoint(1, 1));
        this.awyw = new lfg(this.awyr, new lfh[]{new lfh(new int[]{this.awtk.awnq.W, this.awtk.awnr.W, this.awtk.awns.W}), new lfh(new int[]{this.awtk.awnq.H, this.awtk.awnr.H, this.awtk.awns.H})}, new nki[][]{{this.awtk.awnt, this.awtk.awnu, this.awtk.awnv}, {this.awtk.awnw, this.awtk.awnx, this.awtk.awny}, {this.awtk.awnz, this.awtk.awoa, this.awtk.awob}}, new SFPoint(1, 1));
        this.awyx = new lfq(this.awyw, this.awwd, 2, 2, 2, 2, this.awtk.awjo);
        this.cwfa = new lfg(this.awyr, new lfh[]{new lfh(new int[]{5, 64, 5}), new lfh(new int[]{5, 32, 5})}, new nki[][]{{jzh.aag("corner_top_left", 5, 5, false), jzh.aag("edge_top", 5, 5, false), jzh.aag("corner_top_right", 5, 5, false)}, {jzh.aag("edge_left", 5, 5, false), jzh.aag("middle", 64, 32, true), jzh.aag("edge_right", 5, 5, false)}, {jzh.aag("corner_bottom_left", 5, 5, false), jzh.aag("edge_bottom", 5, 5, false), jzh.aag("corner_bottom_right", 5, 5, false)}}, new SFPoint(1, 1));
        this.cwfb = new lfq(this.cwfa, this.awvu, 12, 2, 2, 2, this.awtk.awjo);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awyy = new lfq(this.awyw, this.awwd, 5, 3, 5, 3, this.awtk.awjo);
        this.awyz = new izd(new kxa(this.awtk.awjc, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
        this.awza = new izd(new kxa(this.awtk.awjd, jze.awkv, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
        this.awzb = new izd(new kxa(this.awtk.awje, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
        this.awzc = new izd(new kxa(this.awtk.awje, jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
        nkh nkh2 = this.awtk.awne;
        nkh nkh3 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzd = new icb(this.awut, this.awub, nkh2, nkh3, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh4 = this.awtk.awne;
        nkh nkh5 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awze = new kyn(laz.bbdj, this.awub, nkh4, nkh5, 2, 2, this.awtk.awhm, this.awtk.awnh);
        this.cipq = new kxa(this.awtk.cipp, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.awzf = new kwz(this.awtk.awin, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.cwfc = new kwz(this.awtk.awim, jze.awkw, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awzg = new kyp(this.awtk.awii, jze.awkx, jze.awkx.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false, this.awtk.awni);
        this.awzh = new kyp(this.awtk.awim, jze.awky, jze.awky.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false, this.awtk.awni);
        this.awzi = new kyp(this.awtk.awin, jze.awky, jze.awky.newShiftedBy(this.awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false, this.awtk.awni);
        this.awzj = new kwz(this.awtk.awio, jze.awkz, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awzk = new kwz(this.awtk.awio, jze.awla, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awzl = new kwz(this.awtk.awio, jze.awlb, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awzm = new kwz(this.awtk.awio, jze.awlc, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.awzn = new kwz(this.awtk.awio, jze.awld, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        nkh nkh6 = this.awtk.awne;
        nkh nkh7 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzo = new kyn(laz.bbdj, this.awzf, nkh6, nkh7, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh8 = this.awtk.awne;
        nkh nkh9 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzp = new kyn(laz.bbdj, this.awub, nkh8, nkh9, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh10 = this.awtk.awne;
        nkh nkh11 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzq = new kyn(this.awuu, this.awzf, nkh10, nkh11, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh12 = this.awtk.awne;
        nkh nkh13 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzr = new kyn(this.awuu, this.awub, nkh12, nkh13, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh14 = this.awtk.awne;
        nkh nkh15 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzs = new kyn(this.awuu, this.awub, nkh14, nkh15, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh16 = this.awtk.awne;
        nkh nkh17 = this.awtk.awsa;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzt = new kyn(this.awuu, this.awus, nkh16, nkh17, 2, 2, this.awtk.awhm, this.awtk.awnh);
        nkh nkh18 = this.awtk.awne;
        nkh nkh19 = this.awtk.awsb;
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.awzu = new kyn(laz.bbdj, this.awus, nkh18, nkh19, 2, 2, this.awtk.awhm, this.awtk.awnh);
        this.awzv = new ldn(SFDimension.HORIZONTAL, this.awym, this.awyr, this.awtk.awrm, this.awtk.awrl, this.awtk.awro, this.awtk.awrn, jzh.aaa(this.awyr, SFDimension.HORIZONTAL, this.awtk.awrr, this.awtk.awrq, this.awtk.awrp));
        this.awzw = new ldn(SFDimension.VERTICAL, this.awym, this.awyr, this.awtk.awru, this.awtk.awrt, this.awtk.awrw, this.awtk.awrv, jzh.aaa(this.awyr, SFDimension.VERTICAL, this.awtk.awrz, this.awtk.awry, this.awtk.awrx));
        this.awzx = new lap(SFComponentViewport$TypeOfBackgroundEnum.Watermark, this.awut, this.awtk.awrs, new ldn[]{this.awzv, this.awzw});
        this.awzy = new lap(SFComponentViewport$TypeOfBackgroundEnum.Watermark, this.awuv, this.awtk.awrs, new ldn[]{this.awzv, this.awzw});
        this.awzz = new lap(SFComponentViewport$TypeOfBackgroundEnum.Watermark, laz.bbdj, this.awtk.awrs, new ldn[]{this.awzv, this.awzw});
        this.axaa = new ley(this.awym, this.awyn);
        this.axab = new ley(this.awym, this.awyq);
        this.axac = new lbb(this.awtk.awmg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.axad = new lew(this.axaa, this.awzx);
        this.cwfd = new lew(this.axab, this.awzx);
        this.axae = new lew(this.axab, this.awzy);
        this.axaf = new lew(this.axaa, this.awzy);
        this.axag = new leu(this.axad, this.awze);
        this.axah = new leu(this.axad, this.awzu);
        this.axai = new lcr(this.axad, this.awzd);
        lfh[] lfhArray = new lfh[2];
        int[] nArray = new int[3];
        Objects.requireNonNull(this.awtk);
        nArray[0] = 16;
        nArray[1] = 1;
        Objects.requireNonNull(this.awtk);
        nArray[2] = 16;
        lfhArray[0] = new lfh(nArray);
        lfhArray[1] = new lfh(this.awtk.awoq);
        this.axaj = new lfg(this.awyr, lfhArray, new nki[][]{{this.awtk.awpb, this.awtk.awpc, this.awtk.awpa}}, new SFPoint(1, 0));
        this.cwfe = new lfg(this.awyr, new lfh[]{new lfh(new int[]{this.awtk.cwej, 1, this.awtk.cwej}), new lfh(this.awtk.awoq)}, new nki[][]{{this.awtk.awpb, this.awtk.awpc, this.awtk.awpa}}, new SFPoint(1, 0));
        lfh[] lfhArray2 = new lfh[2];
        int[] nArray2 = new int[3];
        Objects.requireNonNull(this.awtk);
        nArray2[0] = 16;
        nArray2[1] = 1;
        Objects.requireNonNull(this.awtk);
        nArray2[2] = 16;
        lfhArray2[0] = new lfh(nArray2);
        Objects.requireNonNull(this.awtk);
        lfhArray2[1] = new lfh(16);
        this.axak = new lfg(this.awyr, lfhArray2, new nki[][]{{this.awtk.awps, this.awtk.awpt, this.awtk.awpr}}, new SFPoint(1, 0));
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.axal = new lfq(this.axaj, this.awwd, 16, 0, 16, 0, this.awtk.awjo);
        this.cwff = new lfq(this.cwfe, this.awwd, this.awtk.cwej, 0, this.awtk.cwej, 0, this.awtk.awjo);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.axam = new lfq(this.axak, this.awwh, 16, 0, 16, 0, this.awtk.awjo);
        this.axan = new lfv(this.awyr, this.awtk.awqa, this.awtk.awqb);
        this.axao = new lfv(this.awyr, this.awtk.awqg, this.awtk.awqh);
        this.axap = new ldx(this.awym, SFDimension.VERTICAL, this.awtk.awjx, this.awtk.awjy, this.awtk.awjz, SFColorRGBA.COLORSHIFT_NEUTRAL, this.awtk.awka, this.awtk.awju);
        this.axaq = new ldg(this.awyr, this.axap);
        this.axar = new lbb(jze.awjn, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.axas = new lbb(jze.awjn, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.axat = new kpe(this.awut, this.awtk.awsu, this.awtk.awsw, this.awtk.awsv);
        this.axau = new kpe(laz.bbdj, this.awtk.awsu, this.awtk.awsw, this.awtk.awsv);
        this.axav = new koy(this.axat, this.awyx, nfb.bqlc, this.awtk.awsy, nfb.bqlh, this.awtk.awsy, nfb.bqlj, this.awtk.awsy, nfb.bqwv, this.awtk.awsx, nfb.bqli, nfb.bqla, nfb.bqlb);
        this.axaw = new kpa(this.axav, this.axaf);
        this.axax = new kdv(this.awxb);
        this.axay = new kdv(this.awwy);
        this.axaz = new kdv(this.awwo);
        this.axba = new kdv(this.awwp);
        this.cfug = new kdv(this.cftw);
        this.axbb = new kdv(this.awxa);
        this.axbc = new kdv(this.awws);
        this.axbd = new kdv(this.awwq);
        this.axbe = new kdv(this.awwt);
        this.axbf = new kdv(this.awwu);
        this.axbg = new kdv(this.awwv);
        this.axbh = new kdv(this.awww);
        this.axbi = new kdv(this.awwx);
        this.cwfg = new kdv(this.cwex);
        this.cwfh = new kdv(this.cwey);
        this.cwfi = new kdv(this.cwez);
        this.axbj = new kdv(this.awwj);
        this.axbk = new kdv(this.awwk);
        this.axbl = new kdv(this.awwm);
        this.axbm = new kdv(this.awwl);
        this.axbn = new kdv(this.awwn);
        this.axbo = new kdv(this.awxd);
        this.axbp = new kdv(this.awxe);
        this.cfuh = new kdv(this.cfud);
        this.cfui = new kdv(this.cfue);
        this.cfuj = new kdv(this.cfuf);
        this.axbq = new kdv(this.awwz);
        this.axbr = new kdv(this.awxb);
        this.cfuk = new kdv(this.cftx);
        this.cful = new kdv(this.cfua);
        this.cfum = new kdv(this.cfub);
        this.cfun = new kdv(this.cfuc);
        this.cfuo = new kdv(this.cfty);
        this.cfup = new kdv(this.cftz);
        this.axbs = new kdv(this.awxc);
        this.axbt = new kdv(this.awxg);
        this.axbu = new kdv(this.awxf);
        this.axbv = new kdv(this.awxh);
        this.axbw = new kbb(new lbb(this.awtk.awre, this.awtk.awri), this.awtk.awrh, null, this.awtk.awrf, null, 0);
        this.axbx = new kpz(laz.bbdj);
        this.axby = new lbb(jze.awjn, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.axbz = new lem(this.awym, this.awyn, this.awze, this.awyr, this.awtk.awru, this.awtk.awrt);
        this.axca = new ldx(this.awym, SFDimension.HORIZONTAL, this.awtk.awjp, this.awtk.awjq, this.awtk.awjr, this.awtk.awjs, this.awtk.awjt, this.awtk.awju);
        this.axcb = new krf(this.axbx);
        this.axcc = new kri(this.axcb, 24, SFColorRGBA.COLORSHIFT_NEUTRAL, this.awtk.awkp, this.awtk.awkl, this.awtk.awkj, nkh.btxu, new nkh(124, 24, "gui/border/context_button_border_background.dds", true, true));
        this.axcd = new kri(this.axcb, 24, SFColorRGBA.COLORSHIFT_NEUTRAL, this.awtk.awkp, this.awtk.awkl, this.awtk.awkj, nkh.btxu, this.awtk.awsb);
        this.axce = new lbb(this.awtk.awmj, this.awtk.awnd);
        this.axcf = new krf(this.axbx);
        this.axcg = new kzx(this.awyr, this.awtk.awsf, this.awtk.awsg, this.awtk.awsh, this.awtk.awsi, this.awtk.awsj, null, null, null);
        this.axch = new kze(this.axcf, this.axcg);
        this.axci = new krj(this.awub, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.axcj = new krj(this.awue, SFColorRGBA.COLORSHIFT_NEUTRAL);
        nkh nkh20 = this.awtk.awsb;
        SFColorRGBA sFColorRGBA = this.awtk.awkl;
        Objects.requireNonNull(this.awtk);
        this.axck = new kzv(this.axch, nkh20, sFColorRGBA, 16);
        this.axcl = new kuy(this.axat, this.awyx, this.awtk.awsy, this.awvs, this.awwb, this.awys);
        this.clrc = new kwz(this.awtk.awip, jze.awle, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.clrd = new kwz(this.awtk.awin, jze.awkv, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.clre = new kuy(this.axat, this.awyx, this.awtk.awsy, this.clrc, this.clrd, this.awys);
        this.clrf = new kwz(this.awtk.awin, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.clrg = new kwz(this.awtk.awin, jze.awle, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.clrh = new kwz(this.awtk.awin, jze.awla, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.clri = new kwz(this.awtk.awin, jze.awkv, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.axcm = new lda(this.awyn, this.awyr, this.awut, this.awub, this.awtk.awsk, this.axcd, this.axad, this.awtk.awki);
        this.axcn = new lda(this.awyn, this.awyr, this.awut, this.awue, this.awtk.awsk, this.axcd, this.axad, this.awtk.awki);
        lau lau2 = new lau(SFComponentViewslit$TypeOfBackgroundEnum.NoMansLand, new lbb(this.awtk.awox, SFColorRGBA.COLORSHIFT_NEUTRAL), this.awyr, this.awtk.awpe, this.awtk.awpf);
        SFSize sFSize2 = this.awtk.awor;
        nkh nkh21 = this.awtk.awoy;
        nkh nkh22 = this.awtk.awox;
        nkh nkh23 = this.awtk.awoz;
        nkh nkh24 = this.awtk.awov;
        nkh nkh25 = this.awtk.awow;
        nkh nkh26 = this.awtk.awot;
        nkh nkh27 = this.awtk.awos;
        nkh nkh28 = this.awtk.awou;
        lbb lbb2 = new lbb(this.awtk.awox, SFColorRGBA.COLORSHIFT_NEUTRAL);
        int n = this.awtk.awoq;
        Objects.requireNonNull(this.awtk);
        this.axco = new ixl(lau2, sFSize2, nkh21, nkh22, nkh23, nkh24, nkh25, nkh26, nkh27, nkh28, nkh.btxu, new kwo(lbb2, n, 16, new lfo(this.axal, this.awyr, this.awtk.awpz, this.awtk.awqd, new SFPoint(10, -1), 2), this.awtk.awpd, this.awtk.awpb, this.awtk.awpc, this.awtk.awpa));
        this.cwfj = new kwo(new lbb(this.awtk.awox, SFColorRGBA.COLORSHIFT_NEUTRAL), this.awtk.awoq, this.awtk.cwej, new lfo(this.cwff, this.awyr, this.awtk.awpz, this.awtk.awqd, new SFPoint(10, -1), 2), this.awtk.awpd, this.awtk.awpb, this.awtk.awpc, this.awtk.awpa);
        lau lau3 = new lau(SFComponentViewslit$TypeOfBackgroundEnum.NoMansLand, new lbb(this.awtk.awpo, SFColorRGBA.COLORSHIFT_NEUTRAL), this.awyr, this.awtk.awpv, this.awtk.awpw);
        SFSize sFSize3 = this.awtk.awpi;
        nkh nkh29 = this.awtk.awpp;
        nkh nkh30 = this.awtk.awpo;
        nkh nkh31 = this.awtk.awpq;
        nkh nkh32 = this.awtk.awpm;
        nkh nkh33 = this.awtk.awpn;
        nkh nkh34 = this.awtk.awpk;
        nkh nkh35 = this.awtk.awpj;
        nkh nkh36 = this.awtk.awpl;
        nkh nkh37 = this.awtk.awpx;
        lbb lbb3 = new lbb(this.awtk.awpo, SFColorRGBA.COLORSHIFT_NEUTRAL);
        Objects.requireNonNull(this.awtk);
        Objects.requireNonNull(this.awtk);
        this.axcp = new ixl(lau3, sFSize3, nkh29, nkh30, nkh31, nkh32, nkh33, nkh34, nkh35, nkh36, nkh37, new kwo(lbb3, 16, 16, new lfo(this.axam, this.awyr, this.awtk.awpy, this.awtk.awqc, new SFPoint(10, 4), 2), this.awtk.awpu, this.awtk.awps, this.awtk.awpt, this.awtk.awpr));
        this.axcq = new kkv(32, 0, 32, 0, 32, 0, 32, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 5, "gui/border/frame_captionless/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 5, "gui/border/frame_captionless/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 5, "gui/border/frame_captionless/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 5, "gui/border/frame_captionless/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 5, "gui/border/frame_captionless/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_captionless/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_captionless/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 5, "gui/border/frame_captionless/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_captionless/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 5, "gui/border/frame_captionless/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_captionless/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_captionless/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.chis = new kkv(32, 0, 32, 0, 32, 0, 32, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 5, "gui/border/frame_captionless_white/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 5, "gui/border/frame_captionless_white/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 5, "gui/border/frame_captionless_white/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 5, "gui/border/frame_captionless_white/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 5, "gui/border/frame_captionless_white/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_captionless_white/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_captionless_white/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 5, "gui/border/frame_captionless_white/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_captionless_white/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 5, "gui/border/frame_captionless_white/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_captionless_white/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_captionless_white/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.axcr = new kkv(32, 0, 32, 0, 32, 0, 32, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 5, "gui/border/frame_captionless/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 5, "gui/border/frame_captionless/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 5, "gui/border/frame_captionless/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 5, "gui/border/frame_captionless/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 5, "gui/border/frame_captionless/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_captionless/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_captionless/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 5, "gui/border/frame_captionless/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_captionless/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 5, "gui/border/frame_captionless/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_captionless/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_captionless/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.axcs = new kkv(32, 0, 32, 0, 32, 0, 32, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 5, "gui/border/frame_captionless/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 5, "gui/border/frame_captionless/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 5, "gui/border/frame_captionless/n", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 5, "gui/border/frame_captionless/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 5, "gui/border/frame_captionless/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_captionless/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_captionless/se", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 5, "gui/border/frame_captionless/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_captionless/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 5, "gui/border/frame_captionless/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_captionless/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_captionless/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.axct = new kkv(32, 0, 32, 0, 32, 0, 32, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 5, "gui/border/frame_captionless/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 5, "gui/border/frame_captionless/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 5, "gui/border/frame_captionless/n", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 5, "gui/border/frame_captionless/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 5, "gui/border/frame_captionless/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_captionless/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_captionless/se", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 5, "gui/border/frame_captionless/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_captionless/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 5, "gui/border/frame_captionless/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_captionless/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_captionless/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.axcu = new kee(this.axct);
        this.axcv = new jzr(new kee(this.axct));
        this.chit = new jzr(new kee(this.chis));
        this.axcw = new jzr(new kee(this.axcr));
        this.axcx = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 1, "gui/border/highlight/edge_horizontal", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 1, 4, "gui/border/highlight/edge_vertical", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 1, "gui/border/highlight/edge_horizontal", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 4, "gui/border/highlight/edge_vertical", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.axcy = new kee(this.axcx);
        this.axcz = new jzk(this);
        this.axda = new jzl(this);
        this.axdb = new kqf(this.awut, this.awtk.awsz, this.awtk.awta, this.awtk.awtb, this.awtk.awsb, true, this.awwe);
        this.axdc = new ldk(this.axad, this.axdb);
        this.axdf = new kkv(32, 0, 32, 0, 32, 0, 32, 0, new SFComponentBorder$Section$STYLE[]{jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 20, "gui/border/frame_resizable/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 20, "gui/border/frame_resizable/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 20, "gui/border/frame_resizable/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 20, "gui/border/frame_resizable/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 20, "gui/border/frame_resizable/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_resizable/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_resizable/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 5, "gui/border/frame_resizable/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_resizable/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 5, "gui/border/frame_resizable/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_resizable/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), jzh.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_resizable/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.Initialized = true;
        this.bal(true);
    }

    public final void osv() {
        this.lxl();
    }

    public final void aad(SFPersistentStore$Direction sFPersistentStore$Direction) {
        this.aab(sFPersistentStore$Direction);
    }

    @Override
    protected kdw aaa(String string, String string2, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3) {
        return this.aaa(string, string2, kuwArray, string3, bl, object, kuw2, kuw3, (kuy)null);
    }

    @Override
    protected kdw aaa(String string, String string2, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3, kuy kuy2) {
        return this.aaa(string, string2, null, kuwArray, string3, bl, object, kuw2, kuw3, kuy2);
    }

    @Override
    protected kdw aaa(String string, String string2, rds[] rdsArray, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3, kuy kuy2) {
        assert (this.Initialized);
        kuy kuy3 = kuy2 != null ? kuy2 : this.axcl;
        SFSize sFSize = kup.aaa(this, string, string2, kuy3, kuwArray, string3, this.awtk.awtc);
        kee kee2 = this.axcu;
        SFSize sFSize2 = sFSize.aau(kee2.axud.piq());
        SFPoint sFPoint = this.axln.ovw().getPointToCenter(sFSize2);
        kdw kdw2 = new kdw((kbr)this, null, sFPoint, sFSize2, kee2, new kea[0]);
        kup kup2 = new kup((kbr)this, null, SFPoint.ZERO, kuy3, string, string2, rdsArray, kuwArray, string3, bl, object, kuw2, kuw3, new jzn(this, kdw2), this.awtk.awtc);
        kdw2.aaz(kup2);
        return kdw2;
    }

    @Override
    public void lxh() {
        assert (this.Initialized);
        this.bal(false);
        super.lxh();
        this.Initialized = false;
    }

    @Override
    protected int osw() {
        assert (this.Initialized);
        Objects.requireNonNull(this.awtk);
        return 8;
    }

    @Override
    protected int mgj() {
        assert (this.Initialized);
        return 2000;
    }

    @Override
    protected double osx() {
        assert (this.Initialized);
        return this.awtk.awso;
    }

    @Override
    protected int osy() {
        assert (this.Initialized);
        Objects.requireNonNull(this.awtk);
        return 3;
    }

    @Override
    protected float osz() {
        assert (this.Initialized);
        return this.awtk.awsq;
    }

    @Override
    protected double mgk() {
        assert (this.Initialized);
        return 0.2;
    }

    @Override
    protected njs ota() {
        return this.awtk.awkh;
    }

    @Override
    protected lay aaa(SFPoint sFPoint, nkh nkh2, kdu[] kduArray, kdu kdu2) {
        SFSize sFSize = kba.aaa(this, this.axbw, nkh2, kduArray, kdu2);
        jzr jzr2 = this.axcv;
        kba kba2 = new kba(this, null, SFPoint.ZERO, sFSize, this.axbw, nkh2, kduArray, kdu2);
        sFSize = sFSize.aau(jzr2.axdw.axud.piq());
        jzp jzp2 = new jzp(this, null, sFPoint, sFSize, this.axcv, new jzq(true));
        SFColorRGBA sFColorRGBA = kdu2 == null ? null : kdu2.cefj;
        for (int i = 0; sFColorRGBA == null && i < kduArray.length; ++i) {
            sFColorRGBA = kduArray[i].cefj;
        }
        if (sFColorRGBA != null) {
            jzp2.axtl.adf(sFColorRGBA);
        }
        jzp2.aaz(kba2);
        return jzp2;
    }

    @Override
    protected SFSize otb() {
        return this.awtk.awrg;
    }

    protected abstract void lxl();

    protected abstract void lxm();

    protected void aab(SFPersistentStore$Direction sFPersistentStore$Direction) {
        assert (nfe.ahn(new Object[]{sFPersistentStore$Direction}));
    }

    protected abstract koo lxn();

    protected final boolean otc() {
        return this.axde != null;
    }

    protected final void otd() {
        assert (this.Initialized);
        assert (this.axde == null);
        this.axde = this.aaa(nfb.bqln.fjh(), null, new kuw[]{awth, awti}, null, awth, awti, this.axcz);
    }

    protected final void ote() {
        assert (this.Initialized);
        assert (this.axde != null);
        this.aav(this.axde);
        assert (this.axde == null);
    }

    private static lfg aaa(lcp lcp2, SFDimension sFDimension, nki nki2, nki nki3, nki nki4) {
        SFPoint sFPoint;
        nki[][] nkiArray;
        lfh[] lfhArray;
        switch (sFDimension) {
            case HORIZONTAL: {
                lfhArray = new lfh[]{new lfh(new int[]{nki2.btyc.W, nki3.btyc.W, nki4.btyc.W}), new lfh(nki2.btyc.H)};
                nkiArray = new nki[][]{{nki2, nki3, nki4}};
                sFPoint = new SFPoint(1, 0);
                break;
            }
            case VERTICAL: {
                lfhArray = new lfh[]{new lfh(nki2.btyc.W), new lfh(new int[]{nki2.btyc.H, nki3.btyc.H, nki4.btyc.H})};
                nkiArray = new nki[][]{{nki2}, {nki3}, {nki4}};
                sFPoint = new SFPoint(0, 1);
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        return new lfg(lcp2, lfhArray, nkiArray, sFPoint);
    }

    protected static final SFComponentBorder$Section$STYLE aaa(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n, int n2, String string, SFComponentBorder$Section$STYLE$BehaviorEnum sFComponentBorder$Section$STYLE$BehaviorEnum) {
        return jzh.aaa(sFComponentBorder$SelectorOfSection, 0, 0, n, n2, string, sFComponentBorder$Section$STYLE$BehaviorEnum);
    }

    protected static final SFComponentBorder$Section$STYLE aaa(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n, int n2, int n3, int n4, String string, SFComponentBorder$Section$STYLE$BehaviorEnum sFComponentBorder$Section$STYLE$BehaviorEnum) {
        nkh nkh2 = string == null ? nkh.btxu : new nkh(n, n2, n3, n4, string + ".dds");
        nej nej2 = null;
        if (nej2 != null && (n != 0 || n2 != 0)) {
            nej2 = new nej(n, n2, n3, n4, nej2);
        }
        return new SFComponentBorder$Section$STYLE(sFComponentBorder$SelectorOfSection, nkh2, nej2, sFComponentBorder$Section$STYLE$BehaviorEnum);
    }

    void otf() {
        if (this.axdd != null) {
            this.axdd.ous();
            this.axdd = null;
        } else {
            hvn hvn2 = new hvn(new jzr(new kee(this.axdf)), this.axar, this.axad, this.axch, this.awyx, this.awtk.awsb, this.awtk.awkl, 16, this.awvu, this.awub, this.axcy, this.awtk.awkm, this.axcy, this.awtk.awkn, this.axba, this.axbq);
            this.axdd = new hvg(this, null, new SFPoint(100, 100), new SFSize(500, 500), hvn2, this.awtl);
            koo koo2 = this.lxn();
            koo2.aal(this.axdd);
            this.axdd.mpm();
        }
    }

    private void bal(boolean bl) {
        this.bcbv.bcaq.pww().aaa(bl, this.axda);
        lmc lmc2 = this.bcbv.bcat;
        lmc2.aaa(bl, lll.bddz, this.awtm);
    }
}

