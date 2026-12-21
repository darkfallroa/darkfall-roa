// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class czg
extends cgf {
    private static final float svx = 1.0f;
    private static final float svy = 10.0f;
    private final czf svz;
    private List swa = ner.dwb(5);
    private float nkt = 1.0f;
    private float Radius = 10.0f;
    private SFGUID dhk = null;
    private boolean njo = false;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public czg(czf czf2) {
        this.svz = czf2;
    }

    public void ajr(float f) {
        this.nkt = f;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.edj();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 532: {
                this.aaa((mtn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void fdg() {
        if (!this.njo) {
            nhv.aav(5, "SFWildlifeProximitySensor", "stopSensor() Sensor " + String.valueOf(this.GUID) + " is not active.");
            return;
        }
        this.njo = false;
        if (this.dhk != null) {
            this.edk();
            this.selfDestruct();
        }
    }

    private void edj() {
        assert (this.dhk == null);
        assert (this.svz.gdz() != null);
        this.njo = true;
        mmh mmh2 = (mmh)this.MessageDelegator.aae(533);
        mmh2.afs = this.GUID;
        mmh2.ajnu = true;
        mmh2.njs = true;
        mmh2.dhk = net.boys;
        mmh2.bmgb = true;
        mmh2.bmlh = 0;
        mmh2.nkt = this.nkt;
        mmh2.bmli = this.Radius;
        mmh2.bmlj = true;
        mmh2.bmlk = false;
        mmh2.nkl = this.svz.gdz().gau();
        this.MessageDelegator.aaa(mmh2);
    }

    private void aaa(mtm mtm2) {
        assert (this.dhk == null);
        if (mtm2.kph() == 0) {
            this.dhk = mtm2.gau();
            if (!this.njo) {
                this.edk();
                this.selfDestruct();
            }
        } else {
            nhv.aav(5, "SFWildlifeProximitySensor", "handleSensorResponse() Sensor could not be created for " + String.valueOf(this.GUID));
            if (this.njo) {
                this.njo = false;
            }
            this.selfDestruct();
        }
    }

    private void aaa(mtn mtn2) {
        SFGUID[] sFGUIDArray;
        if (!this.njo) {
            nhv.aav(5, "SFWildlifeProximitySensor", "handleSphereSensorObjectResponse() Sensor " + String.valueOf(this.GUID) + " is not active. Ignoring response.");
            return;
        }
        if (mtn2.bngk != null && mtn2.bngk.length > 0) {
            sFGUIDArray = mtn2.bngk;
            SFGUID[] sFGUIDArray2 = mtn2.bngl;
            int[] nArray = mtn2.bnel;
            SFVector3[] object = mtn2.bngm;
            assert (sFGUIDArray != null);
            assert (sFGUIDArray2 != null);
            assert (nArray != null);
            assert (object != null);
            assert (sFGUIDArray.length == sFGUIDArray2.length);
            assert (sFGUIDArray.length == nArray.length);
            assert (sFGUIDArray.length == object.length);
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                SFGUID sFGUID = sFGUIDArray2[i];
                if (this.abz(sFGUID, nArray[i])) continue;
                assert (!this.swa.contains(sFGUID));
                this.swa.add(sFGUID);
                this.svz.aah(sFGUID, object[i]);
            }
        }
        if (mtn2.bngn != null && mtn2.bngn.length > 0) {
            sFGUIDArray = mtn2.bngn;
            assert (sFGUIDArray != null);
            for (SFGUID sFGUID : sFGUIDArray) {
                if (!this.swa.contains(sFGUID)) continue;
                this.swa.remove(sFGUID);
                this.svz.azb(sFGUID);
            }
        }
    }

    private void edk() {
        assert (this.dhk != null);
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.afs = this.GUID;
        mmm2.dhk = this.dhk;
        this.MessageDelegator.aaa(mmm2);
        this.dhk = null;
    }

    private boolean abz(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        if (n <= 0) {
            return true;
        }
        if (sFGUID.equals(net.boys)) {
            return true;
        }
        return !SFResourceConstants.buq(n);
    }
}

