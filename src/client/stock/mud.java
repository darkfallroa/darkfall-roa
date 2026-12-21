// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.crafting.SFFilterRule$AttributeConfigTypes;

class mud {
    static final /* synthetic */ int[] bnhq;

    static {
        bnhq = new int[SFFilterRule$AttributeConfigTypes.values().length];
        try {
            mud.bnhq[SFFilterRule$AttributeConfigTypes.ALL_ATTRIBUTES.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mud.bnhq[SFFilterRule$AttributeConfigTypes.ONLY_REQUIRED_AND_PROTECTION_ATTRIBUTES.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            mud.bnhq[SFFilterRule$AttributeConfigTypes.ONLY_REQUIRED_ATTRIBUTES.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

