// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;

class agb {
    static final /* synthetic */ int[] cyi;

    static {
        cyi = new int[SFAttributeTypes$AttributeBlockingTypes.values().length];
        try {
            agb.cyi[SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            agb.cyi[SFAttributeTypes$AttributeBlockingTypes.BLOCK_NEGATIVE_CHANGES.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            agb.cyi[SFAttributeTypes$AttributeBlockingTypes.BLOCK_POSITIVE_CHANGES.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            agb.cyi[SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

