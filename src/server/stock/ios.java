// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class ios
extends igg {
    private gjg Sq = null;

    public ios(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    public final gjg nW() {
        return this.Sq;
    }

    @Override
    public void cleanUp() {
        if (this.Sq != null) {
            this.MessageDelegator.bv(this.Sq.getGUID());
        }
        super.cleanUp();
    }

    @Override
    protected void nY() {
        this.jE = true;
        switch (this.ckE) {
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: {
                ctw ctw2 = new ctw(this);
                ctw2.setGUID(this.MessageDelegator.DT());
                ctw2.bg(false);
                ctw2.eQ(false);
                ctw2.dP(30.0f);
                ctw2.dQ(12.0f);
                this.MessageDelegator.a(ctw2);
                this.Sq = ctw2;
                this.Sq.xR();
                break;
            }
            case MESH_FOR_GROUNDED_MONSTER: {
                ctw ctw3 = new ctw(this);
                ctw3.setGUID(this.MessageDelegator.DT());
                ctw3.bg(false);
                ctw3.eQ(true);
                this.MessageDelegator.a(ctw3);
                this.Sq = ctw3;
                this.Sq.xR();
                break;
            }
            case MESH_FOR_MOUNT: {
                blg blg2 = new blg(this);
                blg2.setGUID(this.MessageDelegator.DT());
                blg2.cZ(true);
                blg2.da(true);
                blg2.db(true);
                blg2.oc(true);
                this.Sp = blg2;
                this.MessageDelegator.a(this.Sp);
                ctw ctw4 = new ctw(this);
                ctw4.setGUID(this.MessageDelegator.DT());
                ctw4.bg(false);
                ctw4.eQ(true);
                this.MessageDelegator.a(ctw4);
                this.Sq = ctw4;
                this.Sq.xR();
                break;
            }
            case MESH_FOR_PLAYER: {
                boolean bl2 = true;
                if (lft.Ky(this.ResourceType)) {
                    bl2 = false;
                }
                ctw ctw5 = new ctw(this);
                ctw5.setGUID(this.MessageDelegator.DT());
                ctw5.bg(false);
                ctw5.eQ(bl2);
                this.MessageDelegator.a(ctw5);
                this.Sq = ctw5;
                this.Sq.xR();
                break;
            }
            case MESH_FOR_WILDLIFE: {
                ctw ctw6 = new ctw(this);
                ctw6.setGUID(this.MessageDelegator.DT());
                ctw6.bg(false);
                ctw6.eQ(false);
                ctw6.eR(true);
                ctw6.dM(0.8f);
                ctw6.dN(1.6f);
                ctw6.dO(0.0f);
                this.MessageDelegator.a(ctw6);
                this.Sq = ctw6;
                this.Sq.xR();
                break;
            }
            default: {
                super.nY();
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
            case 6: {
                this.B(((cho)enm2).Value);
                break;
            }
            case 7: {
                this.a(((kes)enm2).knI);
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
            dkh.c(5, "SFAnimatedMeshObjectStreamingClient", "handlePositionalData() StreamControllerManager is null. MeshType=" + (Object)((Object)this.ckE));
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

