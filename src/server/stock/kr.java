// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kr
extends gea {
    private hit qK = null;

    public kr(hpi hpi2, hit hit2) {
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
        this.he();
    }

    @Override
    protected void b(apm apm2) {
        lrp lrp2 = this.qK.bD(apm2.cC());
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals(apm2.cC())) {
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
    protected void a(gtz gtz2) {
        if (gtz2.pt == null) {
            return;
        }
        if (gtz2.cKp == null) {
            return;
        }
        if (gtz2.cKq == null) {
            return;
        }
        if (gtz2.cKs == null) {
            return;
        }
        if (gtz2.ResourceTypes == null) {
            return;
        }
        if (gtz2.cKu == null) {
            return;
        }
        if (knm.kCh) {
            this.bco();
            return;
        }
        SFGUID[] sFGUIDArray = gtz2.cKp;
        SFGUID[] sFGUIDArray2 = gtz2.cKq;
        SFVector3[] sFVector3Array = gtz2.cKs;
        int[] nArray = gtz2.ResourceTypes;
        int[] nArray2 = gtz2.cKu;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFVector3Array.length == sFGUIDArray2.length);
        assert (nArray.length == sFGUIDArray2.length);
        assert (nArray2.length == sFGUIDArray2.length);
        int n2 = 0;
        if (sFGUIDArray.length > 0) {
            for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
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
    protected void z(SFGUID sFGUID) {
        lrp lrp2 = this.qK.bD(sFGUID);
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals(sFGUID)) {
            return;
        }
        this.qK.bF(sFGUID);
        if (this.qK.bqL() == null) {
            this.bcn();
        } else if (this.qK.Cu()) {
            this.a(this.qK.bqL());
        }
    }

    private SFGUID he() {
        assert (this.qK != null);
        assert (this.qK.Nc() != null);
        assert (this.qK.Nc() instanceof fjj);
        fjj fjj2 = (fjj)this.qK.Nc();
        czo czo2 = (czo)this.MessageDelegator.ef(2819);
        czo2.ada = this.GUID;
        czo2.hdj = 0;
        czo2.eiH = this.qK.ahN();
        czo2.SphereRadius = fjj2.Radius;
        czo2.dzf = fjj2.dzf;
        czo2.eiI = 10;
        czo2.eiJ = false;
        czo2.eiK = new SFGUID[]{this.hgh.bub().bWI().bu().Jr()};
        this.MessageDelegator.a(czo2);
        return czo2.getGUID();
    }
}

