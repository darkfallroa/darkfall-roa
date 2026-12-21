// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.request.terraineditorrequest;

public final class SFTerrainEditorSetBrushRequest$SFTerrainEditorMode
extends Enum {
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorMode MODE_GEOMETRY = new SFTerrainEditorSetBrushRequest$SFTerrainEditorMode("MODE_GEOMETRY", 0);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorMode MODE_MATERIALS = new SFTerrainEditorSetBrushRequest$SFTerrainEditorMode("MODE_MATERIALS", 1);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorMode MODE_AUDIO = new SFTerrainEditorSetBrushRequest$SFTerrainEditorMode("MODE_AUDIO", 2);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorMode MODE_CAVE = new SFTerrainEditorSetBrushRequest$SFTerrainEditorMode("MODE_CAVE", 3);
    private static final /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorMode[] bmqb;

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorMode[] values() {
        return (SFTerrainEditorSetBrushRequest$SFTerrainEditorMode[])bmqb.clone();
    }

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorMode valueOf(String string) {
        return Enum.valueOf(SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTerrainEditorSetBrushRequest$SFTerrainEditorMode() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorMode[] rls() {
        return new SFTerrainEditorSetBrushRequest$SFTerrainEditorMode[]{MODE_GEOMETRY, MODE_MATERIALS, MODE_AUDIO, MODE_CAVE};
    }

    static {
        bmqb = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.rls();
    }
}

