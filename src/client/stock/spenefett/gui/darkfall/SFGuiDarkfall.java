// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoCreatureAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoProcEffect;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFRequirementForAttribute;
import spenefett.gamelogic.framework.object.resource.SFRequirementForSkill;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$ItemTier;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.resource.SFTrainingRule;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.framework.skins.SFSkinCatalogAppliesTo;
import spenefett.gamelogic.framework.skins.SFSkinCatalogEntry;
import spenefett.gamelogic.framework.webgate.SFWebGateRequestOwner;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFCraftingQuestIndicator;
import spenefett.gui.darkfall.SFDocumentOptionsMap$MarkerDisplayStyle;
import spenefett.gui.darkfall.SFGuiDarkfall$ClutterizerSelector;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFHudBarLayout;
import spenefett.gui.darkfall.SFTutorialTopics;
import spenefett.gui.darkfall.SFWindowTutorial;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.darkfall.windowfactories.SFFactoryOfWindowForCharacterPane;
import spenefett.gui.darkfall.windowfactories.SFFactoryOfWindowForCharacterPane$Kind;
import spenefett.gui.framework.SFClutterizerAnimating;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFDragDropServer;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;
import spenefett.gui.framework.components.SFComponentPaperdollTab$QuestTrimTarget;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public final class SFGuiDarkfall
extends jzh
implements ndu {
    private static final String chmr = "gui//effects//ef_impact_protection_bonus.dds";
    private static final boolean annj = true;
    private static final SFPoint annk = new SFPoint(-10000, -10000);
    private static final int annl = 4;
    private static final kuw annm = new kuw(nfb.bqlc);
    public final lbb annn;
    public SFColorRGBA anno;
    public SFColorRGBA annp;
    public final kwy annq;
    public final hpj annr;
    public final kbp anns;
    public final kwy annt;
    public final kwy annu;
    public final kwy annv;
    public final kwy annw;
    public final kwy annx;
    public final iuo anny;
    public final iuo annz;
    public final iuo anoa;
    public final iuo anob;
    public final ium anoc;
    public final ium anod;
    public final ium anoe;
    public final ium anof;
    public final ium crhq;
    public final iuo anog;
    public final iuu anoh;
    public final iuf anoi;
    public final iur anoj;
    public final iur anok;
    public final iuj cgye;
    public final iur cgyf;
    public final iur cgyg;
    public final SFHudBarLayout cgyh;
    public final qpr cgyi;
    private final ndk cgyj;
    public final iuj anol;
    public final iuj anom;
    public final iur anon;
    public final iur anoo;
    public final ivj anop;
    private final jat anoq;
    public final ixj anor;
    private final jat anos;
    public final ixj anot;
    public final ism anou;
    private final kkv anov;
    public final hvf anow;
    public final hvf anox;
    public final hvf cgyk;
    public final kkv anoy;
    public final hvf anoz;
    public final kkv anpa;
    public final kkv cksj;
    public final kkv ciyg;
    public final hvf ciyh;
    public final hvf anpb;
    public final hvf anpc;
    public final kkv anpd;
    public final kkv anpe;
    public final kkv anpf;
    public final hvf anpg;
    public final hvf anph;
    public final hvf anpi;
    public final hvf anpj;
    private final kkv anpk;
    public final hvf anpl;
    private final kkv anpm;
    private final kkv anpn;
    private final kkv anpo;
    private final kkv anpp;
    private final kkv anpq;
    private final kkv anpr;
    private final kkv crhr;
    public final hvf anps;
    private final kkv crhs;
    public final hvf crht;
    public final hvf anpt;
    public final hvf anpu;
    public final hvf anpv;
    public final hvf crhu;
    public final hvf anpw;
    private final kkv anpx;
    public final hvf anpy;
    private final kkv anpz;
    public final hvf anqa;
    private final kkv anqb;
    public final hvf anqc;
    private final kkv anqd;
    public final hvf anqe;
    private final kkv anqf;
    public final hvf anqg;
    private final kkv anqh;
    public final hvf anqi;
    private final kkv anqj;
    public final hvf anqk;
    public final lbb anql;
    public final lbb anqn;
    public final lbb anqo;
    public final lbb anqp;
    public final lbb anqq;
    public final hkv anqr;
    private final kkv anqs;
    public final hvf anqt;
    public final lbb anqu;
    public final lbb anqv;
    public final lbb anqw;
    public final lbb anqx;
    public final lbb anqy;
    private final jsg anqz;
    private final jsg anra;
    private final jsg anrb;
    private final jsg anrc;
    private final jxj anrd;
    private final jxj anre;
    private final qme ceyx;
    public final lbb anrf;
    public final lbb anrg;
    public final lbb anrh;
    public final lbb anri;
    public final lbb anrj;
    public final ldx anrk;
    public kbe anrl;
    public final List anrm;
    private final double anrn;
    private final nfo anro;
    private final nfx anrp;
    public final jsx anrq;
    public final jvv anrr;
    public final qsi chja;
    public final jub anrs;
    public final jyl anrt;
    public final sje crhv;
    public final jvf anru;
    public final jtb anrv;
    public final jsd anrw;
    public final jtg anrx;
    public final jsd anry;
    public final jti anrz;
    public final jtn ansa;
    public final jtx ansb;
    public final jtq ansc;
    public final juf ansd;
    public final juo anse;
    public final jup ansf;
    public final jus ansg;
    public final jym ansh;
    public final sij crhw;
    public final juu ansi;
    public final sjb crhx;
    public final jsd ansj;
    public final jvx ansk;
    public final jwe ansl;
    public final jwp ansm;
    public final jxa ansn;
    public final jxb anso;
    public final jxc ansp;
    public final sin crhy;
    public final jxe ansq;
    public final jwz ansr;
    public final jxd anss;
    public final jvr anst;
    public final jum ansu;
    public final jvg ansv;
    public final jvg answ;
    public final jxi ansx;
    public final jxi ansy;
    public final qmd ceyy;
    public final jxq ansz;
    public final jxr anta;
    public final jyh antb;
    public final jyj antc;
    public final jwh ante;
    public final jsq antf;
    public final jxm antg;
    public final jut anth;
    public final jxu anti;
    public final jtt antj;
    public final jxg antk;
    public final qub ciht;
    public final siz crhz;
    public final qua cihu;
    public final jvs antl;
    public final jrz antm;
    public final sih cria;
    public final rat ckrm;
    public final jgn antn;
    public final jhk anto;
    public final jxk antp;
    public final qay cctm;
    public final qss chms;
    public final qbf ccto;
    public final jye antq;
    public final jsh antr;
    public final jwn ants;
    public final siu crib;
    public final jsz antt;
    public final jrv antu;
    public final jyg antv;
    public final sja cric;
    public final qwg cjjr;
    public final jrs antw;
    public final hyb antx;
    public final qrt cgyl;
    public final jsb antz;
    public final jsk anua;
    public final SFFactoryOfWindowForCharacterPane anub;
    private final jxf[] anuf;
    private final List anug;
    private static final int cgym = 9;
    private final qrw[] cgyn;
    private final List cgyo;
    public final jtv anuh;
    public final jtw anui;
    public final llm anuj;
    public static lmr anuk;
    private final hqu anul;
    public final hqz anum;
    public final hrh anun;
    public final hrf anuo;
    private final hrn anup;
    private final hrs anuq;
    public final hqr anur;
    private final hru anus;
    private final hrc anut;
    public final qif ceyz;
    public final raj ckpr;
    public final qhj ceza;
    public final SFCraftingQuestIndicator crid;
    public final rva crie;
    private final Collection anuu;
    private final Collection anuv;
    public final SFDragDropServer anuw;
    public final ifm anux;
    private final iih anuy;
    public final iim anuz;
    public final qyo cjxe;
    public final qza cjxf;
    public final qys cjxg;
    public final rzd crif;
    public final qxr cjxh;
    public final qxr cjxi;
    public final qxr cjxj;
    public final qxr crig;
    public final rtf crih;
    public final rul crii;
    public final kop anva;
    public final hoi anvb;
    private final lmh anvc;
    private final lmh anvd;
    private final lmh anve;
    private final lmh anvf;
    private final lmh anvg;
    private final lmh anvh;
    public final ndk anvi;
    private final ndk anvj;
    private final ndk anvk;
    private final ndk anvl;
    private final ndk anvm;
    private final ndk anvn;
    private final ndk anvo;
    private final ndk anvp;
    private final lmh anvs;
    private final lmh anvt;
    private final lmh anvu;
    private final lmh anvv;
    private final lmh anvw;
    private final ndf anvx;
    private final ndk anvy;
    private final ndk anvz;
    private final ndk anwa;
    public boolean amkw;
    public boolean anwb;
    public boolean anwc;
    public boolean aidy;
    public boolean anwd;
    private int anwe;
    public kdw anwf;
    public kdw anwg;
    public SFWindowTutorial anwh;
    private boolean crij;
    private boolean crik;
    private int cril;
    public hxi anwi;
    public jrv anwj;
    private dhr wkb;
    private final Map crim;
    private boolean cezb;
    private final ndk cezc;
    private static final int crin = 12;
    public SFGUID crio;
    private boolean crip;
    public final ndk anwk;
    public hxi criq;
    public final ndk crir;
    public boolean cris;
    private static final double crit = 1.0;
    public double criu;
    private final ndk criv;
    public final ndk criw;
    private static final int crix = 4;
    private final Set criy;
    private boolean criz;
    private Set crja;
    private Set crjb;
    private Set crjc;
    private SFGuiItemClass crjd;
    private int crje;
    private boolean crjf;
    private final ndk ckki;

    public final kwy aaa(SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y, boolean bl) {
        return new kwz(new kbp("Arial", 13, 800, false), this.anno, sFComponentText$ALIGNMENT_X, sFComponentText$ALIGNMENT_Y, bl);
    }

    public final kwy aab(SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y, boolean bl) {
        return new kwz(new kbp("Arial", 10, 800, false), this.annp, sFComponentText$ALIGNMENT_X, sFComponentText$ALIGNMENT_Y, bl);
    }

    public final void bxx(boolean bl) {
        boolean bl2 = bl != this.cgyh.crpi;
        this.cgyh.crpi = bl;
        if (this.anux != null) {
            this.anux.yck();
        }
        this.cgyi.xve();
        if (bl2) {
            this.xtv();
        }
    }

    private iuj aab(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        return new iuj(this.annr.cgxw, this.annr.cgxx, this.annr.cgxy, sFColorRGBA, this.annr.cgxz, sFColorRGBA2);
    }

    public SFGuiDarkfall(SFGuiManagerDarkfall sFGuiManagerDarkfall, lid lid2) {
        super(sFGuiManagerDarkfall, lid2, sFGuiManagerDarkfall.bcaq.pwr().getSize());
        int n;
        this.annn = new lbb(this.awtk.awmb, this.awtk.awma);
        this.anno = SFColorRGBA.BRIGHT_WHITE;
        this.annp = SFColorRGBA.BRIGHT_WHITE;
        this.annq = new kwz(new kbp("Arial", 10, 800, false), SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.annr = new hpj();
        this.anns = this.awtk.awin;
        this.annt = new kwz(this.awtk.awim, SFColorRGBA.BLACK, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.annu = new kwz(this.awtk.awiv, new SFColorRGBA(255.0f, 0.0f, 0.0f), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.annv = new kwz(this.awtk.awiu, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.annw = new kwz(this.awtk.awim, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.annx = new kwz(this.awtk.awiw, SFColorRGBA.BRIGHT_WHITE, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
        this.anny = new iuo(this.annr.amvc, this.annr.amvs, this.annr.amvc, this.annr.amvr, this.annr.amvd, this.annr.amve);
        this.annz = new iuo(this.annr.amvc, this.annr.amvs, this.annr.amvc, this.annr.amvr, this.annr.amvd, this.annr.amve);
        this.anoa = new iuo(this.annr.amvc, this.annr.amvu, this.annr.amvc, this.annr.amvt, this.annr.amvd, this.annr.amve);
        this.anob = new iuo(this.annr.amvc, this.annr.amvw, this.annr.amvc, this.annr.amvv, this.annr.amvd, this.annr.amve);
        this.anoc = new ium(this.annr.amyh, this.annr.amyp, this.annr.amyj, this.annr.amyr);
        this.anod = new ium(this.annr.amyh, this.annr.amyq, this.annr.amyj, this.annr.amyr);
        this.anoe = new ium(this.annr.amyh, this.annr.amys, this.annr.amyj, this.annr.amyt);
        this.anof = new ium(this.annr.amyh, this.annr.amyu, this.annr.amyj, this.annr.amyv);
        this.crhq = new ium(this.annr.amyh, this.annr.crhf, this.annr.amyj, this.annr.crhg);
        this.anog = new iuo(this.annr.amvc, this.annr.amvy, this.annr.amvc, this.annr.amvx, this.annr.amvd, this.annr.amve);
        SFPoint sFPoint = this.annr.amvf;
        nkh nkh2 = this.annr.amvg;
        Objects.requireNonNull(this.annr);
        this.anoh = new iuu(this.anoc, sFPoint, SFColorRGBA.COLORSHIFT_NEUTRAL, nkh2, 5.0f);
        this.anoi = new iuf(this.annr.amyh, this.annr.amvz, this.annr.amyj, this.annr.amwa, this.annr.amyj, this.annr.amwb, this.annr.amwc);
        this.anoj = new iur(new iuj(this.annr.amwj, this.annr.amwk, this.annr.amwl, this.annr.amwh, this.annr.amwm, this.annr.amwi), this.annr.amxm, this.annr.amxn);
        this.anok = new iur(new iuj(this.annr.amwj, this.annr.amyn, this.annr.amwl, this.annr.amyw, this.annr.amyo, this.annr.amyx), this.annr.amxm, this.annr.amxn);
        this.cgye = this.aab(this.annr.amwp, this.annr.amwq);
        this.cgyf = new iur(this.aab(this.annr.amwh, this.annr.amwi), this.annr.amxm, this.annr.amxn);
        this.cgyg = new iur(this.aab(this.annr.amxg, this.annr.amxh), this.annr.amxm, this.annr.amxn);
        this.cgyh = new SFHudBarLayout();
        this.cgyi = new qpr(this);
        this.cgyj = new hpp(this);
        this.anol = new iuj(this.annr.amwr, this.annr.amws, this.annr.amwt, this.annr.amwp, this.annr.amwu, this.annr.amwq);
        this.anom = new iuj(this.annr.amxp, this.annr.amxq, this.annr.amxr, this.annr.amxt, this.annr.amxs, this.annr.amxu);
        this.anon = new iur(new iuj(this.annr.amxa, this.annr.amxb, this.annr.amxc, this.annr.amwy, this.annr.amxd, this.annr.amwz), this.annr.amxm, this.annr.amxn);
        this.anoo = new iur(new iuj(this.annr.amxi, this.annr.amxj, this.annr.amxk, this.annr.amxg, this.annr.amxl, this.annr.amxh), this.annr.amxm, this.annr.amxn);
        Objects.requireNonNull(this.annr);
        this.anop = new ivj(this.axby, this.awwe, nfb.brby, 5);
        this.anoq = new jat(this.axch, 16, this.awub, this.awtt, this.awts, this.awud, this.awtk.awmm);
        this.anor = new ixj(this.axav, this.axaf, this.anoq, this.awyx);
        this.anos = new jat(this.axch, 16, this.awub, this.awtt, this.awts, this.awud, this.awtk.awmm);
        this.anot = new ixj(this.axav, this.axaf, this.anos, this.awyx);
        SFSize sFSize = this.annr.anez;
        Objects.requireNonNull(this.annr);
        this.anou = new ism(this.axat, this.cwfb, sFSize, 2, this.annr.anfa);
        this.anov = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 28, 20, "gui/border/backpack/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 20, "gui/border/backpack/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 30, 20, "gui/border/backpack/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 30, 240, "gui/border/backpack/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 30, 19, "gui/border/backpack/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 19, "gui/border/backpack/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 28, 19, "gui/border/backpack/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 28, 240, "gui/border/backpack/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anow = new hvf(this.axcv, null, null, 0);
        this.anox = new hvf(this.axcw, null, null, 0);
        this.cgyk = new hvf(this.chit, null, null, 0);
        this.anoy = new kkv(40, 0, 92, 0, 92, 0, 92, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 32, "gui/border/frame_fixed/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 40, 32, "gui/border/frame_fixed/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 32, "gui/border/frame_fixed/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 92, 32, "gui/border/frame_fixed/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 32, "gui/border/frame_fixed/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_fixed/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_fixed/se", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 92, 5, "gui/border/frame_fixed/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_fixed/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 92, 5, "gui/border/frame_fixed/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_fixed/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_fixed/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.anoz = new hvf(new jzr(new kee(this.anoy)), this.awtk.awqw, this.awtk.awqx, this.awtk.awqy);
        this.anpa = new kkv(2, 0, 2, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 4, 16, "gui/border/frame_narrow/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 2, 16, "gui/border/frame_narrow/nww", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 128, 16, "gui/border/frame_narrow/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 2, 16, "gui/border/frame_narrow/nee", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 4, 16, "gui/border/frame_narrow/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 4, 32, "gui/border/frame_narrow/e", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 4, 4, "gui/border/frame_narrow/se", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 4, "gui/border/frame_narrow/s", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 4, 4, "gui/border/frame_narrow/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 4, 32, "gui/border/frame_narrow/w", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.cksj = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 4, 4, "gui/32x32_blank", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.ciyg = new kkv(2, 0, 2, 0, 2, 0, 2, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 32, "gui/border/frame_fixed/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 40, 32, "gui/border/frame_fixed/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 32, "gui/border/frame_fixed/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 92, 32, "gui/border/frame_fixed/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 32, "gui/border/frame_fixed/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_fixed/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_fixed/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 92, 5, "gui/border/frame_fixed/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_fixed/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 92, 5, "gui/border/frame_fixed/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_fixed/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_fixed/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.ciyh = new hvf(new jzr(new kee(this.ciyg)), this.awtk.awqw, this.awtk.awqx, this.awtk.awqy);
        this.anpb = new hvf(new jzr(new kee(this.anpa)), this.awtk.awqz, this.awtk.awra, this.awtk.awqy);
        this.anpc = new hvf(new jzr(new kee(this.anpa)), this.awtk.awrb, this.awtk.awra, this.awtk.awqy);
        this.anpd = new kkv(40, 0, 92, 0, 92, 0, 92, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 12, 32, "gui/border/minimap/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 40, 32, "gui/border/minimap/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 32, "gui/border/minimap/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 92, 32, "gui/border/minimap/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 12, 32, "gui/border/minimap/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 12, 4, "gui/border/minimap/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 12, 40, "gui/border/minimap/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 92, 40, "gui/border/minimap/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 40, "gui/border/minimap/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 92, 40, "gui/border/minimap/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 12, 40, "gui/border/minimap/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 12, 4, "gui/border/minimap/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.anpe = new kkv(252, 0, 92, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 32, "gui/border/chat_window/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 252, 32, "gui/border/chat_window/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 32, "gui/border/chat_window/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 92, 32, "gui/border/chat_window/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 32, "gui/border/chat_window/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_captionless/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_captionless/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_captionless/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_captionless/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_captionless/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.anpf = new kkv(40, 0, 92, 0, 92, 0, 92, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 5, 32, "gui/border/frame_fixed/nw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 40, 32, "gui/border/frame_fixed/nnw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 4, 32, "gui/border/frame_fixed/n", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 92, 32, "gui/border/frame_fixed/nne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 5, 32, "gui/border/frame_fixed/ne", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 5, 4, "gui/border/frame_fixed/e", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 5, 5, "gui/border/frame_fixed/se", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_RIGHT, 92, 5, "gui/border/frame_fixed/sse", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 4, 5, "gui/border/frame_fixed/s", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 92, 5, "gui/border/frame_fixed/ssw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 5, 5, "gui/border/frame_fixed/sw", SFComponentBorder$Section$STYLE$BehaviorEnum.Size), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 5, 4, "gui/border/frame_fixed/w", SFComponentBorder$Section$STYLE$BehaviorEnum.Size)});
        this.anpg = new hvf(new jzr(new kee(this.anpd)), this.awtk.awqw, this.awtk.awqx, this.awtk.awqy);
        this.anph = new hvf(new jzr(new kee(this.anpe)), this.awtk.awqw, this.awtk.awqx, this.awtk.awqy);
        this.anpi = new hvf(new jzr(new kee(this.anpf)), this.awtk.awqw, this.awtk.awqx, this.awtk.awqy);
        jzr jzr2 = new jzr(new kee(this.anpf));
        SFPoint sFPoint2 = this.annr.awqw;
        Objects.requireNonNull(this.annr);
        Objects.requireNonNull(this.annr);
        this.anpj = new hvf(jzr2, sFPoint2, new SFPoint(-10, 7), this.awtk.awqy);
        this.anpk = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/bag/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/bag/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/bag/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/bag/edge_right_simple", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/bag/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/bag/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/bag/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/bag/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anpl = new hvf(new jzr(new kee(this.anpk)), this.awtk.awqu, this.awtk.awqv, this.awtk.awqy);
        this.anpm = new kkv(36, 0, 0, 0, 36, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 7, 0, 9, "gui/cycle_bar/item_counter_horizontal_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 0, 7, 36, 9, "gui/cycle_bar/hotbar_slots_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 7, 4, 9, "gui/cycle_bar/hotbar_slots_top_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 7, 4, 9, "gui/cycle_bar/hotbar_slots_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 2, 0, 2, 4, "gui/cycle_bar/hotbar_slots_edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 0, 0, 4, 7, "gui/cycle_bar/hotbar_slots_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 4, 7, "gui/cycle_bar/hotbar_slots_bottom_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 0, 7, "gui/cycle_bar/item_counter_all_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 0, 0, 36, 7, "gui/cycle_bar/hotbar_slots_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 0, 0, 4, "gui/cycle_bar/item_counter_horizontal_left_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.anpn = new kkv(36, 0, 0, 0, 36, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 7, 0, 9, "gui/border/hotbar/cycle_bar/item_counter_horizontal_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_LEFT, 0, 7, 36, 9, "gui/border/hotbar/cycle_bar/hotbar_slots_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 7, 4, 9, "gui/border/hotbar/cycle_bar/hotbar_slots_top_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 7, 4, 9, "gui/border/hotbar/cycle_bar/hotbar_slots_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 2, 0, 2, 4, "gui/border/hotbar/cycle_bar/hotbar_slots_edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 0, 0, 4, 7, "gui/border/hotbar/cycle_bar/hotbar_slots_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 4, 7, "gui/border/hotbar/cycle_bar/hotbar_slots_bottom_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 0, 7, "gui/border/hotbar/cycle_bar/item_counter_all_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_BOTTOM_LEFT, 0, 0, 36, 7, "gui/border/hotbar/cycle_bar/hotbar_slots_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 0, 0, 4, "gui/border/hotbar/cycle_bar/item_counter_horizontal_left_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.anpo = new kkv(0, 0, 40, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 0, 7, 16, "gui/item_counter/item_counter_horizontal_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 0, 32, 16, "gui/item_counter/item_counter_horizontal_top_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_TOP_RIGHT, 0, 0, 40, 16, "gui/item_counter/item_counter_horizontal_top_main_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 0, 7, 16, "gui/item_counter/item_counter_all_top_main_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 0, 7, 4, "gui/item_counter/item_counter_horizontal_right_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 1, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 32, 7, "gui/item_counter/item_counter_horizontal_bottom_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 0, 7, 4, "gui/item_counter/item_counter_horizontal_left_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anpp = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 1, 0, 7, 16, "gui/item_counter/item_counter_vertical_top_main_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 0, 32, 16, "gui/item_counter/item_counter_vertical_top_main_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 0, 7, 16, "gui/item_counter/item_counter_all_top_main_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 0, 7, 32, "gui/item_counter/item_counter_vertical_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 1, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 32, 7, "gui/item_counter/item_counter_vertical_bottom_middle", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 7, 7, "gui/item_counter/item_counter_all_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 1, 0, 7, 32, "gui/item_counter/item_counter_vertical_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anpq = new kkv(0, 64, 0, 64, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 0, 2, 8, 17, "gui/border/hotbar/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 2, 8, 17, "gui/border/hotbar/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 2, 8, 17, "gui/border/hotbar/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 15, 8, 240, "gui/border/hotbar/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 0, 0, 8, 92, "gui/border/hotbar/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 8, 92, "gui/border/hotbar/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 8, 92, "gui/border/hotbar/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 0, 15, 8, 240, "gui/border/hotbar/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anpr = new kkv(0, 15, 0, 15, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 0, 2, 8, 2, "gui/border/hotbar/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 2, 8, 2, "gui/border/hotbar/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 2, 8, 2, "gui/border/hotbar/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 0, 8, 240, "gui/border/hotbar/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 0, 0, 8, 92, "gui/border/hotbar/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 8, 92, "gui/border/hotbar/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 0, 0, 8, 92, "gui/border/hotbar/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 0, 0, 8, 240, "gui/border/hotbar/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.crhr = new kkv(15, 0, 0, 0, 15, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 2, 0, 2, 8, "gui/border/hotbar/corner_top_right_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 0, 240, 8, "gui/border/hotbar/edge_right_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 0, 92, 8, "gui/border/hotbar/corner_bottom_right_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 0, 92, 8, "gui/border/hotbar/edge_bottom_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 0, 0, 92, 8, "gui/border/hotbar/corner_bottom_left_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 0, 240, 8, "gui/border/hotbar/edge_left_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 2, 0, 2, 8, "gui/border/hotbar/corner_top_left_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 2, 0, 2, 8, "gui/border/hotbar/edge_top_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anps = new hvf(new jzr(new kee(this.anpn)), null, this.annr.ampi, this.annr.ampj);
        this.crhs = new kkv(0, 0, 0, 0, 0, 36, 0, 36, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 7, 0, 9, 4, "gui/border/hotbar/cycle_bar/hotbar_slots_top_right_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 0, 0, 4, 2, "gui/border/hotbar/cycle_bar/hotbar_slots_edge_right_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 0, 0, 7, 4, "gui/border/hotbar/cycle_bar/hotbar_slots_bottom_right_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 0, 28, 7, 4, "gui/border/hotbar/cycle_bar/hotbar_slots_bottom_middle_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_RIGHT_LOWER, 0, 0, 7, 36, "gui/border/hotbar/cycle_bar/hotbar_slots_bottom_left_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 0, 8, 7, 0, "gui/border/hotbar/cycle_bar/item_counter_all_bottom_left_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 0, 7, 4, 0, "gui/border/hotbar/cycle_bar/item_counter_horizontal_left_middle_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 7, 7, 9, 0, "gui/border/hotbar/cycle_bar/item_counter_horizontal_top_left_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.SHOULDER_LEFT_LOWER, 7, 0, 9, 36, "gui/border/hotbar/cycle_bar/hotbar_slots_top_left_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 7, 28, 9, 4, "gui/border/hotbar/cycle_bar/hotbar_slots_top_middle_ccw", SFComponentBorder$Section$STYLE$BehaviorEnum.None)});
        this.crht = new hvf(new jzr(new kee(this.crhs)), null, this.annr.ampi, this.annr.ampj);
        this.anpt = new hvf(new jzr(new kee(this.anpo)), null, new SFPoint(-5, 0), 3);
        this.anpu = new hvf(new jzr(new kee(this.anpp)), null, new SFPoint(-5, 0), 3);
        this.anpv = new hvf(new jzr(new kee(this.anpr)), null, this.annr.ampg, 3);
        this.crhu = new hvf(new jzr(new kee(this.crhr)), null, this.annr.ampg, 3);
        this.anpw = new hvf(new jzr(new kee(this.awyq)), SFPoint.ZERO, this.annr.ampk, this.annr.ampl);
        this.anpx = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 19, 19, "gui/border/bank/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 19, "gui/border/bank/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 19, 19, "gui/border/bank/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 19, 256, "gui/border/bank/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 19, 19, "gui/border/bank/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 19, "gui/border/bank/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 19, 19, "gui/border/bank/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 19, 256, "gui/border/bank/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        jzr jzr3 = new jzr(new kee(this.anpf));
        SFPoint sFPoint3 = this.annr.awqw;
        Objects.requireNonNull(this.annr);
        Objects.requireNonNull(this.annr);
        this.anpy = new hvf(jzr3, sFPoint3, new SFPoint(-10, 5), this.awtk.awqy);
        this.anpz = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/boat_strongbox/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/boat_strongbox/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/boat_strongbox/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/boat_strongbox/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/boat_strongbox/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/boat_strongbox/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        jzr jzr4 = new jzr(new kee(this.anpz));
        SFPoint sFPoint4 = this.annr.amqa;
        Objects.requireNonNull(this.annr);
        Objects.requireNonNull(this.annr);
        this.anqa = new hvf(jzr4, sFPoint4, new SFPoint(-20, 5), this.awtk.awqy);
        this.anqb = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/boat_strongbox/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/boat_strongbox/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/boat_strongbox/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/boat_strongbox/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/boat_strongbox/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/boat_strongbox/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/boat_strongbox/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        jzr jzr5 = new jzr(new kee(this.anqb));
        SFPoint sFPoint5 = this.annr.amqd;
        Objects.requireNonNull(this.annr);
        Objects.requireNonNull(this.annr);
        this.anqc = new hvf(jzr5, sFPoint5, new SFPoint(-20, 5), this.awtk.awqy);
        this.anqd = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 26, 26, "gui/border/clanvault/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 604, 26, "gui/border/clanvault/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 26, 26, "gui/border/clanvault/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 26, 498, "gui/border/clanvault/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 26, 26, "gui/border/clanvault/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 604, 26, "gui/border/clanvault/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 26, 26, "gui/border/clanvault/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 26, 498, "gui/border/clanvault/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        jzr jzr6 = new jzr(new kee(this.anqd));
        SFPoint sFPoint6 = this.annr.ampx;
        Objects.requireNonNull(this.annr);
        Objects.requireNonNull(this.annr);
        this.anqe = new hvf(jzr6, sFPoint6, new SFPoint(-10, 5), this.awtk.awqy);
        this.anqf = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 28, 48, "gui/border/monster/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 48, "gui/border/monster/edge_top_player", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 28, 48, "gui/border/monster/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 28, 240, "gui/border/monster/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 28, 28, "gui/border/monster/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 28, "gui/border/monster/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 28, 28, "gui/border/monster/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 28, 240, "gui/border/monster/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anqg = new hvf(new jzr(new kee(this.anqf)), this.awtk.awqs, this.awtk.awqt, this.awtk.awqy);
        this.anqh = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 28, 48, "gui/border/monster/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 48, "gui/border/monster/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 28, 48, "gui/border/monster/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 28, 240, "gui/border/monster/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 28, 28, "gui/border/monster/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 28, "gui/border/monster/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 28, 28, "gui/border/monster/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 28, 240, "gui/border/monster/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        jzr jzr7 = new jzr(new kee(this.anqh));
        SFPoint sFPoint7 = this.annr.ampr;
        int n2 = this.annr.ampp;
        Objects.requireNonNull(this.annr);
        this.anqi = new hvf(jzr7, sFPoint7, new SFPoint(n2, 9), this.awtk.awqy);
        this.anqj = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 16, 16, "gui/border/woodencrate/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 320, 16, "gui/border/woodencrate/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 16, 16, "gui/border/woodencrate/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 16, 200, "gui/border/woodencrate/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 16, 16, "gui/border/woodencrate/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 320, 16, "gui/border/woodencrate/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 16, 16, "gui/border/woodencrate/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 16, 200, "gui/border/woodencrate/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anqk = new hvf(new jzr(new kee(this.anqj)), this.awtk.awqs, this.awtk.awqt, this.awtk.awqy);
        this.anql = new lbb(this.annr.amxz, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqn = new lbb(this.annr.amzg, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqo = new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqp = new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqq = new lbb(this.annr.anjw, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqr = new hkv(this.awym, this.axby, this.axaf, new iap(laz.bbdj), this.awyx);
        this.anqs = new kkv(0, 0, 0, 0, 0, 0, 0, 0, new SFComponentBorder$Section$STYLE[]{SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_LEFT, 21, 21, "gui/border/trading/corner_top_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_TOP, 388, 21, "gui/border/trading/edge_top", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_TOP_RIGHT, 21, 21, "gui/border/trading/corner_top_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_RIGHT, 21, 240, "gui/border/trading/edge_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_RIGHT, 21, 21, "gui/border/trading/corner_bottom_right", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_BOTTOM, 388, 21, "gui/border/trading/edge_bottom", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.CORNER_BOTTOM_LEFT, 21, 21, "gui/border/trading/corner_bottom_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move), SFGuiDarkfall.aaa(SFComponentBorder$SelectorOfSection.EDGE_LEFT, 21, 240, "gui/border/trading/edge_left", SFComponentBorder$Section$STYLE$BehaviorEnum.Move)});
        this.anqt = new hvf(new jzr(new kee(this.anqs)), this.awtk.awqs, this.awtk.awqt, this.awtk.awqy);
        this.anqu = new lbb(this.annr.andp, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqv = new lbb(this.annr.ando, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqw = new lbb(nkh.btxu, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqx = new lbb(this.annr.anek, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqy = new lbb(this.annr.amur, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anqz = new jsg(null, "CLANS", this.annr.anfg, this.annr.amqv, nfb.bqsz, SFDarkfallConfig.bpyq + "?CharacterKey=" + SFDarkfallConfig.dfh + "&RequestOwner=" + SFWebGateRequestOwner.CLAN.Value, lll.bdcn);
        this.anra = new jsg(null, "HELP", this.annr.anfi, this.annr.amqv, nfb.bqta, "http://www.riseofagon.com/getting-started/basics/help-window/", lll.bdcq);
        this.anrb = new jsg(null, "BOARDS", this.annr.anfj, this.annr.amqv, nfb.bqsy, SFDarkfallConfig.bpyr, lll.bdcl);
        this.anrc = new jsg(null, "JOURNAL", this.annr.anfk, this.annr.amqv, nfb.bqtb, SFDarkfallConfig.bpyq + "?CharacterKey=" + SFDarkfallConfig.dfh + "&RequestOwner=" + SFWebGateRequestOwner.JOURNAL.Value, lll.bdct);
        this.anrd = new jxj(null, "SKILLS", this.annr.anfr, new SFSize(550, 350), nfb.bqtf, this.anor, hsa.aoee, lll.bdde);
        this.anre = new jxj(null, "SPELLS", this.annr.anfs, this.annr.amxy, nfb.bqtg, this.anot, hsa.aoef, lll.bddf);
        this.ceyx = new qme(null, "SKILLS_UNIFIED", this.annr.anfr, this.annr.ceyu, nfb.cgmg, this.anor, new hsa[]{hsa.aoee, hsa.aoef}, lll.cgli);
        this.anrf = new lbb(this.annr.amod, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anrg = new lbb(this.annr.amul, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anrh = new lbb(this.annr.amul, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anri = new lbb(this.annr.amoi, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anrj = new lbb(this.annr.amod, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.anrk = new ldx(this.awym, SFDimension.VERTICAL, this.annr.anll, this.annr.anlm, this.annr.anln, SFColorRGBA.COLORSHIFT_NEUTRAL, this.annr.anlo, this.awtk.awju);
        this.anrl = new kbe(new lbb(this.annr.amrz, this.awtk.awri), this.awtk.awrk, null, this.awtk.awrj);
        this.anro = new nfo();
        this.anrp = new nfx(4);
        this.anuf = new jxf[15];
        this.cgyn = new qrw[9];
        this.anuj = new llm();
        this.ceyz = new qif();
        this.ckpr = new raj();
        this.ceza = new qhj();
        this.crid = new SFCraftingQuestIndicator(this);
        this.crie = new rva(this);
        this.cjxh = new qxr("skill_tracker_icon.xml");
        this.cjxi = new qxr("notification_icon.xml");
        this.cjxj = new qxr("quest_tracker_icon.xml");
        this.crig = new qxr("hud_souls_icon.xml");
        this.crih = new rtf("crosshair.xml");
        this.crii = new rul();
        this.anvb = new hoi();
        this.anvc = new hqa(this);
        this.anvd = new hqj(this);
        this.anve = new hqk(this);
        this.anvf = new hql(this);
        this.anvg = new hqm(this);
        this.anvh = new hqn(this);
        this.anvi = new hqo(this);
        this.anvj = new hqp(this);
        this.anvk = new hpq(this);
        this.anvl = new hpr(this);
        this.anvm = new hps(this);
        this.anvn = new hpt(this);
        this.anvo = new hpu(this);
        this.anvp = new hpv(this);
        this.anvs = new hpw(this);
        this.anvt = new hpx(this);
        this.anvu = new hpy(this);
        this.anvv = new hpz(this);
        this.anvw = new hqb(this);
        this.anvx = new hqc(this);
        this.anvy = new hqd(this);
        this.anvz = new hqe(this);
        this.anwa = new hqf(this);
        this.wkb = new dhr();
        this.crim = new HashMap();
        this.cezb = false;
        this.cezc = new hqh(this);
        this.anwk = new qid(this);
        this.criq = null;
        this.crir = new qie(this);
        this.cris = false;
        this.criu = -1.0;
        this.criv = new qpn(this);
        this.criw = new qpo(this);
        this.criy = EnumSet.noneOf(SFComponentPaperdollTab$QuestTrimTarget.class);
        this.crja = Collections.emptySet();
        this.crjb = Collections.emptySet();
        this.crjc = Collections.emptySet();
        this.crje = -1;
        this.ckki = new rtt(this);
        this.anrn = this.axkj.ryj();
        this.axkj.rym().aaa(true, this.cezc);
        this.anvb.sqw().aaa(true, this.criv);
        this.anrm = Collections.unmodifiableList(Arrays.asList(this.aaa(SFPaperdollConstants$LayerTypes.LAYER_ARMS, 0, this.annr.anbw, this.annr.anbx), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION, 0, this.annr.anby, this.annr.anbz), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_SHOES, 0, this.annr.anca, this.annr.ancb), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_RIGHT_EAR, 0, this.annr.ancc, this.annr.ancd), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_ELBOW, 0, this.annr.ance, this.annr.ancf), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_GIRDLE, 0, this.annr.ancg, this.annr.anch), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_GLOVES, 0, this.annr.anci, this.annr.ancj), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_GREAVES, 0, this.annr.anck, this.annr.ancl), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_HELMET, 0, this.annr.ancm, this.annr.ancn), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_NECK, 0, this.annr.anco, this.annr.ancp), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_PANTS, 0, this.annr.ancq, this.annr.ancr), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_PANTSARMOR, 0, this.annr.ancs, this.annr.anct), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_RINGS, 0, this.annr.ancu, this.annr.ancv), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_RINGS, 1, this.annr.ancw, this.annr.ancx), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_ROBE, 0, this.annr.ancy, this.annr.ancz), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_SHIELD, 0, this.annr.anda, this.annr.andb), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_SHIRT, 0, this.annr.andc, this.annr.andd), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_SHOULDERS, 0, this.annr.ande, this.annr.andf), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_CAPE, 0, this.annr.crhh, this.annr.crhi), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_WEAPON, 0, this.annr.andg, this.annr.andh), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_TORSO, 0, this.annr.andi, this.annr.andj), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG, 0, this.annr.andk, this.annr.andl), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_FOOD, 0, this.annr.crhj, this.annr.crhk), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK, 0, this.annr.andm, this.annr.andn), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK, 1, this.annr.crhl, this.annr.crhn), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK, 2, this.annr.crhm, this.annr.crhn), this.aaa(SFPaperdollConstants$LayerTypes.LAYER_FIGURINE, 0, new SFPoint(421, 5), new nkh(64, 64, "gui/paperdoll/mount.dds"))));
        this.anuw = new SFDragDropServer(this);
        anuk = new lmr(sFGuiManagerDarkfall.aohh);
        this.anux = new ifm(this, null);
        this.axln.aal(this.anux);
        this.anuy = new iih(this, null);
        this.anux.aal(this.anuy);
        this.anva = new kop(this, null);
        this.axln.aal(this.anva);
        this.anuz = new iim(this, null);
        this.anva.aal(this.anuz);
        this.cjxe = new qyo(this, null);
        this.anux.aal(this.cjxe);
        this.cjxf = new qza(this, null);
        this.anux.aal(this.cjxf);
        this.cjxg = new qys(this, null);
        this.anux.aal(this.cjxg);
        this.crif = new rzd(this, null);
        this.anux.aal(this.crif);
        this.bal(true);
        this.anrq = new jsx(this);
        this.anrr = new jvv(this);
        this.chja = new qsi(this);
        this.anrs = new jub(this);
        this.anrt = new jyl(this);
        this.crhv = new sje(this);
        this.anru = new jvf(this);
        this.anrv = new jtb(this);
        this.anrw = new jsd(this, this.anqz);
        this.anrx = new jtg(this);
        this.anry = new jsd(this, this.anra);
        this.anrz = new jti(this);
        this.ansa = new jtn(this);
        this.ansb = new jtx(this);
        this.ansc = new jtq(this);
        this.ansd = new juf(this);
        this.anse = new juo(this);
        this.ansf = new jup(this);
        this.ansg = new jus(this);
        this.ansh = new jym(this);
        this.crhw = new sij(this);
        this.ansi = new juu(this);
        this.crhx = new sjb(this);
        this.antl = new jvs(this);
        this.antm = new jrz(this);
        this.cria = new sih(this);
        this.ckrm = new rat(this);
        this.antn = new jgn(this);
        this.anto = new jhk(this);
        this.ansj = new jsd(this, this.anrc);
        this.ansk = new jvx(this);
        this.ansl = new jwe(this);
        this.ansm = new jwp(this);
        this.ansn = new jxa(this);
        this.anso = new jxb(this);
        this.ansp = new jxc(this);
        this.crhy = new sin(this);
        this.ansq = new jxe(this);
        this.ansr = new jwz(this);
        this.anss = new jxd(this);
        this.anst = new jvr(this);
        this.anub = new SFFactoryOfWindowForCharacterPane(this, SFFactoryOfWindowForCharacterPane$Kind.RESEARCH, "CHARACTER_RESEARCH", lll.bddk, nfb.bqxx);
        this.ansu = new jum(this);
        this.ansv = new jvg(this, sFGuiManagerDarkfall.aofz.aumv);
        this.answ = new jvg(this, sFGuiManagerDarkfall.aofz.aumw);
        this.ansx = new jxi(this, this.anrd);
        this.ansy = new jxi(this, this.anre);
        this.ceyy = new qmd(this, this.ceyx);
        this.ansz = new jxq(this);
        this.anta = new jxr(this);
        this.antb = new jyh(this);
        this.antc = new jyj(this);
        this.ante = new jwh(this);
        ruj.aac(this.anvb.xti());
        this.antf = new jsq(this);
        this.antg = new jxm(this);
        this.anth = null;
        this.anti = new jxu(this);
        this.antj = new jtt(this);
        this.antk = new jxg(this);
        this.ciht = new qub(this);
        this.crhz = new siz(this);
        this.cihu = new qua(this);
        this.antp = new jxk(this);
        this.cctm = new qay(this);
        this.chms = new qss(this);
        this.ccto = new qbf(this);
        this.antq = new jye(this);
        this.antr = new jsh(this);
        this.ants = new jwn(this);
        this.crib = new siu(this);
        this.antt = new jsz(this);
        this.antu = new jrv(this);
        this.antv = new jyg(this);
        this.cric = new sja(this);
        this.cjjr = new qwg(this);
        this.antz = new jsb(this);
        this.antw = new jrs(this);
        this.antx = new hyb(this);
        this.cgyl = new qrt(this);
        this.anua = new jsk(this);
        this.anuh = new jtv(this);
        this.anui = new jtw(this);
        for (n = 0; n < this.anuf.length; ++n) {
            this.anuf[n] = new jxf(this, n, this.annr.anjx);
        }
        this.anug = Collections.unmodifiableList(Arrays.asList(this.anuf));
        for (n = 0; n < this.cgyn.length; ++n) {
            this.cgyn[n] = new qrw(this, n, this.annr.anjx);
        }
        this.cgyo = Collections.unmodifiableList(Arrays.asList(this.cgyn));
        this.anul = new hqu(this);
        this.anum = new hqz(this);
        this.anun = new hrh(this);
        this.anuo = new hrf(this);
        this.anuq = new hrs(this);
        this.anup = new hrn(this);
        this.anur = new hqr(this);
        this.anus = new hru(this);
        this.anut = new hrc(this);
        this.anuu = nle.aaa(this.getClass(), hpd.class, this, false, true, false);
        Collection collection = nle.aaa(this.getClass(), hpd[].class, this, false, true, false);
        for (ndu[] nduArray : collection) {
            this.anuu.addAll(Arrays.asList(nduArray));
        }
        this.anuv = nle.aaa(this.getClass(), hox.class, this, false, true, false);
        collection = nle.aaa(this.getClass(), hox[].class, this, false, true, false);
        for (ndu[] nduArray : collection) {
            this.anuv.addAll(Arrays.asList(nduArray));
        }
        this.mfz().bhk(false);
        this.aidy = false;
        this.bbb(false);
        SFDarkfallConfig.bpii = true;
        ++SFDarkfallConfig.cxid;
        if (this.mfz().aohd.ekq()) {
            this.anrx.mfo();
        }
        this.amkw = true;
        if (this.anwb) {
            this.anwb = false;
            this.aaa(anuk);
        }
        if (this.anwc) {
            this.anwc = false;
            this.aaa(this.anuj);
        }
    }

    public final SFGuiManagerDarkfall mfz() {
        assert (this.oyt());
        return (SFGuiManagerDarkfall)this.bcbv;
    }

    public final List mga() {
        return this.anug;
    }

    public final List vfg() {
        return this.cgyo;
    }

    public final hrs vfh() {
        return this.anuq;
    }

    public final ndi mgb() {
        assert (this.amkw);
        return this.anro;
    }

    public final void buz(boolean bl) {
        if (!this.amkw || this.anwd == bl) {
            return;
        }
        this.anwd = bl;
        this.axln.bew(this.anwd);
    }

    public final void aal(boolean bl, boolean bl2) {
        assert (this.amkw);
        if (bl == this.aidy) {
            return;
        }
        this.aidy = bl;
        this.bbb(bl2);
    }

    public static nlg eiw(int n) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugg)) {
            return nfb.cglp;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugd)) {
            return nfb.cglo;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugi)) {
            return nfb.cglr;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugv)) {
            return nfb.cglq;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugh)) {
            return nfb.cglt;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugf)) {
            return nfb.cgls;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugm)) {
            return nfb.cglu;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugt)) {
            return nfb.cglv;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugu)) {
            return nfb.cglw;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uge)) {
            return nfb.cglx;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugn)) {
            return nfb.cgly;
        }
        return null;
    }

    public static nlg aab(int n, hrv hrv2) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugg)) {
            return nfb.cgma;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugd)) {
            return nfb.cgma;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugi)) {
            return nfb.cgma;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugv)) {
            return nfb.cgma;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugh)) {
            return nfb.cgmc;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugf)) {
            return nfb.cgmc;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugm)) {
            return nfb.cgmb;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugt)) {
            return nfb.cgmb;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugu)) {
            aft aft2;
            if (hrv2 instanceof hsc && (aft2 = ((hsc)hrv2).cxr(1568)) != null && aft2.getEnchantmentName() != null) {
                String string = aft2.getEnchantmentName();
                if (string.endsWith(" Damage")) {
                    string = string.substring(0, string.length() - " Damage".length());
                }
                return new nly(string);
            }
            return nfb.cgmd;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uge)) {
            return nfb.cgme;
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugn)) {
            return nfb.cgmf;
        }
        return null;
    }

    public static int eix(int n) {
        SFResourceGroup sFResourceGroup = dho.arc("weapons");
        if (sFResourceGroup != null && sFResourceGroup.containsResource(n)) {
            return 2;
        }
        SFResourceGroup sFResourceGroup2 = dho.arc("magestaffs");
        if (sFResourceGroup2 != null && sFResourceGroup2.containsResource(n)) {
            return 2;
        }
        SFResourceGroup sFResourceGroup3 = dho.arc("apparel");
        if (sFResourceGroup3 != null && sFResourceGroup3.containsResource(n)) {
            return 1;
        }
        SFResourceGroup sFResourceGroup4 = dho.arc("general");
        if (sFResourceGroup4 != null && sFResourceGroup4.containsResource(n)) {
            return 1;
        }
        return 0;
    }

    private float aaa(hrv hrv2, SFGuiItemClass sFGuiItemClass) {
        if (!(hrv2 instanceof hsc)) {
            return 1.0f;
        }
        hsc hsc2 = (hsc)hrv2;
        afu afu2 = hsc2.adb(1232);
        afu afu3 = hsc2.adb(1234);
        if (afu2 == null || afu3 == null) {
            return 1.0f;
        }
        return qww.aaf(sFGuiItemClass.Type, afu2.aom(), afu3.aom());
    }

    private void aam(List list, int n) {
        List list2;
        if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.ulr) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.ulp)) {
            return;
        }
        afm afm2 = SFResourceConstants.adv(n, 1088);
        if (!(afm2 instanceof afu)) {
            return;
        }
        float f = ((afu)afm2).aom();
        list.add(new kdu(this.axbn, new nly(" ").fjh()));
        list.add(new kdu(this.cfuh, nfb.cxqp.fjh()));
        String string = f == (float)Math.round(f) ? Integer.toString(Math.round(f)) : String.format("%.1f", Float.valueOf(f));
        this.aaa(list, this.axba, nfb.cxqq, new nly(string));
        float f2 = SFEnchantmentConstants.bcn(f);
        if (f2 > 1.0f) {
            list2 = this.mfz().aofz == null ? null : this.mfz().aofz.aag(hsa.aoeh);
            float f3 = list2 == null ? 0.0f : ((hsf)((Object)list2)).mkr();
            this.aaa(list, this.axba, nfb.cxqr, new nly(Integer.toString(Math.round(f2))), true, f3 >= f2 ? this.cfup : this.axbf);
        }
        if (!(list2 = SFEnchantmentConstants.bfb(f)).isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            for (Integer n2 : list2) {
                String string2 = SFResourceConstants.brt(n2);
                if (string2 == null) continue;
                if (stringBuilder.length() > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append(string2);
            }
            if (stringBuilder.length() > 0) {
                this.aaa(list, this.axba, nfb.cxqs, nfb.cxqv.aad(new nly(stringBuilder.toString())));
            }
        }
        rtx rtx2 = this.flb(n);
        this.aaa(list, nfb.cxqt, rtx2.crkb);
        this.aaa(list, nfb.cxqu, rtx2.crkc);
    }

    private void aaa(List list, nlg nlg2, List list2) {
        if (list2.isEmpty()) {
            return;
        }
        list.add(new kdu(this.axbt, " "));
        list.add(new kdu(this.cfuh, nlg2.fjh()));
        for (rtw rtw2 : list2) {
            list.add(rtw2.crka != null ? new kdu(this.cfuo, rtw2.crjz, rtw2.crka, false) : new kdu(this.cfuo, rtw2.crjz));
        }
    }

    private rtx flb(int n) {
        rtx rtx2 = (rtx)this.crim.get(n);
        if (rtx2 != null) {
            return rtx2;
        }
        rtx rtx3 = new rtx();
        for (dej dej2 : SFGamelogicInfo.scd().values()) {
            if (!SFGuiDarkfall.aaa((deg)dej2, n)) continue;
            rtx3.crkb.add(SFGuiDarkfall.aaa(dej2, false));
        }
        for (dej dej2 : SFGamelogicInfo.sce().values()) {
            if (!((SFRecipeTransmutation)dej2).isGemRecipe() || !SFGuiDarkfall.aaa((deg)dej2, n)) continue;
            rtx3.crkc.add(SFGuiDarkfall.aaa(dej2, true));
        }
        hqg hqg2 = new hqg(this);
        Collections.sort(rtx3.crkb, hqg2);
        Collections.sort(rtx3.crkc, hqg2);
        this.crim.put(n, rtx3);
        return rtx3;
    }

    private static rtw aaa(dej dej2, boolean bl) {
        String string = SFEnchantRecipeCatalog.aab(dej2, bl);
        nkh nkh2 = SFEnchantRecipeCatalog.aag(new izm(string, dej2, bl));
        return new rtw(string, nkh2);
    }

    private static boolean aaa(deg deg2, int n) {
        if (deg2.Ingredients == null) {
            return false;
        }
        for (int i = 0; i < deg2.Ingredients.length; ++i) {
            if (deg2.Ingredients[i] == null || !SFGamelogicInfo.sby().adz(n, deg2.Ingredients[i].ResourceType)) continue;
            return true;
        }
        return false;
    }

    private void aaa(List list, kdv kdv2, nlg nlg2, nlg nlg3) {
        this.aaa(list, kdv2, nlg2, nlg3, true);
    }

    private void aaa(List list, kdv kdv2, nlg nlg2, nlg nlg3, boolean bl) {
        if (nlg3 == null) {
            list.add(new kdu(kdv2, nlg2.fjh()));
            return;
        }
        kdv kdv3 = bl ? this.cfup : this.cfuo;
        list.add(new kdu(kdv2, nlg2.fjh() + ": ", kdv3, nlg3.fjh(), false, bl));
    }

    private void aaa(List list, kdv kdv2, nlg nlg2, nlg nlg3, boolean bl, kdv kdv3) {
        if (nlg3 == null) {
            list.add(new kdu(kdv2, nlg2.fjh()));
            return;
        }
        list.add(new kdu(kdv2, nlg2.fjh() + ": ", kdv3, nlg3.fjh(), false, bl));
    }

    private void aaa(List list, kdv kdv2, nlg nlg2, nlg nlg3, nkh nkh2) {
        if (nlg3 == null || nkh2 == null) {
            this.aaa(list, kdv2, nlg2, nlg3);
            return;
        }
        list.add(new kdu(kdv2, nlg2.fjh() + ": ", this.cfup, nlg3.fjh(), nkh2));
    }

    private void aaa(List list, hub hub2, boolean bl) {
        if (bl) {
            this.aaa(list, this.axba, new nly("Crafted By"), hub2.aonh);
            return;
        }
        list.add(new kdu(this.cfuj, hub2.aonh.fjh()));
    }

    private boolean aaa(List list, hrv hrv2, SFColorRGBA sFColorRGBA) {
        if (!(hrv2 instanceof hsc)) {
            return false;
        }
        hsc hsc2 = (hsc)hrv2;
        afu afu2 = hsc2.adb(1232);
        afu afu3 = hsc2.adb(1234);
        if (afu2 == null || afu3 == null) {
            return false;
        }
        DecimalFormat decimalFormat = new DecimalFormat("#0.00", new DecimalFormatSymbols());
        String string = decimalFormat.format(afu2.aom()) + " / " + decimalFormat.format(afu3.aom());
        float f = afu2.aom() / afu3.aom();
        float f2 = f * 0.3f;
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(Color.getHSBColor(f2, 1.0f, 1.0f));
        kdv kdv2 = this.axbl;
        if (sFColorRGBA != null) {
            kdv2 = new kdv(new kxa(this.awtk.awin, sFColorRGBA, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP));
        }
        list.add(new kdu(this.anod, 0.0f, afu2.aom(), afu3.aom(), kdv2, string, sFColorRGBA2));
        afs afs2 = hsc2.acz(12592);
        if (afs2 != null && afs2.aoa()) {
            afu afu4 = hsc2.adb(12704);
            int n = afu4 != null ? Math.round(afu4.aom()) : 0;
            list.add(new kdu(this.cfuo, nfb.cxjb.fjh() + ": " + n));
        }
        list.add(new kdu(this.axbn, new nly(" ").fjh()));
        return true;
    }

    private static dek[] eiy(int n) {
        for (int n2 : dhc.ioe()) {
            deh deh2 = dhc.aeb(n2, n);
            if (deh2 == null) continue;
            return deh2.igb();
        }
        return null;
    }

    public static nkh eiz(int n) {
        Object object2;
        for (Object object2 : SFGamelogicInfo.scf().values()) {
            if (object2 instanceof SFEnchantmentInfoItemAlteration && ((SFEnchantmentInfoItemAlteration)object2).AttributeType == n) {
                return SFEnchantRecipeCatalog.aab((azm)object2);
            }
            if (!(object2 instanceof SFEnchantmentInfoCreatureAlteration) || ((SFEnchantmentInfoCreatureAlteration)object2).AttributeType != n) continue;
            return SFEnchantRecipeCatalog.aab((azm)object2);
        }
        String string = SFAttributeTypes.adx(n);
        if (string == null) {
            return null;
        }
        object2 = SFEnchantRecipeCatalog.cdn((String)string + " Bonus");
        if (object2 != null) {
            return object2;
        }
        if (n == 3280) {
            nkh nkh2 = new nkh(SFDarkfallConfig.bpym, chmr);
            return new nkh(nkh2.btxw, nkh2.btxx, nkh2.btxv, true, true);
        }
        return null;
    }

    private static nkh aab(aft aft2, int n) {
        nkh nkh2 = SFEnchantRecipeCatalog.ejq(n);
        if (nkh2 != null) {
            return nkh2;
        }
        String string = aft2.getEnchantmentName();
        if (string == null || !string.endsWith(" Damage")) {
            return null;
        }
        int n2 = SFGuiDarkfall.bdk(string.substring(0, string.length() - " Damage".length()));
        return n2 == 0 ? null : SFGuiDarkfall.eiz(n2);
    }

    private static int bdk(String string) {
        if (string.equals("Holy")) {
            return 3248;
        }
        if (string.equals("Unholy")) {
            return 5536;
        }
        if (string.equals("Poison")) {
            return 4544;
        }
        if (string.equals("Acid")) {
            return 1680;
        }
        if (string.equals("Fire")) {
            return 2704;
        }
        if (string.equals("Cold")) {
            return 2096;
        }
        if (string.equals("Lightning")) {
            return 3536;
        }
        return 0;
    }

    private static List eja(int n) {
        LinkedList<String> linkedList = new LinkedList<String>();
        for (String string : new String[]{"weapons", "magestaffs", "apparel", "general"}) {
            SFResourceGroup sFResourceGroup = dho.arc(string);
            if (sFResourceGroup == null || !sFResourceGroup.containsResource(n)) continue;
            linkedList.add(string);
        }
        return linkedList;
    }

    private static String[] aaq(String string, boolean bl) {
        if ("weapons".equalsIgnoreCase(string)) {
            String[] stringArray;
            if (bl) {
                String[] stringArray2 = new String[1];
                stringArray = stringArray2;
                stringArray2[0] = "Damage";
            } else {
                String[] stringArray3 = new String[9];
                stringArray3[0] = "Manslayer";
                stringArray3[1] = "Orkslayer";
                stringArray3[2] = "Alfarslayer";
                stringArray3[3] = "Elfslayer";
                stringArray3[4] = "Dwarfslayer";
                stringArray3[5] = "Mahirimslayer";
                stringArray3[6] = "Golemslayer";
                stringArray3[7] = "Dragonslayer";
                stringArray = stringArray3;
                stringArray3[8] = "Undeadslayer";
            }
            return stringArray;
        }
        if ("magestaffs".equalsIgnoreCase(string)) {
            String[] stringArray;
            if (bl) {
                String[] stringArray4 = new String[3];
                stringArray4[0] = "Casting Time";
                stringArray4[1] = "Magnitude";
                stringArray = stringArray4;
                stringArray4[2] = "Mana Efficiency";
            } else {
                String[] stringArray5 = new String[2];
                stringArray5[0] = "Spell Duration";
                stringArray = stringArray5;
                stringArray5[1] = "Spell Success";
            }
            return stringArray;
        }
        if ("apparel".equalsIgnoreCase(string)) {
            String[] stringArray;
            if (bl) {
                stringArray = new String[]{};
            } else {
                String[] stringArray6 = new String[19];
                stringArray6[0] = "Acid Protection";
                stringArray6[1] = "Arrow Protection";
                stringArray6[2] = "Bludgeoning Protection";
                stringArray6[3] = "Cold Protection";
                stringArray6[4] = "Encumbrance Bonus";
                stringArray6[5] = "Fire Protection";
                stringArray6[6] = "Health Bonus";
                stringArray6[7] = "Holy Protection";
                stringArray6[8] = "Infliction Protection";
                stringArray6[9] = "Lightning Protection";
                stringArray6[10] = "Lung Capacity";
                stringArray6[11] = "Mana Bonus";
                stringArray6[12] = "Piercing Protection";
                stringArray6[13] = "Slashing Protection";
                stringArray6[14] = "Stamina Bonus";
                stringArray6[15] = "Stamina Efficiency";
                stringArray6[16] = "Unholy Protection";
                stringArray6[17] = "Magic Duration";
                stringArray = stringArray6;
                stringArray6[18] = "Magic Efficiency";
            }
            return stringArray;
        }
        if ("general".equalsIgnoreCase(string)) {
            String[] stringArray;
            if (bl) {
                stringArray = new String[]{};
            } else {
                String[] stringArray7 = new String[6];
                stringArray7[0] = "Strength Bonus";
                stringArray7[1] = "Dexterity Bonus";
                stringArray7[2] = "Intelligence Bonus";
                stringArray7[3] = "Wisdom Bonus";
                stringArray7[4] = "Quickness Bonus";
                stringArray = stringArray7;
                stringArray7[5] = "Vitality Bonus";
            }
            return stringArray;
        }
        return new String[0];
    }

    private static String[] abg(String string, boolean bl) {
        if ("weapons".equalsIgnoreCase(string)) {
            return new String[]{"Weapons"};
        }
        if ("magestaffs".equalsIgnoreCase(string)) {
            return new String[]{"Staves"};
        }
        if ("general".equalsIgnoreCase(string)) {
            String[] stringArray;
            if (bl) {
                stringArray = new String[]{};
            } else {
                String[] stringArray2 = new String[1];
                stringArray = stringArray2;
                stringArray2[0] = "Attribute Bonuses";
            }
            return stringArray;
        }
        if ("apparel".equalsIgnoreCase(string)) {
            if (bl) {
                return new String[0];
            }
            boolean bl2 = false;
            boolean bl3 = false;
            for (String string2 : SFGuiDarkfall.aaq(string, false)) {
                String string3 = string2.toLowerCase();
                if (string3.contains("protection") || string3.contains("resist")) {
                    bl2 = true;
                    continue;
                }
                bl3 = true;
            }
            if (bl2 && bl3) {
                return new String[]{"Protection", "Apparel"};
            }
            if (bl2) {
                return new String[]{"Protection"};
            }
            if (bl3) {
                return new String[]{"Apparel"};
            }
        }
        return new String[0];
    }

    public void uxp() {
        boolean bl = this.oze();
        if (bl == this.cezb) {
            return;
        }
        this.cezb = bl;
        this.ozp().owj();
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        boolean bl2 = super.aaa(n, bl, set2);
        this.uxp();
        return bl2;
    }

    @Override
    public boolean cwx(int n) {
        boolean bl = super.cwx(n);
        this.uxp();
        return bl;
    }

    private static String bcx(float f) {
        int n = (int)f;
        if (n >= 3600 && n % 3600 == 0) {
            int n2;
            return n2 + ((n2 = n / 3600) == 1 ? " hour" : " hours");
        }
        if (n >= 60) {
            int n3;
            return n3 + ((n3 = (n + 30) / 60) == 1 ? " minute" : " minutes");
        }
        return n + (n == 1 ? " second" : " seconds");
    }

    private static String aid(List list) {
        ArrayList arrayList = ner.rzj();
        for (String string : list) {
            try {
                arrayList.add(SFResourceConstants$ItemTier.valueOf(string));
            }
            catch (IllegalArgumentException illegalArgumentException) {
                return String.join((CharSequence)", ", list);
            }
        }
        if (arrayList.isEmpty()) {
            return "";
        }
        Collections.sort(arrayList);
        ArrayList arrayList2 = ner.rzj();
        int n = ((SFResourceConstants$ItemTier)((Object)arrayList.get(0))).getRankBandMin();
        int n2 = ((SFResourceConstants$ItemTier)((Object)arrayList.get(0))).getRankBandMax();
        for (int i = 1; i < arrayList.size(); ++i) {
            SFResourceConstants$ItemTier sFResourceConstants$ItemTier = (SFResourceConstants$ItemTier)((Object)arrayList.get(i));
            if (n2 == Integer.MAX_VALUE || sFResourceConstants$ItemTier.getRankBandMin() <= n2 + 1) {
                n2 = Math.max(n2, sFResourceConstants$ItemTier.getRankBandMax());
                continue;
            }
            arrayList2.add(SFGuiDarkfall.amg(n, n2));
            n = sFResourceConstants$ItemTier.getRankBandMin();
            n2 = sFResourceConstants$ItemTier.getRankBandMax();
        }
        arrayList2.add(SFGuiDarkfall.amg(n, n2));
        return nfb.clck.fjh() + " " + String.join((CharSequence)", ", arrayList2);
    }

    private static String amg(int n, int n2) {
        return n2 == Integer.MAX_VALUE ? n + "+" : n + "-" + n2;
    }

    public final void aaa(hrv hrv2, SFGuiItemClass sFGuiItemClass, List list) {
        int n = list.size();
        this.aab(hrv2, sFGuiItemClass, list);
        this.aan(list, n);
    }

    private void aan(List list, int n) {
        for (int i = n; i < list.size(); ++i) {
            boolean bl;
            boolean bl2;
            kdu kdu2 = (kdu)list.get(i);
            boolean bl3 = bl2 = !kdu2.cfva && !kdu2.cfuu && !kdu2.cfuv && kdu2.cfuw == null && kdu2.cfux == null && (kdu2.axtg == null || kdu2.axtg.trim().length() == 0);
            if (!bl2) continue;
            boolean bl4 = bl = i > n && ((kdu)list.get((int)(i - 1))).cwfq;
            if (bl || i == list.size() - 1) {
                list.remove(i--);
                continue;
            }
            list.set(i, kdu.aaa(this.axbt));
        }
        if (list.size() > n && ((kdu)list.get((int)(list.size() - 1))).cwfq) {
            list.remove(list.size() - 1);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void aab(hrv hrv2, SFGuiItemClass sFGuiItemClass, List list) {
        ark ark2;
        int n;
        Object object;
        Object object2;
        Object object422;
        boolean bl;
        Object object5;
        SFColorRGBA sFColorRGBA;
        SFColorRGBA sFColorRGBA2;
        boolean bl2;
        boolean bl3;
        block191: {
            int n2;
            String string;
            block192: {
                String string2;
                agi agi2;
                block194: {
                    block193: {
                        hsc hsc2;
                        Object object6;
                        assert (this.amkw);
                        if (hrv2 != null) assert (hrv2.aobs.aac(sFGuiItemClass));
                        string = null;
                        if (hrv2 != null && (SFResourceConstants.ern(hrv2.aobs.Type) || SFResourceConstants.ero(hrv2.aobs.Type)) && (agi2 = ((hsc)hrv2).adl(3079)) != null && agi2.aqc() != null && !agi2.aqc().isEmpty()) {
                            string = agi2.aqc();
                        }
                        agi2 = null;
                        if (hrv2 instanceof hsc && (SFResourceConstants.esv(hrv2.aobs.Type) || SFResourceConstants.esw(hrv2.aobs.Type) || SFResourceConstants.fdn(hrv2.aobs.Type))) {
                            agi agi3 = ((hsc)hrv2).adl(3079);
                            agi2 = agi3 == null ? null : rcq.cgq(agi3.aqc());
                            object6 = SFResourceConstants.fdn(hrv2.aobs.Type) ? "cosmetic_mount_loading" : "cosmetic_loading";
                            string = new nmc((String)(agi2 == null ? object6 : ((rct)((Object)agi2)).cljl)).fjh();
                        }
                        float f = SFResourceConstants.bsk(sFGuiItemClass.Type);
                        object6 = jze.aaa(SFResourceConstants$ItemTier.byRank(f));
                        boolean bl4 = false;
                        bl3 = false;
                        bl2 = false;
                        sFColorRGBA2 = new SFColorRGBA(0.5f, 0.85f, 2.0f, 1.0f, true);
                        sFColorRGBA = new SFColorRGBA(0.4f, 1.6f, 0.5f, 1.0f, true);
                        if (hrv2 instanceof hsc && rny.fge(sFGuiItemClass.Type)) {
                            list.add(new kdu(this.axba, "Sealed - double-click to identify"));
                        }
                        if (hrv2 instanceof hsc && rnv.fes(sFGuiItemClass.Type)) {
                            Object object3;
                            Object object4;
                            hsc2 = (hsc)hrv2;
                            int n3 = rnv.fex(sFGuiItemClass.Type);
                            object5 = SFGamelogicInfo.yrl();
                            bl = n3 > 0 && object5 != null && this.ozc();
                            object422 = null;
                            if (object5 != null && hsc2.mke() && this.mfz().aofz != null && this.mfz().aofz.aums != null) {
                                object422 = this.mfz().aofz.aums.fli(this.mfz().aofz.ylf());
                                n2 = 0;
                                Iterator iterator = object422.iterator();
                                while (iterator.hasNext()) {
                                    hsc object32 = (hsc)iterator.next();
                                    n2 |= object32.aobr != null && object32.aobr.equals(hsc2.aobr) ? 1 : 0;
                                }
                                if (n2 == 0 || object422.size() < 2) {
                                    object422 = null;
                                }
                            }
                            n2 = 0;
                            for (int i = 0; i < 63; ++i) {
                                afu n5 = hsc2.adb(rnv.covt[i]);
                                if (n5 == null || n5.aom() == 0.0f) continue;
                                object4 = rnv.abx(i, n5.aom());
                                if (bl && (object3 = (Object)((SFSlayerConfig)object5).getTalismanBand(i, n3)) != null && ((Object)object3).length == 2 && object3[1] > 0.0f) {
                                    object4 = (String)object4 + "  " + rnv.aag(i, (float)object3[0], (float)object3[1]);
                                }
                                if (object422 != null) {
                                    int n4 = 0;
                                    Iterator iterator = object422.iterator();
                                    while (iterator.hasNext()) {
                                        float f2;
                                        object2 = (hsc)iterator.next();
                                        if (((hsc)object2).aobr != null && ((hsc)object2).aobr.equals(hsc2.aobr)) continue;
                                        object = ((hsc)object2).adb(rnv.covt[i]);
                                        float f3 = f2 = object == null ? 0.0f : ((afu)object).aom();
                                        if (!(f2 > n5.aom()) && (f2 != n5.aom() || ((hsc)object2).mkc() >= hsc2.mkc())) continue;
                                        ++n4;
                                    }
                                    float f4 = ((SFSlayerConfig)object5).getTalismanStackWeight(i, n4);
                                    if (f4 < 1.0f) {
                                        object4 = (String)object4 + (String)(((SFSlayerConfig)object5).isTalismanStatUnique(i) ? "  (a better copy is worn)" : "  (counts " + Math.round(f4 * 100.0f) + "%)");
                                    }
                                }
                                if (object5 != null && ((SFSlayerConfig)object5).isTalismanStatUnique(i)) {
                                    object4 = "Unique " + (String)object4;
                                }
                                list.add(new kdu(this.axba, (String)object4));
                                ++n2;
                            }
                            if (n2 > 0 && n3 > 0 && object5 != null) {
                                list.add(new kdu(this.axay, (String)(bl ? rnv.cosx[n3] + " roll ranges" : "Hold Shift for roll ranges")));
                            }
                            if (n2 == 0) {
                                StringBuilder stringBuilder = new StringBuilder();
                                List list2 = hsc2.fof();
                                for (int i = 0; i < list2.size(); ++i) {
                                    object3 = (afm)list2.get(i);
                                    if (i > 0) {
                                        stringBuilder.append(", ");
                                    }
                                    stringBuilder.append("0x").append(Integer.toHexString(((afm)object3).getType())).append(' ').append(SFAttributeTypes.adx(((afm)object3).getType())).append(" [").append(object3.getClass().getSimpleName()).append(']');
                                }
                                object4 = new StringBuilder();
                                for (int i = 0; i < 63; ++i) {
                                    if (i > 0) {
                                        ((StringBuilder)object4).append(',');
                                    }
                                    ((StringBuilder)object4).append("0x").append(Integer.toHexString(rnv.covt[i]));
                                }
                                nhv.aav(5, "SFGuiDarkfall", "talisman tooltip: NO rolled stats on " + sFGuiItemClass.Type + " - the item carries " + list2.size() + " attribute(s): " + String.valueOf(stringBuilder));
                                nhv.aav(5, "SFGuiDarkfall", "talisman tooltip: looked for " + String.valueOf(object4));
                            }
                        }
                        if (hrv2 instanceof hsc) {
                            afx afx2;
                            hsc2 = (hsc)hrv2;
                            if (hsc2.acz(12592) != null) {
                                bl4 = true;
                                object6 = new SFColorRGBA(2.2f, 0.75f, 0.18f, 1.0f, true);
                            }
                            if ((afx2 = hsc2.adi(12608)) != null && afx2.aop() == SFResourceConstants.vis && (SFResourceConstants.bqt(sFGuiItemClass.Type) || SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.ugo) || SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.ulo))) {
                                bl3 = true;
                            }
                            if (afx2 != null && afx2.aop() == SFResourceConstants.vit && SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.ugn)) {
                                bl2 = true;
                            }
                        }
                        list.add(new kdu(this.atl(f), (hrv2 == null || hrv2.mia() == null ? sFGuiItemClass.miq() : hrv2.mia()).fjh(), (SFColorRGBA)object6));
                        list.add(new kdu(this.axbn, new nly(" ").fjh()));
                        n = list.size();
                        if (string == null) break block191;
                        if (agi2 == null) break block192;
                        if (((rct)((Object)agi2)).ccrg != 1) break block193;
                        nlg nlg2 = SFSkillConstants.bwp(((rct)((Object)agi2)).cljk);
                        if (nlg2 != null) {
                            list.add(new kdu(this.axba, nfb.clch.fjh() + ": " + nlg2.fjh()));
                        }
                        break block191;
                    }
                    if (((rct)((Object)agi2)).ccrg != 2) break block194;
                    ArrayList arrayList = ner.rzj();
                    for (Object e : SFGamelogicInfo.sdf().values()) {
                        object422 = (nfm)e;
                        if (!((rct)((Object)agi2)).Name.equals(((nfm)object422).clld)) continue;
                        arrayList.add("/" + ((nfm)object422).bsyt);
                    }
                    if (!arrayList.isEmpty()) {
                        Collections.sort(arrayList);
                        list.add(new kdu(this.axba, nfb.clch.fjh() + ": " + String.join((CharSequence)", ", arrayList)));
                    }
                    break block191;
                }
                if (((rct)((Object)agi2)).ccrg != 3 || (string2 = sbz.aem(res.acr(((rct)((Object)agi2)).cljk, ((rct)((Object)agi2)).Name))).length() <= 0) break block191;
                list.add(new kdu(this.axba, nfb.clch.fjh() + ": " + string2));
                break block191;
            }
            if (!SFResourceConstants.ero(hrv2.aobs.Type)) {
                list.add(new kdu(this.axba, nfb.clcg.fjh() + ": " + string));
            } else {
                SFSkinCatalogEntry sFSkinCatalogEntry = SFGamelogicInfo.weh().getEntry(string);
                if (sFSkinCatalogEntry != null) {
                    object5 = nfb.clch.fjh() + ": ";
                    for (Object object422 : sFSkinCatalogEntry.getAppliesTo()) {
                        n2 = SFGamelogicInfo.sby().arm(((SFSkinCatalogAppliesTo)object422).getResourceName());
                        nlg nlg3 = SFResourceConstants.brs(n2);
                        String n8 = nlg3 != null ? nlg3.fjh() : ((SFSkinCatalogAppliesTo)object422).getResourceName();
                        boolean bl4 = n2 > 0 && SFGamelogicInfo.scr().get(SFGamelogicInfo.sby().dww(n2)) != null;
                        boolean bl5 = !bl4 && ((SFSkinCatalogAppliesTo)object422).getTiers().size() < SFResourceConstants$ItemTier.values().length && (n2 <= 0 || !SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ulo));
                        String string2 = bl5 ? SFGuiDarkfall.aid(((SFSkinCatalogAppliesTo)object422).getTiers()) : "";
                        list.add(new kdu(this.axba, (String)object5 + n8 + (String)(string2.isEmpty() ? "" : " (" + string2 + ")")));
                        object5 = "";
                    }
                }
            }
        }
        if ((ark2 = (ark)SFGamelogicInfo.sck().get(sFGuiItemClass.Type)) != null && ark2.bxe() > 0.0f) {
            list.add(new kdu(this.axba, "Duration: " + SFGuiDarkfall.bcx(ark2.bxe())));
        }
        if (hrv2 == null) {
            list.add(new kdu(this.axbq, sFGuiItemClass.mir().fjh()));
        }
        boolean bl7 = false;
        if (sFGuiItemClass instanceof hry) {
            object5 = (hry)sFGuiItemClass;
            boolean bl6 = bl = SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.uge) || SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.ugn);
            if (((hry)object5).mjf() || bl) {
                object422 = ((hry)object5).mjf() && !((hry)object5).mji() ? nfb.bqfh.fjh() : nfb.bqfi.fjh();
                nlg nlg4 = SFGuiDarkfall.eiw(sFGuiItemClass.Type);
                Object object9 = nlg4 != null ? nlg4.fjh() + " - " + (String)object422 : object422;
                dex nArray = (dex)SFGamelogicInfo.scr().get(SFGamelogicInfo.sby().dww(sFGuiItemClass.Type));
                if (nArray != null) {
                    object9 = (String)object9 + " - Rank " + Math.round(nArray.vkr);
                    bl7 = true;
                }
                list.add(new kdu(this.axbr, (String)object9));
                nlg nlg2 = SFGuiDarkfall.aab(sFGuiItemClass.Type, hrv2);
                if (nlg2 != null) {
                    list.add(new kdu(this.cfuk, nlg2.fjh()));
                }
                list.add(new kdu(this.axbn, new nly(" ").fjh()));
            }
            if (((hry)object5).mjd() && hrv2 != null && hrv2 instanceof hsc) {
                object422 = (hsc)hrv2;
                qlt qlt2 = this.mfz().cezi;
                list.add(new kdu(this.axbn, new nly(" ").fjh()));
                String[] stringArray = qlt2.bqb(((hsc)object422).aobr);
                if (!this.crip) {
                    this.crip = true;
                    qlt2.aaa(new hqi(this));
                }
                this.crio = ((hsc)object422).aobr;
                if (stringArray == null) {
                    list.add(new kdu(this.axbq, "..."));
                } else if (stringArray.length <= 12) {
                    for (String string : stringArray) {
                        list.add(new kdu(this.axba, string));
                    }
                } else if (!this.oze()) {
                    void var20_60;
                    boolean del2 = false;
                    while (var20_60 < 11) {
                        list.add(new kdu(this.axba, stringArray[var20_60]));
                        ++var20_60;
                    }
                    list.add(new kdu(this.axbq, "+" + (stringArray.length - 11) + " " + nfb.cycd.fjh()));
                } else {
                    int n5 = (stringArray.length + 1) / 2;
                    for (int i = 0; i < n5; ++i) {
                        String string = i + n5 < stringArray.length ? stringArray[i + n5] : "";
                        list.add(new kdu(this.axba, stringArray[i] + "      ", this.axba, string));
                    }
                }
                qlt2.abu((hsc)object422);
            }
        }
        if (hrv2 != null) {
            int n6;
            Object object62;
            boolean bl9 = false;
            bl = this.oze();
            if (!(hrv2 instanceof hsf)) {
                Object object7;
                Object object8;
                Object object9;
                Object object10;
                Object object11;
                Object object16;
                object422 = hrv2.mie();
                hub hub2 = null;
                for (hub hub3 : object422) {
                    if (!hub3.aong.fjh().equals(nfb.bqec.fjh())) continue;
                    hub2 = hub3;
                    break;
                }
                if (hub2 != null) {
                    int n7;
                    float f;
                    object16 = hub2.aonh.fjh().replace(" kg", "kg");
                    if (hrv2 instanceof hsc && (f = ((hsc)hrv2).mka()) > 0.0f && f < 0.1f) {
                        object16 = String.format("%.2f", Float.valueOf(f)) + "kg";
                    }
                    list.add(new kdu(this.cfug, (String)object16, true));
                    if (bl && hrv2 instanceof hsc && (n7 = ((hsc)hrv2).mjz()) > 1) {
                        float f5 = ((hsc)hrv2).mka() / (float)n7;
                        String string = "(" + String.format(f5 < 0.1f ? "%.2f" : "%.1f", Float.valueOf(f5)) + "kg)";
                        list.add(new kdu(this.cfug, string, true));
                    }
                }
                for (hub hub4 : object422) {
                    if (!hub4.aong.fjh().equals("Quantity")) continue;
                    if (Integer.parseInt(hub4.aonh.fjh()) == 1000000000) break;
                    list.add(new kdu(this.axba, "#: ", this.cfuo, hub4.aonh.fjh(), true));
                    break;
                }
                object16 = object422;
                int n8 = ((hub[])object16).length;
                for (int i = 0; i < n8; ++i) {
                    hub hub5 = object16[i];
                    if (!hub5.aong.fjh().equals(nfb.bqek.fjh())) continue;
                    list.add(new kdu(this.axba, "Q ", this.cfuo, hub5.aonh.fjh(), true));
                    break;
                }
                if ((object16 = SFEnchantmentConstants.aoh(sFGuiItemClass.Type)) != null) {
                    this.aaa(list, this.axba, new nly("Max Enchant Quality"), new nme(((azl)object16).chh()));
                }
                int[] nArray = new int[]{352, 384, 400};
                String[] stringArray = new String[]{"Health", "Mana", "Stamina"};
                float[] fArray = new float[nArray.length];
                for (int i = 0; i < nArray.length; ++i) {
                    fArray[i] = SFResourceConstants.adw(sFGuiItemClass.Type, nArray[i]);
                }
                if (bl) {
                    object11 = new boolean[nArray.length];
                    for (var24_132 = 0; var24_132 < nArray.length; ++var24_132) {
                        if (object11[var24_132] || fArray[var24_132] == 0.0f) continue;
                        object = new StringBuilder(stringArray[var24_132]);
                        object11[var24_132] = true;
                        for (int i = var24_132 + 1; i < nArray.length; ++i) {
                            if (object11[i] != false || fArray[i] != fArray[var24_132]) continue;
                            ((StringBuilder)object).append(", ").append(stringArray[i]);
                            object11[i] = true;
                        }
                        this.aaa(list, this.axba, new nly("Kind Recovered"), new nly(((StringBuilder)object).toString()));
                        this.aaa(list, this.axba, new nly("Total Recovered"), new nme(fArray[var24_132]));
                        this.aaa(list, this.axba, new nly("Recovered per Second"), new nme(fArray[var24_132] / 10.0f));
                    }
                } else {
                    object11 = new DecimalFormat("#0", new DecimalFormatSymbols());
                    for (var24_132 = 0; var24_132 < nArray.length; ++var24_132) {
                        if (fArray[var24_132] == 0.0f) continue;
                        list.add(new kdu(this.axba, "Receive " + ((NumberFormat)object11).format(fArray[var24_132]) + " " + stringArray[var24_132] + " over " + ((NumberFormat)object11).format(10.0) + " seconds"));
                    }
                }
                if (SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.uqz)) {
                    this.aaa(list, this.axba, new nly("Repairs"), new nme(75.0f));
                }
                object11 = new String[]{"r_Demon Chest Key", "r_Leenspar Chest Key", "r_Neithal Chest Key", "r_Selentine Chest Key", "r_Theyril Chest Key", "r_Veilron Chest Key"};
                object2 = new int[]{10, 3, 2, 1, 3, 1};
                object = new int[]{15, 6, 4, 2, 6, 2};
                for (int i = 0; i < ((Object)object11).length; ++i) {
                    if (sFGuiItemClass.Type != SFGamelogicInfo.sby().arm((String)object11[i])) continue;
                    this.aaa(list, this.axba, new nly("Chest Respawn"), new nly((int)object2[i] + "-" + (int)object[i] + " minutes"));
                    if (!bl) break;
                    list.add(new kdu(this.axbn, new nly(" ").fjh()));
                    list.add(new kdu(this.axbq, new nly("This cooldown belongs to the chest itself, not the key or the player - a different chest of the same type can be opened right away.").fjh()));
                    break;
                }
                if (SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.ukq) || SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.ukr)) {
                    float f = SFResourceConstants.adw(sFGuiItemClass.Type, 9856);
                    object10 = new int[]{416, 464, 448};
                    object9 = new String[]{"Health", "Stamina", "Mana"};
                    object8 = new String[]{"HP Regen", "Stamina Regen", "Mana Regen"};
                    object62 = new float[]{30.0f, 30.0f, 200.0f};
                    object7 = new float[]{1.25f, 1.875f, 2.5f};
                    for (n6 = 0; n6 < ((Object)object10).length; ++n6) {
                        float f6 = SFResourceConstants.adw(sFGuiItemClass.Type, (int)object10[n6]);
                        if (f6 == 0.0f) continue;
                        float f7 = f6 / object62[n6] * object7[n6];
                        if (bl) {
                            float f8 = f7 * f;
                            this.aaa(list, this.axba, new nly(object9[n6] + " Regen Bonus (per Second)"), new nme(f7));
                            this.aaa(list, this.axba, new nly("Total " + object9[n6] + " Bonus"), new nme(f8));
                            continue;
                        }
                        this.aaa(list, this.axba, new nly(object8[n6]), new nme(f7));
                    }
                }
                if (bl7) {
                    Object object12 = null;
                    object10 = null;
                    object9 = null;
                    object8 = null;
                    object62 = new LinkedList();
                    object7 = object422;
                    n6 = ((Object)object7).length;
                    for (int i = 0; i < n6; ++i) {
                        String string;
                        Object object13 = object7[i];
                        if (((hub)object13).aong.fjh().equals("Quantity") || ((hub)object13).aong.fjh().equals(nfb.bqek.fjh()) || (string = ((hub)object13).aong.fjh()).equals(nfb.bqen.fjh()) || string.equals(nfb.bqec.fjh())) continue;
                        if (string.equals(nfb.bqem.fjh())) {
                            object12 = object13;
                            continue;
                        }
                        if (string.equals(nfb.bqeo.fjh()) || string.equals(nfb.bqep.fjh())) {
                            object10 = object13;
                            continue;
                        }
                        if (string.equals(nfb.bqeq.fjh())) {
                            object9 = object13;
                            continue;
                        }
                        if (string.equals(nfb.bqei.fjh())) {
                            object8 = object13;
                            continue;
                        }
                        object62.add(object13);
                    }
                    float f = this.aaa(hrv2, sFGuiItemClass);
                    int n9 = n6 = f < 1.0f ? 1 : 0;
                    if (object12 != null) {
                        afu afu2;
                        nlg nlg3 = ((hub)object12).aonh;
                        if (n6 != 0 && hrv2 instanceof hsc && (afu2 = ((hsc)hrv2).adb(640)) != null) {
                            nlg3 = new nme(afu2.aom() * f);
                        }
                        if (bl && hrv2 instanceof hsc) {
                            hsc hsc2 = (hsc)hrv2;
                            aft aft2 = null;
                            for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                                aft aft3 = hsc2.cxr(sFEnchantmentConstants$EnchantmentType.AttributeType);
                                if (aft3 == null || !(aft3.getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) || ((SFEnchantmentInfoItemAlteration)aft3.getEnchantmentInfo()).AttributeType != 640) continue;
                                aft2 = aft3;
                                break;
                            }
                            afu afu3 = hsc2.adb(640);
                            if (aft2 != null && afu3 != null) {
                                float f9 = afu3.aom() * f;
                                float f10 = aft2.aog() * f;
                                float f11 = f9 - f10;
                                DecimalFormat decimalFormat = new DecimalFormat("#0.00", new DecimalFormatSymbols());
                                nlg3 = new nly(decimalFormat.format(f9) + " (" + decimalFormat.format(f11) + " + " + decimalFormat.format(f10) + ")");
                            }
                        }
                        this.aaa(list, this.axba, ((hub)object12).aong, nlg3, false, n6 != 0 ? this.axbh : this.cfuo);
                    }
                    if (object10 != null) {
                        boolean bl8 = SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.uge);
                        nlg nlg4 = bl8 ? new nly("Draw Speed") : ((hub)object10).aong;
                        this.aaa(list, this.axba, nlg4, ((hub)object10).aonh, false);
                    }
                    if (object9 != null) {
                        afu afu4;
                        nlg nlg5 = object9.aonh;
                        if (n6 != 0 && hrv2 instanceof hsc && (afu4 = ((hsc)hrv2).adb(656)) != null) {
                            nlg5 = new nly("+" + String.format("%1.1f", Float.valueOf(afu4.aom() * 10.0f * f)) + " Damage");
                        }
                        this.aaa(list, this.axba, object9.aong, nlg5, false, n6 != 0 ? this.axbh : this.cfuo);
                    }
                    if (object8 != null) {
                        list.add(new kdu(this.axbn, new nly(" ").fjh()));
                        if (!this.aaa(list, hrv2, bl3 ? sFColorRGBA2 : (bl2 ? sFColorRGBA : null))) {
                            this.aaa(list, this.axba, object8.aong, object8.aonh);
                        }
                        hub hub6 = null;
                        Iterator iterator = object62.iterator();
                        while (iterator.hasNext()) {
                            hub hub7 = (hub)iterator.next();
                            if (!hub7.aong.fjh().equals(nfb.bqeb.fjh())) continue;
                            hub6 = hub7;
                            break;
                        }
                        if (hub6 != null) {
                            object62.remove(hub6);
                            this.aaa(list, hub6, bl);
                        }
                        list.add(new kdu(this.axbn, new nly(" ").fjh()));
                        list.add(new kdu(this.axbq, sFGuiItemClass.mir().fjh()));
                        bl9 = true;
                    }
                    Iterator iterator = object62.iterator();
                    while (iterator.hasNext()) {
                        hub hub8 = (hub)iterator.next();
                        this.aaa(list, this.axba, hub8.aong, hub8.aonh);
                    }
                } else {
                    boolean bl10 = false;
                    for (Object object62 : object422) {
                        if (!((hub)object62).aong.fjh().equals(nfb.bqeb.fjh())) continue;
                        bl10 = true;
                        break;
                    }
                    for (int i = 0; i < ((Object)object422).length; ++i) {
                        if (((hub)object422[i]).aong.fjh().equals("Quantity") || ((hub)object422[i]).aong.fjh().equals(nfb.bqek.fjh()) || ((hub)object422[i]).aong.fjh().equals(nfb.bqec.fjh()) || ((hub)object422[i]).aong.fjh().equals(nfb.bqfs.fjh()) || ((hub)object422[i]).aong.fjh().equals(nfb.bqft.fjh()) || ((hub)object422[i]).aong.fjh().equals(nfb.bqfu.fjh())) continue;
                        if (((hub)object422[i]).aong.fjh().equals(nfb.bqei.fjh()) && this.aaa(list, hrv2, bl3 ? sFColorRGBA2 : (bl2 ? sFColorRGBA : null))) {
                            if (bl10) continue;
                            list.add(new kdu(this.axbn, new nly(" ").fjh()));
                            list.add(new kdu(this.axbq, sFGuiItemClass.mir().fjh()));
                            bl9 = true;
                            continue;
                        }
                        if (((hub)object422[i]).aong.fjh().equals(nfb.bqeb.fjh())) {
                            this.aaa(list, (hub)object422[i], bl);
                            list.add(new kdu(this.axbn, new nly(" ").fjh()));
                            list.add(new kdu(this.axbq, sFGuiItemClass.mir().fjh()));
                            bl9 = true;
                            continue;
                        }
                        this.aaa(list, this.axba, ((hub)object422[i]).aong, ((hub)object422[i]).aonh);
                    }
                }
            }
            if (!(hrv2 instanceof hsc)) {
                list.add(new kdu(this.axbn, new nly(" ").fjh()));
                list.add(new kdu(this.axbq, sFGuiItemClass.mir().fjh()));
            }
            if (hrv2 instanceof hsc) {
                dek[] dekArray;
                afx afx2;
                afx afx3;
                String[] stringArray;
                agi agi2;
                deh deh2;
                int n10;
                void var20_70;
                object422 = (hsc)hrv2;
                agi agi5 = ((hsc)object422).adl(4100);
                SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
                if (agi5 != null) {
                    SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes2 = SFAttributeTypes$DropTypes.valueOf(agi5.aqc().toUpperCase());
                }
                boolean bl12 = var20_70 == SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE || var20_70 == SFAttributeTypes$DropTypes.FULL_DROP && SFResourceConstants.buf(sFGuiItemClass.Type);
                int n11 = n10 = bl12 ? 0 : SFGuiDarkfall.eix(sFGuiItemClass.Type);
                if (!bl12 && ((hsc)object422).cxr(1568) != null) {
                    ++n10;
                }
                if (n10 > 0) {
                    LinkedList<aft> linkedList = new LinkedList<aft>();
                    for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                        aft aft4 = ((hsc)object422).cxr(sFEnchantmentConstants$EnchantmentType.AttributeType);
                        if (aft4 == null || aft4.getEnchantmentInfo() == null) continue;
                        linkedList.add(aft4);
                    }
                    for (int i = 0; i < n10; ++i) {
                        if (i < linkedList.size()) {
                            aft aft5 = (aft)linkedList.get(i);
                            nkh nkh2 = aft5.getType() == 1568 ? SFGuiDarkfall.aab(aft5, sFGuiItemClass.Type) : (aft5.getEnchantmentInfo() != null ? SFEnchantRecipeCatalog.aab(aft5.getEnchantmentInfo()) : null);
                            object2 = new DecimalFormat("+#0.00", new DecimalFormatSymbols());
                            object = ((NumberFormat)object2).format(aft5.aog());
                            list.add(new kdu(this.cfuo, (String)object, nkh2));
                            continue;
                        }
                        list.add(new kdu(this.axba, "*", (nkh)null));
                    }
                }
                if (SFGamelogicInfo.sby().adz(sFGuiItemClass.Type, SFResourceConstants.uht)) {
                    afx afx4;
                    agi agi3;
                    list.add(new kdu(this.axbn, new nly(" ").fjh()));
                    kdv kdv2 = this.axba;
                    agi agi4 = ((hsc)object422).adl(1632);
                    if (agi4 != null) {
                        nlg nlg6 = nfb.bqzf.aad(new nly("Player"), new nly(agi4.aqc()));
                        list.add(new kdu(kdv2, nlg6.fjh()));
                    }
                    if ((agi3 = ((hsc)object422).adl(2480)) != null) {
                        nlg nlg7 = nfb.bqzf.aad(new nly("Ganked by"), new nly(agi3.aqc()));
                        list.add(new kdu(kdv2, nlg7.fjh()));
                    }
                    if ((afx4 = ((hsc)object422).adi(1296)) != null) {
                        object2 = nfb.bqzf.aad(new nly("Alignment"), new nls(afx4.aop()));
                        list.add(new kdu(kdv2, ((nlg)object2).fjh()));
                    }
                    if ((object2 = ((hsc)object422).adl(2464)) != null) {
                        object = nfb.bqzf.aad(new nly("Time of Death"), new nly(((agi)object2).aqc()));
                        list.add(new kdu(kdv2, ((nlg)object).fjh()));
                    }
                }
                if (((hsc)object422).mii() != null) {
                    String string = ((hsc)object422).mii().fjh();
                    list.add(new kdu(this.axbn, " "));
                    list.add(new kdu(this.axbo, "Label:"));
                    list.add(new kdu(this.axbq, string));
                }
                agi agi6 = ((hsc)object422).adl(4100);
                SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes3 = SFAttributeTypes$DropTypes.FULL_DROP;
                if (agi6 != null) {
                    sFAttributeTypes$DropTypes3 = SFAttributeTypes$DropTypes.valueOf(agi6.aqc().toUpperCase());
                }
                list.add(new kdu(this.axbn, new nly(" ").fjh()));
                String string = "";
                switch (sFAttributeTypes$DropTypes3) {
                    case NO_DROP_NO_TRADE: {
                        string = "No Drop, No Trade";
                        list.add(new kdu(this.abm(jze.awlv), new nly(string).fjh()));
                        break;
                    }
                    case NO_DROP_ON_DEATH: {
                        string = "No Drop";
                        list.add(new kdu(this.abm(jze.awlu), new nly(string).fjh()));
                        break;
                    }
                    case NO_DROP_ON_EQUIP: {
                        string = "No Drop When Equipped";
                        list.add(new kdu(this.abm(jze.awlu), new nly(string).fjh()));
                        break;
                    }
                    case ALWAYS_DROP_IGNORING_RULES: {
                        string = "Always drops regardless of";
                        list.add(new kdu(this.abm(jze.awly), new nly(string).fjh()));
                        string = "alignment, location, or stance";
                        list.add(new kdu(this.abm(jze.awly), new nly(string).fjh()));
                        break;
                    }
                    default: {
                        if (SFResourceConstants.buf(((hsc)object422).mjw().Type)) {
                            string = "No Drop, No Trade";
                            list.add(new kdu(this.abm(jze.awlv), new nly(string).fjh()));
                            break;
                        }
                        list.add(new kdu(this.abm(jze.awlx), new nly(string).fjh()));
                    }
                }
                if (((hsc)object422).mkh()) {
                    float f = this.aaa(hrv2, sFGuiItemClass);
                    boolean bl11 = f < 1.0f;
                    float f12 = 0.0f;
                    int n12 = list.size() + 1;
                    list.add(new kdu(this.axbn, new nly(" ").fjh()));
                    int[][] nArrayArray = new int[][]{{6416, 1936, 4496, 4912}, {1680, 1744, 2096, 2704, 3248, 3280, 3536, 5536}, {3568, 4016, 4464, 4208}};
                    nlg[][] nlgArrayArray = new nlg[][]{{nfb.bqfd, nfb.bqes, nfb.bqey, nfb.bqez}, {nfb.bqer, nfb.bqfb, nfb.bqet, nfb.bqeu, nfb.bqev, nfb.bqew, nfb.bqex, nfb.bqfa}, {nfb.bqff, nfb.bqfc, nfb.bqfe, nfb.bqfg}};
                    boolean bl13 = false;
                    for (int i = 0; i < nArrayArray.length; ++i) {
                        boolean bl14 = false;
                        for (n6 = 0; n6 < nArrayArray[i].length; ++n6) {
                            nkh nkh3;
                            afu afu5 = ((hsc)object422).adb(nArrayArray[i][n6]);
                            if (afu5 == null || afu5.aom() == 0.0f) continue;
                            if (!bl14 && bl13) {
                                list.add(new kdu(this.axbn, new nly(" ").fjh()));
                            }
                            bl14 = true;
                            float f13 = afu5.aom() * f;
                            nkh nkh4 = nkh3 = bl ? SFGuiDarkfall.eiz(nArrayArray[i][n6]) : null;
                            if (bl11) {
                                this.aaa(list, this.axba, nlgArrayArray[i][n6], new nme(f13), true, this.axbf);
                            } else {
                                this.aaa(list, this.axba, nlgArrayArray[i][n6], (nlg)new nme(f13), nkh3);
                            }
                            f12 += f13;
                        }
                        if (!bl14) continue;
                        bl13 = true;
                    }
                    object62 = new nhl("Protections: %1", 1).aad(new nme(f12));
                    list.add(n12, new kdu(this.cfui, ((nlg)object62).fjh()));
                }
                if (SFGamelogicInfo.sby().adz(hrv2.aobs.Type, SFResourceConstants.uml)) {
                    list.add(new kdu(this.axbn, new nly(" ").fjh()));
                    nlg nlg8 = new nly("Research Info:");
                    list.add(new kdu(this.axbp, nlg8.fjh()));
                    afx afx5 = ((hsc)object422).adi(10384);
                    if (afx5 != null) {
                        String string3 = SFSkillConstants.bwo(afx5.aop());
                        nlg8 = nfb.bqzf.aad(new nly("Skill Trained"), new nly(string3));
                        list.add(new kdu(this.axba, nlg8.fjh()));
                        afx afx6 = ((hsc)object422).adi(11296);
                        if (afx6 != null) {
                            nlg8 = nfb.bqzf.aad(new nly("Item Tier"), new nme(afx6.aop()));
                            Object object14 = "";
                            hsf hsf2 = this.mfz().aofz.aag(hsa.cxo(afx5.aop()));
                            if (hsf2 == null) {
                                object14 = "You do not have this skill!";
                                list.add(new kdu(this.axbh, nlg8.fjh()));
                                list.add(new kdu(this.axba, (String)object14));
                            } else if (hsf2.mkr() >= 100.0f) {
                                String string4 = SFSkillConstants.bwo(hsf2.aobs.Type);
                                boolean bl15 = string4.toLowerCase().contains("mastery");
                                if (!bl15) {
                                    int n13 = dhc.bwg(hsf2.aobs.Type);
                                    String string5 = hsf2.mkl().ios();
                                    hsf2 = this.mfz().aofz.aag(hsa.cxo(n13));
                                    if (hsf2 == null) {
                                        object14 = "Your " + string5 + " is 100. Purchase Mastery to advance further";
                                        list.add(new kdu(this.axbh, nlg8.fjh()));
                                        list.add(new kdu(this.axba, (String)object14));
                                    } else if (hsf2.mkr() >= 100.0f) {
                                        list.add(new kdu(this.axba, nlg8.fjh()));
                                        list.add(new kdu(this.axba, "Skill Tier: " + (String)object14));
                                    } else {
                                        int n14 = SFSkillConstants.aad(hsf2.mkr(), true);
                                        if (afx6.aop() < n14 - 1) {
                                            list.add(new kdu(this.axbh, nlg8.fjh()));
                                            list.add(new kdu(this.axba, "Skill Tier: " + (String)object14));
                                        } else {
                                            list.add(new kdu(this.axbi, nlg8.fjh()));
                                            list.add(new kdu(this.axba, "Skill Tier: " + n14));
                                        }
                                    }
                                }
                            } else {
                                String string6 = SFSkillConstants.bwo(hsf2.aobs.Type);
                                int n15 = SFSkillConstants.aad(hsf2.mkr(), string6.toLowerCase().contains("mastery"));
                                object14 = "" + n15;
                                if (afx6.aop() < n15 - 1) {
                                    list.add(new kdu(this.axbh, nlg8.fjh()));
                                    list.add(new kdu(this.axba, "Skill Tier: " + (String)object14));
                                } else {
                                    list.add(new kdu(this.axbi, nlg8.fjh()));
                                    list.add(new kdu(this.axba, "Skill Tier: " + (String)object14));
                                    if (SFGuiManagerDarkfall.aoff.aofu.eqy(hsf2.aobs.Type)) {
                                        list.add(new kdu(this.axbg, nfb.ckmj.aad(new nly(string6), new nme(hsf2.mkr()), new nme(SFGuiManagerDarkfall.aoff.aofu.eqx(hsf2.aobs.Type))).fjh()));
                                    }
                                }
                            }
                        }
                    }
                }
                if ((deh2 = dhc.eqn(hrv2.aobs.Type)) != null) {
                    int n16 = Math.min(dhc.eqp(deh2.getResourceType()), 8);
                    dek[] dekArray2 = deh2.igb();
                    if (dekArray2 != null && dekArray2.length > 0 && dekArray2[0] != null && dekArray2[0].SkillType > 0) {
                        Object object15 = SFSkillConstants.bwo(dekArray2[0].SkillType);
                        if (((String)object15).length() > 0) {
                            object15 = Character.toUpperCase(((String)object15).charAt(0)) + ((String)object15).substring(1);
                        }
                        int n17 = Math.max(1, (int)dekArray2[0].SkillLevel);
                        list.add(new kdu(this.axba, n17 + " " + (String)object15));
                    }
                    if (n16 > 0) {
                        list.add(new kdu(this.axba, nfb.bqzf.aad(nfb.cxqc, new nly(Integer.toString(n16))).fjh()));
                    }
                    if (SFClientStateInfo.kaj().agt(deh2.getResourceType())) {
                        list.add(new kdu(this.axbh, nfb.cxqd.fjh()));
                    }
                }
                if (SFGamelogicInfo.sby().adz(hrv2.aobs.Type, SFResourceConstants.uja) && (agi2 = ((hsc)object422).adl(12544)) != null && (stringArray = dhc.aqq(agi2.aqc())) != null && stringArray.length == 2) {
                    String string7;
                    Integer n18;
                    String string8;
                    Integer n19;
                    list.add(new kdu(this.axbn, new nly(" ").fjh()));
                    nly nly2 = new nly("Dye Colors");
                    list.add(new kdu(this.axbp, ((nlg)nly2).fjh()));
                    if (stringArray[0] != null && !stringArray[0].equals("") && (n19 = (Integer)SFGamelogicInfo.sdg().get(stringArray[0])) != null && (string8 = SFResourceConstants.brt(n19)) != null && !string8.equals("")) {
                        list.add(new kdu(this.axba, "Primary: " + string8));
                    }
                    if (stringArray[1] != null && !stringArray[1].equals("") && (n18 = (Integer)SFGamelogicInfo.sdg().get(stringArray[1])) != null && (string7 = SFResourceConstants.brt(n18)) != null && !string7.equals("")) {
                        list.add(new kdu(this.axba, "Secondary: " + string7));
                    }
                    list.add(new kdu(this.axbn, new nly(" ").fjh()));
                }
                if (SFGamelogicInfo.sby().adz(hrv2.aobs.Type, SFResourceConstants.umi)) {
                    afu afu6 = ((hsc)hrv2).adb(11040);
                    if (afu6 != null) {
                        DecimalFormat decimalFormat = new DecimalFormat("#0.00", new DecimalFormatSymbols());
                        list.add(new kdu(this.axba, "Q ", this.cfuo, decimalFormat.format(afu6.aom()), true));
                    }
                    for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                        nkh nkh5;
                        nlq nlq2;
                        SFRecipeTransmutation sFRecipeTransmutation;
                        aft aft6 = ((hsc)object422).cxr(sFEnchantmentConstants$EnchantmentType.AttributeType);
                        if (aft6 == null) continue;
                        list.add(new kdu(this.axbn, new nly(" ").fjh()));
                        agi agi7 = ((hsc)hrv2).adl(11072);
                        SFRecipeTransmutation sFRecipeTransmutation2 = sFRecipeTransmutation = sFEnchantmentConstants$EnchantmentType == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION && agi7 != null ? SFRecipeTransmutation.getGemRecipe(agi7.aqc()) : null;
                        if (sFRecipeTransmutation != null) {
                            nlq2 = new nlq(sFRecipeTransmutation.ResourceGroupName, sFRecipeTransmutation.getGemWeaponTypeNames());
                            nkh5 = SFEnchantRecipeCatalog.aab(sFRecipeTransmutation);
                        } else if (sFEnchantmentConstants$EnchantmentType == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION) {
                            afx afx7 = ((hsc)hrv2).adi(11056);
                            if (afx7 == null || !SFGamelogicInfo.sby().dxh(afx7.aop())) break;
                            ngx ngx2 = SFGamelogicInfo.sby().dxj(SFGamelogicInfo.sby().dxi(afx7.aop()));
                            ngx ngx3 = SFGamelogicInfo.sby().dxj(afx7.aop());
                            nlq2 = new nlq(ngx3.getNameUtterance().fjh(), ngx2.getNameUtterance().fjh());
                            nkh5 = SFEnchantRecipeCatalog.ejq(afx7.aop());
                        } else {
                            agi agi8 = ((hsc)hrv2).adl(11072);
                            if (agi8 == null) continue;
                            SFResourceGroup sFResourceGroup = dho.arc(agi8.aqc());
                            if (sFResourceGroup == null) break;
                            list.add(new kdu(this.cfuo, "(" + agi8.aqc() + ")", this.cfuo, "", true));
                            nlq2 = new nlq(aft6.getEnchantmentName(), agi8.aqc(), aft6.aog(), false);
                            nkh5 = SFEnchantRecipeCatalog.aab(aft6.getEnchantmentInfo());
                        }
                        list.add(new kdu(this.axba, ((nlg)nlq2).fjh(), nkh5, false));
                        break;
                    }
                } else if (bl) {
                    boolean bl16;
                    int n20 = 0;
                    int n21 = 0;
                    if (n10 > 0) {
                        list.add(new kdu(this.axbn, new nly(" ").fjh()));
                        list.add(new kdu(this.cfuh, new nly("Enchantments:").fjh()));
                    }
                    for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                        Object object16;
                        Object object17;
                        kdv kdv3 = this.axba;
                        aft aft7 = ((hsc)object422).cxr(sFEnchantmentConstants$EnchantmentType.AttributeType);
                        if (aft7 == null || aft7.getEnchantmentInfo() == null) continue;
                        if (aft7.getEnchantmentInfo() instanceof SFEnchantmentInfoProcEffect) {
                            if (n21 == 0) {
                                list.add(new kdu(this.axbn, new nly(" ").fjh()));
                                list.add(new kdu(this.cfuh, new nly("Spell Effect:").fjh()));
                                list.add(new kdu(this.cfuh, new nly(" ").fjh()));
                            }
                            ++n21;
                            object17 = "";
                            object16 = new DecimalFormatSymbols();
                            DecimalFormat decimalFormat = new DecimalFormat("#0.00", (DecimalFormatSymbols)object16);
                            object17 = decimalFormat.format(aft7.aof());
                            String string9 = SFSkillConstants.bwo(aft7.aod());
                            list.add(new kdu(kdv3, string9 + " " + (String)object17));
                            continue;
                        }
                        ++n20;
                        object17 = new nln(aft7.getEnchantmentName(), aft7.aog());
                        if (aft7.getType() == 1467 || aft7.getType() == 1450 || aft7.getType() == 1451 || aft7.getType() == 1468) {
                            nhl nhl2 = new nhl("%1 +%2%", 2);
                            nhl nhl3 = new nhl("%1 -%2%", 2);
                            int n22 = (int)(aft7.aog() * 100.0f) - 100;
                            nls nls2 = new nls(Math.abs(n22));
                            object17 = ((nhi)nhl2).aad(new nly(aft7.getEnchantmentName()), nls2);
                            if (n22 < 0) {
                                object17 = ((nhi)nhl3).aad(new nly(aft7.getEnchantmentName()), nls2);
                            }
                        }
                        object16 = aft7.getType() == 1568 ? SFGuiDarkfall.aab(aft7, sFGuiItemClass.Type) : SFEnchantRecipeCatalog.aab(aft7.getEnchantmentInfo());
                        list.add(new kdu(kdv3, ((nlg)object17).fjh(), (nkh)object16, false));
                    }
                    for (int i = n20 + n21; i < n10; ++i) {
                        list.add(new kdu(this.axba, "*", (nkh)null, false));
                    }
                    List list3 = bl12 ? Collections.emptyList() : SFGuiDarkfall.eja(sFGuiItemClass.Type);
                    boolean bl17 = list3.contains("weapons") || list3.contains("magestaffs");
                    boolean bl18 = ((hsc)object422).cxr(1600) != null;
                    boolean bl19 = bl16 = ((hsc)object422).cxr(1584) != null;
                    if (!list3.isEmpty() && (bl17 && !bl18 || !bl16)) {
                        list.add(new kdu(this.axbn, new nly(" ").fjh()));
                        list.add(new kdu(this.cfuh, new nly("Compatible Enchants:").fjh()));
                        if (bl17 && !bl18) {
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
                            for (String string10 : list3) {
                                for (String string11 : SFGuiDarkfall.abg(string10, true)) {
                                    linkedHashSet.add(string11);
                                }
                            }
                            if (!linkedHashSet.isEmpty()) {
                                list.add(new kdu(this.axba, "Prefix:"));
                                list.add(new kdu(this.cfun, String.join((CharSequence)", ", linkedHashSet)));
                            }
                        }
                        if (!bl16) {
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet<String>();
                            for (String string12 : list3) {
                                for (String string13 : SFGuiDarkfall.abg(string12, false)) {
                                    linkedHashSet.add(string13);
                                }
                            }
                            if (!linkedHashSet.isEmpty()) {
                                list.add(new kdu(this.axba, "Suffix:"));
                                list.add(new kdu(this.cfun, String.join((CharSequence)", ", linkedHashSet)));
                            }
                        }
                    }
                }
                if (bl) {
                    this.aam(list, sFGuiItemClass.Type);
                }
                if (!bl9) {
                    if (list.size() > n) {
                        list.add(new kdu(this.axbn, new nly(" ").fjh()));
                    }
                    list.add(new kdu(this.axbq, sFGuiItemClass.mir().fjh()));
                }
                if ((afx3 = ((hsc)object422).adi(12640)) != null) {
                    int n23 = afx3.aop();
                    int n24 = n23 * 100 / 3;
                    String string14 = n23 % 3 == 0 ? String.valueOf(n23 / 3) : n24 / 100 + "." + (n24 % 100 < 10 ? "0" : "") + n24 % 100;
                    list.add(new kdu(this.cfuo, nfb.bqek.fjh() + ": Q" + string14));
                }
                if ((afx2 = ((hsc)object422).adi(12624)) != null) {
                    list.add(new kdu(this.cfuo, nfb.cxja.fjh() + ": " + afx2.aop()));
                }
                if (n10 != 0 || bl) {
                    // empty if block
                }
                if (bl && (dekArray = SFGuiDarkfall.eiy(sFGuiItemClass.Type)) != null && dekArray.length > 0) {
                    list.add(new kdu(this.axbn, new nly(" ").fjh()));
                    list.add(new kdu(this.cfuh, new nly("Crafting Skill Required:").fjh()));
                    for (dek dek2 : dekArray) {
                        this.aaa(list, this.axba, (nlg)new nly(SFSkillConstants.bwo(dek2.SkillType)), (nlg)new nls(Math.round(dek2.SkillLevel)), SFEnchantRecipeCatalog.dbc(dek2.SkillType));
                    }
                }
            } else if (hrv2 instanceof hsf) {
                object422 = (hsf)hrv2;
                hsa hsa2 = (hsa)sFGuiItemClass;
                nlg nlg12 = nfb.bqzg.aad(new nmc("" + (int)((hsf)object422).mkp()));
                list.add(new kdu(this.axba, nlg12.fjh()));
                if (SFGamelogicInfo.sbz().adz(hrv2.aobs.Type, SFSkillConstants.vxu)) {
                    int n25 = this.mfz().aofz.oce();
                    double d = this.axkj.ryj();
                    double d2 = dkj.caw(n25);
                    double d3 = ((hsf)hrv2).mkt();
                    nlg nlg9 = d3 > d ? new nlm(d3 - d) : new nly("Ready");
                    nlg12 = nfb.bqzk.aad(new nlm(d2));
                    list.add(new kdu(this.axba, nlg12.fjh()));
                    nlg12 = nfb.bqzl.aad(nlg9);
                    list.add(new kdu(this.axba, nlg12.fjh()));
                }
            }
            return;
        }
        if (sFGuiItemClass instanceof hsa) {
            object5 = dho.byx(sFGuiItemClass.Type);
            if (object5 == null) {
                return;
            }
            del[] delArray = ((SFTrainingRule)object5).Requirements;
            if (delArray != null) {
                if (delArray.length > 0) {
                    list.add(new kdu(this.axbo, nfb.bqzn.fjh()));
                } else {
                    list.add(new kdu(this.axbo, nfb.bqzo.fjh()));
                }
            }
            for (del del2 : delArray) {
                nlg nlg10;
                if (del2 instanceof SFRequirementForSkill) {
                    nlp nlp2 = new nlp(((SFRequirementForSkill)del2).SkillLevel);
                    ngx ngx4 = SFGamelogicInfo.sbz().dxj(((SFRequirementForSkill)del2).SkillType);
                    if (ngx4 == null) continue;
                    nlg10 = nfb.bqzm.aad(ngx4.getNameUtterance(), nlp2);
                    list.add(new kdu(this.axba, nlg10.fjh(), SFEnchantRecipeCatalog.dbc(((SFRequirementForSkill)del2).SkillType), false));
                    continue;
                }
                if (!(del2 instanceof SFRequirementForAttribute)) continue;
                SFRequirementForAttribute sFRequirementForAttribute = (SFRequirementForAttribute)del2;
                nlp nlp3 = new nlp(sFRequirementForAttribute.AttributeValue);
                nlg10 = new nly(sFRequirementForAttribute.getAttributeName());
                object2 = nfb.bqzm.aad(nlg10, nlp3);
                list.add(new kdu(this.axba, ((nlg)object2).fjh()));
            }
        }
    }

    public final void mgc() {
        assert (this.amkw);
        assert (this.anwf == null);
        this.anwf = this.aaa("This button is temporarily disabled.", null, new kuw[]{annm}, null, annm, annm, this.anvj);
    }

    public final kap aaa(lay lay2) {
        assert (this.amkw);
        SFGuiDarkfall$ClutterizerSelector sFGuiDarkfall$ClutterizerSelector = (SFGuiDarkfall$ClutterizerSelector)this.anvb.mdd().sss();
        switch (sFGuiDarkfall$ClutterizerSelector.ordinal()) {
            case 0: {
                return new SFClutterizerAnimating(this, this.anvb.mdf(), lay2);
            }
            case 1: {
                return new kar(this, this.anvb.mdf(), lay2);
            }
        }
        assert (false) : this.anvb.mdd();
        return new kar(this, this.anvb.mdf(), lay2);
    }

    public final boolean mgd() {
        assert (this.amkw);
        return this.aidy;
    }

    public final boolean mge() {
        assert (this.amkw);
        return this.axkj.ryj() - this.anrn < 2.0;
    }

    public final float aam(boolean bl, boolean bl2) {
        return (float)this.anvb.mdo().ssl();
    }

    public final void mgf() {
        this.wga();
        this.crij = this.anvb.mdu().sse();
        this.crik = true;
        this.cril = SFManagerForCharacter.yle();
    }

    public void xts() {
        if (!this.crik) {
            return;
        }
        if (SFManagerForCharacter.yle() == this.cril) {
            return;
        }
        this.crik = false;
        boolean bl = this.crij;
        this.crij = false;
        String string = SFDarkfallConfig.ajj(SFManagerForCharacter.cbw());
        if (string == null || !SFDarkfallConstants.ayl(string)) {
            return;
        }
        this.xtt();
        if (bl && this.anwh == null) {
            this.bxy(false);
        }
    }

    private void xtt() {
        npu npu2 = this.anvb.xtd();
        if (npu2 == null || npu2.sse()) {
            return;
        }
        npu2.bqe(true);
        SFGuiManagerDarkfall sFGuiManagerDarkfall = this.mfz();
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogg == null) {
            return;
        }
        sFGuiManagerDarkfall.aogg.adh(SFGamelogicInfo.sbz().arm("s_Mana Missile"), true);
        sFGuiManagerDarkfall.aogg.adh(SFGamelogicInfo.sby().arm("r_Berry Oatmeal"), false);
    }

    private void wga() {
        try {
            this.cjxe.wfb();
            this.cjxf.wfb();
            this.cjxg.wfb();
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFGuiDarkfall", "restoreTrayPinnedState() failed, trays left closed: " + String.valueOf(runtimeException));
            nhv.aad("SFGuiDarkfall", runtimeException);
        }
    }

    public final void mgg() {
        if (this.anwh != null) {
            if (this.anwh.yad()) {
                this.anwh.mqu();
            } else {
                this.anwh.owt();
            }
            return;
        }
        this.bxy(true);
    }

    private void bxy(boolean bl) {
        this.anwh = new SFWindowTutorial(this, null, this.anvy, bl);
        this.anux.aal(this.anwh);
        this.anwh.owt();
    }

    public final void aaa(SFTutorialTopics sFTutorialTopics) {
        if (sFTutorialTopics == null) {
            return;
        }
        if (this.anvb.ayx(sFTutorialTopics.Id)) {
            return;
        }
        this.aaa(sFTutorialTopics, true);
    }

    public final void aab(SFTutorialTopics sFTutorialTopics) {
        if (sFTutorialTopics == null) {
            return;
        }
        this.aaa(sFTutorialTopics, false);
    }

    private void aaa(SFTutorialTopics sFTutorialTopics, boolean bl) {
        nkh[] nkhArray = sFTutorialTopics.getStepTextures();
        if (nkhArray == null || nkhArray.length == 0) {
            return;
        }
        if (this.anwi != null) {
            this.anwi.ous();
            this.anwi = null;
        }
        this.anwi = new hxi(this, null, sFTutorialTopics.Id, nkhArray, bl, this.anwa);
        this.anux.aal(this.anwi);
        this.anwi.ovx();
        this.anwi.owt();
        this.xtu();
    }

    private void xtu() {
        hxi hxi2 = this.anwi;
        this.axkj.rym().aaa(true, this.crir);
        this.criq = hxi2;
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        assert (this.amkw);
        sFPersistence.persist("GuiOptions", this.anvb);
        sFPersistence.persist("AbilitiesWindowState", this.ceza);
        SFPersistence sFPersistence2 = sFPersistence.newScope("Chat");
        this.anur.persistentPersist(sFPersistence2);
        sFPersistence2 = sFPersistence.newScope("WindowFactories_Predefined");
        this.aaf(sFPersistence2);
        sFPersistence2 = sFPersistence.newScope("FramelessWindowFactories_Predefined");
        this.aag(sFPersistence2);
        sFPersistence.persist("WindowFactories_Dynamic", this.anup.aoat);
        if (sFPersistence.isReading()) {
            this.anum.mhf();
            this.anuo.mhj();
            this.anup.mhn();
        }
        return sFPersistence.isReading();
    }

    public boolean mgh() {
        return false;
    }

    public void aaa(fps fps2) {
        if (this.axlo.aac(fps2)) {
            // empty if block
        }
    }

    @Override
    public void lxh() {
        assert (this.amkw);
        if (this.cgyi != null && this.cgyi.vfm()) {
            this.cgyi.btn(false);
        }
        this.crih.xsf();
        this.anus.mhr();
        this.anuq.mhp();
        this.anup.mhm();
        this.anul.dispose();
        this.anum.mhc();
        this.anuo.mhh();
        this.anur.dispose();
        this.anut.mhg();
        this.anuw.oye();
        this.bal(false);
        if (this.criu >= 0.0) {
            this.axkj.rym().aaa(false, this.criw);
            this.criu = -1.0;
        }
        super.lxh();
        assert (this.anro.saz());
        this.amkw = false;
        SFDarkfallConfig.bpii = false;
    }

    @Override
    public void lzu() {
        assert (this.amkw);
        if (!this.aidy) {
            return;
        }
        super.lzu();
    }

    @Override
    public kbx mgi() {
        assert (this.amkw);
        return new hqq();
    }

    @Override
    public void aaa(kbx kbx2) {
        assert (this.amkw);
        hqq hqq2 = (hqq)kbx2;
        super.aaa(kbx2);
        hqq2.aidy = this.aidy;
    }

    @Override
    public void aab(kbx kbx2) {
        assert (this.amkw);
        hqq hqq2 = (hqq)kbx2;
        super.aab(kbx2);
        this.aal(hqq2.aidy, false);
    }

    @Override
    public int mgj() {
        assert (this.amkw);
        return (int)this.anvb.mda().ssl();
    }

    @Override
    public double mgk() {
        assert (this.amkw);
        return this.anvb.mdm().ssl();
    }

    @Override
    public void lxl() {
        assert (this.amkw);
        if (!this.aidy) {
            this.aal(true, true);
        }
        this.otd();
    }

    @Override
    public void lxm() {
        assert (this.amkw);
        this.mfz().mlf();
    }

    @Override
    public void aab(SFPersistentStore$Direction sFPersistentStore$Direction) {
        this.cris = true;
        try {
            this.aag(sFPersistentStore$Direction);
        }
        finally {
            this.cris = false;
        }
    }

    public final void xtv() {
        this.criv.observeEvent();
    }

    private void aag(SFPersistentStore$Direction sFPersistentStore$Direction) {
        assert (this.amkw);
        long l = System.nanoTime();
        String string = this.mfz().azb("gui_persistence");
        nie.aaa(this, sFPersistentStore$Direction, string, "GuiPersistence", SFDarkfallConfig.bpim);
        long l2 = System.nanoTime();
        nie.aaa(new qzn(this), sFPersistentStore$Direction, "chat_layout.xml", "GuiPersistence", SFDarkfallConfig.bpim);
        long l3 = System.nanoTime();
        nie.aaa(new rts(this), sFPersistentStore$Direction, "hud_layout.xml", "GuiPersistence", SFDarkfallConfig.bpim);
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.INPUT) {
            this.xtw();
        }
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.INPUT && this.anux != null) {
            this.anux.ycg();
            this.anux.ycc();
        }
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.INPUT) {
            if (this.anux != null) {
                this.anux.yck();
            }
            this.cgyi.xve();
        }
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.INPUT && this.anuz != null) {
            this.anuz.vgi();
            this.anvb.vff().sqw().aaa(true, this.cgyj);
            this.anvb.vff().bqe(false);
            this.cgyi.btn(false);
        }
    }

    private void xtw() {
        nra nra2 = this.anvb.xth();
        if (nra2 == null || nra2.sti() >= 4) {
            return;
        }
        int n = nra2.sti();
        if (n < 2) {
            hol hol2 = this.anvb.mcw();
            if (hol2 != null) {
                for (String string : hnc.alzh) {
                    nqk nqk2;
                    if ("MarkersKeyChests".equals(string) || "MarkersWildernessBanks".equals(string) || (nqk2 = hol2.ayz(string)) == null) continue;
                    nqk2.aaa(SFDocumentOptionsMap$MarkerDisplayStyle.IconAndLabel);
                }
            }
            this.aaa(this.antb, this.annr.amya, this.annr.anft);
            this.aaa(this.antc, this.annr.crhe, this.annr.crho);
        }
        if (n < 3) {
            if (this.ansi != null) {
                this.ansi.xtp();
            }
            if (this.anrr != null) {
                this.anrr.xtp();
            }
        }
        if (n < 4) {
            SFGuiDarkfall.aaa(this.anvb.xsn(), 0.35, 0.3);
            SFGuiDarkfall.aaa(this.anvb.xso(), 0.7, 0.35);
        }
        nra2.eag(4);
    }

    private static void aaa(nqc nqc2, double d, double d2) {
        if (nqc2 != null && Math.abs(nqc2.ssl() - d) < 0.005) {
            nqc2.ajk(d2);
        }
    }

    private void aaa(hpd hpd2, SFSize sFSize, SFPoint sFPoint) {
        if (hpd2 == null || !hpd2.mfm()) {
            return;
        }
        SFSize sFSize2 = sFSize;
        sFSize2 = sFSize2.aau(jyh.aah((SFGuiDarkfall)this).aorp.axdw.axud.piq());
        hus hus2 = hpd2.mfl();
        hus2.aak(sFSize2);
        hus2.abk(this.aae(sFPoint, sFSize2));
    }

    @Override
    public void mgl() {
        super.mgl();
        this.anuw.oyf();
    }

    @Override
    public void mgm() {
        if (!this.aidy) {
            return;
        }
        super.mgm();
    }

    @Override
    public koo lxn() {
        return this.anux;
    }

    @Override
    public kom mgn() {
        List list = this.axln.oxp();
        for (int i = list.size() - 1; i >= 0; --i) {
            SFComponent sFComponent = (SFComponent)list.get(i);
            if (!(sFComponent instanceof kom) || sFComponent instanceof kop) continue;
            return (kom)sFComponent;
        }
        return null;
    }

    @Override
    public void mgo() {
        assert (this.amkw);
        super.mgo();
        boolean bl = this.oyu() != null;
        this.mfz().bhk(bl);
    }

    @Override
    public void aab(SFSize sFSize) {
        this.anuz.aaj(0, 0, SFDarkfallConfig.sab(), SFDarkfallConfig.sac());
        if (this.cjxe != null) {
            this.cjxe.vxm();
        }
        if (this.cjxf != null) {
            this.cjxf.vxm();
        }
        if (this.cjxg != null) {
            this.cjxg.vxm();
        }
        if (this.crif != null) {
            this.crif.ycx();
        }
        this.anuz.naw();
        HashMap<SFComponent, SFPoint> hashMap = new HashMap<SFComponent, SFPoint>();
        for (SFComponent sFComponent : this.anux.oxp()) {
            if (!(sFComponent instanceof kdw) && !(sFComponent instanceof kef)) {
                this.anux.aaa(sFComponent, 0.0f);
                continue;
            }
            SFPoint sFPoint = this.aac((lay)sFComponent);
            hashMap.put(sFComponent, sFPoint);
        }
        super.aab(sFSize);
        for (SFComponent sFComponent : hashMap.keySet()) {
            this.aaa((lay)sFComponent, (SFPoint)hashMap.get(sFComponent));
        }
    }

    private void bbb(boolean bl) {
        this.mfz().bhj(this.aidy);
        if (this.aidy) {
            if (bl) {
                this.aaa(this.annr.anjf);
            }
            this.abm(this.axln.ovw().getCenterPoint());
            this.aac(this.axkn);
            this.anux.pko().owt();
        } else {
            if (this.anuw.otu()) {
                this.anuw.otm();
            }
            if (this.ozq() != null) {
                this.aau(null);
            }
            if (this.pad()) {
                this.oyz();
            }
            if (bl) {
                this.aaa(this.annr.anjg);
            }
            this.abm(annk);
            this.aac((SFCursor)null);
            this.pbb();
            this.ozw();
            this.ozt();
            this.axlo.pbc();
            this.pam();
            this.anux.aar(null);
        }
        this.anro.say();
    }

    public void mgp() {
        this.anur.mgy();
    }

    private void aaf(SFPersistence sFPersistence) {
        for (hpd hpd2 : this.anuu) {
            sFPersistence.persist(hpd2.amlw, hpd2);
        }
    }

    private void aag(SFPersistence sFPersistence) {
        for (hox hox2 : this.anuv) {
            sFPersistence.persist(hox2.amko, hox2);
        }
    }

    public final void mgq() {
        assert (this.ansz.mfm());
        this.ansz.mfp();
    }

    public final void mgr() {
        assert (this.anwg == null);
        this.anwg = this.aaa(nfb.bqlo.fjh(), null, new kuw[]{annm}, null, annm, annm, this.anvl);
    }

    public void mgs() {
        int n;
        if (this.anur != null && (n = this.anrp.aim(this.axkj.ryj())) != 0) {
            SFDarkfallConfig.bixd = n;
            this.anur.mgs();
        }
    }

    public void mgt() {
        int n = this.axkj.ryl();
        if (n < this.anwe + 2) {
            return;
        }
        this.anwe = n;
        ActionObservers$EVENT.GUI.triggerEvent();
        this.aal(!this.aidy, true);
    }

    public void mgu() {
        this.aal(true, true);
    }

    public void aaa(now now2) {
        this.mfz().aac(now2);
        this.mfz().aogh.ojs();
        this.mfz().aogg.ojs();
        this.ansh.orr();
        this.crhw.orr();
        this.ansf.orr();
        this.anse.mpp();
    }

    public void aab(hsc hsc2) {
        if (this.anst.mfm()) {
            iok iok2 = this.anst.osb();
            iok2.aax(hsc2);
        }
    }

    public final Set xtx() {
        return Collections.unmodifiableSet(this.criy);
    }

    public void aaa(SFComponentPaperdollTab$QuestTrimTarget sFComponentPaperdollTab$QuestTrimTarget, boolean bl) {
        if (sFComponentPaperdollTab$QuestTrimTarget == null) {
            return;
        }
        if (bl) {
            this.criy.add(sFComponentPaperdollTab$QuestTrimTarget);
        } else {
            this.criy.remove((Object)sFComponentPaperdollTab$QuestTrimTarget);
        }
        if (this.anst.mfm()) {
            iok iok2 = this.anst.osb();
            iok2.aab(sFComponentPaperdollTab$QuestTrimTarget, bl);
        }
    }

    public final boolean xty() {
        return this.criz;
    }

    public void bxz(boolean bl) {
        this.criz = bl;
        SFGuiDarkfall.aaa(this.ansv);
        SFGuiDarkfall.aaa(this.answ);
    }

    private static void aaa(jvg jvg2) {
        if (jvg2 == null || !jvg2.mfm()) {
            return;
        }
        hus hus2 = jvg2.mfl();
        if (hus2 instanceof hun) {
            ((hun)hus2).xyc();
        }
    }

    public final Set xtz() {
        return this.crja;
    }

    public void abt(Set set2) {
        this.crja = set2 == null ? Collections.emptySet() : Collections.unmodifiableSet(set2);
        this.ansa.xyc();
    }

    public boolean xua() {
        return this.crja != null && !this.crja.isEmpty();
    }

    public void xub() {
        this.abt(null);
    }

    public final Set xuc() {
        return this.crjb;
    }

    public void abu(Set set2) {
        this.crjb = set2 == null ? Collections.emptySet() : Collections.unmodifiableSet(set2);
        this.xue();
    }

    public boolean xud() {
        return this.crjb != null && !this.crjb.isEmpty();
    }

    private void xue() {
        if (this.ceyy != null) {
            this.ceyy.xyc();
        }
    }

    public final Set xuf() {
        return this.crjc;
    }

    public void abv(Set set2) {
        Set set3 = this.crjc = set2 == null ? Collections.emptySet() : Collections.unmodifiableSet(set2);
        if (this.ansi != null) {
            this.ansi.xyc();
        }
    }

    public final SFGuiItemClass xug() {
        return this.crjd;
    }

    public void aaf(SFGuiItemClass sFGuiItemClass) {
        this.crjd = sFGuiItemClass;
        this.anse.aag(sFGuiItemClass);
    }

    public final int xuh() {
        return this.crje;
    }

    public void flc(int n) {
        if (this.crje == n) {
            return;
        }
        this.crje = n;
        this.anse.fnb(n);
        if (this.ansg != null) {
            this.ansg.ycs();
        }
    }

    public final boolean xui() {
        return this.crjf;
    }

    public void bya(boolean bl) {
        hus hus2;
        if (this.crjf == bl) {
            return;
        }
        this.crjf = bl;
        if (this.ansl != null && this.ansl.mfm() && (hus2 = this.ansl.mfl()) instanceof hwh) {
            ((hwh)hus2).xyq();
        }
    }

    public void xuj() {
        for (SFComponentPaperdollTab$QuestTrimTarget sFComponentPaperdollTab$QuestTrimTarget : EnumSet.copyOf(this.criy)) {
            this.aaa(sFComponentPaperdollTab$QuestTrimTarget, false);
        }
    }

    private hud aaa(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n, SFPoint sFPoint, nkh nkh2) {
        return new hud(sFPaperdollConstants$LayerTypes, n, sFPoint, nkh2, switch (nkh2.btxx.W) {
            case 32 -> this.annr.amup;
            case 64 -> this.annr.amuq;
            case 128 -> this.annr.amuo;
            default -> {
                if (!anwl) {
                    throw new AssertionError(nkh2.btxx.W);
                }
                yield null;
            }
        });
    }

    public lmh mgv() {
        return this.anvv;
    }

    public iim mgw() {
        return this.anuz;
    }

    public final void vzk() {
        SFSize sFSize = this.axln.ovl();
        if (sFSize.W <= 0 || sFSize.H <= 0) {
            return;
        }
        int n = 48;
        for (Object object : this.axln.oxp()) {
            if (object == null || ((SFComponent)object).ovr()) continue;
            SFGuiDarkfall.aaa((SFComponent)object, sFSize, 48);
        }
        if (this.anux == null) {
            return;
        }
        SFSize sFSize2 = this.anux.ovl();
        for (SFComponent sFComponent : this.anux.oxp()) {
            if (!(sFComponent instanceof lay) || sFComponent.ovr()) continue;
            SFGuiDarkfall.aaa(sFComponent, sFSize2, 48);
        }
    }

    private static void aaa(SFComponent sFComponent, SFSize sFSize, int n) {
        SFRectangle sFRectangle;
        if (sFComponent instanceof hus && !((hus)sFComponent).mpe() || sFComponent instanceof kel && !((kel)sFComponent).pdl()) {
            return;
        }
        SFPoint sFPoint = sFComponent.ovm();
        int n2 = sFPoint.X;
        int n3 = sFPoint.Y;
        int n4 = sFSize.W - Math.min(sFComponent.ovt(), n);
        int n5 = sFSize.H - Math.min(sFComponent.ovu(), n);
        SFRectangle sFRectangle2 = sFRectangle = sFComponent instanceof lay ? ((lay)sFComponent).xye() : new SFRectangle(0, 0, sFComponent.ovt(), sFComponent.ovu());
        if (n2 > n4) {
            n2 = n4;
        }
        if (n3 > n5) {
            n3 = n5;
        }
        if (n2 < -sFRectangle.X) {
            n2 = -sFRectangle.X;
        }
        if (n3 < -sFRectangle.Y) {
            n3 = -sFRectangle.Y;
        }
        if (n2 != sFPoint.X || n3 != sFPoint.Y) {
            sFComponent.ahl(n2, n3);
        }
    }

    private void bal(boolean bl) {
        this.axkj.rym().aaa(bl, this.anvn);
        ndi ndi2 = SFApplicationWindow.vzn();
        if (ndi2 != null) {
            ndi2.aaa(bl, this.ckki);
        }
        this.crid.bal(bl);
        this.crie.bal(bl);
        this.anvb.mdb().sqw().aaa(bl, this.anvk);
        this.mfz().mlb().aaa(bl, this.anvm);
        this.mfz().aoil.aaa(bl, this.anvx);
        anuk.sqw().aaa(bl, this.anvo);
        this.anuj.sqw().aaa(bl, this.anvp);
        lmc lmc2 = this.mfz().bcat;
        lmc2.aaa(bl, lll.bdbv, this.anvs);
        lmc2.aaa(bl, lll.bdbt, this.anvt);
        lmc2.aaa(bl, lll.bdbu, this.anvu);
        lmc2.aaa(bl, lll.bdbs, this.anvv);
        lmc2.aaa(bl, lll.bdez, this.anvw);
    }

    @Override
    public boolean cww(int n) {
        if (this.anur != null && this.anur.anyj != null && this.anur.anyj.yay() != null && this.anur.anyj.yay().foy(n)) {
            return true;
        }
        if (qyi.fod(n)) {
            return true;
        }
        return super.cww(n);
    }
}

