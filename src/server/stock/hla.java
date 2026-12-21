// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.util.SFGUID;
import spenefett.windowresponse.SFWindowResponse;

public class hla
extends lbc {
    protected static final xr bK = xr.Xf;
    private final SFGUID abu = bvd.cXH;
    private final fro fVR = lp.hR().i(bvd.cUG.getNodeID(), bvd.cUG.getObjectSpaceGUID());
    private final clb fDN = new clb();
    private final clb inU = new clb();
    private final clb inV = new clb();
    private final clb inW = new clb();
    private final sf fDU = new bqo(this);
    private final sf inX = new bqp(this);
    private final sf inY = new bqm(this);
    private final sf inZ = new bqn(this);
    private final aps fDW = new brm(this);
    private final aps ioa = new brl(this);
    private final aps iob = new brp(this);
    private final aps ioc = new brn(this);
    private final aup iod = new brr(this);
    private final kki bao;
    private final kki ioe;
    private final kki iof;
    private final kki iog;
    private boolean Initialized;
    private eaf ioh;
    private boolean ioi;
    private bod ioj;
    private bod iok;
    private final List iol;
    private final List iom;
    private cwt ion;
    private lg ioo;
    private jcp iop;
    private lbo ioq;
    private kha ior;
    private ecz ios;

    public hla() {
        this.bao = new kki(this.fDN.dIH, this.fDU, this.fDW);
        this.ioe = new kki(this.inU.dIH, this.inX, this.ioa);
        this.iof = new kki(this.inV.dIH, this.inY, this.iob);
        this.iog = new kki(this.inW.dIH, this.inZ, this.ioc);
        this.ioj = null;
        this.iok = null;
        this.iol = kvs.cgy();
        this.iom = kvs.cgy();
        this.ion = null;
        this.ioo = null;
        this.iop = null;
        this.ioq = null;
    }

    public final void initialize() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.ioh = new eaf(this.abu, this.iod, this.bao, this.ioe, this.iof, this.iog);
    }

    public final void cleanup() {
        assert (this.Initialized);
        if (this.ioh != null) {
            this.ioh.dispose();
            this.ioh = null;
        }
        this.Initialized = true;
    }

    public final void b(double d2, double d3, int n2) {
        assert (this.Initialized);
        if (!this.ioi) {
            this.yE();
            if (this.ioh != null) {
                if (hip.icW) {
                    try {
                        this.ioh.b(d2, d3, n2);
                    }
                    catch (Throwable throwable) {
                        bK.a(throwable);
                    }
                } else {
                    this.ioh.b(d2, d3, n2);
                }
            }
        }
        this.ior.cmA();
    }

    public final void bkA() {
        assert (this.Initialized);
        this.ioi = true;
    }

    public final void shutdown() {
        assert (this.Initialized);
    }

    @Override
    public void b(kot kot2) {
        if (kot2.fa() == 30) {
            this.ioj = (bod)kot2;
        } else if (kot2.fa() == 12) {
            this.iol.add(kot2);
        } else if (kot2.fa() == 34) {
            this.ioo = (lg)kot2;
        } else if (kot2.fa() == 39) {
            this.ioq = (lbo)kot2;
        } else if (kot2.fa() == 222) {
            this.ios = (ecz)kot2;
        }
        super.b(kot2);
    }

    @Override
    public void c(kot kot2) {
        if (kot2.fa() == 30) {
            this.iok = (bod)kot2;
        } else if (kot2.fa() == 12) {
            this.iom.add(kot2);
        } else if (kot2.fa() == 21) {
            this.ion = (cwt)kot2;
        } else if (kot2.fa() == 38) {
            this.iop = (jcp)kot2;
        } else if (kot2.fa() == 127) {
            this.ior = (kha)kot2;
        }
        super.c(kot2);
    }

    private void yE() {
        kot kot2 = null;
        int n2 = this.kTD.size();
        block7: for (int i2 = 0; i2 < n2; ++i2) {
            kot2 = (kot)this.kTD.get(i2);
            if (kot2.isEmpty()) continue;
            switch (kot2.fa()) {
                case 12: {
                    this.bsb();
                    continue block7;
                }
                case 30: {
                    this.bsc();
                    continue block7;
                }
                case 34: {
                    this.bsd();
                    continue block7;
                }
                case 39: {
                    this.bse();
                    continue block7;
                }
                case 222: {
                    this.bsa();
                }
            }
        }
    }

    private void bsa() {
        SFWindowResponse[] sFWindowResponseArray = this.ios.aAT();
        if (sFWindowResponseArray == null || sFWindowResponseArray.length <= 0) {
            return;
        }
        for (SFWindowResponse sFWindowResponse : sFWindowResponseArray) {
            assert (sFWindowResponse != null) : "Windows Response read from pipe is null!";
            boolean bl2 = this.inU.G(sFWindowResponse);
            if (bl2) continue;
            bK.bI("not handled: " + sFWindowResponse);
        }
    }

    private void bsb() {
        cod cod2 = null;
        int n2 = this.iol.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cod2 = (cod)this.iol.get(i2);
            SFMessageBase sFMessageBase = null;
            while (!cod2.isEmpty()) {
                sFMessageBase = (SFMessageBase)cod2.getObject();
                assert (sFMessageBase != null) : "Message read from pipe is null!";
                assert (sFMessageBase.alC().equals(bvd.cXH));
                boolean bl2 = this.fDN.G(sFMessageBase);
                if (bl2) continue;
            }
        }
    }

    private void bsc() {
        SFMessageBase sFMessageBase = null;
        while (!this.ioj.isEmpty()) {
            sFMessageBase = (SFMessageBase)this.ioj.getObject();
            assert (sFMessageBase != null) : "IO Message read from pipe is null!";
            assert (sFMessageBase.alC().equals(bvd.cXH));
            boolean bl2 = this.fDN.G(sFMessageBase);
            if (bl2) continue;
            bK.bI("not handled: " + sFMessageBase);
        }
    }

    private void b(gsv gsv2) {
        this.ior.ac(gsv2);
    }

    private void a(jjp jjp2) {
        assert (this.iok != null) : "IOMessageOutPipe is null!";
        this.iok.ac(jjp2);
    }

    private void H(SFMessageBase sFMessageBase) {
        int n2 = this.iom.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            cod cod2 = (cod)this.iom.get(i2);
            cod2.ac(sFMessageBase);
        }
    }

    private void bsd() {
        while (!this.ioo.isEmpty()) {
            ny ny2 = (ny)this.ioo.getObject();
            boolean bl2 = this.inW.G(ny2);
            if (bl2) continue;
            bK.bI("not handled: " + ny2);
        }
    }

    private void bse() {
        while (!this.ioq.isEmpty()) {
            SFRenderResponseBase sFRenderResponseBase = (SFRenderResponseBase)this.ioq.getObject();
            boolean bl2 = this.inV.G(sFRenderResponseBase);
            if (bl2) continue;
            bK.bI("not handled: " + sFRenderResponseBase);
        }
    }

    static /* synthetic */ SFGUID a(hla hla2) {
        return hla2.abu;
    }

    static /* synthetic */ boolean b(hla hla2) {
        return hla2.Initialized;
    }

    static /* synthetic */ void a(hla hla2, jjp jjp2) {
        hla2.a(jjp2);
    }

    static /* synthetic */ void a(hla hla2, SFMessageBase sFMessageBase) {
        hla2.H(sFMessageBase);
    }

    static /* synthetic */ void a(hla hla2, gsv gsv2) {
        hla2.b(gsv2);
    }

    static /* synthetic */ jcp c(hla hla2) {
        return hla2.iop;
    }

    static /* synthetic */ cwt d(hla hla2) {
        return hla2.ion;
    }

    static /* synthetic */ fro e(hla hla2) {
        return hla2.fVR;
    }
}

