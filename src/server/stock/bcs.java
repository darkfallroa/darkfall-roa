// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gui.darkfall.SFGuiDarkfall$ClutterizerSelector;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class bcs
extends kns
implements djv {
    private static final boolean byc = true;
    private static final SFPoint byd = new SFPoint(-10000, -10000);
    private static final int bye = 4;
    private static final ljj byf = new ljj(eab.eRk);
    public final kcc byg = new kcc();
    public final dhe byh;
    public final evp byi;
    public final evp byj;
    public final lsv byk;
    public final lsv byl;
    public final lsv bym;
    public final lsv byn;
    public final kou byo;
    public final ivu byp;
    public final cmi byq;
    public final cax byr;
    public final cmi bys;
    public final cmi byt;
    public final wg byu;
    private final atr byv;
    public final gzy byw;
    private final atr byx;
    public final gzy byy;
    public final dca byz;
    private final iri byA;
    public final fkr byB;
    public final fkr byC;
    public final iri byD;
    public final fkr byE;
    public final iri byF;
    public final fkr byG;
    public final fkr byH;
    public final iri byI;
    public final fkr byJ;
    private final iri byK;
    public final fkr byL;
    private final iri byM;
    private final iri byN;
    private final iri byO;
    public final fkr byP;
    public final fkr byQ;
    public final fkr byR;
    public final fkr byS;
    private final iri byT;
    public final fkr byU;
    private final iri byV;
    public final fkr byW;
    private final iri byX;
    public final fkr byY;
    private final iri byZ;
    public final fkr bza;
    private final iri bzb;
    public final fkr bzc;
    private final iri bzd;
    public final fkr bze;
    private final iri bzf;
    public final fkr bzg;
    public final bsp bzh;
    public final bsp bzi;
    public final bsp bzj;
    public final bsp bzk;
    public final lpu bzl;
    private final iri bzm;
    public final fkr bzn;
    public final bsp bzo;
    public final bsp bzp;
    public final bsp bzq;
    public final bsp bzr;
    private final his bzs;
    private final his bzt;
    private final his bzu;
    private final his bzv;
    private final baz bzw;
    private final baz bzx;
    public final bsp bzy;
    public final bsp bzz;
    public final bsp bzA;
    public final gyk bzB;
    public bql bzC;
    public final List bzD;
    private final double bzE;
    private final eys bzF;
    private final ajc bzG;
    public final gkr bzH;
    public final xd bzI;
    public final abv bzJ;
    public final abv bzK;
    public final ldo bzL;
    public final eba bzM;
    public final btk bzN;
    public final btt bzO;
    public final dek bzP;
    public final mam bzQ;
    public final abv bzR;
    public final kks bzS;
    public final azm bzT;
    public final drd bzU;
    public final gmf bzV;
    public final gca bzW;
    public final bwx bzX;
    public final na bzY;
    public final kym bzZ;
    public final juy bAa;
    public final bng bAb;
    public final eun bAc;
    public final dxf bAd;
    public final dxf bAe;
    public final exy bAf;
    public final dji bAg;
    public final lhq bAh;
    public final xw bAi;
    public final kdr bAj;
    public final iet bAk;
    public final fqa bAl;
    public final jnf bAm;
    public final iyw bAn;
    public final lrd bAo;
    public final bbe bAp;
    public final cyt bAq;
    public final kcq bAr;
    private final lpx[] bAs;
    private final List bAt;
    public final gyt bAu;
    public final lzf bAv;
    private final hwz bAw;
    public final kdk bAx;
    public final ewm bAy;
    private final kmm bAz;
    private final djg bAA;
    public final aki bAB;
    private final gkx bAC;
    private final Collection bAD;
    public final ikl bAE;
    public final gur bAF;
    private final fdb bAG;
    private final bgs bAH;
    public final gko bAI;
    public final acs bAJ;
    private final fak bAK;
    private final fak bAL;
    private final fak bAM;
    private final fak bAN;
    private final fak bAO;
    private final fak bAP;
    private final hcz bAQ;
    private final hcz bAR;
    private final hcz bAS;
    private final hcz bAT;
    private final hcz bAU;
    private final hcz bAV;
    private final hcz bAW;
    private final fak bAX;
    private final fak bAY;
    private final fak bAZ;
    private final fak bBa;
    private final fak bBb;
    private final aps bBc;
    private final hcz bBd;
    private final hcz bBe;
    private boolean bO;
    private boolean bBf;
    private boolean bBg;
    private int bBh;
    private kca bBi;
    private kca bBj;
    private heg bBk;
    public final hcz bBl;

    public bcs(amh amh2, how how2) {
        super(amh2, how2, amh2.cvs.Se().getSize());
        this.byh = this.kCZ.aqI;
        this.byi = new hbq(this.kCZ.aqH, SFColorRGBA.BLACK, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.byj = new hbq(this.kCZ.aqH, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.byk = new lsv(this.byg.kcT, this.byg.kdj, this.byg.kcT, this.byg.kdi, this.byg.kcU, this.byg.kcV);
        this.byl = new lsv(this.byg.kcT, this.byg.kdl, this.byg.kcT, this.byg.kdk, this.byg.kcU, this.byg.kcV);
        this.bym = new lsv(this.byg.kcT, this.byg.kdn, this.byg.kcT, this.byg.kdm, this.byg.kcU, this.byg.kcV);
        this.byn = new lsv(this.byg.kcT, this.byg.kdp, this.byg.kcT, this.byg.kdo, this.byg.kcU, this.byg.kcV);
        SFPoint sFPoint = this.byg.kcW;
        lzk lzk2 = this.byg.kcX;
        this.byg.getClass();
        this.byo = new kou(this.byn, sFPoint, SFColorRGBA.COLORSHIFT_NEUTRAL, lzk2, 5.0f);
        this.byp = new ivu(this.byg.kcT, this.byg.kdq, this.byg.kcT, this.byg.kdr, this.byg.kcT, this.byg.kds, this.byg.kdt);
        this.byq = new cmi(new cax(this.byg.kdA, this.byg.kdB, this.byg.kdC, this.byg.kdy, this.byg.kdD, this.byg.kdz), this.byg.ked, this.byg.kee);
        this.byr = new cax(this.byg.kdI, this.byg.kdJ, this.byg.kdK, this.byg.kdG, this.byg.kdL, this.byg.kdH);
        this.bys = new cmi(new cax(this.byg.kdR, this.byg.kdS, this.byg.kdT, this.byg.kdP, this.byg.kdU, this.byg.kdQ), this.byg.ked, this.byg.kee);
        this.byt = new cmi(new cax(this.byg.kdZ, this.byg.kea, this.byg.keb, this.byg.kdX, this.byg.kec, this.byg.kdY), this.byg.ked, this.byg.kee);
        this.byg.getClass();
        this.byu = new wg(this.kEH, this.kDL, eab.eXl, 5);
        this.byv = new atr(this.kEN, 16, this.kDk, this.kDf, this.kDe, this.kDk, this.kCZ.arS);
        this.byw = new gzy(this.aLF, this.kEn, this.byv, this.kDZ);
        this.byx = new atr(this.kEN, 16, this.kDk, this.kDf, this.kDe, this.kDk, this.kCZ.arS);
        this.byy = new gzy(this.aLF, this.kEn, this.byx, this.kDZ);
        SFSize sFSize = this.byg.kga;
        this.byg.getClass();
        this.byz = new dca(this.end, this.kDZ, sFSize, 2, this.byg.kgb);
        this.byA = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 28, 20, "gui/border/backpack/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 20, "gui/border/backpack/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 30, 20, "gui/border/backpack/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 30, 240, "gui/border/backpack/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 30, 19, "gui/border/backpack/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 19, "gui/border/backpack/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 28, 19, "gui/border/backpack/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 28, 240, "gui/border/backpack/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        img img2 = new img(new lnm(this.byA));
        SFPoint sFPoint2 = this.byg.kau;
        this.byg.getClass();
        this.byg.getClass();
        this.byB = new fkr(img2, sFPoint2, new SFPoint(-30, 7), this.kCZ.atM);
        this.byC = new fkr(this.kEW, null, null, 0);
        this.byD = new iri(32, 0, 32, 0, 32, 0, 32, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 8, 20, "gui/border/frame_fixed/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 20, "gui/border/frame_fixed/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 20, "gui/border/frame_fixed/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 20, "gui/border/frame_fixed/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 8, 20, "gui/border/frame_fixed/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 8, 4, "gui/border/frame_fixed/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 8, 14, "gui/border/frame_fixed/se", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 14, "gui/border/frame_fixed/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 14, "gui/border/frame_fixed/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 14, "gui/border/frame_fixed/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 8, 14, "gui/border/frame_fixed/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 8, 4, "gui/border/frame_fixed/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.byE = new fkr(new img(new lnm(this.byD)), this.kCZ.atK, this.kCZ.atL, this.kCZ.atM);
        this.byF = new iri(2, 0, 2, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 4, 16, "gui/border/frame_narrow/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 2, 16, "gui/border/frame_narrow/nww", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 128, 16, "gui/border/frame_narrow/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 2, 16, "gui/border/frame_narrow/nee", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 4, 16, "gui/border/frame_narrow/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 4, 32, "gui/border/frame_narrow/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 4, 4, "gui/border/frame_narrow/se", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 4, "gui/border/frame_narrow/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 4, 4, "gui/border/frame_narrow/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 4, 32, "gui/border/frame_narrow/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.byG = new fkr(new img(new lnm(this.byF)), this.kCZ.atN, this.kCZ.atO, this.kCZ.atM);
        this.byH = new fkr(new img(new lnm(this.byF)), this.kCZ.atP, this.kCZ.atO, this.kCZ.atM);
        this.byI = new iri(32, 0, 32, 0, 32, 0, 32, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 8, 20, "gui/border/frame_resizable/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 32, 20, "gui/border/frame_resizable/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 20, "gui/border/frame_resizable/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 32, 20, "gui/border/frame_resizable/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 8, 20, "gui/border/frame_resizable/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 8, 4, "gui/border/frame_resizable/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 8, 14, "gui/border/frame_resizable/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 32, 14, "gui/border/frame_resizable/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 14, "gui/border/frame_resizable/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 32, 14, "gui/border/frame_resizable/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 8, 14, "gui/border/frame_resizable/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 8, 4, "gui/border/frame_resizable/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.byJ = new fkr(new img(new lnm(this.byI)), this.kCZ.atK, this.kCZ.atL, this.kCZ.atM);
        this.byK = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/bag/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/bag/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/bag/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/bag/edge_right_simple", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/bag/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/bag/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/bag/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/bag/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.byL = new fkr(new img(new lnm(this.byK)), this.kCZ.atI, this.kCZ.atJ, this.kCZ.atM);
        this.byM = new iri(0, 0, 40, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 0, 7, 16, "gui/item_counter/item_counter_horizontal_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 0, 32, 16, "gui/item_counter/item_counter_horizontal_top_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 0, 0, 40, 16, "gui/item_counter/item_counter_horizontal_top_main_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 0, 7, 16, "gui/item_counter/item_counter_all_top_main_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 0, 7, 4, "gui/item_counter/item_counter_horizontal_right_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 1, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 32, 7, "gui/item_counter/item_counter_horizontal_bottom_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 0, 7, 4, "gui/item_counter/item_counter_horizontal_left_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.byN = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 0, 7, 16, "gui/item_counter/item_counter_vertical_top_main_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 0, 32, 16, "gui/item_counter/item_counter_vertical_top_main_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 0, 7, 16, "gui/item_counter/item_counter_all_top_main_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 0, 7, 32, "gui/item_counter/item_counter_vertical_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 1, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 32, 7, "gui/item_counter/item_counter_vertical_bottom_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 0, 7, 32, "gui/item_counter/item_counter_vertical_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.byO = new iri(0, 64, 0, 64, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 0, 2, 8, 17, "gui/border/hotbar/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 2, 8, 17, "gui/border/hotbar/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 2, 8, 17, "gui/border/hotbar/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 15, 8, 240, "gui/border/hotbar/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 0, 0, 8, 92, "gui/border/hotbar/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 8, 92, "gui/border/hotbar/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 8, 92, "gui/border/hotbar/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 0, 15, 8, 240, "gui/border/hotbar/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.byP = new fkr(new img(new lnm(this.byM)), null, this.byg.kao, this.byg.kap);
        this.byQ = new fkr(new img(new lnm(this.byN)), null, this.byg.kao, this.byg.kap);
        img img3 = new img(new lnm(this.byO));
        SFPoint sFPoint3 = this.byg.kam;
        this.byg.getClass();
        this.byR = new fkr(img3, null, sFPoint3, -2);
        this.byS = new fkr(new img(new lnm(this.kDX)), SFPoint.ZERO, this.byg.kaq, this.byg.kar);
        this.byT = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 19, 19, "gui/border/bank/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 19, "gui/border/bank/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 19, 19, "gui/border/bank/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 19, 256, "gui/border/bank/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 19, 19, "gui/border/bank/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 19, "gui/border/bank/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 19, 19, "gui/border/bank/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 19, 256, "gui/border/bank/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        img img4 = new img(new lnm(this.byT));
        SFPoint sFPoint4 = this.byg.kaA;
        this.byg.getClass();
        this.byg.getClass();
        this.byU = new fkr(img4, sFPoint4, new SFPoint(-20, 5), this.kCZ.atM);
        this.byV = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/boat_strongbox/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/boat_strongbox/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/boat_strongbox/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/boat_strongbox/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/boat_strongbox/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/boat_strongbox/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        img img5 = new img(new lnm(this.byV));
        SFPoint sFPoint5 = this.byg.kaG;
        this.byg.getClass();
        this.byg.getClass();
        this.byW = new fkr(img5, sFPoint5, new SFPoint(-20, 5), this.kCZ.atM);
        this.byX = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/boat_strongbox/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/boat_strongbox/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/boat_strongbox/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/boat_strongbox/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/boat_strongbox/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/boat_strongbox/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        img img6 = new img(new lnm(this.byX));
        SFPoint sFPoint6 = this.byg.kaJ;
        this.byg.getClass();
        this.byg.getClass();
        this.byY = new fkr(img6, sFPoint6, new SFPoint(-20, 5), this.kCZ.atM);
        this.byZ = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 26, 26, "gui/border/clanvault/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 604, 26, "gui/border/clanvault/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 26, 26, "gui/border/clanvault/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 26, 498, "gui/border/clanvault/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 26, 26, "gui/border/clanvault/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 604, 26, "gui/border/clanvault/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 26, 26, "gui/border/clanvault/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 26, 498, "gui/border/clanvault/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        img img7 = new img(new lnm(this.byZ));
        SFPoint sFPoint7 = this.byg.kaD;
        this.byg.getClass();
        this.byg.getClass();
        this.bza = new fkr(img7, sFPoint7, new SFPoint(-20, 5), this.kCZ.atM);
        this.bzb = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/bag/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/bag/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/bag/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/bag/edge_right_simple", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/bag/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/bag/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/bag/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/bag/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.bzc = new fkr(new img(new lnm(this.bzb)), this.kCZ.atG, this.kCZ.atH, this.kCZ.atM);
        this.bzd = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 26, 26, "gui/border/monster/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 26, "gui/border/monster/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 26, 26, "gui/border/monster/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 26, 242, "gui/border/monster/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 26, 26, "gui/border/monster/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 26, "gui/border/monster/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 26, 26, "gui/border/monster/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 26, 242, "gui/border/monster/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        img img8 = new img(new lnm(this.bzd));
        SFPoint sFPoint8 = this.byg.kax;
        this.byg.getClass();
        this.byg.getClass();
        this.bze = new fkr(img8, sFPoint8, new SFPoint(-30, 9), this.kCZ.atM);
        this.bzf = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/woodencrate/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/woodencrate/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/woodencrate/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/woodencrate/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/woodencrate/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/woodencrate/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/woodencrate/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/woodencrate/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.bzg = new fkr(new img(new lnm(this.bzf)), this.kCZ.atG, this.kCZ.atH, this.kCZ.atM);
        this.bzh = new bsp(this.byg.kek, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzi = new bsp(this.byg.keu, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzj = new bsp(this.byg.kex, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzk = new bsp(this.byg.kib, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzl = new lpu(this.cvK, this.kEH, this.kEn, new gar(ggb.hjy), this.kDZ);
        this.bzm = new iri(0, 0, 0, 0, 0, 0, 0, 0, new jjs[]{bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 21, 21, "gui/border/trading/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_TOP, 388, 21, "gui/border/trading/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 21, 21, "gui/border/trading/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 21, 240, "gui/border/trading/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 21, 21, "gui/border/trading/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 388, 21, "gui/border/trading/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 21, 21, "gui/border/trading/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), bcs.a(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 21, 240, "gui/border/trading/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.bzn = new fkr(new img(new lnm(this.bzm)), this.kCZ.atG, this.kCZ.atH, this.kCZ.atM);
        this.bzo = new bsp(this.byg.kfy, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzp = new bsp(this.byg.kfx, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzq = new bsp(lzk.lEn, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzr = new bsp(this.byg.kfP, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzs = new his(null, "CLANS", this.byg.kgh, this.byg.kbb, eab.eUx, hip.ikn + "?CharacterKey=" + hip.OO + "&RequestOwner=" + SFWebGateRequestOwner.CLAN.Value, fti.gSA);
        this.bzt = new his(null, "HELP", this.byg.kgi, this.byg.kbb, eab.eUy, "http://www.eu1.darkfallonline.com/help/index.html", fti.gSC);
        this.bzu = new his(null, "BOARDS", this.byg.kgj, this.byg.kbb, eab.eUw, hip.iko, fti.gSy);
        this.bzv = new his(null, "JOURNAL", this.byg.kgk, this.byg.kbb, eab.eUz, hip.ikn + "?CharacterKey=" + hip.OO + "&RequestOwner=" + SFWebGateRequestOwner.JOURNAL.Value, fti.gSE);
        this.bzw = new baz(null, "SKILLS", this.byg.kgr, this.byg.keg, eab.eUE, this.byw, bie.ctP, fti.gSJ);
        this.bzx = new baz(null, "SPELLS", this.byg.kgs, this.byg.kej, eab.eUF, this.byy, bie.ctQ, fti.gSK);
        this.bzy = new bsp(this.byg.jZJ, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzz = new bsp(this.byg.kcF, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzA = new bsp(this.byg.jZO, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.bzB = new gyk(this.cvK, SFDimension.VERTICAL, this.byg.kiG, this.byg.kiH, this.byg.kiI, SFColorRGBA.COLORSHIFT_NEUTRAL, this.byg.kiJ, this.kCZ.ara);
        this.bzC = new bql(new bsp(this.byg.kbE, this.kCZ.atU), this.kCZ.atW, null, this.kCZ.atV);
        this.bzF = new eys();
        this.bzG = new ajc(4);
        this.bAs = new lpx[10];
        this.bAu = new gyt();
        this.bAJ = new acs();
        this.bAK = new gzl(this);
        this.bAL = new gzm(this);
        this.bAM = new gzn(this);
        this.bAN = new gzq(this);
        this.bAO = new gzp(this);
        this.bAP = new gzt(this);
        this.bAQ = new gzr(this);
        this.bAR = new gzw(this);
        this.bAS = new gzv(this);
        this.bAT = new cly(this);
        this.bAU = new cmd(this);
        this.bAV = new cmc(this);
        this.bAW = new cmj(this);
        this.bAX = new cmg(this);
        this.bAY = new cls(this);
        this.bAZ = new clr(this);
        this.bBa = new clu(this);
        this.bBb = new clt(this);
        this.bBc = new clv(this);
        this.bBd = new clg(this);
        this.bBe = new clf(this);
        this.bBl = new clj(this);
        this.bzE = this.JP.auk();
        this.bzD = Collections.unmodifiableList(Arrays.asList(this.a(SFPaperdollConstants$LayerTypes.LAYER_ARMS, 0, this.byg.keJ, this.byg.keK), this.a(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION, 0, this.byg.keL, this.byg.keM), this.a(SFPaperdollConstants$LayerTypes.LAYER_SHOES, 0, this.byg.keN, this.byg.keO), this.a(SFPaperdollConstants$LayerTypes.LAYER_RIGHT_EAR, 0, this.byg.keP, this.byg.keQ), this.a(SFPaperdollConstants$LayerTypes.LAYER_ELBOW, 0, this.byg.keR, this.byg.keS), this.a(SFPaperdollConstants$LayerTypes.LAYER_GIRDLE, 0, this.byg.keT, this.byg.keU), this.a(SFPaperdollConstants$LayerTypes.LAYER_GLOVES, 0, this.byg.keV, this.byg.keW), this.a(SFPaperdollConstants$LayerTypes.LAYER_GREAVES, 0, this.byg.keX, this.byg.keY), this.a(SFPaperdollConstants$LayerTypes.LAYER_HELMET, 0, this.byg.keZ, this.byg.kfa), this.a(SFPaperdollConstants$LayerTypes.LAYER_NECK, 0, this.byg.kfb, this.byg.kfc), this.a(SFPaperdollConstants$LayerTypes.LAYER_PANTS, 0, this.byg.kfd, this.byg.kfe), this.a(SFPaperdollConstants$LayerTypes.LAYER_PANTSARMOR, 0, this.byg.kff, this.byg.kfg), this.a(SFPaperdollConstants$LayerTypes.LAYER_RINGS, 0, this.byg.kfh, this.byg.kfi), this.a(SFPaperdollConstants$LayerTypes.LAYER_RINGS, 1, this.byg.kfj, this.byg.kfk), this.a(SFPaperdollConstants$LayerTypes.LAYER_ROBE, 0, this.byg.kfl, this.byg.kfm), this.a(SFPaperdollConstants$LayerTypes.LAYER_SHIELD, 0, this.byg.kfn, this.byg.kfo), this.a(SFPaperdollConstants$LayerTypes.LAYER_SHIRT, 0, this.byg.kfp, this.byg.kfq), this.a(SFPaperdollConstants$LayerTypes.LAYER_SHOULDERS, 0, this.byg.kfr, this.byg.kfs), this.a(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0, this.byg.kft, this.byg.kfu), this.a(SFPaperdollConstants$LayerTypes.LAYER_TORSO, 0, this.byg.kfv, this.byg.kfw)));
        this.bAE = new ikl(this);
        this.bAv = new lzf(amh2.aIb);
        this.bO = true;
        this.d(true);
        this.bAF = new gur(this, null);
        this.iqK.c(this.bAF);
        this.bAG = new fdb(this, null);
        this.bAF.c(this.bAG);
        this.bAI = new gko(this, null);
        this.iqK.c(this.bAI);
        this.bAH = new bgs(this, null);
        this.bAI.c(this.bAH);
        this.bzH = new gkr(this);
        this.bzI = new xd(this);
        this.bzJ = new abv(this, this.bzs);
        this.bzK = new abv(this, this.bzt);
        this.bzL = new ldo(this);
        this.bzM = new eba(this);
        this.bzN = new btk(this);
        this.bzO = new btt(this);
        this.bzP = new dek(this);
        this.bzQ = new mam(this);
        this.bAp = new bbe(this);
        this.bzR = new abv(this, this.bzv);
        this.bzS = new kks(this);
        this.bzT = new azm(this);
        this.bzU = new drd(this);
        this.bzV = new gmf(this);
        this.bzW = new gca(this);
        this.bzX = new bwx(this);
        this.bzY = new na(this);
        this.bzZ = new kym(this);
        this.bAa = new juy(this);
        this.bAb = new bng(this);
        this.bAc = new eun(this);
        this.bAd = new dxf(this, this.bzw);
        this.bAe = new dxf(this, this.bzx);
        this.bAf = new exy(this);
        this.bAg = new dji(this);
        this.bAh = new lhq(this);
        this.bAi = new xw(this);
        this.bAj = new kdr(this);
        this.bAk = new iet(this);
        this.bAl = null;
        this.bAm = new jnf(this);
        this.bAn = new iyw(this);
        this.bAo = new lrd(this);
        this.bAq = new cyt(this);
        this.bAr = new kcq(this);
        for (int i2 = 0; i2 < this.bAs.length; ++i2) {
            this.bAs[i2] = new lpx(this, i2);
        }
        this.bAt = Collections.unmodifiableList(Arrays.asList(this.bAs));
        this.bAw = new hwz(this);
        this.bAx = new kdk(this);
        this.bAy = new ewm(this);
        this.bAA = new djg(this);
        this.bAz = new kmm(this);
        this.bAB = new aki(this);
        this.bAC = new gkx(this);
        this.bAD = eoq.a(this.getClass(), eqn.class, this, false, true, false);
        Collection collection = eoq.a(this.getClass(), eqn[].class, this, false, true, false);
        for (eqn[] eqnArray : collection) {
            this.bAD.addAll(Arrays.asList(eqnArray));
        }
        this.cN().cO(false);
        this.bBf = false;
        this.ci(false);
        hip.icS = true;
    }

    public final amh cN() {
        assert (this.isConstructed());
        return (amh)this.fbb;
    }

    public final List IV() {
        return this.bAt;
    }

    public final gve IW() {
        assert (this.bO);
        return this.bzF;
    }

    public final void c(boolean bl2, boolean bl3) {
        assert (this.bO);
        if (bl2 == this.bBf) {
            return;
        }
        this.bBf = bl2;
        this.ci(bl3);
    }

    public final void a(lqj lqj2, inm inm2, List list) {
        Object object;
        assert (this.bO);
        if (lqj2 != null) assert (lqj2.hWb.d(inm2));
        list.add(new az(this.kEC, (lqj2 == null || lqj2.aDl() == null ? inm2.aDl() : lqj2.aDl()).h()));
        list.add(new az(this.dEE, inm2.bHg().h()));
        if (inm2 instanceof aur && ((aur)(object = (gtl[])inm2)).EU()) {
            list.add(new az(this.kEC, new lns(" ").h()));
            if (((aur)object).EV()) {
                list.add(new az(this.kEE, eab.eOI.h()));
            } else {
                list.add(new az(this.kEE, eab.eOH.h()));
            }
        }
        if (lqj2 != null) {
            Object object2;
            int n2;
            if (!(lqj2 instanceof gft)) {
                object = lqj2.cpj();
                for (n2 = 0; n2 < ((gtl[])object).length; ++n2) {
                    object2 = ((gtl)object[n2]).hFD == null ? ((gtl)object[n2]).bkL : eab.eWg.a(((gtl)object[n2]).bkL, ((gtl)object[n2]).hFD);
                    list.add(new az(this.dED, ((hbe)object2).h()));
                }
            }
            if (lqj2 instanceof clk) {
                object = (clk)lqj2;
                if (((clk)object).agh()) {
                    Object object3;
                    list.add(new az(this.kEC, new lns(" ").h()));
                    list.add(new az(this.kED, new lns("Protections:").h()));
                    list.add(new az(this.kED, new lns("-------------").h()));
                    ca ca2 = this.dED;
                    object2 = ((clk)object).jt(1680);
                    if (object2 != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOr, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(1744)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOB, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(6416)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOD, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(1936)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOs, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(2096)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOt, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(2704)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOu, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(3248)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOv, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(3280)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOw, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(4464)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOE, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(3536)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOx, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(3568)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOF, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(4016)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOC, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(4496)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOy, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(4912)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOz, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(5536)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOA, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                    if ((object2 = ((clk)object).jt(4208)) != null && ((efr)object2).OX() != 0.0f) {
                        object3 = eab.eWg.a(eab.eOG, new jhx(((efr)object2).OX()));
                        list.add(new az(ca2, ((hbe)object3).h()));
                    }
                }
                n2 = 0;
                for (Object object3 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                    ca ca3 = this.dED;
                    bee bee2 = ((clk)object).lG(((SFEnchantmentConstants$EnchantmentType)((Object)object3)).AttributeType);
                    if (bee2 == null || bee2.getEnchantmentInfo() == null) continue;
                    if (n2 == 0) {
                        list.add(new az(this.kEC, new lns(" ").h()));
                        list.add(new az(this.kED, new lns("Enchantments:").h()));
                        list.add(new az(this.kED, new lns("----------------").h()));
                    }
                    ++n2;
                    bhq bhq2 = new bhq(bee2.getEnchantmentName(), bee2.Kf());
                    list.add(new az(ca3, ((hbe)bhq2).h()));
                }
            } else if (lqj2 instanceof gft) {
                object = (gft)lqj2;
                bie bie2 = (bie)inm2;
                object2 = eab.eWh.a(new jhx(((gft)object).getLevel()));
                list.add(new az(this.dED, ((hbe)object2).h()));
            }
            return;
        }
        if (inm2 instanceof bie) {
            object = lji.Lk(inm2.Type);
            if (object == null) {
                return;
            }
            kjq[] kjqArray = ((SFTrainingRule)object).Requirements;
            list.add(new az(this.kED, eab.eWj.h()));
            for (kjq kjq2 : kjqArray) {
                hbe hbe2;
                Comparable comparable;
                Object object4;
                if (kjq2 instanceof SFRequirementForSkill) {
                    object4 = new r(((SFRequirementForSkill)kjq2).SkillLevel);
                    comparable = hsj.bvK().pi(((SFRequirementForSkill)kjq2).SkillType);
                    if (comparable == null) continue;
                    hbe2 = eab.eWi.a(new hbe[]{((fcv)comparable).KQ(), object4});
                    list.add(new az(this.dED, hbe2.h()));
                    continue;
                }
                if (!(kjq2 instanceof SFRequirementForAttribute)) continue;
                object4 = (SFRequirementForAttribute)kjq2;
                comparable = new r(((SFRequirementForAttribute)object4).AttributeValue);
                hbe2 = new lns(((SFRequirementForAttribute)object4).getAttributeName());
                hbe hbe3 = eab.eWi.a(new hbe[]{hbe2, comparable});
                list.add(new az(this.dED, hbe3.h()));
            }
        }
    }

    public final void IX() {
        assert (this.bO);
        assert (this.bBi == null);
        this.bBi = this.a("This button is temporarily disabled.", null, new ljj[]{byf}, null, byf, byf, this.bAQ);
    }

    public final ivp b(an an2) {
        assert (this.bO);
        SFGuiDarkfall$ClutterizerSelector sFGuiDarkfall$ClutterizerSelector = (SFGuiDarkfall$ClutterizerSelector)this.bAJ.sA().gL();
        switch (sFGuiDarkfall$ClutterizerSelector) {
            case ANIMATING: {
                return new htu(this, this.bAJ.sB(), an2);
            }
            case FADING: {
                return new fbz(this, this.bAJ.sB(), an2);
            }
        }
        assert (false) : this.bAJ.sA();
        return new fbz(this, this.bAJ.sB(), an2);
    }

    public final boolean IY() {
        assert (this.bO);
        return this.bBf;
    }

    public final boolean IZ() {
        assert (this.bO);
        return this.JP.auk() - this.bzE < 2.0;
    }

    public final float d(boolean bl2, boolean bl3) {
        if (bl2 && !this.IY()) {
            return (float)this.bAJ.sJ().getValue();
        }
        if (bl3) {
            return (float)this.bAJ.sH().getValue();
        }
        return (float)this.bAJ.sI().getValue();
    }

    public final void Ja() {
        if (this.bAJ.sN().getValue()) {
            this.c(true, true);
            this.bBk = new heg(this, null, this.bBd);
            this.bAF.c(this.bBk);
            this.bBk.aGt();
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        assert (this.bO);
        sFPersistence.persist("GuiOptions", this.bAJ);
        SFPersistence sFPersistence2 = sFPersistence.newScope("Chat");
        this.bAB.persistentPersist(sFPersistence2);
        sFPersistence2 = sFPersistence.newScope("WindowFactories_Predefined");
        this.f(sFPersistence2);
        sFPersistence.persist("WindowFactories_Dynamic", this.bAz.kAJ);
        if (sFPersistence.isReading()) {
            this.bAx.bXm();
            this.bAy.aJP();
            this.bAz.ccN();
        }
        return sFPersistence.isReading();
    }

    @Override
    protected void ah() {
        assert (this.bO);
        this.bAC.dispose();
        this.bAA.dispose();
        this.bAz.dispose();
        this.bAw.dispose();
        this.bAx.dispose();
        this.bAy.dispose();
        this.bAB.dispose();
        this.bAE.dispose();
        this.d(false);
        super.ah();
        assert (this.bzF.isEmpty());
        this.bO = false;
        hip.icS = false;
    }

    @Override
    protected void cK() {
        assert (this.bO);
        if (!this.bBf) {
            return;
        }
        super.cK();
    }

    @Override
    protected hvg Jb() {
        assert (this.bO);
        return new hvz();
    }

    @Override
    protected void a(hvg hvg2) {
        assert (this.bO);
        hvz hvz2 = (hvz)hvg2;
        super.a(hvg2);
        hvz2.bBf = this.bBf;
    }

    @Override
    protected void b(hvg hvg2) {
        assert (this.bO);
        hvz hvz2 = (hvz)hvg2;
        super.b(hvg2);
        this.c(hvz2.bBf, false);
    }

    @Override
    protected int Jc() {
        assert (this.bO);
        return (int)this.bAJ.sx().getValue();
    }

    @Override
    protected double Jd() {
        assert (this.bO);
        return this.bAJ.sF().getValue();
    }

    @Override
    protected void Je() {
        assert (this.bO);
        if (!this.bBf) {
            this.c(true, true);
        }
        this.cdi();
    }

    @Override
    protected void Jf() {
        assert (this.bO);
        this.cN().zG();
    }

    @Override
    protected void b(SFPersistentStore$Direction sFPersistentStore$Direction) {
        assert (this.bO);
        String string = this.cN().cq("gui_persistence");
        fbp.a(this, sFPersistentStore$Direction, string, "GuiPersistence", hip.icW);
    }

    @Override
    protected void eG() {
        super.eG();
        this.bAE.bFE();
    }

    @Override
    protected void Jg() {
        if (!this.bBf) {
            return;
        }
        super.Jg();
    }

    @Override
    protected zo Jh() {
        return this.bAF;
    }

    @Override
    protected hoh Ji() {
        List list = this.iqK.yk();
        for (int i2 = list.size() - 1; i2 >= 0; --i2) {
            eqi eqi2 = (eqi)list.get(i2);
            if (!(eqi2 instanceof hoh) || eqi2 instanceof gko) continue;
            return (hoh)eqi2;
        }
        return null;
    }

    @Override
    protected void Jj() {
        assert (this.bO);
        super.Jj();
        boolean bl2 = this.bsS() != null;
        this.cN().cO(bl2);
    }

    @Override
    protected void a(SFSize sFSize) {
        SFPoint sFPoint;
        HashMap<eqi, SFPoint> hashMap = new HashMap<eqi, SFPoint>();
        for (eqi eqi2 : this.bAF.yk()) {
            if (!(eqi2 instanceof kca)) {
                this.bAF.a(eqi2, 0.0f);
                continue;
            }
            sFPoint = eqi2.aFX();
            sFPoint = this.d(sFPoint, eqi2.getSize());
            hashMap.put(eqi2, sFPoint);
        }
        super.a(sFSize);
        for (eqi eqi2 : hashMap.keySet()) {
            sFPoint = (SFPoint)hashMap.get(eqi2);
            sFPoint = this.e(sFPoint, eqi2.getSize());
            eqi2.x(sFPoint);
        }
    }

    private void ci(boolean bl2) {
        this.cN().cN(this.bBf);
        if (this.bBf) {
            if (bl2) {
                this.a(this.byg.khM);
            }
            this.C(this.iqK.Se().getCenterPoint());
            this.c(this.iqq);
            this.bAF.qG().aGt();
        } else {
            if (this.bAE.acF()) {
                this.bAE.acx();
            }
            if (this.bth() != null) {
                this.u(null);
            }
            if (this.btm()) {
                this.aGl();
            }
            if (bl2) {
                this.a(this.byg.khN);
            }
            this.C(byd);
            this.c((gdn)null);
            this.btB();
            this.bts();
            this.bAF.i((eqi)null);
        }
        this.bzF.aKM();
    }

    private void Jk() {
        this.bAB.cT();
    }

    private void f(SFPersistence sFPersistence) {
        for (eqn eqn2 : this.bAD) {
            sFPersistence.persist(eqn2.buq, eqn2);
        }
    }

    protected final void Jl() {
        assert (this.bAf.aGQ());
        this.bAf.aGT();
    }

    public final void Jm() {
        assert (this.bBj == null);
        this.bBj = this.a(eab.eRw.h(), null, new ljj[]{byf}, null, byf, byf, this.bAS);
    }

    private void cX() {
        int n2;
        if (this.bAB != null && (n2 = this.bzG.z(this.JP.auk())) != 0) {
            hip.axc = n2;
            this.bAB.cX();
        }
    }

    private void Jn() {
        int n2 = this.JP.aum();
        if (n2 < this.bBh + 2) {
            return;
        }
        this.bBh = n2;
        this.c(!this.bBf, true);
    }

    private void Jo() {
        this.c(true, true);
    }

    private void d(iya iya2) {
        this.cN().c(iya2);
    }

    public void b(clk clk2) {
        if (this.bAb.aGQ()) {
            cif cif2 = this.bAb.SY();
            cif2.b(clk2);
        }
    }

    private hse a(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n2, SFPoint sFPoint, lzk lzk2) {
        lzk lzk3;
        switch (lzk2.ang.W) {
            case 32: {
                lzk3 = this.byg.kcJ;
                break;
            }
            case 64: {
                lzk3 = this.byg.kcK;
                break;
            }
            case 128: {
                lzk3 = this.byg.kcI;
                break;
            }
            default: {
                assert (false) : lzk2.ang.W;
                lzk3 = null;
            }
        }
        return new hse(sFPaperdollConstants$LayerTypes, n2, sFPoint, lzk2, lzk3);
    }

    private void d(boolean bl2) {
        this.JP.aun().a(bl2, this.bAU);
        this.bAJ.sy().gO().a(bl2, this.bAR);
        this.cN().zC().a(bl2, this.bAT);
        this.cN().aIw.a(bl2, this.bBc);
        this.bAv.gO().a(bl2, this.bAV);
        this.bAu.gO().a(bl2, this.bAW);
        esj esj2 = this.cN().gN;
        esj2.a(bl2, fti.gSm, this.bAX);
        esj2.a(bl2, fti.gSk, this.bAY);
        esj2.a(bl2, fti.gSl, this.bAZ);
        esj2.a(bl2, fti.gSj, this.bBa);
        esj2.a(bl2, fti.gTs, this.bBb);
    }

    static /* synthetic */ boolean d(bcs bcs2) {
        return bcs2.bO;
    }

    static /* synthetic */ boolean e(bcs bcs2) {
        return bcs2.bBf;
    }

    static /* synthetic */ kca f(bcs bcs2) {
        return bcs2.bBi;
    }

    static /* synthetic */ kca a(bcs bcs2, kca kca2) {
        bcs2.bBi = kca2;
        return bcs2.bBi;
    }

    static /* synthetic */ kca g(bcs bcs2) {
        return bcs2.bBj;
    }

    static /* synthetic */ kca b(bcs bcs2, kca kca2) {
        bcs2.bBj = kca2;
        return bcs2.bBj;
    }

    static /* synthetic */ void h(bcs bcs2) {
        bcs2.cX();
    }

    static /* synthetic */ void a(bcs bcs2, iya iya2) {
        bcs2.d(iya2);
    }

    static /* synthetic */ void i(bcs bcs2) {
        bcs2.Jk();
    }

    static /* synthetic */ void j(bcs bcs2) {
        bcs2.Jn();
    }

    static /* synthetic */ void k(bcs bcs2) {
        bcs2.Jo();
    }

    static /* synthetic */ boolean a(bcs bcs2, boolean bl2) {
        bcs2.bBg = bl2;
        return bcs2.bBg;
    }

    static /* synthetic */ boolean l(bcs bcs2) {
        return bcs2.bBg;
    }

    static /* synthetic */ heg m(bcs bcs2) {
        return bcs2.bBk;
    }

    static /* synthetic */ heg a(bcs bcs2, heg heg2) {
        bcs2.bBk = heg2;
        return bcs2.bBk;
    }
}

