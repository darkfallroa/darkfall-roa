// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGameTime;

public class kzu
extends ios {
    private boolean kRz = true;
    private float kRA = 0.5f;
    private double kRB = 0.0;
    private float kRC = this.kRA;

    public kzu(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        this.lZ(false);
    }

    public void ow(boolean bl2) {
        this.kRz = bl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.cjk();
    }

    public final void jP(float f2) {
        if (!this.bEm()) {
            return;
        }
        this.kRB = this.MessageDelegator.yx().TotalTime;
        this.kRC = f2;
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (hsj.bvJ().isDescendant(this.ResourceType, lft.kYg)) {
            this.lZ(true);
        }
    }

    @Override
    protected void nY() {
        this.jE = true;
        switch (this.ckE) {
            case MESH_FOR_LOCAL_CREATURE: {
                if (!this.kRz) {
                    return;
                }
                blg blg2 = new blg(this);
                blg2.setGUID(this.MessageDelegator.DT());
                blg2.cZ(true);
                blg2.da(true);
                blg2.db(true);
                blg2.oc(true);
                blg2.od(true);
                this.Sp = blg2;
                this.MessageDelegator.a(this.Sp);
                this.Sp.Rw();
                break;
            }
            default: {
                super.nY();
            }
        }
    }

    private void cjk() {
        if (this.kRC == this.kRA) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.kRB;
        if ((d2 /= dgt.apI()) >= 1.0) {
            this.kRA = this.kRC;
            d2 = 1.0;
        } else if (d2 < 0.0) {
            d2 = 0.0;
        }
        double d3 = (double)this.kRA * (1.0 - d2) + (double)this.kRC * d2;
        this.bn(d3);
    }
}

