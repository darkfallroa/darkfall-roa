// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.util.SFGUIClipType;
import spenefett.hid.gui.util.SFGUIHorizontalAlignment;
import spenefett.hid.gui.util.SFGUISpriteSizeMode;
import spenefett.hid.gui.util.SFGUIVerticalAlignment;

class azy {
    static final /* synthetic */ int[] bsc;
    static final /* synthetic */ int[] bsd;
    static final /* synthetic */ int[] bse;
    static final /* synthetic */ int[] bsf;

    static {
        bsf = new int[SFGUIClipType.values().length];
        try {
            azy.bsf[SFGUIClipType.CLIP_NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsf[SFGUIClipType.CLIP_PARENT_ALL.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsf[SFGUIClipType.CLIP_PARENT_CLIENT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bse = new int[SFGUIVerticalAlignment.values().length];
        try {
            azy.bse[SFGUIVerticalAlignment.VERTICAL_TOP.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bse[SFGUIVerticalAlignment.VERTICAL_CENTRE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bse[SFGUIVerticalAlignment.VERTICAL_BOTTOM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bsd = new int[SFGUIHorizontalAlignment.values().length];
        try {
            azy.bsd[SFGUIHorizontalAlignment.HORIZONTAL_LEFT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsd[SFGUIHorizontalAlignment.HORIZONTAL_CENTRE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsd[SFGUIHorizontalAlignment.HORIZONTAL_RIGHT.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        bsc = new int[SFGUISpriteSizeMode.values().length];
        try {
            azy.bsc[SFGUISpriteSizeMode.NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsc[SFGUISpriteSizeMode.AUTOSIZE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsc[SFGUISpriteSizeMode.FIXED_SCALE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsc[SFGUISpriteSizeMode.STRETCH.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            azy.bsc[SFGUISpriteSizeMode.STRETCH_KEEP_RATIO.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

