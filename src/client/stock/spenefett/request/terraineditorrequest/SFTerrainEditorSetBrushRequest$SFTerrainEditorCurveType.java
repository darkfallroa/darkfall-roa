// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.request.terraineditorrequest;

public final class SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType
extends Enum {
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType CURVE_LINEAR = new SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType("CURVE_LINEAR", 0);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType CURVE_SQUARE = new SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType("CURVE_SQUARE", 1);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType CURVE_INVSQUARE = new SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType("CURVE_INVSQUARE", 2);
    public static final /* enum */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType CURVE_CONSTANT = new SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType("CURVE_CONSTANT", 3);
    private static final /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType[] bmqa;

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType[] values() {
        return (SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType[])bmqa.clone();
    }

    public static SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType valueOf(String string) {
        return Enum.valueOf(SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType[] rlr() {
        return new SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType[]{CURVE_LINEAR, CURVE_SQUARE, CURVE_INVSQUARE, CURVE_CONSTANT};
    }

    static {
        bmqa = SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType.rlr();
    }
}

