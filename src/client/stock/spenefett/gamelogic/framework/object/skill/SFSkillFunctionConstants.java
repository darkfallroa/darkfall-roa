// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.skill;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;

public class SFSkillFunctionConstants {
    private static final int wrx = 256;
    private static final int wry = 512;
    private static final int wrz = 768;
    private static final int wsa = 1024;
    private static final int wsb = 1280;
    private static final int wsc = 1536;
    private static final int wsd = 1792;
    private static final int wse = 2048;
    public static final int wsf = 257;
    public static final int wsg = 258;
    public static final int wsh = 259;
    public static final int wsi = 260;
    public static final int wsj = 261;
    public static final int wsk = 262;
    public static final int wsl = 263;
    public static final int wsm = 264;
    public static final int wsn = 265;
    public static final int wso = 266;
    public static final int wsp = 267;
    public static final int wsq = 268;
    public static final int wsr = 269;
    public static final int wss = 270;
    public static final int wst = 271;
    public static final int wsu = 272;
    public static final int wsv = 273;
    public static final int cigt = 274;
    public static final int cigu = 275;
    public static final int cigv = 276;
    public static final int clzv = 277;
    public static final int clzw = 278;
    public static final int clzx = 279;
    public static final int clzy = 280;
    public static final int coqi = 281;
    public static final int coqj = 282;
    public static final float coqk = 0.8f;
    public static final float coql = 0.34f;
    public static final float coqm = 15.0f;
    public static final float coqn = 6.0f;
    public static final int coqo = 283;
    public static final int coqp = 284;
    public static final int coqq = 285;
    public static final int coqr = 286;
    public static final double coqs = 10.0;
    public static final float coqt = 60.0f;
    public static final float coqu = 3.0f;
    public static final double coqv = 0.7;
    public static final int wsw = 513;
    public static final int wsx = 514;
    public static final int wsy = 515;
    public static final int wsz = 516;
    public static final int wta = 517;
    public static final int wtb = 518;
    public static final int wtc = 519;
    public static final int wtd = 520;
    public static final int wte = 521;
    public static final int wtf = 522;
    public static final int wtg = 523;
    public static final int wth = 524;
    public static final int wti = 525;
    public static final int wtj = 526;
    public static final int wtk = 769;
    public static final int wtl = 770;
    public static final int wtm = 771;
    public static final int wtn = 772;
    public static final int wto = 773;
    public static final int wtp = 774;
    public static final int wtq = 775;
    public static final int wtr = 1025;
    public static final int wts = 1026;
    public static final int wtt = 1027;
    public static final int wtu = 1028;
    public static final int wtv = 1029;
    public static final int wtw = 1030;
    public static final int wtx = 1031;
    public static final int wty = 1032;
    public static final int wtz = 1033;
    public static final int wua = 1034;
    public static final int wub = 1035;
    public static final int wuc = 1036;
    public static final int wud = 1037;
    public static final int wue = 1038;
    public static final int wuf = 1039;
    public static final int wug = 1040;
    public static final int wuh = 1281;
    public static final int wui = 1282;
    public static final int wuj = 1283;
    public static final int wuk = 1284;
    public static final int wul = 1285;
    public static final int wum = 1286;
    public static final int wun = 1287;
    public static final int wuo = 1288;
    public static final int wup = 1289;
    public static final int wuq = 1290;
    public static final int wur = 1291;
    public static final int wus = 1292;
    public static final int wut = 1293;
    public static final int wuu = 1294;
    public static final int wuv = 1295;
    public static final int wuw = 1296;
    public static final int wux = 1297;
    public static final int wuy = 1298;
    public static final int wuz = 1537;
    public static final int wva = 1538;
    public static final int wvb = 1539;
    public static final int wvc = 1540;
    public static final int wvd = 1541;
    public static final int wve = 1542;
    public static final int wvf = 1543;
    public static final int wvg = 1544;
    public static final int wvh = 1545;
    public static final int wvi = 1546;
    public static final int wvj = 1793;
    public static final int wvk = 1794;
    public static final int wvl = 1795;
    public static final int wvm = 1796;
    public static final int wvn = 1797;
    public static final int wvo = 1798;
    public static final int wvp = 2049;
    public static final int wvq = 2050;
    public static final int wvr = 2051;
    public static final int wvs = 2052;
    public static final int wvt = 2053;
    public static final int wvu = 2054;
    public static final int wvv = 2055;
    public static final int wvw = 2056;
    public static final int wvx = 2057;
    public static final int wvy = 2058;
    public static final int wvz = 2059;
    public static final int wwa = 2060;
    public static final int wwb = 2061;
    public static final int wwc = 2062;
    public static final int wwd = 2063;
    public static final int wwe = 2064;
    public static final int wwf = 2065;
    public static final int wwg = 2066;
    public static final int wwh = 2067;
    public static final int wwi = 2068;
    public static final int wwj = 2069;
    public static final int wwk = 2070;
    public static final int wwl = 2071;
    public static final int wwm = 2072;
    public static final int wwn = 2073;
    public static final int wwo = 2074;
    private static final String wwp = ";";
    private static Map wwq = ner.rzk();
    private static SFSkillFunctionConstants wwr = new SFSkillFunctionConstants();

