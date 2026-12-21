// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fhk
extends gea {
    private art gcw = null;

    public fhk(hpi hpi2, art art2) {
        super(hpi2);
        this.gcw = art2;
    }

    public cmz hd() {
        return this.gcw;
    }

    public void initialize() {
        super.initialize();
        this.he();
    }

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
            int n = this.a(fArray, sFGUIDArray, sFGUIDArray2, nArray);
            if (n < 0) {
                this.bcn();
                return;
            }
            lrp lrp2 = new lrp();
            lrp2.bp = sFGUIDArray2[n];
            lrp2.ResourceType = nArray[n];
            lrp2.brV = sFVector3Array[n];
            lrp2.bcp = fArray[n];
            lrp2.IV = SFSkillConstants.HitLocationTypes.getHitLocationTypeForHitLocation((int)nArray2[n]);
            lrp2.hQ = this.gcw.BO();
            lrp2.lsQ = false;
            this.gcw.a(lrp2);
            if (sFGUIDArray2[n].equals((Object)bvd.cVR)) {
                lrp2.bp = sFGUIDArray[n];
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

    protected void b(apm apm2) {
        lrp lrp2 = this.gcw.bD(apm2.cC());
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals((Object)apm2.cC())) {
            return;
        }
        lrp2.aau = apm2.aau;
        this.gcw.bE(lrp2.bp);
        if (lrp2.aau == null) {
            lrp2.aau = bvd.cZl;
        }
        this.a(new lrp[]{lrp2});
    }

    protected void z(SFGUID sFGUID) {
        lrp lrp2 = this.gcw.bD(sFGUID);
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals((Object)sFGUID)) {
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
        dho2.setLength(DfNativeRayRange.length(idw2.Length, (cmz)this.gcw));
        if (this.hgh.bub().bWI().atA().exq > 0.0f) {
            dho2.setLength(DfNativeRayRange.length(this.hgh.bub().bWI().atA().exq, (cmz)this.gcw));
        }
        dho dho3 = dho2;
        DfNativeRayRange.tag(dho3, (cmz)this.gcw, this.hgh);
        this.MessageDelegator.a((jad)dho3);
        return dho2.getGUID();
    }
}

