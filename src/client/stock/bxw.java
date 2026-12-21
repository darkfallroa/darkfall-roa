// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;

public class bxw
extends bvy {
    private foh nqq = null;

    public bxw() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CONSTRUCT_SPAWNER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9234) {
            this.fdb();
            return;
        }
        this.nqq = (foh)foo2;
        if (this.nqq.ResourceType <= 0) {
            this.fdb();
            return;
        }
        if (this.nqq.Position == null) {
            this.fdb();
            return;
        }
        if (this.nqq.Rotation == null) {
            this.fdb();
            return;
        }
        njb njb2 = (njb)ResourceTree.dxj(this.nqq.ResourceType);
        if (njb2.sjf()) {
            this.aak(this.nqq.ResourceType, this.MessageDelegator.azx(net.boxl));
        } else {
            this.azj(this.nqq.ResourceType);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6146: {
                this.aaa((gny)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void azj(int n) {
        assert (n > 0);
        njb njb2 = (njb)ResourceTree.dxj(n);
        if (njb2.kfe() == null || njb2.kfe().trim().equals("")) {
            this.fdb();
            return;
        }
        cjc cjc2 = cjx.aad(SFMeshObjectConstants$MeshTypes.MESH_FOR_STRUCTURE);
        cjc2.setGUID(this.MessageDelegator.azx(net.boxl));
        cjc2.amr(njb2.kfe());
        cjc2.ado(this.nqq.Position);
        cjc2.aag(this.nqq.Rotation);
        cjc2.bea(n);
        this.MessageDelegator.aaa(cjc2);
        this.fdb();
    }

    private void aaa(gny gny2) {
        SFPhysicalObject sFPhysicalObject = gny2.ajmn;
        if (sFPhysicalObject == null) {
            this.fdb();
            return;
        }
        if (sFPhysicalObject.gvw().getGUID() == null) {
            sFPhysicalObject.gvw().setGUID(this.MessageDelegator.azx(sFPhysicalObject.getGUID()));
        }
        cjc cjc2 = cjx.aad(sFPhysicalObject.gvw().gat());
        cjc2.setGUID(sFPhysicalObject.gvw().getGUID());
        cjc2.ado(this.nqq.Position);
        cjc2.aag(this.nqq.Rotation);
        cjc2.amr(sFPhysicalObject.gvw().getFileName());
        cjc2.bea(sFPhysicalObject.getResourceType());
        sFPhysicalObject.aae(cjc2);
        this.MessageDelegator.aaa(sFPhysicalObject);
        this.fdb();
    }
}

