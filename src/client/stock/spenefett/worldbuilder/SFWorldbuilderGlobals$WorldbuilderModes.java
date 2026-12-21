// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder;

public final class SFWorldbuilderGlobals$WorldbuilderModes
extends Enum {
    public static final /* enum */ SFWorldbuilderGlobals$WorldbuilderModes CAMERA_CONTROL = new SFWorldbuilderGlobals$WorldbuilderModes("CAMERA_CONTROL", 0);
    public static final /* enum */ SFWorldbuilderGlobals$WorldbuilderModes OBJECT_CONTROL = new SFWorldbuilderGlobals$WorldbuilderModes("OBJECT_CONTROL", 1);
    public static final /* enum */ SFWorldbuilderGlobals$WorldbuilderModes TERRAIN_EDIT = new SFWorldbuilderGlobals$WorldbuilderModes("TERRAIN_EDIT", 2);
    public static final /* enum */ SFWorldbuilderGlobals$WorldbuilderModes ATTACHPOINT_EDIT = new SFWorldbuilderGlobals$WorldbuilderModes("ATTACHPOINT_EDIT", 3);
    public static final /* enum */ SFWorldbuilderGlobals$WorldbuilderModes PAINT_VEGETATION = new SFWorldbuilderGlobals$WorldbuilderModes("PAINT_VEGETATION", 4);
    public static final /* enum */ SFWorldbuilderGlobals$WorldbuilderModes PAINT_OBJECT = new SFWorldbuilderGlobals$WorldbuilderModes("PAINT_OBJECT", 5);
    public static final /* enum */ SFWorldbuilderGlobals$WorldbuilderModes TERRAIN_EDIT_MESH = new SFWorldbuilderGlobals$WorldbuilderModes("TERRAIN_EDIT_MESH", 6);
    private static final /* synthetic */ SFWorldbuilderGlobals$WorldbuilderModes[] bvyz;

    public static SFWorldbuilderGlobals$WorldbuilderModes[] values() {
        return (SFWorldbuilderGlobals$WorldbuilderModes[])bvyz.clone();
    }

    public static SFWorldbuilderGlobals$WorldbuilderModes valueOf(String string) {
        return Enum.valueOf(SFWorldbuilderGlobals$WorldbuilderModes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFWorldbuilderGlobals$WorldbuilderModes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFWorldbuilderGlobals$WorldbuilderModes[] syi() {
        return new SFWorldbuilderGlobals$WorldbuilderModes[]{CAMERA_CONTROL, OBJECT_CONTROL, TERRAIN_EDIT, ATTACHPOINT_EDIT, PAINT_VEGETATION, PAINT_OBJECT, TERRAIN_EDIT_MESH};
    }

    static {
        bvyz = SFWorldbuilderGlobals$WorldbuilderModes.syi();
    }
}

