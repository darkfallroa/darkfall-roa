// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;

public class dzg {
    private static final int eLl = 256;
    private static final int eLm = 512;
    private static final int eLn = 768;
    private static final int eLo = 1024;
    private static final int eLp = 1280;
    private static final int eLq = 1536;
    private static final int eLr = 1792;
    private static final int eLs = 2048;
    public static final int eLt = 257;
    public static final int eLu = 258;
    public static final int eLv = 259;
    public static final int eLw = 260;
    public static final int eLx = 261;
    public static final int eLy = 262;
    public static final int eLz = 263;
    public static final int eLA = 264;
    public static final int eLB = 265;
    public static final int eLC = 266;
    public static final int eLD = 267;
    public static final int eLE = 268;
    public static final int eLF = 269;
    public static final int eLG = 270;
    public static final int eLH = 271;
    public static final int eLI = 272;
    public static final int eLJ = 273;
    public static final int eLK = 513;
    public static final int eLL = 514;
    public static final int eLM = 515;
    public static final int eLN = 516;
    public static final int eLO = 517;
    public static final int eLP = 518;
    public static final int eLQ = 519;
    public static final int eLR = 520;
    public static final int eLS = 521;
    public static final int eLT = 522;
    public static final int eLU = 523;
    public static final int eLV = 524;
    public static final int eLW = 525;
    public static final int eLX = 526;
    public static final int eLY = 769;
    public static final int eLZ = 770;
    public static final int eMa = 771;
    public static final int eMb = 772;
    public static final int eMc = 773;
    public static final int eMd = 774;
    public static final int eMe = 775;
    public static final int eMf = 1025;
    public static final int eMg = 1026;
    public static final int eMh = 1027;
    public static final int eMi = 1028;
    public static final int eMj = 1029;
    public static final int eMk = 1030;
    public static final int eMl = 1031;
    public static final int eMm = 1032;
    public static final int eMn = 1033;
    public static final int eMo = 1034;
    public static final int eMp = 1035;
    public static final int eMq = 1036;
    public static final int eMr = 1037;
    public static final int eMs = 1038;
    public static final int eMt = 1281;
    public static final int eMu = 1282;
    public static final int eMv = 1283;
    public static final int eMw = 1284;
    public static final int eMx = 1285;
    public static final int eMy = 1286;
    public static final int eMz = 1287;
    public static final int eMA = 1288;
    public static final int eMB = 1289;
    public static final int eMC = 1290;
    public static final int eMD = 1291;
    public static final int eME = 1292;
    public static final int eMF = 1293;
    public static final int eMG = 1294;
    public static final int eMH = 1295;
    public static final int eMI = 1296;
    public static final int eMJ = 1297;
    public static final int eMK = 1298;
    public static final int eML = 1537;
    public static final int eMM = 1538;
    public static final int eMN = 1539;
    public static final int eMO = 1540;
    public static final int eMP = 1541;
    public static final int eMQ = 1542;
    public static final int eMR = 1543;
    public static final int eMS = 1544;
    public static final int eMT = 1545;
    public static final int eMU = 1546;
    public static final int eMV = 1793;
    public static final int eMW = 1794;
    public static final int eMX = 1795;
    public static final int eMY = 1796;
    public static final int eMZ = 1797;
    public static final int eNa = 2049;
    public static final int eNb = 2050;
    public static final int eNc = 2051;
    public static final int eNd = 2052;
    public static final int eNe = 2053;
    public static final int eNf = 2054;
    public static final int eNg = 2055;
    public static final int eNh = 2056;
    public static final int eNi = 2057;
    public static final int eNj = 2058;
    public static final int eNk = 2059;
    public static final int eNl = 2060;
    public static final int eNm = 2061;
    public static final int eNn = 2062;
    public static final int eNo = 2063;
    public static final int eNp = 2064;
    public static final int eNq = 2065;
    public static final int eNr = 2066;
    public static final int eNs = 2067;
    public static final int lHW = 2068;
    public static final int lHX = 2069;
    public static final int lHY = 2070;
    private static final String eNt = ";";
    private static Map eNu = kvs.cgz();
    private static dzg eNv = new dzg();

