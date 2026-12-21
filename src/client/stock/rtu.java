// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;

public class rtu {
    public static final /* synthetic */ int[] crjl;

    static {
        crjl = new int[SFAttributeTypes$DropTypes.values().length];
        try {
            rtu.crjl[SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rtu.crjl[SFAttributeTypes$DropTypes.NO_DROP_ON_DEATH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rtu.crjl[SFAttributeTypes$DropTypes.NO_DROP_ON_EQUIP.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rtu.crjl[SFAttributeTypes$DropTypes.ALWAYS_DROP_IGNORING_RULES.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

