// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class cjg
extends cji {
    private boolean poa = true;
    private float pob = 0.5f;
    private double poc = 0.0;
    private float pod = this.pob;

    public cjg(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        this.ami(false);
    }

    public void amk(boolean bl) {
        this.poa = bl;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.gcz();
    }

    public final void ahx(float f) {
        if (!this.gcv()) {
            return;
        }
        this.poc = this.MessageDelegator.fcs().TotalTime;
        this.pod = f;
    }

    @Override
    public final void initialize() {
        super.initialize();
        if (SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.ucs)) {
            this.ami(true);
        }
    }

    @Override
    public void gbh() {
        this.plc = true;
        switch (this.pld) {
            case MESH_FOR_LOCAL_CREATURE: {
                if (!this.poa) {
                    return;
                }
                ckj ckj2 = new ckj(this);
                ckj2.setGUID(this.MessageDelegator.kbu());
                ckj2.amv(true);
                ckj2.amw(true);
                ckj2.amx(true);
                ckj2.amy(true);
                ckj2.buo(true);
                ckj2.bun(true);
                ckj2.amz(true);
                this.plp = ckj2;
                this.MessageDelegator.aaa(this.plp);
                this.plp.ges();
                break;
            }
            default: {
                super.gbh();
            }
        }
    }

    private void gcz() {
        if (this.pod == this.pob) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.poc;
        if ((d /= nsl.svb()) >= 1.0) {
            this.pob = this.pod;
            d = 1.0;
        } else if (d < 0.0) {
            d = 0.0;
        }
        double d2 = (double)this.pob * (1.0 - d) + (double)this.pod * d;
        this.aeg(d2);
    }

    @Override
    public void aao(nip nip2) {
        if (!(this.cza instanceof css)) {
            return;
        }
        cso cso2 = ((css)this.cza).hap();
        if (cso2 instanceof cuc) {
            ((cuc)cso2).aao(nip2);
        }
    }

    @Override
    public void bsd(SFGUID sFGUID) {
        if (!(this.cza instanceof css)) {
            return;
        }
        cso cso2 = ((css)this.cza).hap();
        if (cso2 instanceof cuc) {
            ((cuc)cso2).bsd(sFGUID);
        }
    }
}

