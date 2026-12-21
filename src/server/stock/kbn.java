// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIInventoryManager$SFAIInventoryRequestType;

class kbn {
    static final /* synthetic */ int[] jYN;

    static {
        jYN = new int[SFAIInventoryManager$SFAIInventoryRequestType.values().length];
        try {
            kbn.jYN[SFAIInventoryManager$SFAIInventoryRequestType.ATTACH.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbn.jYN[SFAIInventoryManager$SFAIInventoryRequestType.DETACH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbn.jYN[SFAIInventoryManager$SFAIInventoryRequestType.USE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbn.jYN[SFAIInventoryManager$SFAIInventoryRequestType.CONSUME.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbn.jYN[SFAIInventoryManager$SFAIInventoryRequestType.SHEATHE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kbn.jYN[SFAIInventoryManager$SFAIInventoryRequestType.UNSHEATHE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

