// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import java.util.Arrays;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class SFSkillConstants {
    public static int vww;
    public static int vwx;
    public static int vwy;
    public static int vwz;
    public static int vxa;
    public static int vxb;
    public static int vxc;
    public static int vxd;
    public static int vxe;
    public static int vxf;
    public static int vxg;
    public static int vxh;
    public static int vxi;
    public static int vxj;
    public static int vxk;
    public static int vxl;
    public static int copt;
    public static int vxm;
    public static int vxn;
    public static int vxo;
    public static int vxp;
    public static int vxq;
    public static int vxr;
    public static int vxs;
    public static int vxt;
    public static int vxu;
    public static int vxv;
    public static int vxw;
    public static int vxx;
    public static int vxy;
    public static int vxz;
    public static int vya;
    public static int copu;
    public static int vyb;
    public static int vyc;
    public static int vyd;
    public static int vye;
    public static int vyf;
    public static int vyg;
    public static int vyh;
    public static int clzl;
    public static int vyi;
    public static int vyj;
    public static int vyk;
    public static int vyl;
    public static int vym;
    public static int vyn;
    public static int vyo;
    public static int vyp;
    public static int vyq;
    public static int vyr;
    public static int vys;
    public static int vyt;
    public static int vyu;
    public static int vyv;
    public static int vyw;
    public static int vyx;
    public static int vyy;
    public static int vyz;
    public static int vza;
    public static int vzb;
    public static int vzc;
    public static int vzd;
    public static int vze;
    public static int vzf;
    public static int vzg;
    public static int vzh;
    public static int vzi;
    public static int vzj;
    public static int vzk;
    public static int vzl;
    public static int vzm;
    public static int vzn;
    public static int vzo;
    public static int vzp;
    public static int vzq;
    public static int vzr;
    public static int vzs;
    public static int vzt;
    public static int vzu;
    public static int vzv;
    public static int vzw;
    public static int vzx;
    public static int vzy;
    public static int vzz;
    public static int waa;
    public static int wab;
    public static int wac;
    public static int wad;
    public static int wae;
    public static int waf;
    public static int wag;
    public static int wah;
    public static int wai;
    public static int waj;
    public static int wak;
    public static int wal;
    public static int wam;
    public static int wan;
    public static int wao;
    public static int wap;
    public static int waq;
    public static int war;
    public static int was;
    public static int wat;
    public static int wau;
    public static int wav;
    public static int waw;
    public static int wax;
    public static int way;
    public static int waz;
    public static int wba;
    public static int wbb;
    public static int wbc;
    public static int wbd;
    public static int wbe;
    public static int wbf;
    public static int wbg;
    public static int wbh;
    public static int wbi;
    public static int wbj;
    public static int wbk;
    public static int wbl;
    public static int wbm;
    public static int wbn;
    public static int wbo;
    public static int wbp;
    public static int wbq;
    public static int wbr;
    public static int wbs;
    public static int wbt;
    public static int wbu;
    public static int wbv;
    public static int wbw;
    public static int wbx;
    public static int wby;
    public static int wbz;
    public static int wca;
    public static int wcb;
    public static int wcc;
    public static int wcd;
    public static int wce;
    public static int wcf;
    public static int wcg;
    public static int wch;
    public static int wci;
    public static int wcj;
    public static int wck;
    public static int wcl;
    public static int wcm;
    public static int wcn;
    public static int wco;
    public static int wcp;
    public static int wcq;
    public static int wcr;
    public static int wcs;
    public static int wct;
    public static int wcu;
    public static int wcv;
    public static int wcw;
    public static int wcx;
    public static int wcy;
    public static int wcz;
    public static int wda;
    public static int wdb;
    public static int wdc;
    public static int wdd;
    public static int wde;
    public static int wdf;
    public static int wdg;
    public static int wdh;
    public static int cigm;
    public static int ckop;
    public static int copv;
    public static int copw;
    public static int ckoq;
    public static int clzm;
    public static int copx;
    public static int copy;
    public static int copz;
    public static int clzn;
    public static int clzo;
    public static int clzp;
    public static int clzq;
    public static int clzr;
    public static int clzs;
    public static int coqa;
    public static int clzt;
    public static int cign;
    public static int cigo;
    public static int wdi;
    public static int wdj;
    public static int wdk;
    public static int wdl;
    public static int wdm;
    public static int wdn;
    public static int wdo;
    public static int wdp;
    public static int wdq;
    public static int wdr;
    public static int wds;
    public static int wdt;
    public static int wdu;
    public static int wdv;
    public static int wdw;
    public static int wdx;
    public static int wdy;
    public static int wdz;
    public static int wea;
    public static int web;
    public static int wec;
    public static int wed;
    public static int wee;
    public static int wef;
    public static int weg;
    public static int weh;
    public static int wei;
    public static int wej;
    public static int wek;
    public static int wel;
    public static int wem;
    public static int wen;
    public static int weo;
    public static int wep;
    public static int coqb;
    public static int weq;
    public static int wer;
    public static int wes;
    public static int wet;
    public static int weu;
    public static int wev;
    public static int wew;
    public static int wex;
    public static int wey;
    public static int wez;
    public static int wfa;
    public static int wfb;
    public static int wfc;
    public static int wff;
    public static int wfg;
    public static int wfh;
    public static int wfi;
    public static int wfj;
    public static int wfk;
    public static int wfl;
    public static int wfn;
    public static int wfo;
    public static int wfp;
    public static int wfq;
    public static int wfr;
    public static int wfs;
    public static int wft;
    public static int wfu;
    public static int wfv;
    public static int wfw;
    public static int wfx;
    public static int wfy;
    public static int wfz;
    public static int wga;
    public static int wgb;
    public static int wgc;
    public static int wgd;
    public static int wge;
    public static int wgf;
    public static int wgg;
    public static int wgh;
    public static int wgi;
    public static int wgj;
    public static int wgk;
    public static int wgl;
    public static int wgm;
    public static int wgn;
    public static int wgo;
    public static int wgp;
    public static int wgq;
    public static int wgr;
    public static int wgs;
    public static int wgt;
    public static int wgu;
    public static int wgv;
    public static int wgw;
    public static int wgx;
    public static int wgy;
    public static int wgz;
    public static int wha;
    public static int whb;
    public static int whc;
    public static int whd;
    public static int whe;
    public static int whf;
    public static int whg;
    public static int whh;
    public static int coqc;
    public static int coqd;
    public static int whi;
    public static int whj;
    public static int whk;
    public static int whl;
    public static int whm;
    public static int whn;
    public static int cigp;
    public static int who;
    public static int whp;
    public static int whq;
    public static int whr;
    public static int whs;
    public static int wht;
    public static int whu;
    public static int whv;
    public static int whw;
    public static int whx;
    public static int why;
    public static int whz;
    public static int wia;
    public static int wib;
    public static int wic;
    public static int wid;
    public static int wie;
    public static int wif;
    public static int wig;
    public static int wih;
    public static int wii;
    public static int wij;
    public static int wik;
    public static int wil;
    public static int wim;
    public static int win;
    public static int wio;
    public static int wip;
    public static int wiq;
    public static int wir;
    public static double wis;
    public static double coqe;
    public static final int cklv = 5;
    public static final int cklw = 50;
    public static final boolean cklx = true;
    public static final int wit = 0;
    public static final int wiu = 1;
    public static final int wiv = 2;
    public static final int wiw = 3;
    public static final int wix = 4;
    public static final int wiy = 5;
    public static final int wiz = 6;
    public static final int wja = 4;
    private static final String[] wjb;
    public static final int wjc = 1;
    public static final int wjd = 2;
    public static final int wje = 3;
    public static final int wjf = 4;
    public static final int wjg = 5;
    public static final int wjh = 6;
    public static final int wji = 7;
    public static final int wjj = 8;
    public static final int wjk = 9;
    public static final int wjl = 10;
    public static final int wjm = 11;
    public static final int wjn = 12;
    public static final int wjo = 13;
    public static final int wjp = 14;
    public static final int wjq = 15;
    public static final int wjr = 16;
    public static final int wjs = 17;
    public static final int wjt = 18;
    public static final int wju = 19;
    public static final int wjv = 20;
    public static final int wjw = 21;
    public static final int wjx = 22;
    public static final int wjy = 23;
    public static final int wjz = 24;
    private static final String[] wka;
    private static dhr wkb;
    public static final int wkc = 1;
    private static Map wkd;
    public static final String wke = "SFAreaModificationSkill";
    public static final String wkf = "SFBindRuneSkill";
    public static final String wkg = "SFClientSkill";
    public static final String wkh = "SFClientDurationSpell";
    public static final String wki = "SFClientMeleeSkill";
    public static final String wkj = "SFClientMeleePowerSkill";
    public static final String wkk = "SFClientMissileSkill";
    public static final String wkl = "SFClientMissileSpell";
    public static final String wkm = "SFClientSpell";
    public static final String wkn = "SFClientThrowingSkill";
    public static final String wko = "SFConsumeSkill";
    public static final String wkp = "SFOpenPackageSkill";
    public static final String wkq = "SFContainerSkill";
    public static final String wkr = "SFContainerGankSkill";
    public static final String wks = "SFContainerMeleeSkill";
    public static final String wkt = "SFContainerMeleePowerSkill";
    public static final String wku = "SFContainerMissileSkill";
    public static final String wkv = "SFContainerMissileSpell";
    public static final String wkw = "SFContainerSpell";
    public static final String wkx = "SFContainerThrowingSkill";
    public static final String wky = "SFCraftingSkillClient";
    public static final String wkz = "SFCraftingSkillServer";
    public static final String wla = "SFCraftingEnchantingSkillServer";
    public static final String wlb = "SFDiggingSkill";
    public static final String wlc = "SFDurationSkillClient";
    public static final String wld = "SFDurationSkillServer";
    public static final String wle = "SFParrySkillServer";
    public static final String wlf = "SFEnchantingSkill";
    public static final String wlg = "SFGemEnchantingSkill";
    public static final String wlh = "SFDyeingSkill";
    public static final String wli = "SFFireGunSkill";
    public static final String wlj = "SFFireDepthChargeSkill";
    public static final String wlk = "SFFlameThrowerSkill";
    public static final String wll = "SFFlyingSkillClient";
    public static final String wlm = "SFFlyingSkillServer";
    public static final String wln = "SFHarvestingSkill";
    public static final String wlo = "SFScanResourceSkill";
    public static final String wlp = "SFJumpSkill";
    public static final String wlq = "SFMissileModificationSkill";
    public static final String wlr = "SFModificationSkill";
    public static final String wls = "SFMovementDurationSkill";
    public static final String wlt = "SFPassiveSkill";
    public static final String wlu = "SFPerformFunctionSkill";
    public static final String cigq = "SFMasteryAbilitySkill";
    public static final String cigr = "SFMasteryAreaContainerSkill";
    public static final String ckor = "SFMasteryTauntContainerSkill";
    public static final String ckos = "SFMasteryCapstoneContainerSkill";
    public static final String wlv = "SFPraySkill";
    public static final String wlw = "SFSetPvpSkill";
    public static final String clzu = "SFMasterySwapSkill";
    public static final String wlx = "SFCapitalRecall";
    public static final String wly = "SFRepairingSkill";
    public static final String wlz = "SFReadSkill";
    public static final String wma = "SFResearchSkill";
    public static final String wmb = "SFSchematicsSkill";
    public static final String wmc = "SFReviveSkill";
    public static final String wmd = "SFServerSkill";
    public static final String wme = "SFSkinningSkill";
    public static final String wmf = "SFSummonPlayerSkill";
    public static final String wmg = "SFTeleportSkill";
    public static final String wmh = "SFUnspawnSkill";
    public static final String wmi = "SFUseItemSkill";
    public static final String wmj = "SFUseObjectSkill";
    public static final String wmk = "SFMuggingSkill";
    public static final String wml = "SFPingWaypointSkill";
    public static final String wmm = "SFPingClanWaypointSkill";
    private static final String[] wmn;
    public static final int wmo = 1;
    public static final int wmp = 2;
    public static final int wmq = 3;
    private static final String[] wmr;
    public static final double wms = 0.1;
    public static final int wmt = 1;
    public static final float wmu = -3.0f;
    public static final float wmv = -2.0f;
    public static final int wmw = 1;
    public static final float wmx = 0.0f;
    public static final float wmy = 0.1f;
    public static final boolean wmz = false;
    public static final float wna = 0.1f;
    public static final float wnb = 0.0f;
    public static final float wnc = 0.0f;
    public static final float wnd = 1.5f;
    public static final float wne = 55.0f;
    public static final float wnf = 65.0f;
    public static final float wng = 90.0f;
    public static final float wnh = 500.0f;
    public static final float coqf = 5.0f;
    public static final float wni = 42.0f;
    public static final float wnj = 1.5f;
    public static final float wnk = 2.0f;
    public static final float wnl = 70.0f;
    public static final float wnm = 0.01f;
    public static float wnn;
    public static float wno;
    public static float wnp;
    public static float wnq;
    public static float wnr;
    public static float wns;
    public static float wnt;
    public static float wnu;
    public static float wnv;
    public static float wnw;
    public static float wnx;
    public static final float wny = 99.0f;
    public static final float wnz = 25.0f;
    public static final float woa = 0.75f;
    public static final boolean wob = true;
    public static final float woc = 1.0f;
    public static final float wod = 1.0f;
    public static final int woe = 100;
    public static final int wof = 4;
    public static final float wog = 1.3f;
    public static final float woh = 1.2f;
    public static final float woi = 1.0f;
    public static final float woj = 0.95f;
    public static final float wok = 1.0f;
    public static final float wol = 1.0f;
    public static final float wom = 1.35f;
    public static final float won = 1.4f;
    public static final float woo = 0.5f;
    public static final float wop = 0.5f;
    public static final float woq = 0.6f;
    public static final float wor = 0.6f;
    public static final float wos = 0.6f;
    public static final float wot = 0.3f;
    public static final float wou = 0.6f;
    public static final float wov = 0.8f;
    public static final float wow = 0.5f;
    public static final float wox = 0.5f;
    public static final float woy = 0.3f;
    public static final float woz = 0.4f;
    public static final float wpa = 6.0f;
    public static final float wpb = 2.0f;
    public static final float wpc = 1.5f;
    public static final float wpd = 1.75f;
    public static final float wpe = 3.5f;
    public static final float wpf = 2.6f;
    public static final float wpg = 6.0f;
    public static final float wph = 2.5f;
    public static final float wpi = 7.7f;
    public static final float wpj = 3.0f;
    public static final float wpk = 2.0f;
    public static final float wpl = 4.0f;
    public static final float wpm = 10.0f;
    public static final float wpn = 1.5f;
    public static final float wpo = 0.25f;
    public static final float wpp = 15.0f;
    public static final float wpq = 50.0f;
    public static final float wpr = 3.5f;
    public static final float wps = 8.7f;
    public static final float wpt = 9.57f;
    public static final float wpu = 3.5f;
    public static final float coqg = 1.25f;
    public static final double coqh = 10.0;
    public static final float wpv = 25.0f;
    public static final float wpw = 60.0f;
    public static final float wpx = 2.0f;
    public static final float wpy = 2.0f;
    public static final float wpz = 0.3f;
    public static final float wqa = 0.3f;
    public static final float wqb = 0.5f;
    public static final float wqc = 0.2f;
    public static final float wqd = 6.0f;
    public static final float wqe = 2.0f;
    public static final float wqf = 0.5f;
    public static final float wqg = 0.1f;
    public static final float wqh = 6.5f;
    public static final float wqi = 26.0f;
    public static final boolean wqj = false;
    public static final int wqk = 1;
    public static final int wql = 2;
    private static SFListItemTree ResourceTree;
    static SFListItemTree kps;
    private static SFSkillConstants wqm;
    private static volatile int[] ckly;

    public static double bxn(boolean bl) {
        return bl ? wis : coqe;
    }

    public static int bxo(boolean bl) {
        return (int)(SFSkillConstants.bxn(bl) / 300.0);
    }

    private void exq() {
        vww = SFSkillConstants.aqr("s_Stamina Leech Hit");
        vwx = SFSkillConstants.aqr("s_Mana Leech Hit");
        vwy = SFSkillConstants.aqr("s_Proc Meteor Strike");
        vwz = SFSkillConstants.aqr("s_Proc Exploding Charge");
        vxa = SFSkillConstants.aqr("s_Proc Blizzard");
        vxb = SFSkillConstants.aqr("s_Damaging Blow");
        vxd = SFSkillConstants.aqr("s_Bleeding Hit");
        vxe = SFSkillConstants.aqr("s_Replenish");
        vxf = SFSkillConstants.aqr("s_Replenish All");
        vxg = SFSkillConstants.aqr("s_Insect Swarm");
        vxh = SFSkillConstants.aqr("s_Impale");
        vxi = SFSkillConstants.aqr("s_Lightning Bolt");
        vxj = SFSkillConstants.aqr("s_Unholy Caress");
        vxk = SFSkillConstants.aqr("s_Dragonbreath");
        vxl = SFSkillConstants.aqr("s_Frostbite");
        copt = SFSkillConstants.aqr("s_Witch Bolt");
        vxc = SFSkillConstants.aqr("s_Proc Unholy Flames");
        vxm = SFSkillConstants.aqr("s_Proc Rend");
        vxn = SFSkillConstants.aqr("s_Boon of Storms");
        vxo = SFSkillConstants.aqr("s_Boon of Blight");
        vxp = SFSkillConstants.aqr("s_Boon of Mutilation");
        vxq = SFSkillConstants.aqr("s_Boon of Agony");
        vxr = SFSkillConstants.aqr("s_Boon of Domination");
        vxs = SFSkillConstants.aqr("s_Boon of Waves");
        vxt = SFSkillConstants.aqr("s_Bindstone Recall");
        vxu = SFSkillConstants.aqr("s_Capital Recall");
        vxv = SFSkillConstants.aqr("s_Open Package");
        vxw = SFSkillConstants.aqr("s_Drink");
        vxx = SFSkillConstants.aqr("s_Eat");
        vxy = SFSkillConstants.aqr("s_House Recall");
        vxz = SFSkillConstants.aqr("s_Read");
        vya = SFSkillConstants.aqr("s_Sheathe Object");
        copu = SFSkillConstants.aqr("s_Equip Item");
        vyb = SFSkillConstants.aqr("s_Summon Player");
        vyc = SFSkillConstants.aqr("s_Stuck");
        vyd = SFSkillConstants.aqr("s_Unsheathe Object");
        vye = SFSkillConstants.aqr("s_Use Item");
        vyf = SFSkillConstants.aqr("s_Use Object");
        vyg = SFSkillConstants.aqr("s_Summon Mount");
        vyh = SFSkillConstants.aqr("s_Set Pvp");
        clzl = SFSkillConstants.aqr("s_Mastery Swap");
        vyi = SFSkillConstants.aqr("s_Basic Movement Skills");
        vyj = SFSkillConstants.aqr("s_Climb");
        vyk = SFSkillConstants.aqr("s_Crouch Walk");
        vyl = SFSkillConstants.aqr("s_Fly");
        vym = SFSkillConstants.aqr("s_Jump");
        vyn = SFSkillConstants.aqr("s_Mount Swim");
        vyo = SFSkillConstants.aqr("s_Movement Skills");
        vyp = SFSkillConstants.aqr("s_Rest");
        vyq = SFSkillConstants.aqr("s_Camp");
        vyr = SFSkillConstants.aqr("s_Camp_1");
        vys = SFSkillConstants.aqr("s_Riding");
        vyt = SFSkillConstants.aqr("s_Riding Jump");
        vyu = SFSkillConstants.aqr("s_Riding Run");
        vyv = SFSkillConstants.aqr("s_Riding Skills");
        vyw = SFSkillConstants.aqr("s_Riding Walk");
        vyx = SFSkillConstants.aqr("s_Run");
        vyy = SFSkillConstants.aqr("s_Sail");
        vyz = SFSkillConstants.aqr("s_Sprint");
        vza = SFSkillConstants.aqr("s_Swim");
        vzb = SFSkillConstants.aqr("s_Swimming");
        vzc = SFSkillConstants.aqr("s_Walk");
        vzd = SFSkillConstants.aqr("s_Warhulk");
        vze = SFSkillConstants.aqr("s_Archery");
        vzg = SFSkillConstants.aqr("s_Axes");
        vzh = SFSkillConstants.aqr("s_Axe Attacks");
        vzf = SFSkillConstants.aqr("s_Archery Attacks");
        vzi = SFSkillConstants.aqr("s_Clubs and Maces");
        vzj = SFSkillConstants.aqr("s_Club Attacks");
        vzk = SFSkillConstants.aqr("s_Gank");
        vzl = SFSkillConstants.aqr("s_Mugging");
        vzm = SFSkillConstants.aqr("s_Greataxes");
        vzn = SFSkillConstants.aqr("s_Greataxe Attacks");
        vzo = SFSkillConstants.aqr("s_Greatclubs");
        vzp = SFSkillConstants.aqr("s_Greatclub Attacks");
        vzq = SFSkillConstants.aqr("s_Greatswords");
        vzr = SFSkillConstants.aqr("s_Greatsword Attacks");
        vzs = SFSkillConstants.aqr("s_Knives");
        vzt = SFSkillConstants.aqr("s_Knife Attacks");
        vzu = SFSkillConstants.aqr("s_Natural Basic Attacks");
        vzv = SFSkillConstants.aqr("s_Natural Special Attacks");
        vzw = SFSkillConstants.aqr("s_Polearms");
        vzx = SFSkillConstants.aqr("s_Polearm Attacks");
        vzy = SFSkillConstants.aqr("s_Siege Hammer");
        vzz = SFSkillConstants.aqr("s_Sithras");
        waa = SFSkillConstants.aqr("s_Swords");
        wab = SFSkillConstants.aqr("s_Sword Attacks");
        wac = SFSkillConstants.aqr("s_Throwing");
        wad = SFSkillConstants.aqr("s_Archery Skills");
        wae = SFSkillConstants.aqr("s_Axe Skills");
        waf = SFSkillConstants.aqr("s_Club And Mace Skills");
        wag = SFSkillConstants.aqr("s_Greataxe Skills");
        wah = SFSkillConstants.aqr("s_Greatclub Skills");
        wai = SFSkillConstants.aqr("s_Greatsword Skills");
        waj = SFSkillConstants.aqr("s_Knife Skills");
        wak = SFSkillConstants.aqr("s_Polearm Skills");
        wal = SFSkillConstants.aqr("s_Siege Weapon Skills");
        wam = SFSkillConstants.aqr("s_Sithra Skills");
        wan = SFSkillConstants.aqr("s_Melee General Skills");
        wao = SFSkillConstants.aqr("s_Melee Powers");
        wap = SFSkillConstants.aqr("s_Melee Skills");
        waq = SFSkillConstants.aqr("s_Natural Attacks");
        war = SFSkillConstants.aqr("s_Natural Melee");
        was = SFSkillConstants.aqr("s_Natural Ranged");
        wat = SFSkillConstants.aqr("s_Natural Ranged Ammo");
        wau = SFSkillConstants.aqr("s_Natural Ranged Noammo");
        wav = SFSkillConstants.aqr("s_Ranged Skills");
        waw = SFSkillConstants.aqr("s_Sword Skills");
        wax = SFSkillConstants.aqr("s_Thrown Weapons");
        way = SFSkillConstants.aqr("s_Weapon Skills");
        waz = SFSkillConstants.aqr("s_Magic Schools_Skills");
        wba = SFSkillConstants.aqr("s_Air Magic");
        wbb = SFSkillConstants.aqr("s_Arcane Magic");
        wbc = SFSkillConstants.aqr("s_Divine Magic");
        wbd = SFSkillConstants.aqr("s_Earth Magic");
        wbe = SFSkillConstants.aqr("s_Fire Magic");
        wbf = SFSkillConstants.aqr("s_Greater Magic");
        wbg = SFSkillConstants.aqr("s_Lesser Magic");
        wbh = SFSkillConstants.aqr("s_Necromancy");
        wbi = SFSkillConstants.aqr("s_Ritual Magic");
        wbj = SFSkillConstants.aqr("s_Spell Chanting");
        wbk = SFSkillConstants.aqr("s_Water Magic");
        wbl = SFSkillConstants.aqr("s_Wild Magic");
        wbm = SFSkillConstants.aqr("s_Witchcraft");
        wbn = SFSkillConstants.aqr("s_Lesser Magic_Spells");
        wbo = SFSkillConstants.aqr("s_Greater Magic_Spells");
        wbp = SFSkillConstants.aqr("s_Spell Chanting_Spells");
        wbq = SFSkillConstants.aqr("s_Witchcraft_Spells");
        wbr = SFSkillConstants.aqr("s_Necromancy_Spells");
        wbs = SFSkillConstants.aqr("s_Arcane Magic_Spells");
        wbt = SFSkillConstants.aqr("s_Earth Magic_Spells");
        wbu = SFSkillConstants.aqr("s_Fire Magic_Spells");
        wbv = SFSkillConstants.aqr("s_Air Magic_Spells");
        wbw = SFSkillConstants.aqr("s_Water Magic_Spells");
        wbx = SFSkillConstants.aqr("s_durable spells_lesser magic");
        wby = SFSkillConstants.aqr("s_intensify_lesser magic");
        wbz = SFSkillConstants.aqr("s_mana efficiency_lesser magic");
        wca = SFSkillConstants.aqr("s_quicken spells_lesser magic");
        wcb = SFSkillConstants.aqr("s_Constitution");
        wcc = SFSkillConstants.aqr("s_Defense");
        wcd = SFSkillConstants.aqr("s_Fortitude");
        wce = SFSkillConstants.aqr("s_Reflex");
        wcf = SFSkillConstants.aqr("s_Willpower");
        wcg = SFSkillConstants.aqr("s_Alchemy");
        wch = SFSkillConstants.aqr("s_Alchemy Mastery");
        wci = SFSkillConstants.aqr("s_Staff Crafting");
        wcj = SFSkillConstants.aqr("s_Scribing");
        wck = SFSkillConstants.aqr("s_Artillery Construction");
        wcl = SFSkillConstants.aqr("s_Bowyer");
        wcm = SFSkillConstants.aqr("s_Bowyer Mastery");
        wcn = SFSkillConstants.aqr("s_Construction");
        wco = SFSkillConstants.aqr("s_Cooking");
        wcp = SFSkillConstants.aqr("s_Cooking Mastery");
        wcq = SFSkillConstants.aqr("s_Jewelsmithing");
        wcr = SFSkillConstants.aqr("s_Smelting");
        wcs = SFSkillConstants.aqr("s_Tailoring");
        wct = SFSkillConstants.aqr("s_Tanning");
        wcu = SFSkillConstants.aqr("s_Weaving");
        wcv = SFSkillConstants.aqr("s_Woodcutting");
        wcw = SFSkillConstants.aqr("s_Warhulk construction");
        wcx = SFSkillConstants.aqr("s_Shipbuilding");
        wcy = SFSkillConstants.aqr("s_Shipbuilding Mastery");
        wcz = SFSkillConstants.aqr("s_Engineering");
        wda = SFSkillConstants.aqr("s_Engineering Mastery");
        wdb = SFSkillConstants.aqr("s_Combat Enhancements");
        wdc = SFSkillConstants.aqr("s_Crafting Skills");
        wdd = SFSkillConstants.aqr("s_Manufacturing Skills");
        wde = SFSkillConstants.aqr("s_General Skills");
        wdf = SFSkillConstants.aqr("s_Harvesting Skills");
        wdg = SFSkillConstants.aqr("s_Magic Skills");
        wdh = SFSkillConstants.aqr("s_Manipulate Skills");
        cigm = SFSkillConstants.aqr("s_Mastery");
        ckop = SFSkillConstants.aqr("s_Provoke");
        copv = kps.arm("s_Kick") > 0 ? kps.arm("s_Kick") : -1;
        copw = kps.arm("s_Polymorph") > 0 ? kps.arm("s_Polymorph") : -1;
        ckoq = SFSkillConstants.aqr("s_Unbroken Line");
        clzm = SFSkillConstants.aqr("s_Sanctuary");
        copx = SFSkillConstants.aqr("s_Sanctuary_2");
        copy = kps.arm("s_Healing Ward") > 0 ? kps.arm("s_Healing Ward") : -1;
        copz = kps.arm("s_Healing Ward_1") > 0 ? kps.arm("s_Healing Ward_1") : -1;
        clzn = SFSkillConstants.aqr("s_Mana Blast");
        clzo = SFSkillConstants.aqr("s_Bless Other");
        clzp = SFSkillConstants.aqr("s_Adept");
        clzq = SFSkillConstants.aqr("s_Healing Chant");
        clzr = SFSkillConstants.aqr("s_Sacrifice");
        clzs = SFSkillConstants.aqr("s_Red Harvest");
        coqa = SFSkillConstants.aqr("s_Enrage");
        clzt = SFSkillConstants.aqr("s_Volley");
        cign = SFSkillConstants.aqr("s_Rain of Arrows");
        cigo = SFSkillConstants.aqr("s_Rain of Arrows_1");
        wdi = SFSkillConstants.aqr("s_Other Skills");
        wdj = SFSkillConstants.aqr("s_Shield Skills");
        wdk = SFSkillConstants.aqr("s_Skills");
        wdl = SFSkillConstants.aqr("s_Spells");
        wdm = SFSkillConstants.aqr("s_Research Skills");
        wdn = SFSkillConstants.aqr("s_Schematics");
        wdo = SFSkillConstants.aqr("s_Research");
        wdp = SFSkillConstants.aqr("s_Enchantment");
        wdq = SFSkillConstants.aqr("s_Gem Enchanting");
        wdr = SFSkillConstants.aqr("s_Fishing");
        wds = SFSkillConstants.aqr("s_Herb Gathering");
        wdt = SFSkillConstants.aqr("s_Mixing");
        wdu = SFSkillConstants.aqr("s_Dye Crafting");
        wdv = SFSkillConstants.aqr("s_Dyeing");
        wdw = SFSkillConstants.aqr("s_Logging");
        wdx = SFSkillConstants.aqr("s_Digging");
        wdy = SFSkillConstants.aqr("s_Mining");
        wdz = SFSkillConstants.aqr("s_Parry");
        wea = SFSkillConstants.aqr("s_Repair");
        web = SFSkillConstants.aqr("s_Revive");
        wec = SFSkillConstants.aqr("s_Skinning");
        wed = SFSkillConstants.aqr("s_Taming");
        wee = SFSkillConstants.aqr("s_Teleport");
        wef = SFSkillConstants.aqr("s_Teleport Runebook");
        weg = SFSkillConstants.aqr("s_Teleport Anchor");
        weh = SFSkillConstants.aqr("s_Unspawn Object");
        wei = SFSkillConstants.aqr("s_Scan Resources");
        wej = SFSkillConstants.aqr("s_Scan Resources");
        wek = SFSkillConstants.aqr("s_Ping Waypoint");
        wel = SFSkillConstants.aqr("s_Ping Clan Waypoint 1");
        wem = SFSkillConstants.aqr("s_Ping Clan Waypoint 2");
        wen = SFSkillConstants.aqr("s_Ping Clan Waypoint 3");
        weo = SFSkillConstants.aqr("s_Ping Clan Waypoint 4");
        wep = SFSkillConstants.aqr("s_Ping Clan Waypoint 5");
        coqb = SFSkillConstants.aqr("s_Ping Commander Waypoint");
        weq = SFSkillConstants.aqr("s_Acrobatics");
        wer = SFSkillConstants.aqr("s_Alfar Cunning");
        wes = SFSkillConstants.aqr("s_Clever");
        wet = SFSkillConstants.aqr("s_Diving");
        weu = SFSkillConstants.aqr("s_Endurance");
        wev = SFSkillConstants.aqr("s_Esoteric");
        wew = SFSkillConstants.aqr("s_Fitness");
        wex = SFSkillConstants.aqr("s_Fleet");
        wey = SFSkillConstants.aqr("s_Focus");
        wez = SFSkillConstants.aqr("s_Ignore Pain");
        wfa = SFSkillConstants.aqr("s_Ingenious");
        wfb = SFSkillConstants.aqr("s_Mahirim Endurance");
        wfc = SFSkillConstants.aqr("s_Maintenance");
        wff = SFSkillConstants.aqr("s_Orkish Toughness");
        wfg = SFSkillConstants.aqr("s_Pack Mule");
        wfh = SFSkillConstants.aqr("s_Perseverance");
        wfi = SFSkillConstants.aqr("s_Reagent Conservation");
        wfj = SFSkillConstants.aqr("s_Rigor");
        wfk = SFSkillConstants.aqr("s_Sniper");
        wfl = SFSkillConstants.aqr("s_Spirited Archer");
        wfn = SFSkillConstants.aqr("s_Survivalist");
        wfo = SFSkillConstants.aqr("s_Tireless");
        wfp = SFSkillConstants.aqr("s_Toughness");
        wfq = SFSkillConstants.aqr("s_Trueforge Armor");
        wfr = SFSkillConstants.aqr("s_Trueforge Weapon");
        wfs = SFSkillConstants.aqr("s_Veteran Archer");
        wft = SFSkillConstants.aqr("s_Veteran Mage");
        wfu = SFSkillConstants.aqr("s_Alfar Resilience");
        wfv = SFSkillConstants.aqr("s_Bloodcraft");
        wfw = SFSkillConstants.aqr("s_Dwarven Durability");
        wfx = SFSkillConstants.aqr("s_Dwarven Steelmaster");
        wfy = SFSkillConstants.aqr("s_Dwarven Perseverance");
        wfz = SFSkillConstants.aqr("s_Mirdain Sight");
        wga = SFSkillConstants.aqr("s_Human Ingenuity");
        wgb = SFSkillConstants.aqr("s_Human Willpower");
        wgc = SFSkillConstants.aqr("s_Industry");
        wgd = SFSkillConstants.aqr("s_Mahirim Huntspeed");
        wge = SFSkillConstants.aqr("s_Mirdain Insight");
        wgf = SFSkillConstants.aqr("s_Orkish Brutality");
        wgg = SFSkillConstants.aqr("s_Human Longevity");
        wgh = SFSkillConstants.aqr("s_Mirdain Precision");
        wgi = SFSkillConstants.aqr("s_Mahirim Reflexes");
        wgj = SFSkillConstants.aqr("s_Alfar Intellect");
        wgk = SFSkillConstants.aqr("s_Orkish Capacity");
        wgl = SFSkillConstants.aqr("s_Archmage");
        wgm = SFSkillConstants.aqr("s_Rage");
        wgn = SFSkillConstants.aqr("s_Scout");
        wgo = SFSkillConstants.aqr("s_Spotter");
        wgp = SFSkillConstants.aqr("s_Shadecraft");
        wgq = SFSkillConstants.aqr("s_Armor Proficiency");
        wgr = SFSkillConstants.aqr("s_Armored Archery");
        wgs = SFSkillConstants.aqr("s_Armored Casting");
        wgt = SFSkillConstants.aqr("s_Environmental Damage");
        wgu = SFSkillConstants.aqr("s_Fire Shock Charge");
        wgv = SFSkillConstants.aqr("s_Armorsmithing");
        wgw = SFSkillConstants.aqr("s_Weaponsmithing");
        wgx = SFSkillConstants.aqr("s_Fire Cannon");
        wgy = SFSkillConstants.aqr("s_Fire Cannon_02");
        wgz = SFSkillConstants.aqr("s_Mount Attack");
        wha = SFSkillConstants.aqr("s_Mount Attacks");
        whb = SFSkillConstants.aqr("s_Test Crafting Skill");
        whc = SFSkillConstants.aqr("s_Blast");
        whd = SFSkillConstants.aqr("s_Launch");
        whe = SFSkillConstants.aqr("s_Burden");
        whf = SFSkillConstants.aqr("s_Come Hither");
        whg = SFSkillConstants.aqr("s_Begone");
        whh = SFSkillConstants.aqr("s_Stormblast");
        coqc = SFSkillConstants.aqr("s_Explosion");
        coqd = SFSkillConstants.aqr("s_Telekinesis");
        whi = SFSkillConstants.aqr("s_Wall of Force");
        whj = SFSkillConstants.aqr("s_Disabling Blow_Axe");
        whk = SFSkillConstants.aqr("s_Disabling Blow_Club");
        whl = SFSkillConstants.aqr("s_Disabling Blow_Greataxe");
        whm = SFSkillConstants.aqr("s_Disabling Blow_Greatclub");
        whn = SFSkillConstants.aqr("s_Disabling Blow_Greatsword");
        cigp = SFSkillConstants.aqr("s_Disabling Blow_Knives");
        who = SFSkillConstants.aqr("s_Disabling Blow_Polearm");
        whp = SFSkillConstants.aqr("s_Disabling Blow_Sithra");
        whq = SFSkillConstants.aqr("s_Disabling Blow_Sword");
        whr = SFSkillConstants.aqr("s_Disabling Shot");
        whs = SFSkillConstants.aqr("s_Disabling Bolt");
        wht = SFSkillConstants.aqr("s_Power Attack_Axe");
        whu = SFSkillConstants.aqr("s_Power Attack_Club");
        whv = SFSkillConstants.aqr("s_Power Attack_Greataxe");
        whw = SFSkillConstants.aqr("s_Power Attack_Greatclub");
        whx = SFSkillConstants.aqr("s_Power Attack_Greatsword");
        why = SFSkillConstants.aqr("s_Power Attack_Polearm");
        whz = SFSkillConstants.aqr("s_Power Attack_Sithra");
        wia = SFSkillConstants.aqr("s_Power Attack_Sword");
        wib = SFSkillConstants.aqr("s_Power Attack_Knife");
        wic = SFSkillConstants.aqr("s_Health to Mana");
        wid = SFSkillConstants.aqr("s_Mana to Stamina");
        wie = SFSkillConstants.aqr("s_Stamina to Health");
        wif = SFSkillConstants.aqr("s_Heal Mount");
        wig = SFSkillConstants.aqr("s_Pray");
        wih = SFSkillConstants.aqr("s_Fireball");
        wii = SFSkillConstants.aqr("s_Magma Storm");
        wij = SFSkillConstants.aqr("s_Lightning Strike");
        wik = SFSkillConstants.aqr("s_Inferno");
        wil = SFSkillConstants.aqr("s_Exploding Charge");
        wim = SFSkillConstants.aqr("s_Impulse");
        win = SFSkillConstants.aqr("s_Missile Fury");
        wio = SFSkillConstants.aqr("s_Shards");
        wip = SFSkillConstants.aqr("s_Eldritch Sphere");
        dho.iqr();
        dho.iqs();
    }

    public static int aqr(String string) {
        assert (string != null);
        int n = kps.arm(string);
        if (n <= 0) {
            return -1;
        }
        return n;
    }

    public static boolean bwm(int n) {
        if (kps.adz(n, wdl)) {
            return true;
        }
        return kps.adz(n, way);
    }

    public static boolean emv(int n) {
        if (n <= 0) {
            return false;
        }
        if (cign > 0 && n == cign) {
            return false;
        }
        if (wax > 0 && kps.adz(n, wax)) {
            return false;
        }
        if (vze > 0 && kps.adz(n, vze)) {
            return true;
        }
        return vzf > 0 && kps.adz(n, vzf);
    }

    public static boolean fdw(int n) {
        if (n <= 0) {
            return false;
        }
        if (wha > 0 && kps.adz(n, wha)) {
            return false;
        }
        if (wap > 0 && kps.adz(n, wap)) {
            return true;
        }
        return war > 0 && kps.adz(n, war);
    }

    public static boolean erc(int n) {
        if (n <= 0) {
            return false;
        }
        if (n == whj) {
            return true;
        }
        if (n == whk) {
            return true;
        }
        if (n == whq) {
            return true;
        }
        return n == whp;
    }

    public static boolean bwn(int n) {
        if (n == wht) {
            return true;
        }
        if (n == whu) {
            return true;
        }
        if (n == whv) {
            return true;
        }
        if (n == whw) {
            return true;
        }
        if (n == whx) {
            return true;
        }
        if (n == why) {
            return true;
        }
        if (n == whz) {
            return true;
        }
        if (n == wia) {
            return true;
        }
        return n == wib;
    }

    public static final String bwo(int n) {
        String string = kps.dww(n);
        if (string == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)("getPrettySkillName() Invalid skilltype provided: " + n));
            return "Unknown skill";
        }
        if (string.length() <= 2) {
            return string;
        }
        return string.substring(2, string.length());
    }

    public static final nlg bwp(int n) {
        String string = SFSkillConstants.bwo(n);
        return new nly(string);
    }

    public static cfn bwq(int n) {
        if (n <= 0) {
            return null;
        }
        return SFGamelogicInfo.dxc((int)n);
    }

    public static boolean bwr(int n) {
        if (kps.adz(n, way)) {
            return true;
        }
        return kps.adz(n, wdl);
    }

    public static boolean bws(int n) {
        if (kps.adz(n, way)) {
            return true;
        }
        return kps.adz(n, wdl);
    }

    public static boolean bwt(int n) {
        return kps.adz(n, way);
    }

    public static boolean fdx(int n) {
        int n2 = n;
        for (int i = 0; i < 2 && n2 > 0; ++i) {
            if (SFSkillConstants.bwu(n2)) {
                return n2 != whr && n2 != whs;
            }
            n2 = kps.dxi(n2);
        }
        return false;
    }

    public static boolean bwu(int n) {
        if (!kps.adz(n, way)) {
            return false;
        }
        if (n == whj) {
            return true;
        }
        if (n == whk) {
            return true;
        }
        if (n == whl) {
            return true;
        }
        if (n == whm) {
            return true;
        }
        if (n == whn) {
            return true;
        }
        if (n == cigp) {
            return true;
        }
        if (n == who) {
            return true;
        }
        if (n == whp) {
            return true;
        }
        if (n == whq) {
            return true;
        }
        if (n == whr) {
            return true;
        }
        return n == whs;
    }

    public static boolean bwv(int n) {
        return kps.adz(n, wbu) || kps.adz(n, wbw) || kps.adz(n, wbv) || kps.adz(n, wbt) || kps.adz(n, wbs) || kps.adz(n, wbr);
    }

    public static boolean bww(int n) {
        return n == wbg || n == wbx || n == wby || n == wbz || n == wca;
    }

    public static boolean bwx(int n) {
        return n == wga || n == wgg || n == wgb || n == wgh || n == wfz || n == wge || n == wfw || n == wfx || n == wfy || n == wgf || n == wff || n == wgk || n == wfb || n == wgd || n == wgi || n == wer || n == wgj || n == wfu;
    }

    public static boolean aed(int n, int n2) {
        if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uen)) {
            return n == wga || n == wgg || n == wgb;
        }
        if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uel)) {
            return n == wer || n == wgj || n == wfu;
        }
        if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uep)) {
            return n == wgh || n == wfz || n == wge;
        }
        if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.uem)) {
            return n == wfw || n == wfx || n == wfy;
        }
        if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ueq)) {
            return n == wgf || n == wff || n == wgk;
        }
        if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ueo)) {
            return n == wfb || n == wgd || n == wgi;
        }
        return false;
    }

    public static boolean bwy(int n) {
        return SFGamelogicInfo.sbz().adz(n, waz);
    }

    public static boolean fdy(int n) {
        return n > 0 && (n == wek || n == coqb || n == wel || n == wem || n == wen || n == weo || n == wep);
    }

    public static boolean bwz(int n) {
        if (kps.aak(n, vyi, false)) {
            return true;
        }
        if (kps.aak(n, vyo, false)) {
            return true;
        }
        if (n == vym) {
            return true;
        }
        if (n == wei) {
            return true;
        }
        return kps.adz(n, wdc);
    }

    public static boolean bxa(int n) {
        if (kps.adz(n, wha)) {
            return false;
        }
        return kps.adz(n, wap);
    }

    public static boolean bxb(int n) {
        if (kps.adz(n, wad)) {
            return true;
        }
        return kps.adz(n, wdl);
    }

    public static boolean bxc(int n) {
        if (kps.adz(n, wap)) {
            return true;
        }
        return kps.adz(n, wav);
    }

    public static boolean bxd(int n) {
        if (kps.adz(n, way)) {
            return true;
        }
        return kps.adz(n, wdl);
    }

    public static boolean bxe(int n) {
        if (kps.adz(n, wap)) {
            if (kps.adz(n, wan)) {
                return false;
            }
            if (kps.adz(n, wao)) {
                return false;
            }
            if (kps.adz(n, wha)) {
                return false;
            }
            return !kps.adz(n, wal);
        }
        return false;
    }

    public static boolean bxf(int n) {
        if (SFSkillConstants.bwz(n)) {
            return kps.adz(n, wdc);
        }
        return n != wei;
    }

    public static boolean bxg(int n) {
        return !kps.adz(n, wao);
    }

    public static boolean bxh(int n) {
        return false;
    }

    public static final boolean aaa(boolean[] blArray, int n) {
        switch (n) {
            case 0: {
                return !blArray[1];
            }
            case 1: {
                return !blArray[0];
            }
            case 2: {
                return !blArray[3];
            }
            case 3: {
                return !blArray[2];
            }
        }
        return false;
    }

    public static int aqs(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)"getDirectionType() DirectionName is null.");
            return -1;
        }
        for (int i = 0; i < wjb.length; ++i) {
            if (!wjb[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        nhv.aav((int)5, (String)"SFSkillConstants", (String)("getDirectionType() DirectionName '" + string + "' is invalid."));
        return -1;
    }

    public static String bfo(int n) {
        if (n < 0 || n >= wjb.length) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)("getDirectionName() DirectionType is invalid: " + n));
            return null;
        }
        return wjb[n];
    }

    public static int aqt(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < wka.length; ++i) {
            if (!wka[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String bxi(int n) {
        if (n <= 0) {
            return null;
        }
        if (n <= 0 || n >= wka.length) {
            return null;
        }
        return wka[n];
    }

    private void ipd() {
        this.aaa(1, "Average Strength", 20.0f);
    }

    private void aaa(int n, String string, float f) {
        dhh dhh2 = new dhh(this, n, string, f);
        wkd.put(n, dhh2);
        wkd.put(string, dhh2);
    }

    public static int aqu(String string) {
        if (string == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)"getGlobalConstantType() ConstantName is null.");
            return -1;
        }
        dhh dhh2 = (dhh)wkd.get(string);
        if (dhh2 == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)("getGlobalConstantType() GlobalConstant '" + string + "' was not found."));
            return -1;
        }
        return dhh2.wrd;
    }

    public static String bxj(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)"getGlobalConstantName() ConstantType is invalid.");
            return null;
        }
        dhh dhh2 = (dhh)wkd.get(n);
        if (dhh2 == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)("getGlobalConstantName() GlobalConstant " + n + " was not found."));
            return null;
        }
        return dhh2.wre;
    }

    public static float bxk(int n) {
        if (n <= 0) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)"getGlobalConstantValue() ConstantType is invalid.");
            return 0.0f;
        }
        dhh dhh2 = (dhh)wkd.get(n);
        if (dhh2 == null) {
            nhv.aav((int)5, (String)"SFSkillConstants", (String)("getGlobalConstantValue() GlobalConstant " + n + " was not found."));
            return 0.0f;
        }
        return dhh2.wrf;
    }

    public static boolean aqv(String string) {
        if (string == null) {
            return false;
        }
        int n = wmn.length;
        for (int i = 0; i < n; ++i) {
            if (!wmn[i].equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    public static int aqw(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < wmr.length; ++i) {
            if (!wmr[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public static String bxl(int n) {
        if (n < 0 || n >= wmr.length) {
            return null;
        }
        return wmr[n];
    }

    private static boolean ehn(int n) {
        return n == SFResourceConstants.cebr || n == SFResourceConstants.cebs || n == SFResourceConstants.cebt || n == SFResourceConstants.cebu || n == SFResourceConstants.cebv || n == SFResourceConstants.cebw;
    }

    public static final float bxm(int n) {
        if (n == SFResourceConstants.uxg || SFSkillConstants.ehn(n)) {
            return 3.5f * 1.15f;
        }
        return 2.5f * 1.15f;
    }

    public static final float bxn(int n) {
        if (n == SFResourceConstants.uxg || SFSkillConstants.ehn(n)) {
            return 8.7f * 1.15f;
        }
        return 7.7f * 1.15f;
    }

    public static final float ipe() {
        return 9.57f * 1.15f;
    }

    public static final float bxo(int n) {
        if (n == SFResourceConstants.uxg || SFSkillConstants.ehn(n)) {
            return 3.5f * 1.15f;
        }
        return 3.0f * 1.15f;
    }

    public static boolean bxp(int n) {
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.utr)) {
            return false;
        }
        return !SFGamelogicInfo.sby().adz(n, SFResourceConstants.uua);
    }

    private SFSkillConstants() {
    }

    public static SFSkillConstants ipf() {
        return wqm;
    }

    public void initialize() {
        this.exq();
        this.ipd();
        cur.hfi().initialize();
        SFSkillFunctionConstants.iqg().initialize();
    }

    public static boolean aaa(SFXPGainCategories sFXPGainCategories, float f) {
        if (sFXPGainCategories == null || f < 0.0f) {
            nhv.aav((int)5, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Invalid Parameters Received!!!... Category = " + String.valueOf(sFXPGainCategories) + ", Value = " + f));
            assert (false);
            return false;
        }
        switch (dhg.wqo[sFXPGainCategories.ordinal()]) {
            case 1: {
                if ((double)f <= 0.0) {
                    nhv.aav((int)4, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + " but Value is <= 0 :" + f));
                    assert (false);
                    return false;
                }
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnn + ", Is Now " + f));
                wnn = f;
                return true;
            }
            case 2: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wno + ", Is Now " + f));
                wno = f;
                return true;
            }
            case 3: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnp + ", Is Now " + f));
                wnp = f;
                return true;
            }
            case 4: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnq + ", Is Now " + f));
                wnq = f;
                return true;
            }
            case 5: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnr + ", Is Now " + f));
                wnr = f;
                return true;
            }
            case 6: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wns + ", Is Now " + f));
                wns = f;
                return true;
            }
            case 7: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnt + ", Is Now " + f));
                wnt = f;
                return true;
            }
            case 8: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnu + ", Is Now " + f));
                wnu = f;
                return true;
            }
            case 9: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnv + ", Is Now " + f));
                wnv = f;
                return true;
            }
            case 10: {
                nhv.aav((int)2, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Setting XP-Gain Modifier '" + String.valueOf(sFXPGainCategories) + "'... Was " + wnw + ", Is Now " + f));
                wnw = f;
                return true;
            }
        }
        nhv.aav((int)5, (String)SFSkillConstants.class.getSimpleName(), (String)("setXPGainModifier() : Unrecognised XP-Gain Category Encountered!!!... Category = " + String.valueOf(sFXPGainCategories)));
        assert (false);
        return false;
    }

    public static float aaa(SFXPGainCategories sFXPGainCategories) {
        if (sFXPGainCategories == null) {
            nhv.aav((int)4, (String)SFSkillConstants.class.getSimpleName(), (String)("getXPGainModifier() : Invalid Parameter Received!!!... Category = " + String.valueOf(sFXPGainCategories)));
            return 0.0f;
        }
        switch (dhg.wqo[sFXPGainCategories.ordinal()]) {
            case 1: {
                return wnn;
            }
            case 2: {
                return wno;
            }
            case 3: {
                return wnp;
            }
            case 4: {
                return wnq;
            }
            case 5: {
                return wnr;
            }
            case 6: {
                return wns;
            }
            case 7: {
                return wnt;
            }
            case 8: {
                return wnu;
            }
            case 9: {
                return wnv;
            }
            case 10: {
                return wnw;
            }
        }
        nhv.aav((int)4, (String)SFSkillConstants.class.getSimpleName(), (String)("getXPGainModifier() : Unrecognised XP-Gain Category Encountered!!!... Category = " + String.valueOf(sFXPGainCategories)));
        return 0.0f;
    }

    public static boolean bxq(int n) {
        if (n == whd) {
            return false;
        }
        if (n == whf) {
            return false;
        }
        if (n == whg) {
            return false;
        }
        if (n == whh) {
            return false;
        }
        return n != whi;
    }

    public static boolean bxr(int n) {
        if (SFGamelogicInfo.sbz().adz(n, vzh)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, vzj)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, vzn)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, vzp)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, vzr)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, vzt)) {
            return true;
        }
        if (SFGamelogicInfo.sbz().adz(n, vzx)) {
            return true;
        }
        return SFGamelogicInfo.sbz().adz(n, wab);
    }

    public static boolean bxs(int n) {
        return SFGamelogicInfo.sbz().adz(n, wad);
    }

    public static boolean fdz(int n) {
        return n == whg || n == whh || n == whf || n == wim || n == coqc || n == whd || n == coqd;
    }

    public static float aky(float f) {
        if (f < 20.0f) {
            return 20.0f;
        }
        if (f < 40.0f) {
            return 40.0f;
        }
        if (f < 60.0f) {
            return 60.0f;
        }
        if (f < 80.0f) {
            return 80.0f;
        }
        return 100.0f;
    }

    public static float akz(float f) {
        if (f < 20.0f) {
            return 0.0f;
        }
        if (f < 40.0f) {
            return 20.0f;
        }
        if (f < 60.0f) {
            return 40.0f;
        }
        if (f < 80.0f) {
            return 60.0f;
        }
        if (f < 100.0f) {
            return 80.0f;
        }
        return 100.0f;
    }

    public static int aad(float f, boolean bl) {
        int n = (int)f;
        if (bl) {
            n += 100;
        }
        double d = (double)n / 25.0;
        return (int)d + 1;
    }

    public static float bxt(int n) {
        float f = n * 25 - 25;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return f;
    }

    public static float bxu(int n) {
        switch (n) {
            case 5: {
                return 100.0f;
            }
            case 4: {
                return 80.0f;
            }
            case 3: {
                return 60.0f;
            }
            case 2: {
                return 40.0f;
            }
            case 1: {
                return 20.0f;
            }
        }
        return 1.0f;
    }

    public static float aas(float f, float f2) {
        return f / f2;
    }

    public static float aat(float f, float f2) {
        float f3 = SFSkillConstants.aas(f, f2);
        return f3 / f;
    }

    public static float aee(int n, int n2) {
        float f = 0.0f;
        for (int i = 0; i < n; ++i) {
            f *= 2.0f;
            f = Math.max(1.0f, Math.min((float)n2, f));
        }
        return f;
    }

    public static boolean eqv(int n) {
        return SFSkillConstants.eqw(n);
    }

    public static boolean eqw(int n) {
        if (n <= 0) {
            return false;
        }
        int[] nArray = ckly;
        if (nArray == null) {
            nArray = SFSkillConstants.vzx();
            if (nArray == null) {
                return false;
            }
            ckly = nArray;
        }
        for (int n2 : nArray) {
            if (n != n2) continue;
            return true;
        }
        return false;
    }

    private static int[] vzx() {
        int[] nArray = new int[]{wgv, wgw, wcl, wci, wcs, wcq, wfv, wgp};
        int[] nArray2 = new int[nArray.length * 2];
        int n = 0;
        for (int n2 : nArray) {
            if (n2 <= 0) {
                return null;
            }
            nArray2[n++] = n2;
            int n3 = dhc.bwg(n2);
            if (n3 <= 0) continue;
            nArray2[n++] = n3;
        }
        return Arrays.copyOf(nArray2, n);
    }

    public static boolean bxv(int n) {
        return !SFSkillConstants.eqw(n);
    }

    static {
        wiq = 75;
        wir = 200;
        wis = 3600.0;
        coqe = 43200.0;
        wjb = new String[]{"Forward", "Backward", "Left", "Right", "Up", "Down"};
        wka = new String[]{"Undefined property", "Base Attribute Type", "Blocking Timer Base", "Delay Timer Base", "Duration Base", "Duration Skill Modifier", "Duration Timer Base", "Failure Modifier", "Magnitude Base", "Magnitude Modifier", "Mana Cost Multiplier", "Proficiency Base", "Range Base", "Stamina Multiplier", "Critical Modifier", "Magnitude Multiplier", "Magnitude Skill Modifier", "Threat Modifier", "Range Multiplier", "Skill Check Base", "Skill Check Attribute Modifier", "Skill Check Modifier", "Force Modifier", "Skill Timer General", "Casting Time"};
        wkb = new dhr();
        wkd = ner.rzk();
        wmn = new String[]{"Undefind SkillClassName", wke, wkf, wkg, wkh, wki, wkj, wkk, wkl, wkm, wkn, wko, wkp, wkq, wkr, wks, wkt, wku, wkv, wkw, wkx, wky, wkz, wla, wlb, wlc, wld, wle, wlf, wlg, wlh, wli, wlj, wlk, wll, wlm, wln, wlo, wlp, wlq, wlr, wls, wlt, wlu, cigq, cigr, ckor, ckos, wlv, wlw, clzu, wlx, wly, wlz, wma, wmb, wmc, wmd, wme, wmf, wmg, wmh, wmi, wmj, wmk, wml, wmm};
        wmr = new String[]{"Undefined Force", "Force None", "Force Explosion", "Force Impact"};
        wnn = 1.0f;
        wno = 1.0f;
        wnp = 1.0f;
        wnq = 1.0f;
        wnr = 1.0f;
        wns = 1.0f;
        wnt = 1.0f;
        wnu = 1.0f;
        wnv = 1.0f;
        wnw = 1.0f;
        wnx = 1.0f;
        ResourceTree = SFGamelogicInfo.sby();
        kps = SFGamelogicInfo.sbz();
        wqm = new SFSkillConstants();
        ckly = null;
    }
}

