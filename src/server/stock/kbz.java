// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kbz
extends bdf {
    private boolean jE = false;
    private boolean jYZ = false;
    private fka cvb = null;
    private gng cvc = null;

    public kbz(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        switch (this.ckE) {
            case GENERIC_MESH: 
            case MESH_FOR_CORPSE: 
            case MESH_FOR_GUN: 
            case MESH_FOR_STRUCTURE: {
                break;
            }
            case MESH_FOR_BOAT: {
                this.cvc = cyb.alN();
                break;
            }
            case MESH_FOR_GUNBASE: {
                this.cvc = cyb.alM();
                break;
            }
            case MESH_FOR_WARHULK: {
                this.cvc = cyb.alL();
                break;
            }
            default: {
                return;
            }
        }
    }

    public void NW() {
        this.cvc = cyb.alK();
    }

    public final void nw(boolean bl2) {
        this.jYZ = bl2;
    }

    @Override
    public final boolean dY() {
        return this.jE;
    }

    public final fka NX() {
        return this.cvb;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.jE && this.cvb != null) {
            this.Oa();
        }
    }

    @Override
    public final boolean isServerObject() {
        return true;
    }

    public final void o(jei jei2) {
        assert (this.cvc != null);
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector32 = jei.a(jei2, sFVector3);
        sFVector32.normalize();
        this.cvc.aG(sFVector32);
    }

    @Override
    protected void nX() {
        switch (this.ckE) {
            case GENERIC_MESH: 
            case MESH_FOR_CORPSE: 
            case MESH_FOR_GUN: 
            case MESH_FOR_STRUCTURE: {
                this.NY();
                break;
            }
            case MESH_FOR_BOAT: 
            case MESH_FOR_GUNBASE: 
            case MESH_FOR_WARHULK: {
                this.NZ();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void nY() {
        this.jE = true;
        if (this.cvb != null) {
            this.MessageDelegator.bv(this.cvb.getGUID());
        }
        if (this.jYZ) {
            this.Jx();
        }
    }

    @Override
    protected final void Jz() {
        if (this.cvb == null) {
            this.nY();
            this.Jy();
        } else {
            this.cvb.setGUID(this.MessageDelegator.DT());
            this.cvb.fY(this.Jr());
            this.cvb.fZ(this.getGUID());
            this.cvb.aH(this.Position);
            this.cvb.l(this.Rotation);
            this.cvb.setObjectType(this.ResourceType);
            this.MessageDelegator.a(this.cvb);
            this.cvb.aBl();
        }
    }

    private void NY() {
        assert (this.GUID != null);
        assert (this.Position != null);
        assert (this.Rotation != null);
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        if (this.ckF == null) {
            adf2.di(8);
        } else {
            adf2.di(4);
            adf2.c(this.ckF);
        }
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

    private void NZ() {
        assert (this.GUID != null);
        gws gws2 = (gws)this.MessageDelegator.eh(10);
        gws2.xS(1);
        if (this.ckF == null) {
            gws2.xT(32);
            gws2.c(this.getGUID());
        } else {
            gws2.xT(16);
            gws2.c(this.ckF);
        }
        this.cvc.setPosition(this.Position);
        this.cvc.setRotation(this.Rotation);
        gws2.i(this.GUID);
        gws2.bt(this.FileName);
        gws2.aH(true);
        gws2.bD("");
        gws2.bC("");
        gws2.b(this.cvc);
        this.MessageDelegator.a(gws2);
    }

    private void Oa() {
        assert (!this.jE);
        assert (this.cvb != null);
        if (!this.cvb.aBz() && this.cvb.aBv() && this.cvb.aBB()) {
            this.Position = this.cvb.aBx();
            this.Rotation = this.cvb.aBy();
            this.cvb.gP(true);
            this.nY();
        }
    }
}

