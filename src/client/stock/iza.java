// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$LAWLESS_SETTINGS;
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$SESSIONSTATE;

class iza {
    static final /* synthetic */ int[] asuf;
    static final /* synthetic */ int[] asug;

    static {
        asug = new int[SFManagerForTerritoryControl$SESSIONSTATE.values().length];
        try {
            iza.asug[SFManagerForTerritoryControl$SESSIONSTATE.GOOD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iza.asug[SFManagerForTerritoryControl$SESSIONSTATE.EVIL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        asuf = new int[SFManagerForTerritoryControl$LAWLESS_SETTINGS.values().length];
        try {
            iza.asuf[SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWLESS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iza.asuf[SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWLESS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            iza.asuf[SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWFUL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

