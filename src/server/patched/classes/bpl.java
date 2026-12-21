// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bpl
extends gea {
    private hit qK = null;

    public bpl(hpi hpi2, hit hit2) {
        super(hpi2);
        this.qK = hit2;
    }

    public cmz hd() {
        return this.qK;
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
        assert (this.qK != null);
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
                lrp2.bcp = fArray[i];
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
            lrp[] lrpArray = this.qK.bqL();
            if (this.qK.bqL() == null) {
                assert (n == sFGUIDArray.length);
                this.bcn();
            } else if (this.qK.Cu()) {
                this.a(lrpArray);
            }
        } else {
            this.bcn();
        }
    }

    protected void b(apm apm2) {
        lrp lrp2 = this.qK.bD(apm2.cC());
        if (lrp2 == null) {
            return;
        }
        if (!lrp2.bp.equals((Object)apm2.cC())) {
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
            return;
        }
        if (!lrp2.bp.equals((Object)sFGUID)) {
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
        bdf bdf2 = this.hgh.bub().bWI().bu();
        idw idw2 = (idw)this.qK.Nc();
        dho dho2 = (dho)this.MessageDelegator.ef(2818);
        dho2.fk(true);
        dho2.fl(false);
        dho2.ada = this.GUID;
        dho2.hdj = 0;
        dho2.nR(2);
        dho2.nS(4);
        dho2.r(this.qK.ahN());
        if (this.qK.ahP()) {
            dho2.Y(idm.iLe);
        } else {
            dho2.Y(idm.iLf);
        }
        dho2.setRotation(this.qK.ahO());
        dho2.setLength(DfNativeRayRange.length(idw2.Length, (cmz)this.qK));
        if (this.hgh.bub().bWI().atA().exq > 0.0f) {
            dho2.setLength(DfNativeRayRange.length(this.hgh.bub().bWI().atA().exq, (cmz)this.qK));
        }
        dho dho3 = dho2;
        DfNativeRayRange.tag(dho3, (cmz)this.qK, this.hgh);
        this.MessageDelegator.a((jad)dho3);
        return dho2.getGUID();
    }
}

