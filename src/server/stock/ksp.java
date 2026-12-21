// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ksp
extends gea {
    private hit qK = null;

    public ksp(hpi hpi2, hit hit2) {
        super(hpi2);
        this.qK = hit2;
    }

    @Override
    public cmz hd() {
        return this.qK;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aEU();
    }

    @Override
    protected void a(cfi cfi2) {
        if (cfi2.gJ() == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() RequestGUID is null.");
            return;
        }
        if (cfi2.cKp == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (cfi2.cKq == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (cfi2.cKs == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() Positions array is null.");
            return;
        }
        if (cfi2.ResourceTypes == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (cfi2.cKu == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleDiscContainmentResponse() HitLocations array is null.");
            return;
        }
        assert (this.qK != null);
        if (knm.kCh) {
            this.bco();
            return;
        }
        SFGUID[] sFGUIDArray = cfi2.cKp;
        SFGUID[] sFGUIDArray2 = cfi2.cKq;
        SFVector3[] sFVector3Array = cfi2.cKs;
        int[] nArray = cfi2.ResourceTypes;
        int[] nArray2 = cfi2.cKu;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFVector3Array.length == sFGUIDArray2.length);
        assert (nArray.length == sFGUIDArray2.length);
        assert (nArray2.length == sFGUIDArray2.length);
        int n2 = 0;
        if (sFGUIDArray.length > 0) {
            int n3 = sFGUIDArray.length;
            for (int i2 = 0; i2 < n3; ++i2) {
                if (this.e(sFGUIDArray[i2], sFGUIDArray2[i2], nArray[i2])) {
                    ++n2;
                    continue;
                }
                lrp lrp2 = new lrp();
                lrp2.bp = sFGUIDArray2[i2];
                lrp2.ResourceType = nArray[i2];
                lrp2.brV = sFVector3Array[i2];
                lrp2.IV = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[i2]);
                lrp2.hQ = this.qK.BO();
                lrp2.lsQ = false;
                this.qK.a(lrp2);
                if (sFGUIDArray2[i2].equals(bvd.cVR)) {
                    lrp2.bp = sFGUIDArray[i2];
                    lrp2.aau = bvd.cZl;
                    this.qK.bE(lrp2.bp);
                    continue;
                }
                this.hN(lrp2.bp);
            }
            if (this.qK.bqL() == null) {
                assert (n2 == sFGUIDArray.length);
                this.bcn();
            } else if (this.qK.Cu()) {
                this.a(this.qK.bqL());
            }
        } else {
            this.bcn();
        }
    }

    @Override
    protected void b(apm apm2) {
        lrp lrp2 = this.qK.bD(apm2.cC());
        if (lrp2 == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleObjectInfoGUIDResponse() TargetObjectInfo is null for meshobjectGUID " + apm2.cC());
            return;
        }
        if (!lrp2.bp.equals(apm2.cC())) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleObjectInfoGUIDResponse() TOI.MeshObjectGUID=" + lrp2.bp + " FromGUID=" + apm2.cC());
            return;
        }
        lrp2.aau = apm2.aau;
        this.qK.bE(lrp2.bp);
        if (lrp2.aau == null) {
            lrp2.aau = bvd.cZl;
        }
        if (this.qK.Cu()) {
            this.a(this.qK.bqL());
        }
    }

    @Override
    protected void z(SFGUID sFGUID) {
        lrp lrp2 = this.qK.bD(sFGUID);
        if (lrp2 == null) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleMeshObjectNotFound() TargetObjectInfo is null for MeshObjectGUID " + sFGUID);
            return;
        }
        if (!lrp2.bp.equals(sFGUID)) {
            dkh.c(5, "SFTargetHarvesterDisc", "handleMeshObjectNotFound() TOI.MeshObjectGUID=" + lrp2.bp + " MeshObjectGUID=" + sFGUID);
            return;
        }
        this.qK.bF(sFGUID);
        if (this.qK.bqL() == null) {
            this.bcn();
        } else if (this.qK.Cu()) {
            this.a(this.qK.bqL());
        }
    }

    private void aEU() {
        bdf bdf2 = this.hgh.bub().bWI().bu();
        byi byi2 = (byi)this.qK.Nc();
        jei jei2 = new jei(this.qK.ahO());
        SFVector3 sFVector3 = jei2.cx(new SFVector3(0.0f, 1.0f, 0.0f));
        SFVector3 sFVector32 = jei2.cx(new SFVector3(0.0f, 0.0f, 1.0f));
        if (this.hgh.bub().bWI().atw()) {
            sFVector3 = jei2.cx(new SFVector3(1.0f, 0.0f, 0.0f));
        }
        float f2 = 2.0f;
        float f3 = 60.0f;
        imm imm2 = this.hgh.bub().bWI().atA();
        if (imm2.exq > 0.0f) {
            f2 = imm2.exq;
        }
        float f4 = idm.u(this.hgh.bub().bWI().br(), f2);
        f2 += f4;
        if (imm2.ghT > 0.0f) {
            f3 = imm2.ghT;
        }
        lou lou2 = (lou)this.MessageDelegator.ef(2821);
        lou2.ada = this.GUID;
        lou2.hdj = 0;
        lou2.lpx = this.qK.ahN();
        lou2.dvV = sFVector3;
        lou2.lpy = sFVector32;
        lou2.dpc = f2;
        lou2.liF = izc.iy(f3);
        if (this.bcm()) {
            lou2.glW = -38849;
        }
        if (hip.bqA()) {
            SFGUID sFGUID = bvd.f(bdf2.getGUID(), this.hgh.bub().bWI().atU().uD(), this.GUID.getObjectSpaceGUID());
            lou2.eiK = new SFGUID[]{bdf2.Jr(), sFGUID};
        } else {
            lou2.eiK = new SFGUID[]{bdf2.Jr()};
        }
        this.MessageDelegator.a(lou2);
    }
}

