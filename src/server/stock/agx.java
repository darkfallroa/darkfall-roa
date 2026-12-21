// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class agx {
    public static final String avG = "A";
    public static final String avH = "CSC";
    public static final String avI = "CRAFTING";
    public static final String avJ = "EXT";
    public static final String avK = "GRSE";
    public static final String avL = "GRSL";
    public static final String avM = "GRSP";
    public static final String avN = "GSF";
    public static final String avO = "GSL";
    public static final String avP = "GSP";
    public static final String avQ = "GC";
    public static final String avR = "IF";
    public static final String avS = "MAX";
    public static final String avT = "MIN";
    public static final String avU = "PG";
    public static final String avV = "PGV";
    public static final String avW = "SE";
    public static final String avX = "SF";
    public static final String avY = "SL";
    public static final String avZ = "SP";
    public static final String awa = "STP";
    public static final String awb = "SC";
    public static final String awc = "TS";
    public static final String awd = "WI";
    public static final String awe = "WIC";
    public static final String awf = "CraftingSkillLevel";
    public static final String awg = "RecipeDifficulty";
    public static final String awh = "RecipeDurationMultiplier";
    public static final String awi = "Class_Start";
    public static final String awj = "Class_End";
    public static final String awk = "Class_Compute_SF";
    public static final String awl = "Class_Compute_GSF";
    public static final String awm = "Class_Compute_CSF";
    public static final String awn = "Class_Contains_SF";
    public static final String awo = "Class_Contains_ASF";
    public static final String awp = "Class_Contains_ASF_End";
    public static final String awq = "Skill_Case_Start";
    public static final String awr = "Skill_Case_End";
    public static final String aws = "Function_Case_Contains";
    public static final String awt = "Function_Case_SF";
    public static final String awu = "Function_Case_GSF";
    public static final String awv = "Function_Case_ACSF";
    public static final String aww = "Class_Compute_1";
    public static final String awx = "Class_Compute_2";
    public static final String awy = "Class_Compute_2_End";
    public static final String awz = "Function_Case_Compute_1";
    public static final String awA = "Function_Case_Compute_2";
    public static final String awB = "Function_Validate";
    public static final String awC = "gamelogicfunction_code_blocks.txt";
    public static final String awD = "playerfunction_code_blocks.txt";
    public static final String awE = "skillfunction_code_blocks.txt";

    public static boolean bW(String string) {
        if (string.equalsIgnoreCase(avG) || string.equalsIgnoreCase(avI) || string.equalsIgnoreCase(avJ) || string.equalsIgnoreCase(avK) || string.equalsIgnoreCase(avL) || string.equalsIgnoreCase(avM) || string.equalsIgnoreCase(avN) || string.equalsIgnoreCase(avO) || string.equalsIgnoreCase(avP) || string.equalsIgnoreCase(avQ) || string.equalsIgnoreCase(avU) || string.equalsIgnoreCase(avV) || string.equalsIgnoreCase(avW) || string.equalsIgnoreCase(avX) || string.equalsIgnoreCase(avY) || string.equalsIgnoreCase(avZ) || string.equalsIgnoreCase(awa) || string.equalsIgnoreCase(awb) || string.equalsIgnoreCase(awd) || string.equalsIgnoreCase(awe)) {
            return false;
        }
        if (string.equalsIgnoreCase(avH) || string.equalsIgnoreCase(avR) || string.equalsIgnoreCase(avS) || string.equalsIgnoreCase(avT) || string.equalsIgnoreCase(awc)) {
            return true;
        }
        dkh.c(5, "SFFunctionGeneratorConstants", "permitsSubExpression() Keyword is invalid: " + string);
        return false;
    }

    private agx() {
    }
}

