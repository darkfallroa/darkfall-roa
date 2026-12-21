// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.monster.manager;

public final class SFAIInventoryManager$SFAIInventoryRequestType
extends Enum {
    public static final /* enum */ SFAIInventoryManager$SFAIInventoryRequestType ATTACH = new SFAIInventoryManager$SFAIInventoryRequestType("ATTACH", 0);
    public static final /* enum */ SFAIInventoryManager$SFAIInventoryRequestType CONSUME = new SFAIInventoryManager$SFAIInventoryRequestType("CONSUME", 1);
    public static final /* enum */ SFAIInventoryManager$SFAIInventoryRequestType DETACH = new SFAIInventoryManager$SFAIInventoryRequestType("DETACH", 2);
    public static final /* enum */ SFAIInventoryManager$SFAIInventoryRequestType INVALID = new SFAIInventoryManager$SFAIInventoryRequestType("INVALID", 3);
    public static final /* enum */ SFAIInventoryManager$SFAIInventoryRequestType SHEATHE = new SFAIInventoryManager$SFAIInventoryRequestType("SHEATHE", 4);
    public static final /* enum */ SFAIInventoryManager$SFAIInventoryRequestType UNSHEATHE = new SFAIInventoryManager$SFAIInventoryRequestType("UNSHEATHE", 5);
    public static final /* enum */ SFAIInventoryManager$SFAIInventoryRequestType USE = new SFAIInventoryManager$SFAIInventoryRequestType("USE", 6);
    private static final /* synthetic */ SFAIInventoryManager$SFAIInventoryRequestType[] ilk;

    public static SFAIInventoryManager$SFAIInventoryRequestType[] values() {
        return (SFAIInventoryManager$SFAIInventoryRequestType[])ilk.clone();
    }

    public static SFAIInventoryManager$SFAIInventoryRequestType valueOf(String string) {
        return Enum.valueOf(SFAIInventoryManager$SFAIInventoryRequestType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIInventoryManager$SFAIInventoryRequestType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIInventoryManager$SFAIInventoryRequestType[] cxh() {
        return new SFAIInventoryManager$SFAIInventoryRequestType[]{ATTACH, CONSUME, DETACH, INVALID, SHEATHE, UNSHEATHE, USE};
    }

    static {
        ilk = SFAIInventoryManager$SFAIInventoryRequestType.cxh();
    }
}

