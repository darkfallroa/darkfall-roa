// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public abstract class fr
extends bdf {
    protected boolean jE = false;
    protected String jF = null;

    public fr(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        this.ObjectType = 13;
    }

    public final String dX() {
        return this.jF;
    }

    public final void B(String string) {
        this.jF = string;
    }

    @Override
    public final boolean dY() {
        return this.jE;
    }

    @Override
    protected void a(bdf bdf2) {
        super.a(bdf2);
        fr fr2 = (fr)bdf2;
        fr2.B(this.jF);
    }
}

