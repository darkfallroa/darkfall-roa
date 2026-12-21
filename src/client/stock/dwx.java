// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;

public class dwx
extends SFAnimatedMeshObjectClient {
    private String oez = "";

    public dwx(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        this.setObjectType(45);
    }

    public String fjx() {
        return this.oez;
    }

    public void aln(String string) {
        this.oez = string;
    }
}

