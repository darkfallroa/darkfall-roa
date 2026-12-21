// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.modifier;

public enum SFGUIModifierType {
    OPACITY_LOCAL,
    OPACITY_CASCADING,
    COLOR_LOCAL,
    COLOR_CASCADING,
    COLOR_RED_LOCAL,
    COLOR_RED_CASCADING,
    COLOR_GREEN_LOCAL,
    COLOR_GREEN_CASCADING,
    COLOR_BLUE_LOCAL,
    COLOR_BLUE_CASCADING,
    POSITION_X,
    POSITION_Y;


    public final boolean isCascading() {
        switch (this) {
            case OPACITY_CASCADING: 
            case COLOR_CASCADING: 
            case COLOR_RED_CASCADING: 
            case COLOR_GREEN_CASCADING: 
            case COLOR_BLUE_CASCADING: {
                return true;
            }
        }
        return false;
    }
}

