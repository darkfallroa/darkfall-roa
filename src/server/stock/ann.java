// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ann {
    public static final float aJX = 1.0f;
    public static final int aJY = 1;
    public static final int aJZ = 2;
    public static final int aKa = 4;
    public static final int aKb = 8;
    public static final int aKc = 16;
    public static final int aKd = 32;
    public static final int aKe = 64;
    public static final int aKf = 128;

    public static final String ez(int n2) {
        switch (n2) {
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
        }
        return "Undefined interactionlogic";
    }

    private ann() {
    }
}

