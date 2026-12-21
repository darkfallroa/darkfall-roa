// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mun {
    public static final String bnip = "A";
    public static final String bniq = "CSC";
    public static final String bnir = "CRAFTING";
    public static final String bnis = "EXT";
    public static final String bnit = "GRSE";
    public static final String bniu = "GRSL";
    public static final String bniv = "GRSP";
    public static final String bniw = "GSF";
    public static final String bnix = "GSL";
    public static final String bniy = "GSP";
    public static final String bniz = "GC";
    public static final String bnja = "IF";
    public static final String bnjb = "MAX";
    public static final String bnjc = "MIN";
    public static final String bnjd = "PG";
    public static final String bnje = "PGV";
    public static final String bnjf = "SE";
    public static final String bnjg = "SF";
    public static final String bnjh = "SL";
    public static final String bnji = "SP";
    public static final String bnjj = "STP";
    public static final String bnjk = "SC";
    public static final String bnjl = "TS";
    public static final String bnjm = "WI";
    public static final String bnjn = "WIC";
    public static final String bnjo = "CraftingSkillLevel";
    public static final String bnjp = "RecipeDifficulty";
    public static final String bnjq = "RecipeDurationMultiplier";
    public static final String bnjr = "Class_Start";
    public static final String bnjs = "Class_End";
    public static final String bnjt = "Class_Compute_SF";
    public static final String bnju = "Class_Compute_GSF";
    public static final String bnjv = "Class_Compute_CSF";
    public static final String bnjw = "Class_Contains_SF";
    public static final String bnjx = "Class_Contains_ASF";
    public static final String bnjy = "Class_Contains_ASF_End";
    public static final String bnjz = "Skill_Case_Start";
    public static final String bnka = "Skill_Case_End";
    public static final String bnkb = "Function_Case_Contains";
    public static final String bnkc = "Function_Case_SF";
    public static final String bnkd = "Function_Case_GSF";
    public static final String bnke = "Function_Case_ACSF";
    public static final String bnkf = "Class_Compute_1";
    public static final String bnkg = "Class_Compute_2";
    public static final String bnkh = "Class_Compute_2_End";
    public static final String bnki = "Function_Case_Compute_1";
    public static final String bnkj = "Function_Case_Compute_2";
    public static final String bnkk = "Function_Validate";
    public static final String bnkl = "gamelogicfunction_code_blocks.txt";
    public static final String bnkm = "playerfunction_code_blocks.txt";
    public static final String bnkn = "skillfunction_code_blocks.txt";

    public static boolean bni(String string) {
        if (string.equalsIgnoreCase(bnip) || string.equalsIgnoreCase(bnir) || string.equalsIgnoreCase(bnis) || string.equalsIgnoreCase(bnit) || string.equalsIgnoreCase(bniu) || string.equalsIgnoreCase(bniv) || string.equalsIgnoreCase(bniw) || string.equalsIgnoreCase(bnix) || string.equalsIgnoreCase(bniy) || string.equalsIgnoreCase(bniz) || string.equalsIgnoreCase(bnjd) || string.equalsIgnoreCase(bnje) || string.equalsIgnoreCase(bnjf) || string.equalsIgnoreCase(bnjg) || string.equalsIgnoreCase(bnjh) || string.equalsIgnoreCase(bnji) || string.equalsIgnoreCase(bnjj) || string.equalsIgnoreCase(bnjk) || string.equalsIgnoreCase(bnjm) || string.equalsIgnoreCase(bnjn)) {
            return false;
        }
        if (string.equalsIgnoreCase(bniq) || string.equalsIgnoreCase(bnja) || string.equalsIgnoreCase(bnjb) || string.equalsIgnoreCase(bnjc) || string.equalsIgnoreCase(bnjl)) {
            return true;
        }
        nhv.aav(5, "SFFunctionGeneratorConstants", "permitsSubExpression() Keyword is invalid: " + string);
        return false;
    }

    private mun() {
    }
}