    public void initialize() {
        this.axW();
    }

    private void r(int n2, String string) {
        if (!eNu.containsKey(string)) {
            dzg.a(new efa(this, n2, string));
        }
    }

    private void axW() {
        dzg.a(new efa(this, 257, "sf_Duration Infinite"));
        dzg.a(new efa(this, 258, "sf_Duration Instant"));
        dzg.a(new efa(this, 259, "sf_Duration Long"));
        dzg.a(new efa(this, 260, "sf_Duration Medium"));
        dzg.a(new efa(this, 261, "sf_Duration Short"));
        dzg.a(new efa(this, 262, "sf_Duration Substantial"));
        dzg.a(new efa(this, 263, "sf_Force Large"));
        dzg.a(new efa(this, 264, "sf_Force Large Negative"));
        dzg.a(new efa(this, 265, "sf_Force Medium"));
        dzg.a(new efa(this, 266, "sf_Force Medium Negative"));
        dzg.a(new efa(this, 267, "sf_Force Small"));
        dzg.a(new efa(this, 268, "sf_Force Small Negative"));
        dzg.a(new efa(this, 269, "sf_Restart Timer Simple"));
        dzg.a(new efa(this, 271, "sf_Timer Performing"));
        dzg.a(new efa(this, 270, "sf_Timer Infinite"));
        dzg.a(new efa(this, 272, "sf_Duration Medium Short"));
        dzg.a(new efa(this, 273, "sf_Duration Medium Long"));
        dzg.a(new efa(this, 513, "sf_Melee Critical Damage"));
        dzg.a(new efa(this, 514, "sf_Melee Damage Magnitude"));
        dzg.a(new efa(this, 515, "sf_Melee Proficiency"));
        dzg.a(new efa(this, 516, "sf_Melee Restart Timer"));
        dzg.a(new efa(this, 517, "sf_Melee Simple Attack Timer"));
        dzg.a(new efa(this, 518, "sf_Melee Stamina Cost"));
        dzg.a(new efa(this, 519, "sf_Melee Threat Check"));
        dzg.a(new efa(this, 520, "sf_Melee Timer Attack"));
        dzg.a(new efa(this, 521, "sf_Melee Timer Recovery"));
        dzg.a(new efa(this, 522, "sf_Melee TimeStep Attack"));
        dzg.a(new efa(this, 523, "sf_Melee Whirlwind Duration"));
        dzg.a(new efa(this, 524, "sf_Natural Melee Magnitude"));
        dzg.a(new efa(this, 525, "sf_Melee Whirlwind Blocking Timer Group"));
        dzg.a(new efa(this, 526, "sf_Melee Monster Timer Attack"));
        dzg.a(new efa(this, 769, "sf_Melee Power Attack Timer"));
        dzg.a(new efa(this, 770, "sf_Melee Power Duration"));
        dzg.a(new efa(this, 771, "sf_Melee Power Group Restart Timer"));
        dzg.a(new efa(this, 772, "sf_Melee Power Magnitude"));
        dzg.a(new efa(this, 773, "sf_Melee Power Mana Cost"));
        dzg.a(new efa(this, 774, "sf_Melee Power Restart Timer"));
        dzg.a(new efa(this, 775, "sf_Melee Power Stamina Cost"));
        dzg.a(new efa(this, 1025, "sf_Grenade Damage Magnitude"));
        dzg.a(new efa(this, 1026, "sf_Grenade Proficiency"));
        dzg.a(new efa(this, 1027, "sf_Grenade Restart Timer"));
        dzg.a(new efa(this, 1028, "sf_Ranged Damage Magnitude"));
        dzg.a(new efa(this, 1029, "sf_Ranged Proficiency"));
        dzg.a(new efa(this, 1030, "sf_Ranged Restart Timer"));
        dzg.a(new efa(this, 1031, "sf_Ranged Stamina Cost"));
        dzg.a(new efa(this, 1032, "sf_Ranged Timer Attack"));
        dzg.a(new efa(this, 1033, "sf_Ranged Timer Charging"));
        dzg.a(new efa(this, 1034, "sf_Ranged Timer Recovery"));
        dzg.a(new efa(this, 1035, "sf_Ranged TimeStep Attack"));
        dzg.a(new efa(this, 1036, "sf_Throwing Damage Magnitude"));
        dzg.a(new efa(this, 1037, "sf_Throwing Stamina Cost"));
        dzg.a(new efa(this, 1038, "sf_Throwing Timer Attack"));
        dzg.a(new efa(this, 1281, "sf_Spell Duration Linear"));
        dzg.a(new efa(this, 1282, "sf_Spell Duration Standard"));
        dzg.a(new efa(this, 1283, "sf_Spell Magnitude"));
        dzg.a(new efa(this, 1284, "sf_Spell Mana Cost"));
        dzg.a(new efa(this, 1285, "sf_Spell Proficiency"));
        dzg.a(new efa(this, 1286, "sf_Spell Restart Timer"));
        dzg.a(new efa(this, 1287, "sf_Spell Restart Timer Group"));
        dzg.a(new efa(this, 1288, "sf_Spell Skill Check"));
        dzg.a(new efa(this, 1289, "sf_Spell Stamina Cost"));
        dzg.a(new efa(this, 1290, "sf_Spell Timer Blocking"));
        dzg.a(new efa(this, 1291, "sf_Spell Timer Casting"));
        dzg.a(new efa(this, 1292, "sf_Spell Timer Charging"));
        dzg.a(new efa(this, 1293, "sf_Spell TimeStep Charging"));
        dzg.a(new efa(this, 1294, "sf_Spell Magnitude Disencumbered"));
        dzg.a(new efa(this, 1295, "sf_Spell Timer Charging Disencumbered"));
        dzg.a(new efa(this, 1296, "sf_Spell TimeStep Charging Disencumbered"));
        dzg.a(new efa(this, 1297, "sf_Spell Ray Blocking Timer"));
        dzg.a(new efa(this, 1298, "sf_Spell Duration Linear Inverse"));
        dzg.a(new efa(this, 1537, "sf_Crafting Skill Check"));
        dzg.a(new efa(this, 1538, "sf_Crafting Timer"));
        dzg.a(new efa(this, 1539, "sf_Harvesting Skill Check"));
        dzg.a(new efa(this, 1540, "sf_Harvesting Stamina Cost"));
        dzg.a(new efa(this, 1541, "sf_Harvesting Timer"));
        dzg.a(new efa(this, 1542, "sf_Repairing Magnitude"));
        dzg.a(new efa(this, 1543, "sf_Repairing Timer"));
        dzg.a(new efa(this, 1544, "sf_Skinning Skill Check"));
        dzg.a(new efa(this, 1545, "sf_Skinning Timer"));
        dzg.a(new efa(this, 1546, "sf_Digging Timer"));
        dzg.a(new efa(this, 1793, "sf_Gank Success Rate"));
        dzg.a(new efa(this, 1794, "sf_Gank Timer Attack"));
        dzg.a(new efa(this, 1795, "sf_Gank Timer Charging"));
        dzg.a(new efa(this, 1796, "sf_Parry Stamina Loss"));
        dzg.a(new efa(this, 1797, "sf_Revive Timer"));
        dzg.a(new efa(this, 2049, "sf_Bindstone Recall Timer"));
        dzg.a(new efa(this, 2050, "sf_Consume Blocking Timer"));
        dzg.a(new efa(this, 2051, "sf_Consume Skill Timer"));
        dzg.a(new efa(this, 2052, "sf_Disable Parry Duration"));
        dzg.a(new efa(this, 2053, "sf_Drink Blocking Timer"));
        dzg.a(new efa(this, 2054, "sf_Enchantment Timer"));
        dzg.a(new efa(this, 2055, "sf_House Recall Timer"));
        dzg.a(new efa(this, 2056, "sf_Jump Stamina Cost"));
        dzg.a(new efa(this, 2057, "sf_Riding Stamina Loss"));
        dzg.a(new efa(this, 2058, "sf_Sprint Stamina Loss"));
        dzg.a(new efa(this, 2059, "sf_Stuck Timer"));
        dzg.a(new efa(this, 2060, "sf_Summon Player Timer"));
        dzg.a(new efa(this, 2061, "sf_Swim Fast Stamina Loss"));
        dzg.a(new efa(this, 2062, "sf_Swim Slow Stamina Loss"));
        dzg.a(new efa(this, 2063, "sf_Teleport Anchor Timer"));
        dzg.a(new efa(this, 2064, "sf_Teleport Timer"));
        dzg.a(new efa(this, 2065, "sf_Unspawn Timer"));
        dzg.a(new efa(this, 2066, "sf_Fire Cannon Restart Timer"));
        dzg.a(new efa(this, 2067, "sf_Digging Skill Check"));
        dzg.a(new efa(this, 2068, "sf_Pray Timer"));
        dzg.a(new efa(this, 2069, "sf_Pray Blocking Timer"));
        dzg.a(new efa(this, 2070, "sf_Fire Depth Charge Restart Timer"));
    }

