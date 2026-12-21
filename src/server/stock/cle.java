// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.renderresponse.SFRenderResponseBase;

public class cle {
    private boolean Enabled = false;
    private exv MessageDelegator = null;
    private bxl deg = null;
    private dut dIQ = new dut();
    private imd dIR = new imd();
    private dfr dIS = new dfr();
    private dom dIT = new dom();
    private cup dIU = new cup();
    private apx dIV = new apx();
    private jyj dIW = new jyj();
    private fzo dIX = new fzo();
    private itx dIY = new itx();
    private hqh dIZ = new hqh();

    private void afZ() {
        this.H(this.dIQ);
        this.H(this.dIR);
        this.H(this.dIS);
        this.H(this.dIT);
        this.H(this.dIU);
        this.H(this.dIV);
        this.H(this.dIW);
        this.H(this.dIX);
        this.H(this.dIY);
        this.H(this.dIZ);
    }

    private void aga() {
        this.I(this.dIQ);
        this.I(this.dIR);
        this.I(this.dIS);
        this.I(this.dIT);
        this.I(this.dIU);
        this.I(this.dIV);
        this.I(this.dIW);
        this.I(this.dIX);
        this.I(this.dIY);
        this.I(this.dIZ);
    }

    private void H(Object object) {
        fyf fyf2 = new fyf();
        fyf2.Name = object.getClass().getSimpleName();
        fyf2.aeo = true;
        fyf2.gZt = object.getClass();
        fyf2.hD(bvd.cXH);
        fyf2.l(this.deg.getGUID());
        this.MessageDelegator.w(fyf2);
    }

    private void I(Object object) {
        fyf fyf2 = new fyf();
        fyf2.Name = object.getClass().getSimpleName();
        fyf2.aeo = false;
        fyf2.gZt = Class.class;
        fyf2.hD(bvd.cXH);
        fyf2.l(this.deg.getGUID());
        this.MessageDelegator.w(fyf2);
    }

    public cle(bxl bxl2, exv exv2) {
        this.deg = bxl2;
        this.MessageDelegator = exv2;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl2) {
        if (this.Enabled == bl2) {
            return;
        }
        if (this.Enabled) {
            this.JP();
            this.aga();
        } else {
            this.afZ();
            this.JO();
        }
        this.Enabled = bl2;
    }

    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        if (!this.Enabled) {
            return;
        }
        switch (sFRenderResponseBase.apS()) {
            case 3: {
                this.b((abp)sFRenderResponseBase);
                break;
            }
            case 4: {
                this.a((bgx)sFRenderResponseBase);
                break;
            }
            default: {
                dkh.c(5, "SFRenderSensorManager", "receiveRenderResponse() Unknown type!");
                assert (false);
                break;
            }
        }
    }

    private void b(abp abp2) {
        this.dIQ.a(abp2);
        this.dIR.a(abp2);
        this.dIS.a(abp2);
        this.dIT.a(abp2);
        this.dIU.a(abp2);
        this.dIV.a(abp2);
        this.dIW.a(abp2);
        this.a(this.dIQ);
        this.a(this.dIR);
        this.a(this.dIS);
        this.a(this.dIT);
        this.a(this.dIU);
        this.a(this.dIV);
        this.a(this.dIW);
    }

    private void a(dzl dzl2) {
        Object object;
        block2: {
            object = null;
            try {
                object = dzl2.clone();
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                cloneNotSupportedException.printStackTrace();
                if (s) break block2;
                throw new AssertionError();
            }
        }
        ava ava2 = new ava();
        ava2.Name = dzl2.getClass().getSimpleName();
        ava2.bjT = object;
        ava2.hD(bvd.cXH);
        this.MessageDelegator.w(ava2);
    }

    private void a(bgx bgx2) {
        this.dIX.b(bgx2);
        this.dIY.b(bgx2);
        this.dIZ.b(bgx2);
        this.a(this.dIX);
        this.a(this.dIY);
        this.a(this.dIZ);
    }

    private void JP() {
        gr gr2 = this.agb();
        gr2.ad(2);
        this.MessageDelegator.a(gr2);
    }

    private void JO() {
        gr gr2 = this.agb();
        gr2.ad(1);
        this.MessageDelegator.a(gr2);
    }

    private gr agb() {
        gr gr2 = (gr)this.MessageDelegator.eg(10);
        gr2.a(this.deg.getGUID());
        gr2.y(this.deg.getGUID());
        gr2.i(this.deg.getGUID());
        return gr2;
    }
}

