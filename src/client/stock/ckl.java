// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ckl
extends cgf {
    protected final ckp pry;
    protected SFGUID prz = null;
    private boolean psa = false;
    private boolean psb = false;
    private SFGUID psc = null;
    private int psd = 25;
    protected Map ppd = ner.rzk();

    public ckl(ckp ckp2) {
        this.pry = ckp2;
        this.prz = ((cjc)((Object)this.pry)).gau();
    }

    public final void amy(boolean bl) {
        this.psa = bl;
    }

    public final void amz(boolean bl) {
        this.psb = bl;
    }

    public void ges() {
        assert (this.pry != null);
        assert (this.prz != null);
        if (this.psa) {
            if (this.psb && this.psc != null) {
                return;
            }
            this.gfa();
        }
    }

    @Override
    public void cleanUp() {
        if (this.psc != null) {
            this.gfb();
        }
        super.cleanUp();
    }

    public void get() {
        assert (this.pry != null);
        assert (this.prz != null);
        if (this.psa) {
            if (this.psb) {
                return;
            }
            this.gfb();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 516: {
                this.aaa((mtk)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    protected void aaa(mtm mtm2) {
        mfr mfr2 = (mfr)this.ppd.get(mtm2.qvs());
        if (mfr2 == null) {
            nhv.aav(5, "SFMeshObjectSensorManager", "handleSensorResponse() Could not find request " + String.valueOf(mtm2.qvs()));
            assert (false);
            return;
        }
        int n = mfr2.bjvl;
        if (mtm2.kph() != 0) {
            nhv.aav(5, "SFMeshObjectSensorManager", "handleSensorResponse() A sensor could not be created: " + mtm2.kph());
            nhv.aav(5, "SFMeshObjectSensorManager", "handleSensorResponse() RequestType=" + n);
            assert (false);
            return;
        }
        switch (n) {
            case 517: {
                this.ppd.remove(mtm2.qvs());
                if (this.psc != null) {
                    nhv.aav(5, "SFMeshObjectSensorManager", "handleSensorResponse() ReportSensorGUID is already set.");
                    nhv.aav(5, "SFMeshObjectSensorManager", "handleSensorResponse() ReportSensorGUID=" + String.valueOf(this.psc) + " EngineGUID=" + String.valueOf(mtm2.gau()));
                    return;
                }
                this.psc = mtm2.gau();
                break;
            }
            default: {
                nhv.aav(5, "SFMeshObjectSensorManager", "handleSensorResponse() Unhandled sensorresponse received with RequestType=" + n);
                nhv.aav(5, "SFMeshObjectSensorManager", "handleSensorResponse() GUID=" + String.valueOf(this.GUID) + " MeshObjectEngineGUID=" + String.valueOf(this.prz));
                return;
            }
        }
    }

    private void gfa() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.psc == null);
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.blu(this.GUID);
        mnc2.dth(1);
        mnc2.dti(1 | 2);
        mnc2.dtj(1);
        mnc2.dtk(1);
        mnc2.ayg(true);
        mnc2.bll(this.prz);
        mnc2.bjk(true);
        mnc2.apw(this.prz);
        mnc2.apf(0.0f);
        mnc2.apg(0.0f);
        mnc2.axj(0.0f);
        mnc2.cby(this.psd);
        this.MessageDelegator.aaa(mnc2);
        this.ppd.put(mnc2.GUID, mnc2);
    }

    private void aaa(mtk mtk2) {
        if (this.psc == null) {
            nhv.aav(5, "SFMeshObjectSensorManager", "handlePositionalReportResponse() Received sensorresponse from unknown reportsensor.");
            return;
        }
        assert (this.prz != null);
        this.psd = mtk2.jcq();
        --this.psd;
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.dth(4);
        mnc2.dtj(1);
        mnc2.blu(this.GUID);
        mnc2.bll(this.psc);
        mnc2.apw(this.prz);
        this.MessageDelegator.aaa(mnc2);
        SFVector3 sFVector3 = mtk2.getPosition();
        nir nir2 = mtk2.getRotation();
        this.pry.aal(sFVector3, nir2);
    }

    private void gfb() {
        assert (this.pry != null);
        assert (this.prz != null);
        assert (this.psc != null);
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.blu(this.GUID);
        mnc2.dth(2);
        mnc2.dtj(1);
        mnc2.bll(this.psc);
        mnc2.apw(this.prz);
        this.MessageDelegator.aaa(mnc2);
        this.psc = null;
        this.psd = 5;
    }
}