    private static void a(efa efa2) {
        Integer n2 = new Integer(efa2.Type);
        assert (!eNu.containsKey(n2));
        assert (!eNu.containsKey(efa2.Name));
        eNu.put(n2, efa2);
        eNu.put(efa2.Name, efa2);
    }

    public static float bj(kor kor2) {
        if (kor2.gQ() == arc.aSU) {
            return djw.c(kor2, 1542);
        }
        return 0.0f;
    }

    public static dzg axX() {
        return eNv;
    }

    public static List axY() {
        ArrayList arrayList = kvs.cgy();
        for (efa efa2 : eNu.values()) {
            String string = efa2.Name.toLowerCase();
            if (arrayList.contains(string)) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static String nv(int n2) {
        efa efa2 = (efa)eNu.get(n2);
        if (efa2 == null) {
            dkh.c(5, "SFSkillFunctionConstants", "getSkillFunctionName() SkillFunctionType is invalid.");
            return null;
        }
        return efa2.Name;
    }

    public static int hG(String string) {
        if (string == null) {
            dkh.c(5, "SFSkillFunctionConstants", "getSkillFunctionType() SkillFunctionName is null.");
            return -1;
        }
        efa efa2 = (efa)eNu.get(string);
        if (efa2 != null) {
            return efa2.Type;
        }
        if (string.contains(eNt)) {
            return dzg.hH(string);
        }
        dkh.c(5, "SFSkillFunctionConstants", "getSkillFunctionType() SkillFunctionName '" + string + "' is invalid.");
        return -1;
    }

    public static boolean pC(int n2) {
        return (n2 & 0xF00) == 1536;
    }

    public static boolean pD(int n2) {
        if (n2 == arc.aUp) {
            return true;
        }
        if (n2 == arc.aUq) {
            return true;
        }
        return n2 == arc.aUr;
    }

    private static int hH(String string) {
        if (string == null) {
            dkh.c(5, "SFSkillConstants", "getConstraintSkillFunctionType() SkillFunctionName is null.");
            return -1;
        }
        Integer n2 = (Integer)eNu.get(string);
        if (n2 != null) {
            return n2;
        }
        int n3 = string.indexOf(eNt);
        if (n3 < 5) {
            dkh.c(5, "SFSkillConstants", "getConstraintSkillFunctionType() SkillFunctionName '" + string + "' is invalid.");
            return -1;
        }
        String string2 = string.substring(0, n3);
        SFConstraintConstants$ConstraintTypes sFConstraintConstants$ConstraintTypes = SFConstraintConstants$ConstraintTypes.getConstraintType(string2);
        if (sFConstraintConstants$ConstraintTypes == null) {
            dkh.c(5, "SFSkillConstants", "getConstraintSkillFunctionType() ConstraintName '" + string2 + "' is invalid.");
            return -1;
        }
        String string3 = string.substring(n3 + eNt.length());
        int n4 = dzg.hG(string3);
        if (n4 <= 0) {
            dkh.c(5, "SFSkillConstants", "getConstraintSkillFunctionType() SkillFunctionName '" + string3 + "' is invalid.");
            return -1;
        }
        int n5 = sFConstraintConstants$ConstraintTypes.ordinal() << 8 | n4;
        dzg.axX().r(n5, string);
        return n5;
    }

    private dzg() {
    }
}

