// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class fyi
extends bdf {
    private boolean jE = false;

    public fyi(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public final boolean dY() {
        return this.jE;
    }

    @Override
    public final boolean isServerObject() {
        return false;
    }

    @Override
    protected void nX() {
        assert (this.GUID != null);
        this.ckF = this.GUID;
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        adf2.di(64);
        adf2.c(this.ckF);
        adf2.i(this.GUID);
        adf2.bt(this.FileName);
        adf2.aH(true);
        adf2.bD("");
        adf2.bC("");
        adf2.setPosition(this.Position);
        adf2.setRotation(this.Rotation);
        adf2.setObjectType(this.ResourceType);
        this.MessageDelegator.a(adf2);
    }

    @Override
    protected void nY() {
        this.jE = true;
    }
}

