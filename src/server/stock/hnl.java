// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class hnl
extends igg {
    private String ird = "";

    public hnl(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        this.setObjectType(45);
    }

    public String btD() {
        return this.ird;
    }

    public void ma(String string) {
        this.ird = string;
    }
}

