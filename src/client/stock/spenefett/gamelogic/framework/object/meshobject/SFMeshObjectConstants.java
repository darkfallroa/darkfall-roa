// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.meshobject;

import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class SFMeshObjectConstants {
    public static final boolean aaa(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes == null) {
            nhv.aav(5, "SFMeshObjectConstants", "isAnimatedMeshObject() MeshType is null.");
            return false;
        }
        switch (sFMeshObjectConstants$MeshTypes.ordinal()) {
            case 1: 
            case 5: 
            case 6: 
            case 7: 
            case 11: 
            case 12: 
            case 13: 
            case 15: 
            case 17: {
                return true;
            }
        }
        return false;
    }

    public static final boolean aab(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes == null) {
            nhv.aav(5, "SFMeshObjectConstants", "usesStreamControllerManager() MeshType is null.");
            return false;
        }
        switch (sFMeshObjectConstants$MeshTypes.ordinal()) {
            case 3: 
            case 5: 
            case 6: 
            case 7: 
            case 11: 
            case 12: 
            case 16: 
            case 17: {
                return true;
            }
        }
        return false;
    }

    private SFMeshObjectConstants() {
    }
}

