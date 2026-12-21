// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGamelogicInfo;

public class bzt {
    public static final float nvf = 1.0f;
    public static final int nvg = 1;
    public static final int nvh = 2;
    public static final int nvi = 4;
    public static final int nvj = 8;
    public static final int nvk = 16;
    public static final int nvl = 32;
    public static final int nvm = 64;
    public static final int nvn = 128;
    public static final int cjqx = 256;
    public static final int cnkm = 512;
    public static final int cnkn = 1024;
    private static final String[] cnko = new String[]{"r_NPC Ork Slayer Master", "r_NPC Human Bound the Ferryman", "r_NPC Dwarf Loota", "r_NPC Dwarf Forty Greybawls", "r_NPC Ork Kelet Roughskin", "r_NPC Ork Tygore Spinebreaker", "r_NPC Ork Dawgone Slayer", "r_NPC Mahirim Sendog", "r_NPC Mahirim Tiikkii Thecharming", "r_NPC Alfar Fleshy", "r_NPC Human Red Chicken"};
    private static final String[] cnkp = new String[]{"Loota", "Forty Greybawls", "Kelet Roughskin", "Tygore Spinebreaker", "Dawgone Slayer", "Sendog", "Tiikkii Thecharming", "Fleshy", "Red Chicken", "Jack", "Linda"};
    private static Map nvo = ner.rzk();

    public static boolean ckp(String string) {
        if (string == null) {
            return false;
        }
        for (String string2 : cnko) {
            if (!string2.equalsIgnoreCase(string.trim())) continue;
            return true;
        }
        return false;
    }

    public static boolean ckq(String string) {
        if (string == null) {
            return false;
        }
        for (String string2 : cnkp) {
            if (!string2.equalsIgnoreCase(string.trim())) continue;
            return true;
        }
        return false;
    }

    public static final String azq(int n) {
        switch (n) {
            case 512: {
                return "SFInteractionSlayerBoardLogic";
            }
            case 1024: {
                return "SFInteractionMasteryTrialsLogic";
            }
            case 1: {
                return "SFInteractionBuyFromPlayerLogic";
            }
            case 2: {
                return "SFInteractionSellToPlayerLogic";
            }
            case 4: {
                return "SFInteractionQuestLogic";
            }
            case 8: {
                return "SFInteractionTrainingLogic";
            }
            case 16: {
                return "SFInteractionChangeStartingWeapon";
            }
            case 32: {
                return "SFInteractionSkillExtension";
            }
            case 64: {
                return "SFInteractionBarber";
            }
            case 128: {
                return "SFInteractionOwnedVendor";
            }
            case 256: {
                return "Repair";
            }
        }
        return "Undefined interactionlogic";
    }

    public static void aab(String string, float f) {
        int n = SFGamelogicInfo.sbz().arm(string);
        if (n <= 0) {
            return;
        }
        if (f < 1.0f || f > 100.0f) {
            return;
        }
        nvo.put(n, Float.valueOf(f));
    }

    public static float azr(int n) {
        Float f = (Float)nvo.get(n);
        return f == null ? 1.0f : f.floatValue();
    }

    private bzt() {
    }
}

