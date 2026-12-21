// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.request.terraineditorrequest;

public final class SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType
extends Enum {
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType BRUSH_ADD = new SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType("BRUSH_ADD", 0);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType BRUSH_FLATTEN = new SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType("BRUSH_FLATTEN", 1);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType BRUSH_SMOOTH = new SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType("BRUSH_SMOOTH", 2);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType BRUSH_MOVE = new SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType("BRUSH_MOVE", 3);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType BRUSH_SET = new SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType("BRUSH_SET", 4);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType BRUSH_SELECT = new SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType("BRUSH_SELECT", 5);
    private static final /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType[] bmpz;

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType[] values() {
        return (SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType[])bmpz.clone();
    }

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType valueOf(String string) {
        return Enum.valueOf(SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType[] rlq() {
        return new SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType[]{BRUSH_ADD, BRUSH_FLATTEN, BRUSH_SMOOTH, BRUSH_MOVE, BRUSH_SET, BRUSH_SELECT};
    }

    static {
        bmpz = SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType.rlq();
    }
}

