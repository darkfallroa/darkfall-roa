// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;

public class ewe
extends biw {
    public ewe(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.dF(false);
    }

    @Override
    protected final void Jz() {
        beo beo2;
        super.Jz();
        this.dF(true);
        if (this.acg instanceof beo && (beo2 = (beo)this.acg).Kw() != null) {
            beo2.Kw().bQZ();
        }
    }

    private void dF(boolean bl2) {
        SFGUID sFGUID = bvd.cWl;
        cur cur2 = (cur)this.MessageDelegator.a(11056, this.GUID, sFGUID);
        cur2.eai = bl2;
        this.MessageDelegator.w(cur2);
    }
}