    public void initialize() {
        this.iqf();
    }

    private void aao(int n, String string) {
        if (!wwq.containsKey(string)) {
            SFSkillFunctionConstants.aaa(new dhm(this, n, string));
        }
    }

    private void iqf() {
        SFSkillFunctionConstants.aaa(new dhm(this, 257, "sf_Duration Infinite"));
        SFSkillFunctionConstants.aaa(new dhm(this, 258, "sf_Duration Instant"));
        SFSkillFunctionConstants.aaa(new dhm(this, 259, "sf_Duration Long"));
        SFSkillFunctionConstants.aaa(new dhm(this, 260, "sf_Duration Medium"));
        SFSkillFunctionConstants.aaa(new dhm(this, 261, "sf_Duration Short"));
        SFSkillFunctionConstants.aaa(new dhm(this, 262, "sf_Duration Substantial"));
        SFSkillFunctionConstants.aaa(new dhm(this, 263, "sf_Force Large"));
        SFSkillFunctionConstants.aaa(new dhm(this, 264, "sf_Force Large Negative"));
        SFSkillFunctionConstants.aaa(new dhm(this, 265, "sf_Force Medium"));
        SFSkillFunctionConstants.aaa(new dhm(this, 266, "sf_Force Medium Negative"));
        SFSkillFunctionConstants.aaa(new dhm(this, 267, "sf_Force Small"));
        SFSkillFunctionConstants.aaa(new dhm(this, 268, "sf_Force Small Negative"));
        SFSkillFunctionConstants.aaa(new dhm(this, 269, "sf_Restart Timer Simple"));
        SFSkillFunctionConstants.aaa(new dhm(this, 271, "sf_Timer Performing"));
        SFSkillFunctionConstants.aaa(new dhm(this, 270, "sf_Timer Infinite"));
        SFSkillFunctionConstants.aaa(new dhm(this, 272, "sf_Duration Medium Short"));
        SFSkillFunctionConstants.aaa(new dhm(this, 273, "sf_Duration Medium Long"));
        SFSkillFunctionConstants.aaa(new dhm(this, 274, "sf_Mastery Capstone Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 275, "sf_Mastery Taunt Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 276, "sf_Mastery Rain Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 277, "sf_Mastery Sanctuary Duration"));
        SFSkillFunctionConstants.aaa(new dhm(this, 278, "sf_Mastery Sanctuary Pulse"));
        SFSkillFunctionConstants.aaa(new dhm(this, 279, "sf_Mastery Sanctuary Cast Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 280, "sf_Mastery Sanctuary Fire Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 281, "sf_Slayer Kick Attack Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 282, "sf_Slayer Kick Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 283, "sf_Polymorph Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 284, "sf_Mastery Healing Ward Duration"));
        SFSkillFunctionConstants.aaa(new dhm(this, 285, "sf_Mastery Healing Ward Pulse"));
        SFSkillFunctionConstants.aaa(new dhm(this, 286, "sf_Mastery Healing Ward Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 513, "sf_Melee Critical Damage"));
        SFSkillFunctionConstants.aaa(new dhm(this, 514, "sf_Melee Damage Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 515, "sf_Melee Proficiency"));
        SFSkillFunctionConstants.aaa(new dhm(this, 516, "sf_Melee Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 517, "sf_Melee Simple Attack Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 518, "sf_Melee Stamina Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 519, "sf_Melee Threat Check"));
        SFSkillFunctionConstants.aaa(new dhm(this, 520, "sf_Melee Timer Attack"));
        SFSkillFunctionConstants.aaa(new dhm(this, 521, "sf_Melee Timer Recovery"));
        SFSkillFunctionConstants.aaa(new dhm(this, 522, "sf_Melee TimeStep Attack"));
        SFSkillFunctionConstants.aaa(new dhm(this, 523, "sf_Melee Whirlwind Duration"));
        SFSkillFunctionConstants.aaa(new dhm(this, 524, "sf_Natural Melee Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 525, "sf_Melee Whirlwind Blocking Timer Group"));
        SFSkillFunctionConstants.aaa(new dhm(this, 526, "sf_Melee Monster Timer Attack"));
        SFSkillFunctionConstants.aaa(new dhm(this, 769, "sf_Melee Power Attack Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 770, "sf_Melee Power Duration"));
        SFSkillFunctionConstants.aaa(new dhm(this, 771, "sf_Melee Power Group Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 772, "sf_Melee Power Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 773, "sf_Melee Power Mana Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 774, "sf_Melee Power Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 775, "sf_Melee Power Stamina Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1025, "sf_Grenade Damage Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1026, "sf_Grenade Proficiency"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1027, "sf_Grenade Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1028, "sf_Ranged Damage Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1029, "sf_Ranged Proficiency"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1030, "sf_Ranged Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1031, "sf_Ranged Stamina Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1032, "sf_Ranged Timer Attack"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1033, "sf_Ranged Timer Charging"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1034, "sf_Ranged Timer Recovery"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1035, "sf_Ranged TimeStep Attack"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1036, "sf_Throwing Damage Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1037, "sf_Throwing Stamina Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1038, "sf_Throwing Timer Attack"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1039, "sf_Throwing Blocking Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1281, "sf_Spell Duration Linear"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1282, "sf_Spell Duration Standard"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1283, "sf_Spell Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1284, "sf_Spell Mana Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1285, "sf_Spell Proficiency"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1286, "sf_Spell Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1287, "sf_Spell Restart Timer Group"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1288, "sf_Spell Skill Check"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1289, "sf_Spell Stamina Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1290, "sf_Spell Timer Blocking"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1291, "sf_Spell Timer Casting"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1292, "sf_Spell Timer Charging"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1293, "sf_Spell TimeStep Charging"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1294, "sf_Spell Magnitude Disencumbered"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1295, "sf_Spell Timer Charging Disencumbered"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1296, "sf_Spell TimeStep Charging Disencumbered"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1297, "sf_Spell Ray Blocking Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1298, "sf_Spell Duration Linear Inverse"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1537, "sf_Crafting Skill Check"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1538, "sf_Crafting Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1539, "sf_Harvesting Skill Check"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1540, "sf_Harvesting Stamina Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1541, "sf_Harvesting Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1542, "sf_Repairing Magnitude"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1543, "sf_Repairing Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1544, "sf_Skinning Skill Check"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1545, "sf_Skinning Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1546, "sf_Digging Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1793, "sf_Gank Success Rate"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1794, "sf_Gank Timer Attack"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1795, "sf_Gank Timer Charging"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1796, "sf_Parry Stamina Loss"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1797, "sf_Revive Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1798, "sf_Mugging Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2049, "sf_Bindstone Recall Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2072, "sf_Capital Recall Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2050, "sf_Consume Blocking Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2071, "sf_Read Skill Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2051, "sf_Consume Skill Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2052, "sf_Disable Parry Duration"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2053, "sf_Drink Blocking Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2054, "sf_Enchantment Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2073, "sf_Gem Enchanting Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2074, "sf_Dyeing Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2055, "sf_House Recall Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2056, "sf_Jump Stamina Cost"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2057, "sf_Riding Stamina Loss"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2058, "sf_Sprint Stamina Loss"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2059, "sf_Stuck Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2060, "sf_Summon Player Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2061, "sf_Swim Fast Stamina Loss"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2062, "sf_Swim Slow Stamina Loss"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2063, "sf_Teleport Anchor Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2064, "sf_Teleport Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2065, "sf_Unspawn Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2066, "sf_Fire Cannon Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2067, "sf_Digging Skill Check"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2068, "sf_Pray Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2069, "sf_Pray Blocking Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 2070, "sf_Fire Depth Charge Restart Timer"));
        SFSkillFunctionConstants.aaa(new dhm(this, 1040, "sf_Ranged Restart Timer Group"));
    }

    private static void aaa(dhm dhm2) {
        Integer n = new Integer(dhm2.wwt);
        assert (!wwq.containsKey(n));
        assert (!wwq.containsKey(dhm2.wwu));
        wwq.put(n, dhm2);
        wwq.put(dhm2.wwu, dhm2);
    }

    public static float aew(dhf dhf2) {
        if (dhf2.aod() == SFSkillConstants.wea) {
            return dhk.aad(dhf2, 1542);
        }
        if (SFSkillConstants.copv > 0 && dhf2.aod() == SFSkillConstants.copv) {
            return 6.0f;
        }
        return 0.0f;
    }

    public static SFSkillFunctionConstants iqg() {
        return wwr;
    }

    public static List iqh() {
        ArrayList arrayList = ner.rzj();
        for (dhm dhm2 : wwq.values()) {
            String string = dhm2.wwu.toLowerCase();
            if (arrayList.contains(string)) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static String anp(int n) {
        dhm dhm2 = (dhm)wwq.get(n);
        if (dhm2 == null) {
            nhv.aav(5, "SFSkillFunctionConstants", "getSkillFunctionName() SkillFunctionType is invalid.");
            return null;
        }
        return dhm2.wwu;
    }

    public static int aqz(String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillFunctionConstants", "getSkillFunctionType() SkillFunctionName is null.");
            return -1;
        }
        dhm dhm2 = (dhm)wwq.get(string);
        if (dhm2 != null) {
            return dhm2.wwt;
        }
        if (string.contains(wwp)) {
            return SFSkillFunctionConstants.ara(string);
        }
        nhv.aav(5, "SFSkillFunctionConstants", "getSkillFunctionType() SkillFunctionName '" + string + "' is invalid.");
        return -1;
    }

    public static boolean bxx(int n) {
        return (n & 0xF00) == 1536;
    }

    public static boolean bxy(int n) {
        if (n == SFSkillConstants.wic) {
            return true;
        }
        if (n == SFSkillConstants.wid) {
            return true;
        }
        return n == SFSkillConstants.wie;
    }

    private static int ara(String string) {
        if (string == null) {
            nhv.aav(5, "SFSkillConstants", "getConstraintSkillFunctionType() SkillFunctionName is null.");
            return -1;
        }
        Integer n = (Integer)wwq.get(string);
        if (n != null) {
            return n;
        }
        int n2 = string.indexOf(wwp);
        if (n2 < 5) {
            nhv.aav(5, "SFSkillConstants", "getConstraintSkillFunctionType() SkillFunctionName '" + string + "' is invalid.");
            return -1;
        }
        String string2 = string.substring(0, n2);
        SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes = SFConstraintConstants$ConstraintTypes.getConstraintType(string2);
        if (sFConstraintConstants$ConstraintTypes == null) {
            nhv.aav(5, "SFSkillConstants", "getConstraintSkillFunctionType() ConstraintName '" + string2 + "' is invalid.");
            return -1;
        }
        String string3 = string.substring(n2 + wwp.length());
        int n3 = SFSkillFunctionConstants.aqz(string3);
        if (n3 <= 0) {
            nhv.aav(5, "SFSkillConstants", "getConstraintSkillFunctionType() SkillFunctionName '" + string3 + "' is invalid.");
            return -1;
        }
        int n4 = sFConstraintConstants$ConstraintTypes.ordinal() << 8 | n3;
        SFSkillFunctionConstants.iqg().aao(n4, string);
        return n4;
    }

    private SFSkillFunctionConstants() {
    }
}

