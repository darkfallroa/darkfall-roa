// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.objectspace;

public final class SFEngineRelation$States
extends Enum {
    public static final /* enum */ SFEngineRelation$States AWAITING_CREATION = new SFEngineRelation$States("AWAITING_CREATION", 0);
    public static final /* enum */ SFEngineRelation$States AWAITING_CREATION_RESPONSE = new SFEngineRelation$States("AWAITING_CREATION_RESPONSE", 1);
    public static final /* enum */ SFEngineRelation$States CREATED = new SFEngineRelation$States("CREATED", 2);
    public static final /* enum */ SFEngineRelation$States FAILED_TO_BE_CREATED = new SFEngineRelation$States("FAILED_TO_BE_CREATED", 3);
    public static final /* enum */ SFEngineRelation$States REMOVED = new SFEngineRelation$States("REMOVED", 4);
    private static final /* synthetic */ SFEngineRelation$States[] aafc;

    public static SFEngineRelation$States[] values() {
        return (SFEngineRelation$States[])aafc.clone();
    }

    public static SFEngineRelation$States valueOf(String string) {
        return Enum.valueOf(SFEngineRelation$States.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEngineRelation$States() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFEngineRelation$States[] kba() {
        return new SFEngineRelation$States[]{AWAITING_CREATION, AWAITING_CREATION_RESPONSE, CREATED, FAILED_TO_BE_CREATED, REMOVED};
    }

    static {
        aafc = SFEngineRelation$States.kba();
    }
}

