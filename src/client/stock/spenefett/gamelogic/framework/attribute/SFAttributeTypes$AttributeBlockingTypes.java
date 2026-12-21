// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.attribute;

public final class SFAttributeTypes$AttributeBlockingTypes
extends Enum {
    public static final /* enum */ SFAttributeTypes$AttributeBlockingTypes BLOCK_ALL_CHANGES = new SFAttributeTypes$AttributeBlockingTypes("BLOCK_ALL_CHANGES", 0);
    public static final /* enum */ SFAttributeTypes$AttributeBlockingTypes BLOCK_NEGATIVE_CHANGES = new SFAttributeTypes$AttributeBlockingTypes("BLOCK_NEGATIVE_CHANGES", 1);
    public static final /* enum */ SFAttributeTypes$AttributeBlockingTypes BLOCK_NOTHING = new SFAttributeTypes$AttributeBlockingTypes("BLOCK_NOTHING", 2);
    public static final /* enum */ SFAttributeTypes$AttributeBlockingTypes BLOCK_POSITIVE_CHANGES = new SFAttributeTypes$AttributeBlockingTypes("BLOCK_POSITIVE_CHANGES", 3);
    private static final /* synthetic */ SFAttributeTypes$AttributeBlockingTypes[] cxd;

    public static SFAttributeTypes$AttributeBlockingTypes[] values() {
        return (SFAttributeTypes$AttributeBlockingTypes[])cxd.clone();
    }

    public static SFAttributeTypes$AttributeBlockingTypes valueOf(String string) {
        return Enum.valueOf(SFAttributeTypes$AttributeBlockingTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAttributeTypes$AttributeBlockingTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAttributeTypes$AttributeBlockingTypes[] any() {
        return new SFAttributeTypes$AttributeBlockingTypes[]{BLOCK_ALL_CHANGES, BLOCK_NEGATIVE_CHANGES, BLOCK_NOTHING, BLOCK_POSITIVE_CHANGES};
    }

    static {
        cxd = SFAttributeTypes$AttributeBlockingTypes.any();
    }
}

