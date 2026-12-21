// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ksp
extends gea {
    private hit qK = null;

    public ksp(hpi hpi2, hit hit2) {
        super(hpi2);
        this.qK = hit2;
    }

    public cmz hd() {
        return this.qK;
    }

    public void initialize() {
        super.initialize();
        this.aEU();
    }

    protected void a(cfi cfi2) {
        if (cfi2.gJ() == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)"handleDiscContainmentResponse() RequestGUID is null.");
            return;
        }
        if (cfi2.cKp == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)"handleDiscContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (cfi2.cKq == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)"handleDiscContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (cfi2.cKs == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)"handleDiscContainmentResponse() Positions array is null.");
            return;
        }
        if (cfi2.ResourceTypes == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)"handleDiscContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (cfi2.cKu == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)"handleDiscContainmentResponse() HitLocations array is null.");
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
        int n = 0;
        if (sFGUIDArray.length > 0) {
            int n2 = sFGUIDArray.length;
            for (int i = 0; i < n2; ++i) {
                if (this.e(sFGUIDArray[i], sFGUIDArray2[i], nArray[i])) {
                    ++n;
                    continue;
                }
                lrp lrp2 = new lrp();
                lrp2.bp = sFGUIDArray2[i];
                lrp2.ResourceType = nArray[i];
                lrp2.brV = sFVector3Array[i];
                lrp2.IV = SFSkillConstants.HitLocationTypes.getHitLocationTypeForHitLocation((int)nArray2[i]);
                lrp2.hQ = this.qK.BO();
                lrp2.lsQ = false;
                this.qK.a(lrp2);
                if (sFGUIDArray2[i].equals((Object)bvd.cVR)) {
                    lrp2.bp = sFGUIDArray[i];
                    lrp2.aau = bvd.cZl;
                    this.qK.bE(lrp2.bp);
                    continue;
                }
                this.hN(lrp2.bp);
            }
            if (this.qK.bqL() == null) {
                assert (n == sFGUIDArray.length);
                this.bcn();
            } else if (this.qK.Cu()) {
                this.a(this.qK.bqL());
            }
        } else {
            this.bcn();
        }
    }

    protected void b(apm apm2) {
        lrp lrp2 = this.qK.bD(apm2.cC());
        if (lrp2 == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)("handleObjectInfoGUIDResponse() TargetObjectInfo is null for meshobjectGUID " + apm2.cC()));
            return;
        }
        if (!lrp2.bp.equals((Object)apm2.cC())) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)("handleObjectInfoGUIDResponse() TOI.MeshObjectGUID=" + lrp2.bp + " FromGUID=" + apm2.cC()));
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

    protected void z(SFGUID sFGUID) {
        lrp lrp2 = this.qK.bD(sFGUID);
        if (lrp2 == null) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)("handleMeshObjectNotFound() TargetObjectInfo is null for MeshObjectGUID " + sFGUID));
            return;
        }
        if (!lrp2.bp.equals((Object)sFGUID)) {
            dkh.c((int)5, (String)"SFTargetHarvesterDisc", (String)("handleMeshObjectNotFound() TOI.MeshObjectGUID=" + lrp2.bp + " MeshObjectGUID=" + sFGUID));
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
        float f = 2.0f;
        float f2 = 60.0f;
        imm imm2 = this.hgh.bub().bWI().atA();
        if (imm2.exq > 0.0f) {
            f = imm2.exq;
        }
        float f3 = idm.u((int)this.hgh.bub().bWI().br(), (float)f);
        f += f3;
        if (imm2.ghT > 0.0f) {
            f2 = imm2.ghT;
        }
        lou lou2 = (lou)this.MessageDelegator.ef(2821);
        lou2.ada = this.GUID;
        lou2.hdj = 0;
        lou2.lpx = this.qK.ahN();
        lou2.dvV = sFVector3;
        lou2.lpy = sFVector32;
        lou2.dpc = f;
        lou2.liF = izc.iy((float)f2);
        if (this.bcm()) {
            lou2.glW = -38849;
        }
        if (hip.bqA()) {
            SFGUID sFGUID = bvd.f((SFGUID)bdf2.getGUID(), (int)this.hgh.bub().bWI().atU().uD(), (int)this.GUID.getObjectSpaceGUID());
            lou2.eiK = new SFGUID[]{bdf2.Jr(), sFGUID};
        } else {
            lou2.eiK = new SFGUID[]{bdf2.Jr()};
        }
        lou lou3 = lou2;
        DfMeleeView.tag((jad)lou3, this);
        this.MessageDelegator.a((jad)lou3);
    }
}

