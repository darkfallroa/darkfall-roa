// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFVector3;

public class um
extends bdf
implements gte {
    private boolean jE = false;
    private ksm Sp = null;
    private gjg Sq = null;

    public um(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public final boolean dY() {
        return this.jE;
    }

    public final ksm nV() {
        return this.Sp;
    }

    public final gjg nW() {
        return this.Sq;
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            if (this.Sp != null) {
                this.MessageDelegator.bv(this.Sp.getGUID());
            }
            if (this.Sq != null) {
                this.MessageDelegator.bv(this.Sq.getGUID());
            }
            super.cleanUp();
        }
    }

    @Override
    public final boolean isServerObject() {
        return false;
    }

    @Override
    public final void d(SFVector3 sFVector3) {
        if (this.acg == null) {
            dkh.c(5, "SFMeshObjectClient", "notifyPhysicsMotionStateUpdated() PhysicalObject is null for meshobject " + this.GUID);
            dkh.c(5, "SFMeshObjectClient", "notifyPhysicsMotionStateUpdated() " + this.toString());
            return;
        }
        this.acg.d(sFVector3);
    }

    @Override
    public final void d(mq mq2) {
        if (this.acg == null) {
            dkh.c(5, "SFMeshObjectClient", "notifyPhysicsMovementUpdated() PhysicalObject is null for meshobject " + this.GUID);
            dkh.c(5, "SFMeshObjectClient", "notifyPhysicsMovementUpdated() " + this.toString());
            return;
        }
        this.acg.a(mq2);
    }

    @Override
    public final void a(azt azt2) {
        if (this.acg == null) {
            dkh.c(5, "SFMeshObjectClient", "notifyPhysicsStateUpdated() PhysicalObject is null for meshobject " + this.GUID);
            dkh.c(5, "SFMeshObjectClient", "notifyPhysicsStateUpdated() " + this.toString());
            return;
        }
        this.acg.a(azt2);
    }

    @Override
    public final void c(SFVector3 sFVector3, jei jei2) {
        assert (sFVector3 != null);
        assert (jei2 != null);
        this.Position = sFVector3;
        this.Rotation = jei2;
        if (this.acg != null) {
            this.acg.a(this.getPosition(), this.getRotation());
        }
    }

    @Override
    protected void nX() {
        assert (this.GUID != null);
        assert (this.ckF == null);
        assert (this.Position != null);
        assert (this.Rotation != null);
        this.ckF = this.GUID;
        adf adf2 = (adf)this.MessageDelegator.eh(1);
        adf2.dh(1);
        adf2.di(4);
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
        switch (this.ckE) {
            case GENERIC_MESH: {
                break;
            }
            case MESH_FOR_BOAT: {
                blg blg2 = new blg(this);
                blg2.setGUID(this.MessageDelegator.DT());
                blg2.cZ(false);
                blg2.da(true);
                blg2.db(true);
                blg2.oc(true);
                this.Sp = blg2;
                this.MessageDelegator.a(this.Sp);
                ctw ctw2 = new ctw(this);
                ctw2.setGUID(this.MessageDelegator.DT());
                ctw2.bg(true);
                ctw2.eQ(false);
                this.MessageDelegator.a(ctw2);
                this.Sq = ctw2;
                this.Sq.xR();
                break;
            }
            case MESH_FOR_CORPSE: 
            case MESH_FOR_GUNBASE: 
            case MESH_FOR_STRUCTURE: {
                break;
            }
            case MESH_FOR_GUN: {
                this.Sp = new ksm(this);
                this.Sp.oc(true);
                this.Sp.setGUID(this.MessageDelegator.DT());
                this.MessageDelegator.a(this.Sp);
                break;
            }
            case MESH_FOR_WARHULK: {
                blg blg3 = new blg(this);
                blg3.setGUID(this.MessageDelegator.DT());
                blg3.cZ(true);
                blg3.da(true);
                blg3.db(true);
                blg3.oc(true);
                this.Sp = blg3;
                this.MessageDelegator.a(this.Sp);
                ctw ctw3 = new ctw(this);
                ctw3.setGUID(this.MessageDelegator.DT());
                ctw3.bg(true);
                ctw3.eQ(true);
                this.MessageDelegator.a(ctw3);
                this.Sq = ctw3;
                this.Sq.xR();
                break;
            }
            default: {
                dkh.c(5, "SFMeshObjectClient", "configureMeshObject() Invalid meshtype provided: " + (Object)((Object)this.ckE));
                return;
            }
        }
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 5: {
                this.e(((ckd)enm2).dHj);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    private void e(mq mq2) {
        if (!gxq.c(this.ckE)) {
            return;
        }
        if (!this.jE) {
            return;
        }
        if (this.Sq == null) {
            dkh.c(5, "SFMeshObjectClient", "handlePositionalData() StreamControllerManager is null. MeshType=" + (Object)((Object)this.ckE));
            return;
        }
        assert (mq2 != null);
        if (mq2.vT) {
            this.Sq.f(mq2);
        } else {
            this.Sq.g(mq2);
        }
        this.Q(mq2.jH());
        this.m(mq2.jJ());
        if (this.acg != null) {
            this.acg.a(this.getPosition(), this.getRotation());
        }
    }
}

