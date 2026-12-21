// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.InvalidObjectException;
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

public abstract class kns
extends grc {
    private static final ljj bbT = new ljj(eab.eRi);
    private static final ljj bbU = new ljj(eab.eRj);
    private static final SFColorRGBA kCY = new SFColorRGBA(0.8f, 0.8f, 0.8f, 1.0f);
    public final agd kCZ = new agd();
    private final hcz kDa = new iim(this);
    private final fak kDb = new iiu(this);
    public final evp ghV = new hbq(cvh.eaR, cvh.eaI, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public final evp ghX = new hbq(cvh.eaK, cvh.eaI, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public final iwf ghZ = new iwf(this.ghX, fna.gim);
    public final evp kDc;
    public final evp kDd;
    public final evp kDe;
    public final evp kDf;
    public final evp kDg;
    public final evp kDh;
    public final evp kDi;
    public final evp kDj;
    public final evp kDk;
    public final evp kDl;
    public final evp kDm;
    public final evp kDn;
    public final evp kDo;
    public final bsp kDp;
    public final aht kDq;
    public final aht kDr;
    public final aht kDs;
    public final aht kDt;
    public final aht kDu;
    public final aht kDv;
    public final aht kDw;
    public final aht kDx;
    public final evp kDy;
    public final evp kDz;
    public final evp kDA;
    public final evp kDB;
    public final evp kDC;
    public final evp kDD;
    public final evp kDE;
    public final evp kDF;
    public final evp kDG;
    public final evp kDH;
    public final evp kDI;
    public final evp kDJ;
    public final evp kDK;
    public final evp kDL;
    public final evp kDM;
    public final evp kDN;
    public final evp kDO;
    public final evp kDP;
    public final evp kDQ;
    public final evp kDR;
    public final evp kDS;
    public final evp kDT;
    public final evp kDU;
    public final evp kDV;
    public final aes cvK;
    public final iri kDW;
    public final iri kDX;
    public final bjl Tm;
    public final hkf gkd;
    public final koc kDY;
    public final duq kDZ;
    public final duq kEa;
    public final djx kEb;
    public final djx kEc;
    public final djx kEd;
    public final icf kEe;
    public final fnr kEf;
    public final evp kEg;
    public final fnr kEh;
    public final fnr kEi;
    public final djo kEj;
    public final djo kEk;
    public final ffd kEl;
    public final ffd kEm;
    public final gcs ewK;
    public final dnc Tq;
    public final dnc kEn;
    public final alj kEo;
    public final alj kEp;
    public final ket kEq;
    koc kEr;
    koc kEs;
    public final duq kEt;
    public final duq kEu;
    public final kik kEv;
    public final gyk kEw;
    public final ask kEx;
    public final bsp kEy;
    public final tu end;
    public final tu kEz;
    public final dle aLF;
    public final khr kEA;
    public final ca kEB;
    public final ca dED;
    public final ca kEC;
    public final ca kED;
    public final ca dEE;
    public final ca kEE;
    public final ca kEF;
    public lzd kEG;
    public final lxi dBU;
    public final bsp kEH;
    public final iio kEI;
    public final gyk baf;
    public final cey kEJ;
    public final fvi kEK;
    public final bsp kEL;
    public final cey gVa;
    public final cwe kEM;
    public final kvn kEN;
    public final dfv kEO;
    public final lsw kEP;
    public final fog kEQ;
    public final uz kER;
    public final hay kES;
    public final hay kET;
    public final iri kEU;
    public final lnm kEV;
    public final img kEW;
    public final iri kEX;
    public final lnm dEB;
    private final hcz kEY;
    private final hcz aIx;
    public final bny kEZ;
    public final dgv kFa;
    private gdf kFb;
    private boolean Initialized;
    private kca kFc;
    public final iri kFd;

    public static final SFColorRGBA[] pl(String string) {
        try {
            byte[] byArray = kqo.qD("bitmap/" + string);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            hpg hpg2 = new hpg();
            hpg2.read(byteArrayInputStream);
            if (hpg2.btX() != 24) {
                throw new InvalidObjectException("expected 24 bits per pixel");
            }
            if (hpg2.getHeight() != 1) {
                throw new InvalidObjectException("expected 1 pixel height");
            }
            byteArrayInputStream.close();
            byte[] byArray2 = hpg2.btY();
            SFColorRGBA[] sFColorRGBAArray = new SFColorRGBA[hpg2.getWidth()];
            int n2 = 0;
            for (int i2 = 0; i2 < sFColorRGBAArray.length; ++i2) {
                int n3 = byArray2[n2++] & 0xFF;
                int n4 = byArray2[n2++] & 0xFF;
                int n5 = byArray2[n2++] & 0xFF;
                sFColorRGBAArray[i2] = new SFColorRGBA((float)n5 / 255.0f, (float)n4 / 255.0f, (float)n3 / 255.0f, 1.0f);
            }
            return sFColorRGBAArray;
        }
        catch (Exception exception) {
            return new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE};
        }
    }

    public kns(bji bji2, how how2, SFSize sFSize) {
        super(bji2, new fol(kCY), how2, sFSize);
        this.kDc = new hbq(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.kDd = new hbq(this.kCZ.aqI, agd.ary, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.kDe = new hbq(this.kCZ.aqB, agd.arx, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.kDf = new ilv(this.kCZ.aqI, agd.arx, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDg = new ilv(this.kCZ.aqI, agd.arx, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDh = new ilv(this.kCZ.aqI, new SFColorRGBA(0.78431374f, 0.78431374f, 0.78431374f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDi = new ilv(this.kCZ.aqI, new SFColorRGBA(1.0f, 1.0f, 0.0f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDj = new ilv(this.kCZ.aqI, new SFColorRGBA(1.0f, 0.0f, 0.0f), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDk = new ilv(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDl = new ilv(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDm = new ilv(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDn = new hbq(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.kDo = new hbq(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.kDp = new bsp(this.kCZ.arO, this.kCZ.asj);
        this.kDq = new aht(this.kCZ.aqI, agd.arz, agd.arz.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.kCZ.aso);
        this.kDr = new aht(this.kCZ.aqD, agd.arB, agd.arB.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.kCZ.aso);
        this.kDs = new aht(this.kCZ.aqE, agd.arC, agd.arC.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.kCZ.aso);
        this.kDt = new aht(this.kCZ.aqF, agd.arD, agd.arD.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.kCZ.aso);
        this.kDu = new aht(this.kCZ.aqI, agd.arz, agd.arz.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, this.kCZ.aso);
        this.kDv = new aht(this.kCZ.aqI, agd.arz, agd.arz.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, true, this.kCZ.aso);
        this.kDw = new aht(this.kCZ.aqO, agd.arz, agd.arz.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true, this.kCZ.asq);
        this.kDx = new aht(this.kCZ.aqP, agd.arz, agd.arz.newShiftedBy(this.kCZ.asr), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, this.kCZ.asq);
        this.kDy = new ilv(new dhe("Arial", 7, 400, false), agd.arx, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDz = new ilv(new dhe("Arial", 7, 400, false), agd.arA, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDA = new ilv(new dhe("Arial", 7, 400, false), agd.arx, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.BOTTOM);
        this.kDB = new ilv(new dhe("Arial", 7, 400, false), agd.arA, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.BOTTOM);
        this.kDC = new ilv(this.kCZ.aqK, agd.arx, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.kDD = new hbq(this.kCZ.aqJ, agd.arx, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.kDE = new hbq(this.kCZ.aqJ, agd.arx, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.kDF = new ilv(this.kCZ.aqM, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.kDG = new ilv(this.kCZ.aqM, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.kDH = new ilv(this.kCZ.aqM, agd.arw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.kDI = new hbq(this.kCZ.aqM, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.kDJ = new ilv(this.kCZ.aqM, agd.arz, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.kDK = new ilv(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.kDL = new hbq(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.kDM = new hbq(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.kDN = new hbq(this.kCZ.aqC, agd.ary, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.kDO = new ilv(this.kCZ.aqH, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.BOTTOM);
        this.kDP = new ilv(this.kCZ.aqM, agd.arG, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDQ = new ilv(this.kCZ.aqI, agd.arH, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDR = new ilv(this.kCZ.aqG, agd.arG, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDS = new hbq(this.kCZ.aqI, agd.arF, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
        this.kDT = new ilv(this.kCZ.aqI, agd.arJ, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDU = new ilv(this.kCZ.aqM, agd.arI, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.kDV = new ilv(this.kCZ.aqL, agd.arE, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
        this.cvK = new aes(this.kCZ.arp, this.kCZ.arq, this.kCZ.ari);
        this.kDW = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 2, 2, "gui/border/control/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 2, "gui/border/control/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 2, 2, "gui/border/control/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 2, 4, "gui/border/control/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 2, 2, "gui/border/control/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 2, "gui/border/control/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 2, 2, "gui/border/control/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 2, 4, "gui/border/control/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.kDX = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[0]);
        this.Tm = new bjl(this.cvK, this.kCZ.art, this.kCZ.arh, this.kCZ.arj, this.kCZ.ark, this.kCZ.arl);
        this.gkd = new hkf(this.Tm, this.kCZ.ass, this.kCZ.ast, this.kDF);
        this.kDY = new koc(this.Tm, new fvv[]{new fvv(new int[]{this.kCZ.asu.W, this.kCZ.asv.W, this.kCZ.asw.W}), new fvv(new int[]{this.kCZ.asu.H, this.kCZ.asv.H, this.kCZ.asw.H})}, new eig[][]{{this.kCZ.asx, this.kCZ.asy, this.kCZ.asz}, {this.kCZ.asA, this.kCZ.asB, this.kCZ.asC}, {this.kCZ.asD, this.kCZ.asE, this.kCZ.asF}}, new SFPoint(1, 1));
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kDZ = new duq(this.kDY, this.kDK, 8, 8, 8, 8, this.kCZ.aqU);
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kEa = new duq(this.kDY, this.kDK, 5, 3, 5, 3, this.kCZ.aqU);
        this.kEb = new djx(new ilv(this.kCZ.aqQ, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
        this.kEc = new djx(new ilv(this.kCZ.aqR, agd.ary, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
        this.kEd = new djx(new ilv(this.kCZ.aqS, agd.arz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP));
        lzk lzk2 = this.kCZ.ask;
        lzk lzk3 = this.kCZ.aun;
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kEe = new icf(this.kDp, this.kDk, lzk2, lzk3, 2, 2, this.kCZ.aqm, this.kCZ.asn);
        lzk lzk4 = this.kCZ.ask;
        lzk lzk5 = this.kCZ.aun;
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kEf = new fnr(ggb.hjy, this.kDk, lzk4, lzk5, 2, 2, this.kCZ.aqm, this.kCZ.asn);
        this.kEg = new hbq(this.kCZ.aqI, agd.arz, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        lzk lzk6 = this.kCZ.ask;
        lzk lzk7 = this.kCZ.aun;
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kEh = new fnr(ggb.hjy, this.kEg, lzk6, lzk7, 2, 2, this.kCZ.aqm, this.kCZ.asn);
        lzk lzk8 = this.kCZ.ask;
        lzk lzk9 = this.kCZ.aun;
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kEi = new fnr(ggb.hjy, this.kDo, lzk8, lzk9, 2, 2, this.kCZ.aqm, this.kCZ.asn);
        this.kEj = new djo(SFDimension.HORIZONTAL, this.cvK, this.Tm, this.kCZ.atY, this.kCZ.atX, this.kCZ.aua, this.kCZ.atZ, kns.a(this.Tm, SFDimension.HORIZONTAL, this.kCZ.aud, this.kCZ.auc, this.kCZ.aub));
        this.kEk = new djo(SFDimension.VERTICAL, this.cvK, this.Tm, this.kCZ.aug, this.kCZ.auf, this.kCZ.aui, this.kCZ.auh, kns.a(this.Tm, SFDimension.VERTICAL, this.kCZ.aul, this.kCZ.auk, this.kCZ.auj));
        this.kEl = new ffd(SFComponentViewport$TypeOfBackgroundEnum.Watermark, this.kDp, this.kCZ.aue, new djo[]{this.kEj, this.kEk});
        this.kEm = new ffd(SFComponentViewport$TypeOfBackgroundEnum.Watermark, ggb.hjy, this.kCZ.aue, new djo[]{this.kEj, this.kEk});
        this.ewK = new gcs(this.cvK, this.kDW);
        this.Tq = new dnc(this.ewK, this.kEl);
        this.kEn = new dnc(this.ewK, this.kEm);
        this.kEo = new alj(this.Tq, this.kEf);
        this.kEp = new alj(this.Tq, this.kEi);
        this.kEq = new ket(this.Tq, this.kEe);
        fvv[] fvvArray = new fvv[2];
        int[] nArray = new int[3];
        this.kCZ.getClass();
        nArray[0] = 16;
        nArray[1] = 1;
        this.kCZ.getClass();
        nArray[2] = 16;
        fvvArray[0] = new fvv(nArray);
        fvvArray[1] = new fvv(this.kCZ.asL);
        this.kEr = new koc(this.Tm, fvvArray, new eig[][]{{this.kCZ.asW, this.kCZ.asX, this.kCZ.asV}}, new SFPoint(1, 0));
        fvv[] fvvArray2 = new fvv[2];
        int[] nArray2 = new int[3];
        this.kCZ.getClass();
        nArray2[0] = 16;
        nArray2[1] = 1;
        this.kCZ.getClass();
        nArray2[2] = 16;
        fvvArray2[0] = new fvv(nArray2);
        this.kCZ.getClass();
        fvvArray2[1] = new fvv(16);
        this.kEs = new koc(this.Tm, fvvArray2, new eig[][]{{this.kCZ.atn, this.kCZ.ato, this.kCZ.atm}}, new SFPoint(1, 0));
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kEt = new duq(this.kEr, this.kDK, 16, 0, 16, 0, this.kCZ.aqU);
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kEu = new duq(this.kEs, this.kDO, 16, 0, 16, 0, this.kCZ.aqU);
        this.kEv = new kik(this.Tm, this.kCZ.atu, this.kCZ.atv);
        this.kEw = new gyk(this.cvK, SFDimension.VERTICAL, this.kCZ.ard, this.kCZ.are, this.kCZ.arf, SFColorRGBA.COLORSHIFT_NEUTRAL, this.kCZ.arg, this.kCZ.ara);
        this.kEx = new ask(this.Tm, this.kEw);
        this.kEy = new bsp(this.kCZ.aqT, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.end = new tu(this.kDp, this.kCZ.auG, this.kCZ.auI, this.kCZ.auH);
        this.kEz = new tu(ggb.hjy, this.kCZ.auG, this.kCZ.auI, this.kCZ.auH);
        this.aLF = new dle(this.end, this.kDZ, eab.eRk, this.kCZ.auK, eab.eRp, this.kCZ.auK, eab.eRr, this.kCZ.auK, eab.eVK, this.kCZ.auJ, eab.eRq, eab.eRi, eab.eRj);
        this.kEA = new khr(this.aLF, this.kEn);
        this.kEB = new ca(this.kDR);
        this.dED = new ca(this.kDQ);
        this.kEC = new ca(this.kDP);
        this.kED = new ca(this.kDU);
        this.dEE = new ca(this.kDS);
        this.kEE = new ca(this.kDT);
        this.kEF = new ca(this.kDV);
        this.kEG = new lzd(new bsp(this.kCZ.atQ, this.kCZ.atU), this.kCZ.atT, null, this.kCZ.atR);
        this.dBU = new lxi(ggb.hjy);
        this.kEH = new bsp(this.kCZ.aqT, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.kEI = new iio(this.cvK, this.kDW, this.kEf, this.Tm, this.kCZ.aug, this.kCZ.auf);
        this.baf = new gyk(this.cvK, SFDimension.HORIZONTAL, this.kCZ.aqV, this.kCZ.aqW, this.kCZ.aqX, this.kCZ.aqY, this.kCZ.aqZ, this.kCZ.ara);
        this.kEJ = new cey(this.dBU);
        this.kCZ.getClass();
        this.kEK = new fvi(this.kEJ, 16, SFColorRGBA.COLORSHIFT_NEUTRAL, this.kCZ.aru, this.kCZ.arq, this.kCZ.arp, lzk.lEn, this.kCZ.aun);
        this.kEL = new bsp(this.kCZ.arP, this.kCZ.asj);
        this.gVa = new cey(this.dBU);
        this.kEM = new cwe(this.Tm, this.kCZ.aur, this.kCZ.aus, this.kCZ.aut, this.kCZ.auu, this.kCZ.auv, null, null, null);
        this.kEN = new kvn(this.gVa, this.kEM);
        this.kEO = new dfv(this.kDk, SFColorRGBA.COLORSHIFT_NEUTRAL);
        lzk lzk10 = this.kCZ.aun;
        SFColorRGBA sFColorRGBA = this.kCZ.arq;
        this.kCZ.getClass();
        this.kEP = new lsw(this.kEN, lzk10, sFColorRGBA, 16);
        this.kEQ = new fog(this.end, this.kDZ, this.kCZ.auK, this.kDD, this.kDI, this.gkd);
        this.kER = new uz(this.kDW, this.Tm, this.kDp, this.kDk, this.kCZ.auw, this.kEK, this.Tq, this.kCZ.aro);
        hpj hpj2 = new hpj(SFComponentViewslit$TypeOfBackgroundEnum.NoMansLand, new bsp(this.kCZ.asS, SFColorRGBA.COLORSHIFT_NEUTRAL), this.Tm, this.kCZ.asZ, this.kCZ.ata);
        SFSize sFSize2 = this.kCZ.asM;
        lzk lzk11 = this.kCZ.asT;
        lzk lzk12 = this.kCZ.asS;
        lzk lzk13 = this.kCZ.asU;
        lzk lzk14 = this.kCZ.asQ;
        lzk lzk15 = this.kCZ.asR;
        lzk lzk16 = this.kCZ.asO;
        lzk lzk17 = this.kCZ.asN;
        lzk lzk18 = this.kCZ.asP;
        lzk lzk19 = this.kCZ.ats;
        bsp bsp2 = new bsp(this.kCZ.asS, SFColorRGBA.COLORSHIFT_NEUTRAL);
        int n2 = this.kCZ.asL;
        this.kCZ.getClass();
        this.kES = new hay(hpj2, sFSize2, lzk11, lzk12, lzk13, lzk14, lzk15, lzk16, lzk17, lzk18, lzk19, new eps(bsp2, n2, 16, new fll(this.kEt, this.Tm, this.kCZ.att, this.kCZ.atw, new SFPoint(10, -1), 2), this.kCZ.asY, this.kCZ.asW, this.kCZ.asX, this.kCZ.asV));
        hpj hpj3 = new hpj(SFComponentViewslit$TypeOfBackgroundEnum.NoMansLand, new bsp(this.kCZ.atj, SFColorRGBA.COLORSHIFT_NEUTRAL), this.Tm, this.kCZ.atq, this.kCZ.atr);
        SFSize sFSize3 = this.kCZ.atd;
        lzk lzk20 = this.kCZ.atk;
        lzk lzk21 = this.kCZ.atj;
        lzk lzk22 = this.kCZ.atl;
        lzk lzk23 = this.kCZ.ath;
        lzk lzk24 = this.kCZ.ati;
        lzk lzk25 = this.kCZ.atf;
        lzk lzk26 = this.kCZ.ate;
        lzk lzk27 = this.kCZ.atg;
        lzk lzk28 = this.kCZ.ats;
        bsp bsp3 = new bsp(this.kCZ.atj, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.kCZ.getClass();
        this.kCZ.getClass();
        this.kET = new hay(hpj3, sFSize3, lzk20, lzk21, lzk22, lzk23, lzk24, lzk25, lzk26, lzk27, lzk28, new eps(bsp3, 16, 16, new fll(this.kEu, this.Tm, this.kCZ.att, this.kCZ.atw, new SFPoint(10, 4), 2), this.kCZ.atp, this.kCZ.atn, this.kCZ.ato, this.kCZ.atm));
        this.kEU = new iri(32, 0, 32, 0, 32, 0, 32, 0, new jjs[]{kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 8, 10, "gui/border/frame_captionless/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 10, "gui/border/frame_captionless/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 10, "gui/border/frame_captionless/n", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 10, "gui/border/frame_captionless/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 8, 10, "gui/border/frame_captionless/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 8, 4, "gui/border/frame_captionless/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 8, 10, "gui/border/frame_captionless/se", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 10, "gui/border/frame_captionless/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 10, "gui/border/frame_captionless/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 10, "gui/border/frame_captionless/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 8, 10, "gui/border/frame_captionless/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 8, 4, "gui/border/frame_captionless/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.kEV = new lnm(this.kEU);
        this.kEW = new img(new lnm(this.kEU));
        this.kEX = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 1, "gui/border/highlight/edge_horizontal", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 1, 4, "gui/border/highlight/edge_vertical", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 1, "gui/border/highlight/edge_horizontal", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 1, 1, "gui/border/highlight/corner", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 4, "gui/border/highlight/edge_vertical", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.dEB = new lnm(this.kEX);
        this.kEY = new iix(this);
        this.aIx = new ija(this);
        this.kEZ = new bny(this.kDp, this.kCZ.auL, this.kCZ.auM, this.kCZ.auN, this.kCZ.aun, true, this.kDL);
        this.kFa = new dgv(this.Tq, this.kEZ);
        this.kFd = new iri(32, 0, 32, 0, 32, 0, 32, 0, new jjs[]{kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 8, 20, "gui/border/frame_resizable/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 20, "gui/border/frame_resizable/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 20, "gui/border/frame_resizable/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 20, "gui/border/frame_resizable/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 8, 20, "gui/border/frame_resizable/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 8, 4, "gui/border/frame_resizable/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 8, 14, "gui/border/frame_resizable/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 14, "gui/border/frame_resizable/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 14, "gui/border/frame_resizable/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), kns.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 14, "gui/border/frame_resizable/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 8, 14, "gui/border/frame_resizable/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), kns.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 8, 4, "gui/border/frame_resizable/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.Initialized = true;
        this.d(true);
    }

    public final void cdg() {
        this.Je();
    }

    public final void a(SFPersistentStore$Direction sFPersistentStore$Direction) {
        this.b(sFPersistentStore$Direction);
    }

    @Override
    protected kca a(String string, String string2, ljj[] ljjArray, String string3, boolean bl2, Object object, ljj ljj2, ljj ljj3) {
        assert (this.Initialized);
        SFSize sFSize = hcl.a(this, string, string2, this.kEQ, ljjArray, string3, this.kCZ.auO);
        lnm lnm2 = this.kEV;
        SFSize sFSize2 = sFSize.h(lnm2.Tl.bIy());
        SFPoint sFPoint = this.iqK.Se().getPointToCenter(sFSize2);
        kca kca2 = new kca((hnf)this, (String)null, sFPoint, sFSize2, lnm2, new yh[0]);
        hcl hcl2 = new hcl((hnf)this, (String)null, SFPoint.ZERO, this.kEQ, string, string2, ljjArray, string3, bl2, object, ljj2, ljj3, new jer(this, kca2), this.kCZ.auO);
        kca2.y(hcl2);
        return kca2;
    }

    @Override
    protected void ah() {
        assert (this.Initialized);
        this.d(false);
        super.ah();
        this.Initialized = false;
    }

    @Override
    protected int btv() {
        assert (this.Initialized);
        this.kCZ.getClass();
        return 8;
    }

    @Override
    protected int Jc() {
        assert (this.Initialized);
        return 2000;
    }

    @Override
    protected double btw() {
        assert (this.Initialized);
        return this.kCZ.auA;
    }

    @Override
    protected int btx() {
        assert (this.Initialized);
        this.kCZ.getClass();
        return 3;
    }

    @Override
    protected float bty() {
        assert (this.Initialized);
        return this.kCZ.auC;
    }

    @Override
    protected double Jd() {
        assert (this.Initialized);
        return 0.2;
    }

    @Override
    protected lex btz() {
        return this.kCZ.arn;
    }

    @Override
    protected an a(SFPoint sFPoint, lzk lzk2, az[] azArray, az az2) {
        SFSize sFSize = ei.a(this, this.kEG, lzk2, azArray, az2);
        img img2 = this.kEW;
        ei ei2 = new ei(this, null, SFPoint.ZERO, sFSize, this.kEG, lzk2, azArray, az2);
        sFSize = sFSize.h(img2.iWk.Tl.bIy());
        ifx ifx2 = new ifx(this, (String)null, sFPoint, sFSize, this.kEW, new ahq(true));
        ifx2.y(ei2);
        return ifx2;
    }

    @Override
    protected SFSize btA() {
        return this.kCZ.atS;
    }

    protected abstract void Je();

    protected abstract void Jf();

    protected void b(SFPersistentStore$Direction sFPersistentStore$Direction) {
        assert (kax.bz(new Object[]{sFPersistentStore$Direction}));
    }

    protected abstract zo Jh();

    protected final boolean cdh() {
        return this.kFc != null;
    }

    protected final void cdi() {
        assert (this.Initialized);
        assert (this.kFc == null);
        this.kFc = this.a(eab.eRv.h(), null, new ljj[]{bbT, bbU}, null, bbT, bbU, this.kEY);
    }

    protected final void cdj() {
        assert (this.Initialized);
        assert (this.kFc != null);
        this.v(this.kFc);
        assert (this.kFc == null);
    }

    private static koc a(bjl bjl2, SFDimension sFDimension, eig eig2, eig eig3, eig eig4) {
        SFPoint sFPoint;
        eig[][] eigArray;
        fvv[] fvvArray;
        switch (sFDimension) {
            case HORIZONTAL: {
                fvvArray = new fvv[]{new fvv(new int[]{eig2.ang.W, eig3.ang.W, eig4.ang.W}), new fvv(eig2.ang.H)};
                eigArray = new eig[][]{{eig2, eig3, eig4}};
                sFPoint = new SFPoint(1, 0);
                break;
            }
            case VERTICAL: {
                fvvArray = new fvv[]{new fvv(eig2.ang.W), new fvv(new int[]{eig2.ang.H, eig3.ang.H, eig4.ang.H})};
                eigArray = new eig[][]{{eig2}, {eig3}, {eig4}};
                sFPoint = new SFPoint(0, 1);
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        return new koc(bjl2, fvvArray, eigArray, sFPoint);
    }

    protected static final jjs a(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n2, int n3, String string, SFComponentBorder$Section$STYLE$BehaviorEnum sFComponentBorder$Section$STYLE$BehaviorEnum) {
        return kns.a(sFComponentBorder$SelectorOfSection, 0, 0, n2, n3, string, sFComponentBorder$Section$STYLE$BehaviorEnum);
    }

    protected static final jjs a(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, int n2, int n3, int n4, int n5, String string, SFComponentBorder$Section$STYLE$BehaviorEnum sFComponentBorder$Section$STYLE$BehaviorEnum) {
        ebl ebl2;
        lzk lzk2 = string == null ? lzk.lEn : new lzk(n2, n3, n4, n5, string + ".dds");
        kyi kyi2 = ebl2 = string == null ? null : ayv.dg("texture/dds/" + string + "_s.bmp");
        if (ebl2 != null && (n2 != 0 || n3 != 0)) {
            ebl2 = new kng(n2, n3, n4, n5, ebl2);
        }
        return new jjs(sFComponentBorder$SelectorOfSection, lzk2, ebl2, sFComponentBorder$Section$STYLE$BehaviorEnum);
    }

    private void cdk() {
        if (this.kFb != null) {
            this.kFb.remove();
            this.kFb = null;
        } else {
            kga kga2 = new kga(new img(new lnm(this.kFd)), this.kEy, this.Tq, this.kEN, this.kDZ, this.kCZ.aun, this.kCZ.arq, 16, this.kDF, this.kDk, this.dEB, this.kCZ.arr, this.dEB, this.kCZ.ars, this.dED, this.dEE);
            this.kFb = new gdf(this, (String)null, new SFPoint(100, 100), new SFSize(500, 500), kga2, this.kDa);
            zo zo2 = this.Jh();
            zo2.c(this.kFb);
            this.kFb.refresh();
        }
    }

    private void d(boolean bl2) {
        this.fbb.cvs.Sj().a(bl2, this.aIx);
        esj esj2 = this.fbb.gN;
        esj2.a(bl2, fti.gSV, this.kDb);
    }

    static /* synthetic */ boolean b(kns kns2) {
        return kns2.Initialized;
    }

    static /* synthetic */ void c(kns kns2) {
        kns2.cdk();
    }

    static /* synthetic */ kca d(kns kns2) {
        return kns2.kFc;
    }

    static /* synthetic */ ljj cdl() {
        return bbT;
    }

    static /* synthetic */ kca a(kns kns2, kca kca2) {
        kns2.kFc = kca2;
        return kns2.kFc;
    }
}

