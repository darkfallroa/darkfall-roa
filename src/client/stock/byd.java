// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class byd
extends bvy {
    private foh nqq = null;

    public byd() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.RESOURCE_MESH_SPAWNER;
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
        this.ffi();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11527: {
                this.aab((fyh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void ffi() {
        njb njb2 = (njb)ResourceTree.dxj(this.nqq.ResourceType);
        if (njb2.kfe() == null || njb2.kfe().trim().equals("")) {
            this.fdb();
            return;
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = SFResourceConstants.bsd(this.nqq.ResourceType);
        if (sFMeshObjectConstants$MeshTypes == null) {
            this.fdb();
            return;
        }
        if (SFMeshObjectConstants.aaa(sFMeshObjectConstants$MeshTypes)) {
            this.aaa(njb2.kfe(), sFMeshObjectConstants$MeshTypes);
            return;
        }
        cjc cjc2 = cjx.aad(sFMeshObjectConstants$MeshTypes);
        if (cjc2 == null) {
            this.fdb();
            return;
        }
        cjc2.setGUID(this.MessageDelegator.azx(net.boxl));
        cjc2.amr(njb2.kfe());
        cjc2.ado(this.nqq.Position);
        cjc2.aag(this.nqq.Rotation);
        cjc2.bea(this.nqq.ResourceType);
        cwn cwn2 = new cwn();
        cwn2.setGUID(this.MessageDelegator.azx(net.boxl));
        cwn2.bhn(this.nqq.ResourceType);
        cwn2.aae(cjc2);
        this.MessageDelegator.aaa(cwn2);
    }

    private void aab(fyh fyh2) {
        cjt cjt2 = (cjt)fyh2.aink;
        if (cjt2 == null) {
            this.fdb();
            return;
        }
        cjt2.setGUID(this.MessageDelegator.azx(net.boxl));
        cjt2.ado(this.nqq.Position);
        cjt2.aag(this.nqq.Rotation);
        cjt2.bea(this.nqq.ResourceType);
        cwn cwn2 = new cwn();
        cwn2.setGUID(this.MessageDelegator.azx(net.boxl));
        cwn2.bhn(this.nqq.ResourceType);
        cwn2.aae(cjt2);
        this.MessageDelegator.aaa(cwn2);
    }

    private void aaa(String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        fyi fyi2 = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
        fyi2.amu(13);
        fyi2.ams(true);
        fyi2.adh(null);
        fyi2.avo(string);
        fyi2.axg(true);
        fyi2.bhw(this.GUID);
        fyi2.aae(sFMeshObjectConstants$MeshTypes);
        this.MessageDelegator.abc(fyi2);
    }
}

