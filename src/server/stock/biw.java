// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class biw
extends fr {
    private final fka cvb = null;
    private gng cvc = null;
    public izg cvd = null;

    public final void a(izg izg2) {
        this.cvd = izg2;
    }

    public biw(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        switch (this.ckE) {
            case GENERIC_ANIMATED_MESH: 
            case GENERIC_MESH: 
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: {
                break;
            }
            case MESH_FOR_GROUNDED_MONSTER: {
                this.cvc = cyb.alI();
                break;
            }
            case MESH_FOR_MOUNT: {
                this.cvc = cyb.alJ();
                break;
            }
            case MESH_FOR_PLAYER: {
                this.cvc = cyb.alI();
                break;
            }
            case MESH_FOR_VENDOR: 
            case MESH_FOR_WILDLIFE: {
                break;
            }
            default: {
                dkh.c(5, "SFAnimatedMeshObjectServer", "SFAnimatedMeshObjectServer() Invalid meshtype provided: " + (Object)((Object)this.ckE));
                return;
            }
        }
    }

    public void NW() {
        this.cvc = cyb.alK();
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

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7425: {
                this.a((jgp)sFMessageBase);
                break;
            }
            case 7426: {
                this.a((glv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void o(jei jei2) {
        assert (this.cvc != null);
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector32 = jei.a(jei2, sFVector3);
        sFVector32.normalize();
        this.cvc.aG(sFVector32);
    }

    @Override
    protected void nX() {
        switch (this.ckE) {
            case GENERIC_ANIMATED_MESH: 
            case GENERIC_MESH: {
                this.NY();
                break;
            }
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: {
                this.NY();
                break;
            }
            case MESH_FOR_GROUNDED_MONSTER: {
                this.NZ();
                break;
            }
            case MESH_FOR_MOUNT: {
                this.NZ();
                break;
            }
            case MESH_FOR_PLAYER: {
                this.NZ();
                break;
            }
            case MESH_FOR_VENDOR: {
                this.NY();
                break;
            }
            case MESH_FOR_WILDLIFE: {
                this.NY();
                break;
            }
            default: {
                dkh.c(5, "SFAnimatedMeshObjectServer", "assembleMeshObject() Invalid meshtype provided: " + (Object)((Object)this.ckE));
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
        if (hip.bqA()) {
            this.aK(false);
        }
    }

    @Override
    protected void Jz() {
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

    @Override
    protected final void a(avr avr2) {
        if (!avr2.blj) {
            dkh.c(5, "SFAnimatedMeshObjectServer", "handleObjectMoveToValidParkingPositionResponse() Parking failed for " + this.toString());
            return;
        }
        this.Position = avr2.blk;
        this.Rotation = avr2.bll;
    }

    private void NY() {
        assert (this.GUID != null);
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
        float f2;
        assert (this.GUID != null);
        gws gws2 = (gws)this.MessageDelegator.eh(10);
        gws2.xS(1);
        if (this.ckF == null) {
            gws2.c(this.getGUID());
            gws2.xT(32);
        } else {
            gws2.xT(16);
            gws2.c(this.ckF);
        }
        this.cvc.setPosition(this.Position);
        this.cvc.setRotation(this.Rotation);
        if (this.acg != null && this.acg instanceof cgv && (f2 = ((cgv)this.acg).adT()) > 0.0f) {
            this.cvc.setRadius(f2);
        }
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
            this.Jy();
        }
    }

    private void a(jgp jgp2) {
        bza bza2 = (bza)this.MessageDelegator.a(12033, this.GUID, bvd.cVY);
        bza2.RV = 1;
        bza2.UL = jgp2.jzv;
        bza2.abQ = jgp2.abQ;
        bza2.abR = false;
        this.MessageDelegator.w(bza2);
        if (this.cvd != null) {
            this.cvd.Ez(jgp2.jzv);
        }
    }

    private void a(glv glv2) {
        bza bza2 = (bza)this.MessageDelegator.a(12033, this.GUID, bvd.cVY);
        bza2.RV = 1;
        bza2.UL = glv2.hsu;
        bza2.abQ = 0.0f;
        bza2.abR = true;
        this.MessageDelegator.w(bza2);
    }
}

