// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class bwg
extends cgf {
    private bwi nkj = null;
    private float Radius = 10.0f;
    private SFVector3 nkk = null;
    private SFGUID nkl = null;
    private int[] nkm = null;
    public boolean nkn = false;
    private SFGUID dhk = null;
    private boolean njo = false;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public bwg(bwi bwi2) {
        this.nkj = bwi2;
    }

    public void setRadius(float f) {
        this.Radius = f;
    }

    public void adc(SFVector3 sFVector3) {
        this.nkk = sFVector3;
    }

    public void apw(SFGUID sFGUID) {
        this.nkl = sFGUID;
    }

    public void aax(int[] nArray) {
        this.nkm = nArray;
    }

    public void ajq(boolean bl) {
        this.nkn = bl;
    }

    @Override
    public void cleanUp() {
        assert (this.dhk == null);
        super.cleanUp();
        this.nkj = null;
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
            case 535: {
                this.aaa((msq)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void fdg() {
        if (!this.njo) {
            nhv.aav(5, "SFAreaSensor", "stopSensor() Sensor " + String.valueOf(this.GUID) + " is not active.");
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
        assert (this.Radius > 0.0f);
        assert (this.nkk != null);
        this.njo = true;
        mlz mlz2 = null;
        if (this.nkl != null) {
            mme mme2 = (mme)this.MessageDelegator.aae(543);
            mme2.nkl = this.nkl;
            mlz2 = mme2;
        } else {
            mmi mmi2 = (mmi)this.MessageDelegator.aae(544);
            mmi2.bmgz = this.nkk;
            mlz2 = mmi2;
        }
        mlz2.afs = this.GUID;
        mlz2.ajnu = true;
        mlz2.njs = true;
        mlz2.dhk = net.boys;
        mlz2.bmgb = true;
        mlz2.sok = 0.25f;
        mlz2.Radius = this.Radius;
        mlz2.bkta = this.nkn ? 30 : 0;
        this.MessageDelegator.aaa(mlz2);
    }

    private String aaw(int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("'");
            stringBuilder.append(ResourceTree.dww(nArray[i]));
            stringBuilder.append("'");
            if (i >= nArray.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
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
            nhv.aav(5, "SFAreaSensor", "handleSensorResponse() Sensor could not be created for " + String.valueOf(this.GUID));
            if (this.njo) {
                this.nkj.fdc();
                this.njo = false;
            }
            this.selfDestruct();
        }
    }

    private void aaa(msq msq2) {
        SFGUID[] sFGUIDArray;
        if (!this.njo) {
            nhv.aav(5, "SFAreaSensor", "handleAreaOfEffectSensorResponse() Sensor " + String.valueOf(this.GUID) + " is not active. Ignoring response.");
            return;
        }
        if (msq2.bnek != null && msq2.bnek.length > 0) {
            sFGUIDArray = msq2.bnek;
            int[] nArray = msq2.bnel;
            SFVector3[] sFVector3Array = msq2.bnem;
            assert (sFGUIDArray != null);
            assert (nArray != null);
            assert (sFVector3Array != null);
            assert (sFGUIDArray.length == nArray.length);
            assert (sFGUIDArray.length == sFVector3Array.length);
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                if (this.aaa(sFGUIDArray[i], nArray[i], this.nkm)) continue;
                bwj bwj2 = new bwj(sFGUIDArray[i], sFVector3Array[i], nArray[i]);
                this.nkj.aac(bwj2);
            }
        }
        if (msq2.bnen != null && msq2.bnen.length > 0) {
            sFGUIDArray = msq2.bnen;
            assert (sFGUIDArray != null);
            int n = sFGUIDArray.length;
            for (int i = 0; i < n; ++i) {
                this.nkj.apu(sFGUIDArray[i]);
            }
        }
    }

    private boolean aab(int n, int[] nArray) {
        assert (n >= 0);
        assert (nArray != null);
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(n, nArray[i])) continue;
            return true;
        }
        return false;
    }

    private void edk() {
        assert (this.dhk != null);
        mmm mmm2 = (mmm)this.MessageDelegator.aae(535);
        mmm2.afs = this.GUID;
        mmm2.dhk = this.dhk;
        this.MessageDelegator.aaa(mmm2);
        this.dhk = null;
    }

    private boolean aaa(SFGUID sFGUID, int n, int[] nArray) {
        assert (sFGUID != null);
        assert (nArray != null);
        if (n <= 0) {
            return true;
        }
        if (sFGUID.equals(net.boys)) {
            return true;
        }
        if (!this.aab(n, nArray)) {
            return true;
        }
        if (SFDarkfallConfig.sah()) {
            if (sFGUID.getNodeID() == 7000) {
                return true;
            }
            if (sFGUID.getNodeID() == 1024) {
                return true;
            }
        }
        return false;
    }
}

