// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.modifier.SFGUIModifierType;
import spenefett.hid.gui.util.SFGUIClipType;

class lji {
    static final /* synthetic */ int[] bchi;
    static final /* synthetic */ int[] bchj;

    static {
        bchj = new int[SFGUIClipType.values().length];
        try {
            lji.bchj[SFGUIClipType.CLIP_NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchj[SFGUIClipType.CLIP_PARENT_ALL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchj[SFGUIClipType.CLIP_PARENT_CLIENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bchi = new int[SFGUIModifierType.values().length];
        try {
            lji.bchi[SFGUIModifierType.OPACITY_LOCAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.OPACITY_CASCADING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_LOCAL.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_CASCADING.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_RED_LOCAL.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_RED_CASCADING.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_GREEN_LOCAL.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_GREEN_CASCADING.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_BLUE_LOCAL.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.COLOR_BLUE_CASCADING.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.POSITION_X.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            lji.bchi[SFGUIModifierType.POSITION_Y.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

