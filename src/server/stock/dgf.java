// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class dgf
extends epa {
    private cbr eqs = null;

    public dgf() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.RESOURCE_MESH_SPAWNER;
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
        this.apy();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11527: {
                this.a((fmo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void apy() {
        cex cex2 = (cex)ResourceTree.pi(this.eqs.ResourceType);
        if (cex2.bv() == null || cex2.bv().trim().equals("")) {
            this.aAC();
            return;
        }
        SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes = lft.getMeshType(this.eqs.ResourceType);
        if (sFMeshObjectConstants$MeshTypes == null) {
            this.aAC();
            return;
        }
        if (gxq.b(sFMeshObjectConstants$MeshTypes)) {
            this.b(cex2.bv(), sFMeshObjectConstants$MeshTypes);
            return;
        }
        bdf bdf2 = jqf.a(sFMeshObjectConstants$MeshTypes);
        if (bdf2 == null) {
            this.aAC();
            return;
        }
        bdf2.setGUID(this.MessageDelegator.bk(bvd.cVs));
        bdf2.setFileName(cex2.bv());
        bdf2.setPosition(this.eqs.Position);
        bdf2.setRotation(this.eqs.Rotation);
        bdf2.S(this.eqs.ResourceType);
        dqt dqt2 = new dqt();
        dqt2.setGUID(this.MessageDelegator.bk(bvd.cVs));
        dqt2.S(this.eqs.ResourceType);
        dqt2.b(bdf2);
        this.MessageDelegator.a(dqt2);
    }

    private void a(fmo fmo2) {
        biw biw2 = (biw)fmo2.ghI;
        if (biw2 == null) {
            this.aAC();
            return;
        }
        biw2.setGUID(this.MessageDelegator.bk(bvd.cVs));
        biw2.setPosition(this.eqs.Position);
        biw2.setRotation(this.eqs.Rotation);
        biw2.S(this.eqs.ResourceType);
        dqt dqt2 = new dqt();
        dqt2.setGUID(this.MessageDelegator.bk(bvd.cVs));
        dqt2.S(this.eqs.ResourceType);
        dqt2.b(biw2);
        this.MessageDelegator.a(dqt2);
    }

    private void b(String string, SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        anh anh2 = (anh)this.MessageDelegator.a(11526, this.GUID, bvd.cUQ);
        anh2.setObjectType(13);
        anh2.setServerObject(true);
        anh2.setDirectoryName(null);
        anh2.aL(string);
        anh2.mo(true);
        anh2.kh(this.GUID);
        anh2.d(sFMeshObjectConstants$MeshTypes);
        this.MessageDelegator.d(anh2);
    }
}

