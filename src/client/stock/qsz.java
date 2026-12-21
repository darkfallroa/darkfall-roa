// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class qsz {
    public static final int chvp = 0;
    public static final int chvq = 1;
    public static final int chvr = 2;
    public static final int chvs = 3;
    public static final int chvt = 4;
    public static final int chvu = 5;
    public static final int chvv = 6;
    public static final int chvw = 7;
    public static final int chvx = 7;
    public static final String cogg = "se_wglow_berserker_power_";
    public static final String cogh = "se_wglow_berserker_whirlwind_";
    public static final String cogi = "se_wglow_berserker_enrage_";
    public static final String cogj = "se_pe_mastery_berserker_lifesteal";
    public static final int chvy = 50;
    public static final int chvz = 1;
    public static final float clxa = 7.32f;
    public static final int chwa = 10;
    public static final int chwb = 5;
    private static final String[] cogk = new String[]{"", "I", "II", "III", "IV"};
    public static final int cogl = 5;
    public static final int cogm = 4;
    public static final int cogn = 0;
    public static final float chwc = 10.0f;
    public static final int chwd = 3;
    public static final int chwe = 10;
    public static final int chwf = 20;
    public static final int chwg = 30;
    public static final int chwh = 40;
    public static final int chwi = 50;
    public static final int[] chwj = new int[]{15, 20, 25, 35, 45, 50};
    public static final int chwk = 5;
    public static final int chwl = 4;
    public static final int[] chwm = new int[]{10, 20, 30, 40, 50};
    private static final int[][] chwn = new int[][]{{12, 15, 18}, {21, 24, 27}, {33, 36, 39}, {42, 45, 48}, new int[0]};
    private static final int[] chxr = new int[]{1, 4, 6, 8, 10};
    private static final int[][] chxs = new int[][]{{11, 21, 31, 41}, {14, 24, 34, 44}, {16, 26, 36, 46}, {18, 28, 38, 48}, {20, 30, 40, 50}};
    public static final float chwq = 2.4f;
    public static final float cknf = 7.5f;
    public static final float chwr = 0.1875f;
    public static final float ckng = 6.0f;
    public static final float cknh = 3.0f;
    public static final float ckni = 4.0f;
    public static final float cknj = 0.1f;
    public static final float cogo = 0.68f;
    public static final float cogp = 0.5f;
    public static final float cogq = 1.75f;
    public static final float[] cknk = new float[]{20.0f, 18.0f, 16.0f, 14.0f, 12.0f};
    public static final float cknl = 0.7854f;
    public static final long cknm = 4000L;
    public static final String cknn = "se_pe_mastery_ward_ready";
    public static final String cogr = "se_pe_mastery_aegis_";
    public static final String cogs = "se_pe_mastery_aegis_catch_";
    public static final String ckno = "se_pe_mastery_aegis_catch";
    private static HashSet cknp = null;
    public static final String cknq = "se_em_meteor_strike_explosion_1";
    public static final float[] cknr = new float[]{30.0f, 37.5f, 45.0f, 52.5f, 60.0f};
    public static final float cogt = 8.0f;
    public static String ckns = "se_pe_mastery_shield_slam";
    public static float cknt = 1.8f;
    public static float cknu = 4.0f;
    public static final String cknv = "Shield Slam";
    public static final String cknw = "r_Mastery Training Dummy";
    public static final String clxb = "r_Mastery Healing Dummy";
    public static final String clxc = "r_Mastery Ally Dummy";
    public static final float clxd = 0.4f;
    public static final float cknx = 8.0f;
    public static final float ckny = 60.0f;
    public static final float chxd = 10.0f;
    public static final float cknz = 0.7854f;
    public static final float chxe = 15.0f;
    public static final String ckoa = "se_pe_mastery_taunt_mark";
    public static final float chxg = 4.0f;
    public static final int[] chxt = new int[]{1, 2, 3, 4, 5};
    public static final int chzo = 10;
    public static final int ciea = 1;
    public static final float[] cifg = new float[]{0.012f, 0.015f, 0.018f, 0.021f, 0.024f};
    public static final float chxk = 1.0f;
    public static final float chxj = 10.0f;
    public static final float cifh = 4.0f;
    public static final float cifi = 20.0f;
    public static final float chxn = 0.02f;
    public static final float[] chxo = new float[]{0.16f, 0.2f, 0.22f, 0.26f, 0.3f};
    public static final float chxp = 6.0f;
    public static String cogu = "Momentum";
    public static final int cifj = 10;
    public static final float ciii = 0.06f;
    public static final float ciiy = 30.0f;
    public static final float cijv = 120.0f;
    public static final int[] cijy = new int[]{1, 2, 3, 4, 5};
    public static final float[] cimg = new float[]{2.0f, 2.25f, 2.5f, 2.75f, 3.0f};
    public static final float[] cimh = new float[]{180.0f, 170.0f, 160.0f, 145.0f, 135.0f};
    public static final float chxu = 0.002f;
    public static final float chxv = 0.1f;
    public static float chxw = 0.002f;
    public static float chxx = 0.1f;
    public static final float chxy = 0.002f;
    public static final float chxz = 0.1f;
    public static final float clxe = 0.005f;
    public static final float clxf = 0.25f;
    public static final float cogv = 0.002f;
    public static final float cogw = 0.1f;
    public static final String cogx = "Berserker Fury";
    public static final float cogy = 3600.0f;
    public static final float chya = 0.02f;
    public static float chzi = 0.8f;
    public static float chzj = 3.0f;
    public static String chzk = "Sighted";
    public static String chzl = "Second Nature";
    public static String chzm = "se_pe_mastery_haste_gain";
    public static String chzn = "se_pe_mastery_haste_swirl";
    public static float cimr = 0.5f;
    public static String cimx = "se_pe_mastery_phantom_hit";
    public static float chzp = 10.0f;
    public static float[] chzq = new float[]{10.0f, 12.0f, 15.0f, 17.0f, 20.0f};
    public static float[] chzr = new float[]{180.0f, 170.0f, 160.0f, 145.0f, 135.0f};
    public static final float cogz = 1.0f;
    public static final float coha = 0.3f;
    public static final int cohb = 2;
    public static final float[] cohc = new float[]{0.4f, 0.45f, 0.5f, 0.55f, 0.6f};
    public static final String cohd = "Health Bonus";
    public static final float cohe = 0.5f;
    public static final float cohf = 0.5f;
    public static final float cohg = 0.5f;
    public static final int cohh = 0;
    public static final float[] cohi = new float[]{0.2f, 0.22f, 0.25f, 0.27f, 0.3f};
    public static final float[] cohj = new float[]{0.08f, 0.1f, 0.12f, 0.14f, 0.16f};
    public static final float cohk = 0.01f;
    public static final int cohl = 3;
    public static final float cohm = 0.08f;
    public static final float cohn = 5.0f;
    public static final int[] coho = new int[]{2, 3, 4, 5, 6};
    public static final int cohp = 1;
    public static final float cohq = 0.2f;
    public static final float cohr = 0.8f;
    public static final float cohs = 0.3f;
    public static final float[] coht = new float[]{0.0f, 0.04f, 0.08f, 0.12f, 0.15f};
    public static final float cohu = 1.0f;
    public static final float[] cohv = new float[]{10.0f, 12.0f, 15.0f, 17.0f, 20.0f};
    public static final float[] cohw = new float[]{180.0f, 170.0f, 160.0f, 145.0f, 135.0f};
    public static final String[] cohx = new String[]{"se_pe_mastery_berserker_fury_1", "se_pe_mastery_berserker_fury_2", "se_pe_mastery_berserker_fury_3", "se_pe_mastery_berserker_fury_4"};
    public static final float[] cohy = new float[]{0.8f, 0.6f, 0.4f, 0.2f};
    public static final float cohz = 0.03f;
    public static final long coia = 4000L;
    public static final float clxg = 20.0f;
    public static final float clxh = 2.0f;
    public static final float clxi = 10.0f;
    public static final float clxj = 70.0f;
    public static final String clxk = "Sanctuary";
    public static final String clxl = "se_pe_mastery_sanctuary_absorb";
    public static final String clxm = "se_pe_mastery_sanctuary_dome";
    public static final String coib = "se_pe_mastery_sanctuary_zone";
    public static final String coic = "se_pe_mastery_sanctuary_ripple";
    public static final String clxn = "se_pe_mastery_sanctuary_heal_loop";
    public static final String clxo = "se_pe_mastery_shelter";
    public static final float clxp = 1.28f;
    public static final float clxq = 0.5f;
    public static final float clxr = 2.5f;
    public static final String clxs = "PvP Combat";
    public static final String[][] clxt = new String[][]{{"Bleeding Damage", "Blindness", "Health Degeneration"}, {"Fire Damage", "Cold Damage", "Acid Damage"}, {"Strength Penalty", "Quickness Penalty", "Fire Protection Penalty"}, {"Slow Movement", "Paralysis", "Mana Penalty"}};
    public static final float clxu = 900.0f;
    public static final String[] clxv = new String[]{"Mana Bonus", "Stamina Bonus", "Sheltered"};
    public static final float[] clxw = new float[]{0.4f, 0.55f, 0.7f, 0.85f, 1.0f};
    public static final int clxx = 0;
    public static final int clxy = 2;
    public static final float[] clxz = new float[]{0.25f, 0.44f, 0.62f, 0.81f, 1.0f};
    public static final String clya = "Health Bonus";
    public static final int clyb = 3;
    public static final float[] clyc = new float[]{1.0f, 1.25f, 1.5f, 1.75f, 2.0f};
    public static final float clyd = 1.0f;
    public static final float coid = 9.0f;
    public static final float coie = 10.0f;
    public static final float coif = 2.0f;
    public static final int coig = 5;
    public static final float coih = 0.5f;
    public static final float coii = 20.0f;
    public static final float coij = 7.5f;
    public static final float coik = 1.25f;
    public static final String coil = "se_pe_mastery_healing_ward";
    public static final String coim = "se_pe_mastery_healing_ward_stars";
    public static final String coin = "se_pe_mastery_healing_ward_glow";
    public static final String coio = "se_pe_mastery_healing_ward_pulse";
    public static final String coip = "se_sc_hymnskill_mesh_impact";
    public static final int clye = 1;
    public static final String[] clyf = new String[]{"Infliction", "Physical Attack", "Malediction", "Mental Status Attack"};
    public static final int[] clyg = new int[]{2, 3, 3, 4, 4};
    public static final int[] clyh = new int[]{1, 1, 2, 2, 3};
    public static final String[] clyi = new String[]{"Parry Disabled", "Transformation", "Visibility", "Suppress Magic"};
    private static int[] clyj = null;
    private static int clyk = Integer.MIN_VALUE;
    public static final boolean clyl = true;
    public static final float clym = 1.0f;
    public static final float clyn = 30.0f;
    public static final float clyo = 2.0f;
    public static final float clyp = 0.5f;
    private static final String[][] coiq = new String[8][];
    private static final int[][] coir = new int[8][];
    private static final float[][] cois = new float[8][];
    public static final float coit = 3.0f;
    public static float chyb;
    public static float ciac;
    public static float ciad;
    public static float ciae;
    public static float ciaf;
    public static float ciag;
    public static boolean ciam;
    public static boolean cian;
    public static String ciao;
    public static int ciap;
    public static int ciaq;
    public static final int[] coiu;
    public static float ciar;
    public static float cias;
    public static final float ciau = 3.0f;
    public static final float ciav = 15.0f;
    public static final float coiv = 1.0f;
    public static final float[] coiw;
    public static final float[] cibb;
    public static int cibc;
    public static final float[] cibf;
    public static float cibg;
    public static float cibh;
    public static int cibi;
    public static String cibj;
    public static String cibk;
    public static String cibl;
    public static String cibm;
    public static String cibn;
    public static float cibo;
    public static float cibp;
    public static final float cibq = 20.0f;
    public static final float cjve = 10.0f;
    public static final float cibr = 180.0f;
    public static final float[] coix;
    public static final float[] coiy;
    public static final float[] coiz;
    public static final float[] coja;
    public static final float[] cojb;
    public static final float[] cojc;
    public static final int cibt = 3600;
    public static final int cojd = 2;
    public static final int cjvf = 5;
    public static final long cibv = 2500L;
    public static final int coje = 0;
    public static final float cibw = 20.0f;
    private static final String[] cibx;
    private static final int[] ciby;
    private static int[] cibz;
    public static final int cojf = 6;
    public static final int cojg = 4;
    public static final int cojh = 5;
    public static final int coji = 4;
    public static final int cojj = -1;
    public static final int cojk = -1;
    public static final char cojl = '-';
    public static final char cojm = '|';
    private static final int[] cica;
    private static final int[] cicb;
    private static final String[] cicc;
    private static final String[] cicd;
    private static final int[] cice;
    private static final int[] cicf;

    public static String fao(int n) {
        return n > 0 && n < cogk.length ? cogk[n] : String.valueOf(n);
    }

    public static int eku(int n) {
        return Math.max(0, n / 3);
    }

    public static boolean clo(String string) {
        return string != null && string.startsWith(ckno);
    }

    public static boolean clp(String string) {
        if (string == null) {
            return false;
        }
        return string.equals(cknn) || string.startsWith(cogr) && !qsz.clo(string);
    }

    public static String cgb(String string) {
        if (string == null || string.length() == 0) {
            return null;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (string.endsWith("_missile01")) {
            arrayList.add(string.substring(0, string.length() - 10) + "_impact01");
        }
        if (string.endsWith("_missile")) {
            arrayList.add(string.substring(0, string.length() - 8) + "_impact");
        }
        if (string.endsWith("_01")) {
            arrayList.add(string.substring(0, string.length() - 3) + "_impact");
        }
        arrayList.add(string + "_impact");
        if (string.endsWith("_missile01")) {
            arrayList.add(string.substring(0, string.length() - 10));
        }
        if (string.endsWith("_missile")) {
            arrayList.add(string.substring(0, string.length() - 8));
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            String string2 = (String)arrayList.get(i);
            if (string2.equals(string) || !qsz.cgc(string2)) continue;
            return string2;
        }
        return null;
    }

    private static boolean cgc(String string) {
        if (string == null || string.length() == 0) {
            return false;
        }
        Map map2 = SFGamelogicInfo.scb();
        if (map2 == null) {
            return false;
        }
        Object v = map2.get(string.toLowerCase());
        return v instanceof Integer && (Integer)v > 0;
    }

    public static boolean cgd(String string) {
        int n;
        Object object;
        if (string == null) {
            return false;
        }
        if (cknp == null) {
            object = new HashSet();
            Map map2 = SFGamelogicInfo.sci();
            if (map2 != null) {
                for (Object v : map2.values()) {
                    String string2;
                    int n2;
                    if (!(v instanceof cku) || (n2 = ((cku)v).ghq()) <= 0 || (string2 = qsz.cgb(SFSpecialEffectConstants.cch(n2))) == null) continue;
                    ((HashSet)object).add(string2);
                }
            }
            cknp = object;
        }
        if ((n = ((String)(object = rcr.cgs(string))).length()) > 2 && ((String)object).charAt(n - 2) == '_' && ((String)object).charAt(n - 1) >= '2' && ((String)object).charAt(n - 1) <= '5') {
            object = ((String)object).substring(0, n - 2);
        }
        return cknp.contains(object);
    }

    public static float eng(int n) {
        return 4.0f;
    }

    public static int enh(int n) {
        return chxt[qsz.abl(2, 0, n)];
    }

    public static float epl(int n) {
        return cifg[qsz.abl(2, 1, n)];
    }

    public static int epm(int n) {
        return cijy[qsz.abl(2, 3, n)];
    }

    public static float epn(int n) {
        return cimg[qsz.abl(2, 4, n)];
    }

    public static float vji() {
        return 1.0f - 1.0f / (1.0f + chzi);
    }

    public static float eky(int n) {
        return chzq[qsz.abl(7, 4, n)];
    }

    public static float alh(int n, int n2) {
        int n3 = qsz.any(n, n2);
        if (n == 2) {
            return cimh[n3];
        }
        if (n == 7) {
            return chzr[n3];
        }
        if (n == 3) {
            return coiz[n3];
        }
        if (n == 5) {
            return cojc[n3];
        }
        if (n == 1) {
            return cohw[n3];
        }
        return 180.0f;
    }

    public static float bfq(float f) {
        float f2 = 1.0f - Math.max(0.0f, Math.min(1.0f, f));
        return (float)Math.pow(f2, 1.0);
    }

    public static float fap(int n) {
        return cohj[qsz.abl(1, 0, n)];
    }

    public static float faq(int n) {
        return cohc[qsz.abl(1, 2, n)];
    }

    public static float far(int n) {
        return cohi[qsz.abl(1, 0, n)];
    }

    public static int fas(int n) {
        return coho[qsz.abl(1, 3, n)];
    }

    public static float aaf(float f, int n) {
        return qsz.aag(f, qsz.abl(1, 1, n));
    }

    public static float aag(float f, int n) {
        float f2 = coht[Math.max(0, Math.min(coht.length - 1, n))];
        if (f >= 0.8f) {
            return 0.2f;
        }
        if (f <= 0.3f) {
            return f2;
        }
        float f3 = (f - 0.3f) / 0.5f;
        return f2 + (0.2f - f2) * f3;
    }

    public static float etm(int n) {
        if (n < qsz.ali(5, 0)) {
            return 0.0f;
        }
        int n2 = qsz.abl(5, 0, n);
        if (n2 >= clxw.length) {
            n2 = clxw.length - 1;
        }
        return clxw[n2];
    }

    public static float etn(int n) {
        if (n < qsz.ali(5, 2)) {
            return 0.0f;
        }
        int n2 = qsz.abl(5, 2, n);
        return clxz[Math.min(n2, clxz.length - 1)];
    }

    public static float eto(int n) {
        if (n < qsz.ali(5, 3)) {
            return 0.0f;
        }
        int n2 = qsz.abl(5, 3, n);
        return clyc[Math.min(n2, clyc.length - 1)];
    }

    public static boolean etp(int n) {
        return n > 0 && (n == SFSkillConstants.clzo || n == SFSkillConstants.clzp);
    }

    public static boolean aaa(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, int n, int n2) {
        if (bl) {
            return true;
        }
        if (!bl2 || bl3) {
            return false;
        }
        if (!bl4 || bl5) {
            return false;
        }
        if (n <= 0 || n2 <= 0) {
            return false;
        }
        return SFDarkfallAlignmentRules.aac(n, n2);
    }

    public static boolean etq(int n) {
        if (n <= 0) {
            return false;
        }
        if (clyj == null) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
            int[] nArray = new int[clyi.length];
            for (int i = 0; i < clyi.length; ++i) {
                nArray[i] = sFListItemTree == null ? -1 : sFListItemTree.arm(clyi[i]);
            }
            clyj = nArray;
        }
        for (int i = 0; i < clyj.length; ++i) {
            if (clyj[i] <= 0 || clyj[i] != n) continue;
            return true;
        }
        return false;
    }

    public static boolean wis() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        return sFPveMasteryConfig != null && sFPveMasteryConfig.isTestLevelSetEnabled();
    }

    public static boolean etr(int n) {
        if (n <= 0) {
            return false;
        }
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        if (sFPveMasteryConfig == null || !sFPveMasteryConfig.isTestLevelSetEnabled()) {
            return false;
        }
        if (clyk == Integer.MIN_VALUE) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            clyk = sFListItemTree == null ? -1 : sFListItemTree.arm(clxc);
        }
        return clyk > 0 && n == clyk;
    }

    public static int ets(int n) {
        if (n < qsz.ali(5, 1)) {
            return 0;
        }
        int n2 = qsz.abl(5, 1, n);
        return Math.min(clyg[Math.min(n2, clyg.length - 1)], clyf.length);
    }

    public static int ett(int n) {
        if (n < qsz.ali(5, 1)) {
            return 0;
        }
        int n2 = qsz.abl(5, 1, n);
        return clyh[Math.min(n2, clyh.length - 1)];
    }

    public static boolean anw(int n, int n2) {
        if (!SFResourceConstants.emt(n)) {
            return false;
        }
        return qsz.fat(n2);
    }

    public static boolean aam(int n, int n2, boolean bl) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree == null || !sFListItemTree.adz(n, SFResourceConstants.ucs)) {
            return false;
        }
        if (!bl) {
            return qsz.fat(n2);
        }
        SFListItemTree sFListItemTree2 = SFGamelogicInfo.sbz();
        if (sFListItemTree2 == null) {
            return false;
        }
        if (!sFListItemTree2.adz(n2, SFSkillConstants.wdl)) {
            return true;
        }
        return qsz.fat(n2);
    }

    private static boolean fat(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        if (sFListItemTree == null) {
            return false;
        }
        int n2 = SFSkillConstants.wav;
        int n3 = SFSkillConstants.was;
        if (n2 > 0 && sFListItemTree.adz(n, n2) || n3 > 0 && sFListItemTree.adz(n, n3)) {
            return true;
        }
        if (!sFListItemTree.adz(n, SFSkillConstants.wdl)) {
            return false;
        }
        ngx ngx2 = sFListItemTree.dxj(n);
        if (!(ngx2 instanceof njq)) {
            return false;
        }
        SFSkillConstants$MagicSkillModeTypes sFSkillConstants$MagicSkillModeTypes = ((njq)ngx2).sjx();
        return sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_DEBUFF || sFSkillConstants$MagicSkillModeTypes == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE;
    }

    public static String[] fau(int n) {
        return qsz.elf(n) ? coiq[n] : new String[]{};
    }

    public static float[] fav(int n) {
        return qsz.elf(n) ? cois[n] : new float[]{};
    }

    public static int[] faw(int n) {
        return qsz.elf(n) ? coir[n] : new int[]{};
    }

    public static String anx(int n, int n2) {
        String[] stringArray = qsz.fau(n);
        int[] nArray = qsz.faw(n);
        for (int i = 0; i < stringArray.length && i < nArray.length; ++i) {
            if (nArray[i] != n2) continue;
            return stringArray[i];
        }
        return null;
    }

    public static float wit() {
        return 3.0f;
    }

    public static float bcu(float f) {
        float f2 = ciad;
        if (f > 0.0f) {
            f2 += f * ciae;
        }
        return f2;
    }

    public static int fax(int n) {
        int n2 = qsz.abl(7, 0, n);
        return Math.max(ciaq, coiu[Math.min(n2, coiu.length - 1)]);
    }

    public static float fay(int n) {
        if (n < qsz.ali(7, 2)) {
            return 0.0f;
        }
        int n2 = qsz.abl(7, 2, n);
        return coiw[Math.min(n2, coiw.length - 1)];
    }

    public static int any(int n, int n2) {
        return qsz.abl(n, 4, n2);
    }

    public static float anz(int n, int n2) {
        if (n == 2) {
            return 10.0f;
        }
        if (n == 3) {
            return coiy[qsz.any(n, n2)];
        }
        if (n == 5) {
            return cojb[qsz.any(n, n2)];
        }
        if (n == 1) {
            return cohv[qsz.any(n, n2)];
        }
        return 20.0f;
    }

    public static float faz(int n) {
        return coix[qsz.any(3, n)];
    }

    public static float fba(int n) {
        return coja[qsz.any(5, n)];
    }

    public static int ekz(int n) {
        if (n <= 0) {
            return 0;
        }
        if (cibz == null) {
            int[] nArray = new int[cibx.length];
            boolean bl = false;
            for (int i = 0; i < cibx.length; ++i) {
                nArray[i] = SFGamelogicInfo.sbz().arm(cibx[i]);
                if (nArray[i] <= 0) continue;
                bl = true;
            }
            if (!bl) {
                return 0;
            }
            cibz = nArray;
        }
        for (int i = 0; i < cibz.length; ++i) {
            if (cibz[i] <= 0 || cibz[i] != n) continue;
            return ciby[i];
        }
        return 0;
    }

    public static int[] ela(int n) {
        return qsz.epo(n) ? chxr : chwm;
    }

    private static boolean epo(int n) {
        return n == 7 || n == 2 || n == 3 || n == 5 || n == 1;
    }

    private static int[][] elb(int n) {
        return qsz.epo(n) ? chxs : chwn;
    }

    public static int ali(int n, int n2) {
        int[] nArray = qsz.ela(n);
        return n2 < 0 || n2 >= nArray.length ? 0 : nArray[n2];
    }

    public static int elc(int n) {
        return qsz.ali(n, 4);
    }

    public static int fbb(int n) {
        return qsz.elb(n)[0].length;
    }

    public static int abl(int n, int n2, int n3) {
        if (n3 < qsz.ali(n, n2)) {
            return 0;
        }
        int[][] nArray = qsz.elb(n);
        if (n2 < 0 || n2 >= nArray.length) {
            return 0;
        }
        int[] nArray2 = nArray[n2];
        int n4 = 0;
        for (int i = 0; i < nArray2.length; ++i) {
            if (n3 < nArray2[i]) continue;
            ++n4;
        }
        return n4 > 4 ? 4 : n4;
    }

    public static int abu(int n, int n2, int n3) {
        if (n2 == 5) {
            if (!qsz.elt(n) || !qsz.fbh(n3)) {
                return -1;
            }
            return Math.min(4, (Math.min(n3, 50) - 1) / 10);
        }
        if (n2 < 0 || n2 >= 5 || n3 < 1 || n3 < qsz.ali(n, n2)) {
            return -1;
        }
        return qsz.abl(n, n2, n3);
    }

    public static int abv(int n, int n2, int n3) {
        if (n3 < 0 || n3 > 4) {
            return -1;
        }
        if (n2 == 5) {
            return qsz.elt(n) ? Math.max(2, n3 * 10 + 1) : -1;
        }
        if (n2 < 0 || n2 >= 5) {
            return -1;
        }
        if (n3 == 0) {
            return qsz.ali(n, n2);
        }
        int[] nArray = qsz.elb(n)[n2];
        return n3 <= nArray.length ? nArray[n3 - 1] : -1;
    }

    public static int aaw(String string, int n, int n2) {
        if (n2 < 0 || n2 >= 6) {
            return -1;
        }
        String string2 = qsz.acx(string, n);
        if (string2 == null || n2 >= string2.length()) {
            return -1;
        }
        char c = string2.charAt(n2);
        return c >= '0' && c <= '4' ? c - 48 : -1;
    }

    public static int aad(int n, int n2, int n3, String string) {
        int n4 = qsz.abu(n, n2, n3);
        if (n4 == -1) {
            return -1;
        }
        int n5 = qsz.aaw(string, n, n2);
        return n5 == -1 ? n4 : Math.min(n5, n4);
    }

    public static int aae(int n, int n2, int n3, String string) {
        int n4 = qsz.abu(n, n2, n3);
        if (n4 == -1) {
            return n3;
        }
        int n5 = qsz.aaw(string, n, n2);
        if (n5 == -1 || n5 >= n4) {
            return n3;
        }
        return Math.min(n3, qsz.abw(n, n2, n5));
    }

    public static int abw(int n, int n2, int n3) {
        if (n2 == 5) {
            return Math.min(50, (Math.max(0, n3) + 1) * 10);
        }
        return qsz.abv(n, n2, n3);
    }

    public static int aab(int n, int[] nArray, int n2) {
        if (n <= 0) {
            return 0;
        }
        int n3 = nArray == null || nArray.length == 0 ? 100 : nArray[Math.max(0, Math.min(nArray.length - 1, n2))];
        return Math.max(1, Math.round((float)(n * n3) / 100.0f));
    }

    public static String aad(String string, int n, int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 1; i <= 7; ++i) {
            char[] cArray = new char[6];
            boolean bl = false;
            for (int j = 0; j < 6; ++j) {
                int n4 = i == n && j == n2 ? n3 : qsz.aaw(string, i, j);
                cArray[j] = n4 >= 0 && n4 <= 4 ? (int)(48 + n4) : 45;
                bl |= cArray[j] != '-';
            }
            if (!bl) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append('|');
            }
            stringBuilder.append(i).append(':').append(cArray);
        }
        return stringBuilder.toString();
    }

    public static int abx(int n, int n2, int n3) {
        int n4 = qsz.elf(n) ? n : 0;
        int n5 = n2 < 0 || n2 > 9 ? 9 : n2;
        int n6 = n3 < 0 || n3 > 9 ? 9 : n3;
        return n4 * 100 + n5 * 10 + n6;
    }

    public static int fbc(int n) {
        return n / 100;
    }

    public static int fbd(int n) {
        return n / 10 % 10;
    }

    public static int fbe(int n) {
        return n % 10;
    }

    private static String acx(String string, int n) {
        if (string == null || string.length() == 0) {
            return null;
        }
        String string2 = n + ":";
        int n2 = 0;
        while (n2 < string.length()) {
            int n3 = string.indexOf(124, n2);
            if (n3 < 0) {
                n3 = string.length();
            }
            if (string.startsWith(string2, n2)) {
                return string.substring(n2 + string2.length(), n3);
            }
            n2 = n3 + 1;
        }
        return null;
    }

    public static int alj(int n, int n2) {
        int[] nArray = qsz.ela(n);
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != n2) continue;
            return i;
        }
        int[][] nArray2 = qsz.elb(n);
        for (int i = 0; i < nArray2.length; ++i) {
            for (int j = 0; j < nArray2[i].length; ++j) {
                if (nArray2[i][j] != n2) continue;
                return i;
            }
        }
        return -1;
    }

    public static boolean alk(int n, int n2) {
        int[] nArray = qsz.ela(n);
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != n2) continue;
            return true;
        }
        return false;
    }

    public static int[] eld(int n) {
        int n2;
        int[] nArray = qsz.ela(n);
        int[][] nArray2 = qsz.elb(n);
        int n3 = nArray.length;
        for (int i = 0; i < nArray2.length; ++i) {
            n3 += nArray2[i].length;
        }
        int[] nArray3 = new int[n3];
        int n4 = 0;
        for (n2 = 0; n2 < nArray.length; ++n2) {
            nArray3[n4++] = nArray[n2];
        }
        for (n2 = 0; n2 < nArray2.length; ++n2) {
            for (int i = 0; i < nArray2[n2].length; ++i) {
                nArray3[n4++] = nArray2[n2][i];
            }
        }
        Arrays.sort(nArray3);
        return nArray3;
    }

    public static int ele(int n) {
        int n2 = 0;
        for (int i = 0; i < chwj.length; ++i) {
            if (n < chwj[i]) continue;
            ++n2;
        }
        return n2;
    }

    public static boolean elf(int n) {
        return n >= 1 && n <= 7;
    }

    public static int elg(int n) {
        return cica[n - 1];
    }

    public static int elh(int n) {
        return cicb[n - 1];
    }

    public static String eli(int n) {
        return cicc[n - 1];
    }

    public static String elj(int n) {
        return cicd[n - 1];
    }

    public static int elk(int n) {
        return cice[n - 1];
    }

    public static int ell(int n) {
        return cicf[n - 1];
    }

    public static int fbf(int n) {
        if (n <= 0) {
            return 0;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        if (sFListItemTree == null) {
            return 0;
        }
        for (int i = 1; i <= 7; ++i) {
            int n2 = sFListItemTree.arm(qsz.fbg(i));
            if (n2 <= 0 || n2 != n) continue;
            return i;
        }
        return 0;
    }

    public static String fbg(int n) {
        return "s_" + qsz.eli(n) + " Mastery";
    }

    public static boolean xct() {
        StringBuilder stringBuilder = new StringBuilder();
        if (SFResourceConstants.cifv <= 0) {
            stringBuilder.append(" r_Ancient Essence");
        }
        if (SFResourceConstants.conk <= 0) {
            stringBuilder.append(" r_Mastery Orb");
        }
        if (SFResourceConstants.conl <= 0) {
            stringBuilder.append(" r_Ancient Orb");
        }
        if (stringBuilder.length() == 0) {
            nhv.aav(2, "SFPveMasteryConstants", "checkProgressionItemsInstalled() ok - essence=" + SFResourceConstants.cifv + " masteryOrb=" + SFResourceConstants.conk + " ancientOrb=" + SFResourceConstants.conl);
            return true;
        }
        nhv.aav(5, "SFPveMasteryConstants", "checkProgressionItemsInstalled() the mastery system is enabled but these resources are not in the data:" + String.valueOf(stringBuilder) + " - nothing will drop and no tier gate can be paid.");
        return false;
    }

    private static void acf(String string, int n) {
        if (n != 7) {
            nhv.aav(5, "SFPveMasteryConstants", "checkArity() " + string + " has " + n + " entries but MASTERY_COUNT is 7 - mastery lookups will throw. Extend the table.");
        }
    }

    public static float elo(int n) {
        switch (n) {
            case 3: {
                return 0.002f;
            }
            case 2: {
                return 0.002f;
            }
            case 7: {
                return chxw;
            }
            case 5: {
                return 0.005f;
            }
            case 1: {
                return 0.002f;
            }
        }
        return 0.0f;
    }

    public static float elp(int n) {
        switch (n) {
            case 3: {
                return 0.1f;
            }
            case 2: {
                return 0.1f;
            }
            case 7: {
                return chxx;
            }
            case 5: {
                return 0.25f;
            }
            case 1: {
                return 0.1f;
            }
        }
        return 0.0f;
    }

    public static String elq(int n) {
        switch (n) {
            case 3: {
                return "less monster damage taken by your party";
            }
            case 2: {
                return "bonus melee damage for your party against monsters";
            }
            case 7: {
                return "bonus ranged damage for your party against monsters";
            }
            case 1: {
                return "faster melee attacks for your party";
            }
        }
        return "";
    }

    public static String elr(int n) {
        switch (n) {
            case 3: {
                return "mastery_aura_effect_vanguard";
            }
            case 2: {
                return "mastery_aura_effect_cutthroat";
            }
            case 7: {
                return "mastery_aura_effect_deadeye";
            }
            case 5: {
                return "mastery_aura_effect_oracle";
            }
            case 1: {
                return "mastery_aura_effect_berserker";
            }
        }
        return "";
    }

    public static String els(int n) {
        switch (n) {
            case 3: {
                return "Vanguard Aura";
            }
            case 2: {
                return "Cutthroat Aura";
            }
            case 7: {
                return "Deadeye Aura";
            }
            case 5: {
                return "Oracle Aura";
            }
            case 1: {
                return "Berserker Aura";
            }
        }
        return "";
    }

    public static boolean all(int n, int n2) {
        return n2 == 2 && qsz.elt(n);
    }

    public static boolean fbh(int n) {
        return n >= 2;
    }

    public static boolean elt(int n) {
        return qsz.elo(n) > 0.0f;
    }

    public static int[] xcu() {
        int n = 0;
        for (int i = 1; i <= 7; ++i) {
            if (!qsz.elt(i)) continue;
            ++n;
        }
        int[] nArray = new int[n];
        int n2 = 0;
        for (int i = 1; i <= 7; ++i) {
            if (!qsz.elt(i)) continue;
            nArray[n2++] = i;
        }
        return nArray;
    }

    public static float alm(int n, int n2) {
        if (n2 <= 0 || !qsz.elt(n)) {
            return 0.0f;
        }
        float f = qsz.elp(n);
        if (n2 >= 50) {
            return f;
        }
        return Math.min(f, 0.02f + (f - 0.02f) * (float)(n2 - 1) / 49.0f);
    }

    public static float elu(int n) {
        return (qsz.elp(n) - 0.02f) / 49.0f;
    }

    public static boolean aln(int n, int n2) {
        if (qsz.all(n, n2)) {
            return false;
        }
        int[] nArray = qsz.eld(n);
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i] != n2) continue;
            return false;
        }
        return n2 >= 1 && n2 <= 50;
    }

    static {
        for (int i = 0; i < coiq.length; ++i) {
            qsz.coiq[i] = new String[0];
            qsz.coir[i] = new int[0];
            qsz.cois[i] = new float[0];
        }
        qsz.coiq[3] = new String[]{"s_Provoke", "s_Unbroken Line", "s_Vanguard Aura"};
        qsz.coir[3] = new int[]{qsz.ali(3, 0), qsz.elc(3), 2};
        qsz.cois[3] = new float[]{100.0f, 100.0f, 100.0f};
        qsz.coiq[2] = new String[]{"s_Red Harvest", "s_Cutthroat Aura"};
        qsz.coir[2] = new int[]{qsz.elc(2), 2};
        qsz.cois[2] = new float[]{100.0f, 100.0f};
        qsz.coiq[7] = new String[]{"s_Deadeye Aura", "s_Volley"};
        qsz.coir[7] = new int[]{2, qsz.elc(7)};
        qsz.cois[7] = new float[]{100.0f, 100.0f};
        qsz.coiq[5] = new String[]{"s_Sanctuary", "s_Oracle Aura", "s_Healing Ward"};
        qsz.coir[5] = new int[]{qsz.elc(5), 2, qsz.ali(5, 3)};
        qsz.cois[5] = new float[]{100.0f, 100.0f, 100.0f};
        qsz.coiq[1] = new String[]{"s_Enrage", "s_Berserker Aura"};
        qsz.coir[1] = new int[]{qsz.elc(1), 2};
        qsz.cois[1] = new float[]{100.0f, 100.0f};
        chyb = 1.8f;
        ciac = 30.0f;
        ciad = 15.0f;
        ciae = 0.14f;
        ciaf = 8.0f;
        ciag = 4.8f;
        ciam = true;
        cian = true;
        ciao = "se_pe_mastery_bullseye_crit";
        ciap = 9;
        ciaq = 5;
        coiu = new int[]{9, 8, 7, 6, 5};
        ciar = 6.0f;
        cias = 1.0f;
        coiw = new float[]{0.2f, 0.25f, 0.3f, 0.35f, 0.4f};
        cibb = new float[]{0.2f, 0.25f, 0.3f, 0.35f, 0.4f};
        cibc = 10;
        cibf = new float[]{4.0f, 4.75f, 5.5f, 6.25f, 7.0f};
        cibg = 2.0f;
        cibh = 30.0f;
        cibi = 5;
        cibj = "Arrow Protection Penalty";
        cibk = "se_pe_mastery_breach_hit";
        cibl = "se_pe_mastery_breach_charge";
        cibm = "se_pe_mastery_breach_body";
        cibn = "se_pe_mastery_breach_chest";
        cibo = 1.8f;
        cibp = 4.0f;
        coix = new float[]{0.6f, 0.64f, 0.67f, 0.71f, 0.75f};
        coiy = new float[]{10.0f, 12.0f, 15.0f, 17.0f, 20.0f};
        coiz = new float[]{180.0f, 170.0f, 160.0f, 145.0f, 135.0f};
        coja = new float[]{10.0f, 11.5f, 13.0f, 14.5f, 16.0f};
        cojb = new float[]{10.0f, 12.0f, 15.0f, 17.0f, 20.0f};
        cojc = new float[]{180.0f, 170.0f, 160.0f, 145.0f, 135.0f};
        cibx = new String[]{"s_Provoke", "s_Unbroken Line", "s_Vanguard Aura", "s_Red Harvest", "s_Cutthroat Aura", "s_Rain of Arrows", "s_Deadeye Aura", "s_Sanctuary", "s_Oracle Aura", "s_Enrage", "s_Berserker Aura", "s_Healing Ward", "s_Volley"};
        ciby = new int[]{3, 3, 3, 2, 2, 7, 7, 5, 5, 1, 1, 5, 7};
        cibz = null;
        cica = new int[]{4104, 4105, 4106, 4107, 4121, 4122, 4123};
        cicb = new int[]{4108, 4109, 4110, 4111, 4124, 4125, 4126};
        cicc = new String[]{"Berserker", "Cutthroat", "Vanguard", "Elementalist", "Oracle", "Blightcaller", "Deadeye"};
        cicd = new String[]{"mastery_name_berserker", "mastery_name_cutthroat", "mastery_name_vanguard", "mastery_name_elementalist", "mastery_name_oracle", "mastery_name_blightcaller", "mastery_name_deadeye"};
        cice = new int[]{6928, 6944, 6960, 6976, 7216, 7232, 7248};
        cicf = new int[]{6992, 7008, 7024, 7040, 7264, 7280, 7296};
        qsz.acf("XP_ATTRIBUTE_TYPES", cica.length);
        qsz.acf("TIER_ATTRIBUTE_TYPES", cicb.length);
        qsz.acf("LEVEL_ATTRIBUTE_TYPES", cice.length);
        qsz.acf("RANK_ATTRIBUTE_TYPES", cicf.length);
        qsz.acf("MASTERY_NAMES", cicc.length);
        qsz.acf("MASTERY_NAME_KEYS", cicd.length);
    }
}

