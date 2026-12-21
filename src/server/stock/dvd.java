// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class dvd
extends epa {
    private cbr eqs = null;

    public dvd() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.CONSTRUCT_SPAWNER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9234) {
            this.aAC();
            return;
        }
        this.eqs = (cbr)ayz2;
        if (this.eqs.ResourceType <= 0) {
            this.aAC();
            return;
        }
        if (this.eqs.Position == null) {
            this.aAC();
            return;
        }
        if (this.eqs.Rotation == null) {
            this.aAC();
            return;
        }
        cex cex2 = (cex)ResourceTree.pi(this.eqs.ResourceType);
        if (cex2.acY()) {
            this.g(this.eqs.ResourceType, this.MessageDelegator.bk(bvd.cVs));
        } else {
            this.pk(this.eqs.ResourceType);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void pk(int n2) {
        assert (n2 > 0);
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2.bv() == null || cex2.bv().trim().equals("")) {
            this.aAC();
            return;
        }
        bdf bdf2 = jqf.a(SFMeshObjectConstants$MeshTypes.MESH_FOR_STRUCTURE);
        bdf2.setGUID(this.MessageDelegator.bk(bvd.cVs));
        bdf2.setFileName(cex2.bv());
        bdf2.setPosition(this.eqs.Position);
        bdf2.setRotation(this.eqs.Rotation);
        bdf2.S(n2);
        this.MessageDelegator.a(bdf2);
        this.aAC();
    }

    private void a(ejw ejw2) {
        gcu gcu2 = ejw2.aDe;
        if (gcu2 == null) {
            this.aAC();
            return;
        }
        if (gcu2.baX().getGUID() == null) {
            gcu2.baX().setGUID(this.MessageDelegator.bk(gcu2.getGUID()));
        }
        bdf bdf2 = jqf.a(gcu2.baX().Jq());
        bdf2.setGUID(gcu2.baX().getGUID());
        bdf2.setPosition(this.eqs.Position);
        bdf2.setRotation(this.eqs.Rotation);
        bdf2.setFileName(gcu2.baX().getFileName());
        bdf2.S(gcu2.br());
        gcu2.b(bdf2);
        this.MessageDelegator.a(gcu2);
        this.aAC();
    }
}

