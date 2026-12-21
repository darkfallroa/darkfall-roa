// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fob
extends esw {
    private lau gjZ = null;
    private float Radius = 10.0f;
    private SFVector3 dzc = null;
    private SFGUID dzd = null;
    private int[] cOv = null;
    public boolean dzf = false;
    private SFGUID ab = null;
    private boolean dzb = false;
    private static dux ResourceTree = hsj.bvJ();

    public fob(lau lau2) {
        this.gjZ = lau2;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public void ag(SFVector3 sFVector3) {
        this.dzc = sFVector3;
    }

    public void eq(SFGUID sFGUID) {
        this.dzd = sFGUID;
    }

    public void o(int[] nArray) {
        this.cOv = nArray;
    }

    public void ek(boolean bl2) {
        this.dzf = bl2;
    }

    @Override
    public void cleanUp() {
        assert (this.ab == null);
        super.cleanUp();
        this.gjZ = null;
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
            case 535: {
                this.a((cxy)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void aER() {
        if (!this.dzb) {
            dkh.c(5, "SFAreaSensor", "stopSensor() Sensor " + this.GUID + " is not active.");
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
        assert (this.Radius > 0.0f);
        assert (this.dzc != null);
        this.dzb = true;
        fii fii2 = null;
        if (this.dzd != null) {
            ick ick2 = (ick)this.MessageDelegator.ef(543);
            ick2.dzd = this.dzd;
            fii2 = ick2;
        } else {
            fzb fzb2 = (fzb)this.MessageDelegator.ef(544);
            fzb2.ggh = this.dzc;
            fii2 = fzb2;
        }
        fii2.ada = this.GUID;
        fii2.awP = true;
        fii2.V = true;
        fii2.ab = bvd.cVR;
        fii2.wE = true;
        fii2.emH = 0.25f;
        fii2.Radius = this.Radius;
        fii2.eiI = this.dzf ? 30 : 0;
        this.MessageDelegator.a(fii2);
    }

    private String u(int[] nArray) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append("'");
            stringBuilder.append(ResourceTree.getName(nArray[i2]));
            stringBuilder.append("'");
            if (i2 >= nArray.length - 1) continue;
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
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
            dkh.c(5, "SFAreaSensor", "handleSensorResponse() Sensor could not be created for " + this.GUID);
            if (this.dzb) {
                this.gjZ.abT();
                this.dzb = false;
            }
            this.selfDestruct();
        }
    }

    private void a(cxy cxy2) {
        SFGUID[] sFGUIDArray;
        if (!this.dzb) {
            dkh.c(5, "SFAreaSensor", "handleAreaOfEffectSensorResponse() Sensor " + this.GUID + " is not active. Ignoring response.");
            return;
        }
        if (cxy2.egu != null && cxy2.egu.length > 0) {
            sFGUIDArray = cxy2.egu;
            int[] nArray = cxy2.egv;
            SFVector3[] sFVector3Array = cxy2.egw;
            assert (sFGUIDArray != null);
            assert (nArray != null);
            assert (sFVector3Array != null);
            assert (sFGUIDArray.length == nArray.length);
            assert (sFGUIDArray.length == sFVector3Array.length);
            int n2 = sFGUIDArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (this.a(sFGUIDArray[i2], nArray[i2], this.cOv)) continue;
                zn zn2 = new zn(sFGUIDArray[i2], sFVector3Array[i2], nArray[i2]);
                this.gjZ.c(zn2);
            }
        }
        if (cxy2.egx != null && cxy2.egx.length > 0) {
            sFGUIDArray = cxy2.egx;
            assert (sFGUIDArray != null);
            int n3 = sFGUIDArray.length;
            for (int i3 = 0; i3 < n3; ++i3) {
                this.gjZ.ey(sFGUIDArray[i3]);
            }
        }
    }

    private boolean c(int n2, int[] nArray) {
        assert (n2 >= 0);
        assert (nArray != null);
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(n2, nArray[i2])) continue;
            return true;
        }
        return false;
    }

    private void abU() {
        assert (this.ab != null);
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.ada = this.GUID;
        agc2.ab = this.ab;
        this.MessageDelegator.a(agc2);
        this.ab = null;
    }

    private boolean a(SFGUID sFGUID, int n2, int[] nArray) {
        assert (sFGUID != null);
        assert (nArray != null);
        if (n2 <= 0) {
            return true;
        }
        if (sFGUID.equals(bvd.cVR)) {
            return true;
        }
        if (!this.c(n2, nArray)) {
            return true;
        }
        if (hip.bqA()) {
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

