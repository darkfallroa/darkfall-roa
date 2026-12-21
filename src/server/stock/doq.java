// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class doq {
    public static final int exX = 20;
    private Map dXL = new fh(this, 20, 0.75f, 20);

    public boolean c(String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes != null) {
            string = string + sFMeshObjectConstants$MeshTypes.name();
        }
        return this.dXL.containsKey(string);
    }

    public void a(String string, fr fr2, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes != null) {
            string = string + sFMeshObjectConstants$MeshTypes.name();
        }
        if (this.dXL.containsKey(string)) {
            return;
        }
        jev jev2 = new jev(this, fr2);
        this.dXL.put(string, jev2);
    }

    public fr d(String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        jev jev2;
        if (sFMeshObjectConstants$MeshTypes != null) {
            string = string + sFMeshObjectConstants$MeshTypes.name();
        }
        if ((jev2 = (jev)this.dXL.get(string)) == null) {
            return null;
        }
        return (fr)jev.a(jev2).Jw();
    }
}

