// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class SFHudBarLayout$Slot
extends Enum {
    public static final /* enum */ SFHudBarLayout$Slot CASTING = new SFHudBarLayout$Slot("CASTING", 0, "Casting", 0, -80, 300, 16);
    public static final /* enum */ SFHudBarLayout$Slot ACTION = new SFHudBarLayout$Slot("ACTION", 1, "Action", 0, -60, 300, 16);
    public static final /* enum */ SFHudBarLayout$Slot STATUS = new SFHudBarLayout$Slot("STATUS", 2, "Status", 0, 100, 300, 16);
    public final String DisplayName;
    public final int DefaultOffsetX;
    public final int DefaultOffsetY;
    public final int DefaultLength;
    public final int DefaultThickness;
    private static final /* synthetic */ SFHudBarLayout$Slot[] chaj;

    public static SFHudBarLayout$Slot[] values() {
        return (SFHudBarLayout$Slot[])chaj.clone();
    }

    public static SFHudBarLayout$Slot valueOf(String string) {
        return Enum.valueOf(SFHudBarLayout$Slot.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFHudBarLayout$Slot(int n, int n2, int n3) {
        void var7_5;
        void var6_4;
        void var2_-1;
        void var1_-1;
        this.DisplayName = (String)n;
        this.DefaultOffsetX = n2;
        this.DefaultOffsetY = n3;
        this.DefaultLength = var6_4;
        this.DefaultThickness = var7_5;
    }

    private static /* synthetic */ SFHudBarLayout$Slot[] vfu() {
        return new SFHudBarLayout$Slot[]{CASTING, ACTION, STATUS};
    }

    static {
        chaj = SFHudBarLayout$Slot.vfu();
    }
}

