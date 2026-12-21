// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ksm
extends esw {
    protected final dew kJt;
    protected SFGUID kJu = null;
    private boolean kJv = false;
    private boolean kJw = false;
    private SFGUID aJe = null;
    private int kJx = 25;
    protected Map aDg = kvs.cgz();

    public ksm(dew dew2) {
        this.kJt = dew2;
        this.kJu = ((bdf)((Object)this.kJt)).Jr();
    }

    public final void oc(boolean bl2) {
        this.kJv = bl2;
    }

    public final void od(boolean bl2) {
        this.kJw = bl2;
    }

    public void Rw() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        if (this.kJv) {
            if (this.kJw && this.aJe != null) {
                return;
            }
            this.biv();
        }
    }

    @Override
    public void cleanUp() {
        if (this.aJe != null) {
            this.biw();
        }
        super.cleanUp();
    }

    public void Rx() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        if (this.kJv) {
            if (this.kJw) {
                return;
            }
            this.biw();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 516: {
                this.a((dit)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    protected void a(fwe fwe2) {
        jad jad2 = (jad)this.aDg.get(fwe2.gJ());
        if (jad2 == null) {
            dkh.c(5, "SFMeshObjectSensorManager", "handleSensorResponse() Could not find request " + fwe2.gJ());
            assert (false);
            return;
        }
        int n2 = jad2.jsf;
        if (fwe2.getResult() != 0) {
            dkh.c(5, "SFMeshObjectSensorManager", "handleSensorResponse() A sensor could not be created: " + fwe2.getResult());
            dkh.c(5, "SFMeshObjectSensorManager", "handleSensorResponse() RequestType=" + n2);
            assert (false);
            return;
        }
        switch (n2) {
            case 517: {
                this.aDg.remove(fwe2.gJ());
                if (this.aJe != null) {
                    dkh.c(5, "SFMeshObjectSensorManager", "handleSensorResponse() ReportSensorGUID is already set.");
                    dkh.c(5, "SFMeshObjectSensorManager", "handleSensorResponse() ReportSensorGUID=" + this.aJe + " EngineGUID=" + fwe2.Jr());
                    return;
                }
                this.aJe = fwe2.Jr();
                break;
            }
            default: {
                dkh.c(5, "SFMeshObjectSensorManager", "handleSensorResponse() Unhandled sensorresponse received with RequestType=" + n2);
                dkh.c(5, "SFMeshObjectSensorManager", "handleSensorResponse() GUID=" + this.GUID + " MeshObjectEngineGUID=" + this.kJu);
                return;
            }
        }
    }

    private void biv() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.aJe == null);
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.i(this.GUID);
        kef2.GS(1);
        kef2.GT(1 | 2);
        kef2.GU(1);
        kef2.GV(1);
        kef2.b(true);
        kef2.a(this.kJu);
        kef2.ey(true);
        kef2.eq(this.kJu);
        kef2.iA(0.0f);
        kef2.iB(0.0f);
        kef2.iZ(0.0f);
        kef2.ep(this.kJx);
        this.MessageDelegator.a(kef2);
        this.aDg.put(kef2.GUID, kef2);
    }

    private void a(dit dit2) {
        if (this.aJe == null) {
            dkh.c(5, "SFMeshObjectSensorManager", "handlePositionalReportResponse() Received sensorresponse from unknown reportsensor.");
            return;
        }
        assert (this.kJu != null);
        this.kJx = dit2.oN();
        --this.kJx;
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.GS(4);
        kef2.GU(1);
        kef2.i(this.GUID);
        kef2.a(this.aJe);
        kef2.eq(this.kJu);
        this.MessageDelegator.a(kef2);
        SFVector3 sFVector3 = dit2.getPosition();
        jei jei2 = dit2.getRotation();
        this.kJt.c(sFVector3, jei2);
    }

    private void biw() {
        assert (this.kJt != null);
        assert (this.kJu != null);
        assert (this.aJe != null);
        kef kef2 = (kef)this.MessageDelegator.ef(517);
        kef2.i(this.GUID);
        kef2.GS(2);
        kef2.GU(1);
        kef2.a(this.aJe);
        kef2.eq(this.kJu);
        this.MessageDelegator.a(kef2);
        this.aJe = null;
        this.kJx = 5;
    }
}

