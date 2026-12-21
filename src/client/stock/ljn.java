// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.util.SFGUIClipType;
import spenefett.hid.gui.util.SFGUIHorizontalAlignment;
import spenefett.hid.gui.util.SFGUISpriteSizeMode;
import spenefett.hid.gui.util.SFGUIVerticalAlignment;

class ljn {
    static final /* synthetic */ int[] bchz;
    static final /* synthetic */ int[] bcia;
    static final /* synthetic */ int[] bcib;
    static final /* synthetic */ int[] bcic;

    static {
        bcic = new int[SFGUIClipType.values().length];
        try {
            ljn.bcic[SFGUIClipType.CLIP_NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bcic[SFGUIClipType.CLIP_PARENT_ALL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bcic[SFGUIClipType.CLIP_PARENT_CLIENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bcib = new int[SFGUIVerticalAlignment.values().length];
        try {
            ljn.bcib[SFGUIVerticalAlignment.VERTICAL_TOP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bcib[SFGUIVerticalAlignment.VERTICAL_CENTRE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bcib[SFGUIVerticalAlignment.VERTICAL_BOTTOM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bcia = new int[SFGUIHorizontalAlignment.values().length];
        try {
            ljn.bcia[SFGUIHorizontalAlignment.HORIZONTAL_LEFT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bcia[SFGUIHorizontalAlignment.HORIZONTAL_CENTRE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bcia[SFGUIHorizontalAlignment.HORIZONTAL_RIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bchz = new int[SFGUISpriteSizeMode.values().length];
        try {
            ljn.bchz[SFGUISpriteSizeMode.NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bchz[SFGUISpriteSizeMode.AUTOSIZE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bchz[SFGUISpriteSizeMode.FIXED_SCALE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bchz[SFGUISpriteSizeMode.STRETCH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ljn.bchz[SFGUISpriteSizeMode.STRETCH_KEEP_RATIO.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

