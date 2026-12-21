// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public abstract class cjb
extends cjc {
    protected boolean plc = false;
    protected String gpx = null;

    public cjb(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        this.ObjectType = 13;
    }

    public final String gar() {
        return this.gpx;
    }

    public final void amq(String string) {
        this.gpx = string;
    }

    @Override
    public final boolean gas() {
        return this.plc;
    }

    @Override
    public void aac(cjc cjc2) {
        super.aac(cjc2);
        cjb cjb2 = (cjb)cjc2;
        cjb2.amq(this.gpx);
    }
}

