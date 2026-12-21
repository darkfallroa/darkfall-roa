// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class lrj {
    public static final int beng = 20;
    private Map benh = new lrl(this, 20, 0.75f, 20);

    public boolean aab(String object, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes != null) {
            object = (String)object + sFMeshObjectConstants$MeshTypes.name();
        }
        return this.benh.containsKey(object);
    }

    public void aaa(String object, cjb cjb2, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes != null) {
            object = (String)object + sFMeshObjectConstants$MeshTypes.name();
        }
        if (this.benh.containsKey(object)) {
            return;
        }
        lrk lrk2 = new lrk(this, cjb2);
        this.benh.put(object, lrk2);
    }

    public cjb aac(String object, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        lrk lrk2;
        if (sFMeshObjectConstants$MeshTypes != null) {
            object = (String)object + sFMeshObjectConstants$MeshTypes.name();
        }
        if ((lrk2 = (lrk)this.benh.get(object)) == null) {
            return null;
        }
        return (cjb)lrk2.beni.gbd();
    }
}

