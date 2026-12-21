// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;

public class bud
extends biw {
    private emt cRo = null;

    public bud(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.dF(false);
        if (this.cRo != null) {
            this.MessageDelegator.bv(this.cRo.getGUID());
            this.cRo = null;
        }
    }

    @Override
    protected final void Jz() {
        super.Jz();
        this.dF(true);
    }

    private void dF(boolean bl2) {
        SFGUID sFGUID = bvd.cWl;
        cur cur2 = (cur)this.MessageDelegator.a(11056, this.GUID, sFGUID);
        cur2.eai = bl2;
        this.MessageDelegator.w(cur2);
    }

    @Override
    protected void nY() {
        super.nY();
        this.cRo = new emt(this);
        this.cRo.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.cRo);
        this.cRo.xR();
    }

    public final emt WP() {
        return this.cRo;
    }
}

