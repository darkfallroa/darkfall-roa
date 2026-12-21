// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiController;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.windowresponse.SFWindowResponse;

public class hhd
extends mav {
    protected static final hhq akvo = hhq.akxy;
    final SFGUID akvp = net.bpct;
    final nga akvq = ngb.sbn().ajt(net.bovx.getNodeID(), net.bovx.getObjectSpaceGUID());
    private final nfg akvr = new nfg();
    private final nfg akvs = new nfg();
    private final nfg akvt = new nfg();
    private final nfg akvu = new nfg();
    private final ndj akvv = new hhe(this);
    private final ndj akvw = new hhf(this);
    private final ndj akvx = new hhg(this);
    private final ndj akvy = new hhh(this);
    private final ndf akvz = new hhi(this);
    private final ndf akwa = new hhj(this);
    private final ndf akwb = new hhk(this);
    private final ndf akwc = new hhl(this);
    private final nda akwd = new hhm(this);
    private final njj akwe;
    private final njj akwf;
    private final njj akwg;
    private final njj akwh;
    boolean Initialized;
    private SFGuiController akwi;
    private boolean akwj;
    private mee akwk;
    private mee aia;
    private final List akwl;
    private final List akwm;
    mdy akwn;
    private mdz akwo;
    mec akwp;
    private med akwq;
    private mdk akwr;
    private mdu akws;

    public hhd() {
        this.akwe = new njj(this.akvr.bsyj, this.akvv, this.akvz);
        this.akwf = new njj(this.akvs.bsyj, this.akvw, this.akwa);
        this.akwg = new njj(this.akvt.bsyj, this.akvx, this.akwb);
        this.akwh = new njj(this.akvu.bsyj, this.akvy, this.akwc);
        this.akwk = null;
        this.aia = null;
        this.akwl = ner.rzj();
        this.akwm = ner.rzj();
        this.akwn = null;
        this.akwo = null;
        this.akwp = null;
        this.akwq = null;
    }

    public final void lwc() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.akwi = new SFGuiController(this.akvp, this.akwd, this.akwe, this.akwf, this.akwg, this.akwh);
    }

    public final void lwd() {
        assert (this.Initialized);
        if (this.akwi != null) {
            this.akwi.mfs();
            this.akwi = null;
        }
        this.Initialized = true;
    }

    public final void aab(double d, double d2, int n) {
        assert (this.Initialized);
        if (!this.akwj) {
            this.abk();
            if (this.akwi != null) {
                if (SFDarkfallConfig.bpim) {
                    try {
                        this.akwi.aac(d, d2, n);
                    }
                    catch (Throwable throwable) {
                        akvo.aac(throwable);
                    }
                } else {
                    this.akwi.aac(d, d2, n);
                }
            }
        }
        this.akwr.qti();
    }

    public final void lwe() {
        assert (this.Initialized);
        this.akwj = true;
    }

    public final void lwf() {
        assert (this.Initialized);
    }

    @Override
    public void aaa(mcz mcz2) {
        if (mcz2.qtc() == 30) {
            this.akwk = (mee)mcz2;
        } else if (mcz2.qtc() == 12) {
            this.akwl.add(mcz2);
        } else if (mcz2.qtc() == 34) {
            this.akwo = (mdz)mcz2;
        } else if (mcz2.qtc() == 39) {
            this.akwq = (med)mcz2;
        } else if (mcz2.qtc() == 222) {
            this.akws = (mdu)mcz2;
        }
        super.aaa(mcz2);
    }

    @Override
    public void aab(mcz mcz2) {
        if (mcz2.qtc() == 30) {
            this.aia = (mee)mcz2;
        } else if (mcz2.qtc() == 12) {
            this.akwm.add(mcz2);
        } else if (mcz2.qtc() == 21) {
            this.akwn = (mdy)mcz2;
        } else if (mcz2.qtc() == 38) {
            this.akwp = (mec)mcz2;
        } else if (mcz2.qtc() == 127) {
            this.akwr = (mdk)mcz2;
        }
        super.aab(mcz2);
    }

    private void abk() {
        mcz mcz2 = null;
        int n = this.biyu.size();
        block7: for (int i = 0; i < n; ++i) {
            mcz2 = (mcz)this.biyu.get(i);
            if (mcz2.isEmpty()) continue;
            switch (mcz2.qtc()) {
                case 12: {
                    this.lwh();
                    continue block7;
                }
                case 30: {
                    this.lwi();
                    continue block7;
                }
                case 34: {
                    this.lwj();
                    continue block7;
                }
                case 39: {
                    this.lwk();
                    continue block7;
                }
                case 222: {
                    this.lwg();
                }
            }
        }
    }

    private void lwg() {
        SFWindowResponse[] sFWindowResponseArray = this.akws.qts();
        if (sFWindowResponseArray == null || sFWindowResponseArray.length <= 0) {
            return;
        }
        for (SFWindowResponse sFWindowResponse : sFWindowResponseArray) {
            assert (sFWindowResponse != null) : "Windows Response read from pipe is null!";
            boolean bl = this.akvs.abs(sFWindowResponse);
            if (bl) continue;
            akvo.brq("not handled: " + String.valueOf(sFWindowResponse));
        }
    }

    private void lwh() {
        meg meg2 = null;
        int n = this.akwl.size();
        for (int i = 0; i < n; ++i) {
            meg2 = (meg)this.akwl.get(i);
            SFMessageBase sFMessageBase = null;
            while (!meg2.isEmpty()) {
                sFMessageBase = (SFMessageBase)meg2.qtt();
                assert (sFMessageBase != null) : "Message read from pipe is null!";
                assert (sFMessageBase.ess().equals(net.bpct));
                boolean bl = this.akvr.abs(sFMessageBase);
            }
        }
    }

    private void lwi() {
        SFMessageBase sFMessageBase = null;
        while (!this.akwk.isEmpty()) {
            sFMessageBase = (SFMessageBase)this.akwk.qtt();
            assert (sFMessageBase != null) : "IO Message read from pipe is null!";
            assert (sFMessageBase.ess().equals(net.bpct));
            boolean bl = this.akvr.abs(sFMessageBase);
            if (bl) continue;
            akvo.brq("not handled: " + String.valueOf(sFMessageBase));
        }
    }

    void aaa(nui nui2) {
        this.akwr.aak(nui2);
    }

    void aab(fya fya2) {
        assert (this.aia != null) : "IOMessageOutPipe is null!";
        this.aia.abn(fya2);
    }

    void abx(SFMessageBase sFMessageBase) {
        int n = this.akwm.size();
        for (int i = 0; i < n; ++i) {
            meg meg2 = (meg)this.akwm.get(i);
            meg2.abn(sFMessageBase);
        }
    }

    private void lwj() {
        while (!this.akwo.isEmpty()) {
            mqs mqs2 = (mqs)this.akwo.qtt();
            boolean bl = this.akvu.abs(mqs2);
            if (bl) continue;
            akvo.brq("not handled: " + String.valueOf(mqs2));
        }
    }

    private void lwk() {
        while (!this.akwq.isEmpty()) {
            SFRenderResponseBase sFRenderResponseBase = (SFRenderResponseBase)this.akwq.qtt();
            boolean bl = this.akvt.abs(sFRenderResponseBase);
            if (bl) continue;
            akvo.brq("not handled: " + String.valueOf(sFRenderResponseBase));
        }
    }
}

