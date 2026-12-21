// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.request.terraineditorrequest;

import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest$SFTerrainEditorMode;
import spenefett.util.SFGUID;

public class SFTerrainEditorSetBrushRequest
extends mom {
    public float Radius = 0.0f;
    public float jij = 0.0f;
    public SFGUID[] bmpo = null;
    public int bmpp = SFTerrainEditorSetBrushRequest$SFTerrainEditorBrushType.BRUSH_ADD.ordinal();
    public float zoc = 400.0f;
    public boolean bmpq = false;
    public int bmpr = SFTerrainEditorSetBrushRequest$SFTerrainEditorCurveType.CURVE_SQUARE.ordinal();
    public boolean bmps = false;
    public boolean bmpt = true;
    public boolean bmpu = false;
    public int bmpv = 0;
    public int bmpw = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_GEOMETRY.ordinal();
    public int cxha = SFTerrainEditorSetBrushRequest$SFTerrainEditorCaveOp.CAVE_SUBTRACT.ordinal();
    public float cxhb = 0.0f;
    public boolean cxhc = false;
    public int bmpx = -1;
    public int bmpy = 255;
    public float cxhd = 1.0f;

    public SFTerrainEditorSetBrushRequest() {
        this.clt(4097);
    }
}

