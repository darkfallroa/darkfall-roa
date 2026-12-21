// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoResolutionOptions;
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class dcy
extends cgf {
    private static final dcz tqt = new dcz();
    private dcs[] tqu = null;
    private dct[] tqv = null;
    private dcs tqw = null;
    private dct tqx = null;
    private List tqy = ner.rzj();
    private dbo tqz = null;
    private String tra = null;
    private SFGUID trb = null;
    private boolean trc = false;

    @Override
    public void initialize() {
        super.initialize();
        this.icn();
        this.ico();
        this.icl();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.icm();
    }

    @Override
    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        switch (sFRenderResponseBase.ago) {
            case 5: {
                this.aab((mfl)sFRenderResponseBase);
                break;
            }
            case 6: {
                this.aaa((mfi)sFRenderResponseBase);
                break;
            }
            case 7: {
                this.aaa((mfj)sFRenderResponseBase);
                break;
            }
            default: {
                super.receiveRenderResponse(sFRenderResponseBase);
            }
        }
    }

    private void icl() {
        mew mew2 = (mew)this.MessageDelegator.cfr(15);
        mew2.blu(this.getGUID());
        mew2.dhk = this.trb = this.MessageDelegator.kbu();
        mew2.bjlp = 1;
        this.MessageDelegator.aab(mew2);
    }

    private void icm() {
        if (this.trb == null) {
            return;
        }
        mew mew2 = (mew)this.MessageDelegator.cfr(15);
        mew2.blu(this.getGUID());
        mew2.dhk = this.trb;
        mew2.bjlp = 2;
        this.MessageDelegator.aab(mew2);
        this.trb = null;
    }

    private void icn() {
        meo meo2 = (meo)this.MessageDelegator.cfr(16);
        meo2.blu(this.getGUID());
        this.MessageDelegator.aab(meo2);
    }

    private void ico() {
        meq meq2 = (meq)this.MessageDelegator.cfr(17);
        meq2.blu(this.getGUID());
        this.MessageDelegator.aab(meq2);
    }

    private void aab(mfl mfl2) {
        assert (mfl2.dhk != null);
        assert (mfl2.dhk.equals(this.trb));
        this.tqz.icd().aqk(mfl2.tqs);
        boolean bl = SFDarkfallConfig.bpja != mfl2.tqi || SFDarkfallConfig.bpjb != mfl2.tqj;
        SFDarkfallConfig.bpjb = mfl2.tqj;
        SFDarkfallConfig.bpja = mfl2.tqi;
        if (bl) {
            SFApplicationWindow.pwo();
        }
        this.tqz.icg().apr(SFVideoResolutionOptions.aak(mfl2.tqi, mfl2.tqj, mfl2.bjts));
        this.tqz.icg().aaa(SFVideoResolutionOptions.bpo(mfl2.bjjj));
        this.tqz.icb().aqe(mfl2.tql);
        this.tqz.icb().aqf(mfl2.tqm);
        if (mfl2.tqo >= 0) {
            this.tqz.icb().bpj(mfl2.tqo);
            this.tqz.icb().aqg(this.tqz.icb().icu() > 0);
        }
        this.tqz.ici().aqh(mfl2.tqp | mfl2.tqq);
        this.tqz.icc().ajw(mfl2.tqr);
        this.tqz.icf().bpp(mfl2.bjtv);
        this.tqz.aqc(true);
    }

    private void aaa(mfi mfi2) {
        this.tqu = mfi2.tqu;
        this.icp();
    }

    private void aaa(mfj mfj2) {
        this.tqv = mfj2.tqv;
        this.icp();
    }

    private void icp() {
        Object object;
        int n;
        if (this.tqu == null) {
            return;
        }
        if (this.tqv == null) {
            return;
        }
        for (n = 0; n < this.tqu.length; ++n) {
            if (!this.tqu[n].tnw) continue;
            assert (this.tqw == null);
            this.tqw = this.tqu[n];
        }
        for (n = 0; n < this.tqv.length; ++n) {
            object = this.tqv[n];
            if (!((dct)object).tnw || ((dct)object).toa != 1) continue;
            assert (this.tqx == null);
            this.tqx = object;
        }
        if (SFDarkfallConfig.bpjd && this.tqx == null && this.tqv.length > 0) {
            this.tqx = this.tqv[0];
        }
        assert (this.tqw != null);
        assert (this.tqx != null);
        assert (this.tqx.tob != null);
        nhv.aav(0, "SFRenderOptionsSensorManager", "checkDeviceAdapters() Number of DMODES: " + this.tqx.tob.length);
        for (n = 0; n < this.tqx.tob.length; ++n) {
            object = this.tqx.tob[n];
            if (((dcv)object).toj != 22 && ((dcv)object).toj != 21) continue;
            this.tqy.add(object);
        }
        nhv.aav(0, "SFRenderOptionsSensorManager", "checkDeviceAdapters() NUMBER OF DISPLAYMODES: " + this.tqy.size());
        n = 0;
        int n2 = 60;
        for (dcv dcv2 : this.tqy) {
            assert (dcv2 != null);
            if (dcv2.toi <= n) continue;
            n = dcv2.toi;
        }
        if (n < n2) {
            n2 = n;
        }
        Iterator iterator = this.tqy.iterator();
        while (iterator.hasNext()) {
            dcv dcv2;
            dcv2 = (dcv)iterator.next();
            if (dcv2.toi >= n2) continue;
            iterator.remove();
        }
        Collections.sort(this.tqy, tqt);
        Collections.reverse(this.tqy);
        this.tra = SFVideoResolutionOptions.acu(this.tqy);
        this.icq();
    }

    void icq() {
        SFVideoResolutionOptions sFVideoResolutionOptions = this.tqz.icg();
        sFVideoResolutionOptions.aps(this.tra);
        this.tqz.aqc(true);
    }

    public void aaa(dbo dbo2) {
        this.tqz = dbo2;
    }
}

