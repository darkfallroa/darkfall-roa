// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.structure;

public final class SFBuildingStructure$OperationSubType
extends Enum {
    public static final /* enum */ SFBuildingStructure$OperationSubType OPEN_GATE = new SFBuildingStructure$OperationSubType("OPEN_GATE", 0);
    public static final /* enum */ SFBuildingStructure$OperationSubType CLOSE_GATE = new SFBuildingStructure$OperationSubType("CLOSE_GATE", 1);
    public static final /* enum */ SFBuildingStructure$OperationSubType ADD_ADDON = new SFBuildingStructure$OperationSubType("ADD_ADDON", 2);
    private static final /* synthetic */ SFBuildingStructure$OperationSubType[] yrl;

    public static SFBuildingStructure$OperationSubType[] values() {
        return (SFBuildingStructure$OperationSubType[])yrl.clone();
    }

    public static SFBuildingStructure$OperationSubType valueOf(String string) {
        return Enum.valueOf(SFBuildingStructure$OperationSubType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFBuildingStructure$OperationSubType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFBuildingStructure$OperationSubType[] jip() {
        return new SFBuildingStructure$OperationSubType[]{OPEN_GATE, CLOSE_GATE, ADD_ADDON};
    }

    static {
        yrl = SFBuildingStructure$OperationSubType.jip();
    }
}

