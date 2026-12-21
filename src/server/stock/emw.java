// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class emw
extends esw {
    private static final float dyX = 1.0f;
    private static final float dyY = 10.0f;
    private final bdp ekS;
    private List fsL = kvs.Il(5);
    private float wB = 1.0f;
    private float Radius = 10.0f;
    private SFGUID ab = null;
    private boolean dzb = false;
    private static dux ResourceTree = hsj.bvJ();

    public emw(bdp bdp2) {
        this.ekS = bdp2;
    }

    public void ft(float f2) {
        this.wB = f2;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.abR();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 532: {
                this.a((kqf)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void aER() {
        if (!this.dzb) {
            dkh.c(5, "SFWildlifeProximitySensor", "stopSensor() Sensor " + this.GUID + " is not active.");
            return;
        }
        this.dzb = false;
        if (this.ab != null) {
            this.abU();
            this.selfDestruct();
        }
    }

    private void abR() {
        assert (this.ab == null);
        assert (this.ekS.bu() != null);
        this.dzb = true;
        elo elo2 = (elo)this.MessageDelegator.ef(533);
        elo2.ada = this.GUID;
        elo2.awP = true;
        elo2.V = true;
        elo2.ab = bvd.cVR;
        elo2.wE = true;
        elo2.wA = 0;
        elo2.wB = this.wB;
        elo2.wC = this.Radius;
        elo2.wD = true;
        elo2.wF = false;
        elo2.dzd = this.ekS.bu().Jr();
        this.MessageDelegator.a(elo2);
    }

    private void a(fwe fwe2) {
        assert (this.ab == null);
        if (fwe2.getResult() == 0) {
            this.ab = fwe2.Jr();
            if (!this.dzb) {
                this.abU();
                this.selfDestruct();
            }
        } else {
            dkh.c(5, "SFWildlifeProximitySensor", "handleSensorResponse() Sensor could not be created for " + this.GUID);
            if (this.dzb) {
                this.dzb = false;
            }
            this.selfDestruct();
        }
    }

    private void a(kqf kqf2) {
        SFGUID[] sFGUIDArray;
        if (!this.dzb) {
            dkh.c(5, "SFWildlifeProximitySensor", "handleSphereSensorObjectResponse() Sensor " + this.GUID + " is not active. Ignoring response.");
            return;
        }
        if (kqf2.kGB != null && kqf2.kGB.length > 0) {
            sFGUIDArray = kqf2.kGB;
            SFGUID[] sFGUIDArray2 = kqf2.kGC;
            int[] nArray = kqf2.egv;
            SFVector3[] object = kqf2.kGD;
            assert (sFGUIDArray != null);
            assert (sFGUIDArray2 != null);
            assert (nArray != null);
            assert (object != null);
            assert (sFGUIDArray.length == sFGUIDArray2.length);
            assert (sFGUIDArray.length == nArray.length);
            assert (sFGUIDArray.length == object.length);
            int n2 = sFGUIDArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                SFGUID sFGUID = sFGUIDArray2[i2];
                if (this.u(sFGUID, nArray[i2])) continue;
                assert (!this.fsL.contains(sFGUID));
                this.fsL.add(sFGUID);
                this.ekS.b(sFGUID, object[i2]);
            }
        }
        if (kqf2.kGE != null && kqf2.kGE.length > 0) {
            sFGUIDArray = kqf2.kGE;
            assert (sFGUIDArray != null);
            for (SFGUID sFGUID : sFGUIDArray) {
                if (!this.fsL.contains(sFGUID)) continue;
                this.fsL.remove(sFGUID);
                this.ekS.cH(sFGUID);
            }
        }
    }

    private void abU() {
        assert (this.ab != null);
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.ada = this.GUID;
        agc2.ab = this.ab;
        this.MessageDelegator.a(agc2);
        this.ab = null;
    }

    private boolean u(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        if (n2 <= 0) {
            return true;
        }
        if (sFGUID.equals(bvd.cVR)) {
            return true;
        }
        return !lft.Kn(n2);
    }
}

