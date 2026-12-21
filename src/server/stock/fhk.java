// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fhk
extends gea {
    private art gcw = null;

    public fhk(hpi hpi2, art art2) {
        super(hpi2);
        this.gcw = art2;
    }

    @Override
    public cmz hd() {
        return this.gcw;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.he();
    }

    @Override
    protected void handleLineContainmentResponse(bpi bpi2) {
        if (bpi2.gJ() == null) {
            return;
        }
        if (bpi2.cKp == null) {
            return;
        }
        if (bpi2.cKq == null) {
            return;
        }
        if (bpi2.cKr == null) {
            return;
        }
        if (bpi2.cKs == null) {
            return;
        }
        if (bpi2.ResourceTypes == null) {
            return;
        }
        if (bpi2.cKu == null) {
            return;
        }
        assert (this.gcw != null);
        if (knm.kCh) {
            this.bco();
            return;
        }
        SFGUID[] sFGUIDArray = bpi2.cKp;
        SFGUID[] sFGUIDArray2 = bpi2.cKq;
        float[] fArray = bpi2.cKr;
        SFVector3[] sFVector3Array = bpi2.cKs;
        int[] nArray = bpi2.ResourceTypes;
        int[] nArray2 = bpi2.cKu;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (fArray.length == sFGUIDArray2.length);
        assert (sFVector3Array.length == sFGUIDArray2.length);
        assert (nArray.length == sFGUIDArray2.length);
        assert (nArray2.length == sFGUIDArray2.length);
        if (sFGUIDArray.length > 0 && fArray.length > 0) {
            int n2 = this.a(fArray, sFGUIDArray, sFGUIDArray2, nArray);
            if (n2 < 0) {
                this.bcn();
                return;
            }
            lrp lrp2 = new lrp();
            lrp2.bp = sFGUIDArray2[n2];
            lrp2.ResourceType = nArray[n2];
            lrp2.brV = sFVector3Array[n2];
            lrp2.bcp = fArray[n2];
            lrp2.IV = SFSkillConstants$HitLocationTypes.getHitLocationTypeForHitLocation(nArray2[n2]);
            lrp2.hQ = this.gcw.BO();
            lrp2.lsQ = false;
            this.gcw.a(lrp2);
            if (sFGUIDArray2[n2].equals(bvd.cVR)) {
                lrp2.bp = sFGUIDArray[n2];
                lrp2.aau = bvd.cZl;
                this.gcw.bE(lrp2.bp);
                this.a(new lrp[]{lrp2});
            } else {
                this.hN(lrp2.bp);
            }
        } else {
            this.bcn();
        }
    }

    @Override
    protected void b(apm apm2) {
        lrp lrp2 = this.gcw.bD(apm2.cC());
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals(apm2.cC())) {
            return;
        }
        lrp2.aau = apm2.aau;
        this.gcw.bE(lrp2.bp);
        if (lrp2.aau == null) {
            lrp2.aau = bvd.cZl;
        }
        this.a(new lrp[]{lrp2});
    }

    @Override
    protected void z(SFGUID sFGUID) {
        lrp lrp2 = this.gcw.bD(sFGUID);
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals(sFGUID)) {
            return;
        }
        this.gcw.bF(sFGUID);
        this.bcn();
    }

    private SFGUID he() {
        bdf bdf2 = this.hgh.bub().bWI().bu();
        idw idw2 = (idw)this.gcw.Nc();
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(4);
        dho2.r(this.gcw.ahN());
        if (this.gcw.ahP()) {
            dho2.Y(idm.iLe);
        } else {
            dho2.Y(idm.iLf);
        }
        dho2.setRotation(this.gcw.ahO());
        dho2.setLength(idw2.Length);
        if (this.hgh.bub().bWI().atA().exq > 0.0f) {
            dho2.setLength(this.hgh.bub().bWI().atA().exq);
        }
        this.MessageDelegator.a(dho2);
        return dho2.getGUID();
    }
}

