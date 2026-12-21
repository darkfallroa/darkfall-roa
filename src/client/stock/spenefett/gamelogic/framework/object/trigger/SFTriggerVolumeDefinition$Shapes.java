// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.trigger;

public final class SFTriggerVolumeDefinition$Shapes
extends Enum {
    public static final /* enum */ SFTriggerVolumeDefinition$Shapes SPHERE = new SFTriggerVolumeDefinition$Shapes("SPHERE", 0);
    public static final /* enum */ SFTriggerVolumeDefinition$Shapes BOX = new SFTriggerVolumeDefinition$Shapes("BOX", 1);
    public static final /* enum */ SFTriggerVolumeDefinition$Shapes CYLINDER = new SFTriggerVolumeDefinition$Shapes("CYLINDER", 2);
    private static final /* synthetic */ SFTriggerVolumeDefinition$Shapes[] cqll;

    public static SFTriggerVolumeDefinition$Shapes[] values() {
        return (SFTriggerVolumeDefinition$Shapes[])cqll.clone();
    }

    public static SFTriggerVolumeDefinition$Shapes valueOf(String string) {
        return Enum.valueOf(SFTriggerVolumeDefinition$Shapes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTriggerVolumeDefinition$Shapes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFTriggerVolumeDefinition$Shapes fromString(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.equalsIgnoreCase("CUBOID") || string2.equalsIgnoreCase("CUBE")) {
            return BOX;
        }
        for (SFTriggerVolumeDefinition$Shapes sFTriggerVolumeDefinition$Shapes : (SFTriggerVolumeDefinition$Shapes[])SFTriggerVolumeDefinition$Shapes.class.getEnumConstants()) {
            if (!sFTriggerVolumeDefinition$Shapes.name().equalsIgnoreCase(string2)) continue;
            return sFTriggerVolumeDefinition$Shapes;
        }
        return null;
    }

    private static /* synthetic */ SFTriggerVolumeDefinition$Shapes[] xqp() {
        return new SFTriggerVolumeDefinition$Shapes[]{SPHERE, BOX, CYLINDER};
    }

    static {
        cqll = SFTriggerVolumeDefinition$Shapes.xqp();
    }
}

