// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.hid.gui.modifier;

public final class SFGUIModifierType
extends Enum {
    public static final /* enum */ SFGUIModifierType OPACITY_LOCAL = new SFGUIModifierType("OPACITY_LOCAL", 0);
    public static final /* enum */ SFGUIModifierType OPACITY_CASCADING = new SFGUIModifierType("OPACITY_CASCADING", 1);
    public static final /* enum */ SFGUIModifierType COLOR_LOCAL = new SFGUIModifierType("COLOR_LOCAL", 2);
    public static final /* enum */ SFGUIModifierType COLOR_CASCADING = new SFGUIModifierType("COLOR_CASCADING", 3);
    public static final /* enum */ SFGUIModifierType COLOR_RED_LOCAL = new SFGUIModifierType("COLOR_RED_LOCAL", 4);
    public static final /* enum */ SFGUIModifierType COLOR_RED_CASCADING = new SFGUIModifierType("COLOR_RED_CASCADING", 5);
    public static final /* enum */ SFGUIModifierType COLOR_GREEN_LOCAL = new SFGUIModifierType("COLOR_GREEN_LOCAL", 6);
    public static final /* enum */ SFGUIModifierType COLOR_GREEN_CASCADING = new SFGUIModifierType("COLOR_GREEN_CASCADING", 7);
    public static final /* enum */ SFGUIModifierType COLOR_BLUE_LOCAL = new SFGUIModifierType("COLOR_BLUE_LOCAL", 8);
    public static final /* enum */ SFGUIModifierType COLOR_BLUE_CASCADING = new SFGUIModifierType("COLOR_BLUE_CASCADING", 9);
    public static final /* enum */ SFGUIModifierType POSITION_X = new SFGUIModifierType("POSITION_X", 10);
    public static final /* enum */ SFGUIModifierType POSITION_Y = new SFGUIModifierType("POSITION_Y", 11);
    private static final /* synthetic */ SFGUIModifierType[] bcky;

    public static SFGUIModifierType[] values() {
        return (SFGUIModifierType[])bcky.clone();
    }

    public static SFGUIModifierType valueOf(String string) {
        return Enum.valueOf(SFGUIModifierType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGUIModifierType() {
        void var2_-1;
        void var1_-1;
    }

    public final boolean isCascading() {
        switch (this.ordinal()) {
            case 1: 
            case 3: 
            case 5: 
            case 7: 
            case 9: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFGUIModifierType[] qea() {
        return new SFGUIModifierType[]{OPACITY_LOCAL, OPACITY_CASCADING, COLOR_LOCAL, COLOR_CASCADING, COLOR_RED_LOCAL, COLOR_RED_CASCADING, COLOR_GREEN_LOCAL, COLOR_GREEN_CASCADING, COLOR_BLUE_LOCAL, COLOR_BLUE_CASCADING, POSITION_X, POSITION_Y};
    }

    static {
        bcky = SFGUIModifierType.qea();
    }
}

