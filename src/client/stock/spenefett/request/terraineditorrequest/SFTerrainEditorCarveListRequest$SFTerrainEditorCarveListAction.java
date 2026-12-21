// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.request.terraineditorrequest;

public final class SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction
extends Enum {
    public static final /* enum */ SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction CARVE_LIST_QUERY = new SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction("CARVE_LIST_QUERY", 0);
    public static final /* enum */ SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction CARVE_LIST_REMOVE = new SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction("CARVE_LIST_REMOVE", 1);
    private static final /* synthetic */ SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction[] cxgz;

    public static SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction[] values() {
        return (SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction[])cxgz.clone();
    }

    public static SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction valueOf(String string) {
        return Enum.valueOf(SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction[] yrg() {
        return new SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction[]{CARVE_LIST_QUERY, CARVE_LIST_REMOVE};
    }

    static {
        cxgz = SFTerrainEditorCarveListRequest$SFTerrainEditorCarveListAction.yrg();
    }
}

