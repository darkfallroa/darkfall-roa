// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.request.terraineditorrequest;

public final class SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp
extends Enum {
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp CAVE_SUBTRACT = new SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp("CAVE_SUBTRACT", 0);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp CAVE_ADD = new SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp("CAVE_ADD", 1);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp CAVE_SMOOTH = new SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp("CAVE_SMOOTH", 2);
    private static final /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp[] cxhe;

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp[] values() {
        return (SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp[])cxhe.clone();
    }

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp valueOf(String string) {
        return Enum.valueOf(SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp[] yrh() {
        return new SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp[]{CAVE_SUBTRACT, CAVE_ADD, CAVE_SMOOTH};
    }

    static {
        cxhe = SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp.yrh();
    }
}

