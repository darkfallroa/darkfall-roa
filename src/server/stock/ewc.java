// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.darkfall.SFInputRouterForDarkfall$WindowState;
import spenefett.inputresponse.SFInputResponse;
import spenefett.util.SFGUID;

public class ewc
extends lbc {
    protected static final hlf gJ = hlf.ioy;
    private final lsu faQ = new lsu();
    private final SFGUID GUID = bvd.cVS;
    private final clb fDN = new clb();
    private final clb fDO = new clb();
    private final dna fDP;
    private final ed fDQ;
    private final aps fDR = new fzc(this);
    private final aps fDS = new fza(this);
    private final aps fDT = new fzk(this);
    private final sf fDU = new fzi(this);
    private final sf fDV = new fzh(this);
    private final aps fDW = new fzf(this);
    private final aps fDX = new fxr(this);
    private final kki bao;
    private final kki bap;
    private boolean bBf;
    private boolean cDL;
    private boolean cDK;
    private boolean cDI;
    private SFInputRouterForDarkfall$WindowState eNy;
    private boolean Initialized;
    private gze fDY;
    private asp eBb;
    private gbe[] fDZ;
    private ioy fEa;
    private jtm fEb;
    private fno fEc;
    private final aps fEd;
    private final aps fEe;

    public ewc() {
        this.bao = new kki(this.fDN.dIH, this.fDU, this.fDW);
        this.bap = new kki(this.fDO.dIH, this.fDV, this.fDX);
        this.fEd = new fxs(this);
        this.fEe = new fxt(this);
        this.fDQ = new ed();
        this.fDP = new dna(this.fDQ.gN, this.bao);
        assert (kax.bz(this.fDP));
    }

    public final void initialize() {
        assert (!this.Initialized);
        this.Initialized = true;
        this.bap.kyU.l(gge.j(this.bap.kyT));
        this.aD(true);
    }

    public final void cleanup() {
        assert (this.Initialized);
        this.aD(false);
        if (this.fDY != null) {
            this.fDY.cleanup();
            this.fDY = null;
        }
        if (this.eBb != null) {
            this.eBb.dispose();
            this.eBb = null;
        }
        this.Initialized = false;
    }

    public final boolean isInitialized() {
        return this.Initialized;
    }

    public final void b(double d2, double d3, int n2) {
        assert (this.Initialized);
        if (hip.iep) {
            return;
        }
        this.yE();
        if (this.fDY == null && this.eBb != null) {
            this.fDY = new gze(this.faQ, this.eBb, this.bao, this.fDQ);
            this.fDY.a(this.bBf, this.cDL, this.cDK);
            this.fDY.kY(this.cDI);
            this.fDY.a(this.eNy);
        }
        if (this.eBb != null) {
            this.eBb.b(d2, d3, n2);
        }
        this.faQ.b(d2, d3, n2);
        this.aJl();
    }

    @Override
    public void b(kot kot2) {
        assert (!this.Initialized);
        switch (kot2.fa()) {
            case 221: {
                this.fEb = (jtm)kot2;
                break;
            }
            case 22: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        super.b(kot2);
    }

    @Override
    public void c(kot kot2) {
        assert (!this.Initialized);
        switch (kot2.fa()) {
            case 126: {
                this.fEa = (ioy)kot2;
                break;
            }
            case 22: {
                this.fEc = (fno)kot2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        super.c(kot2);
    }

    public final void finalize() {
        assert (!this.Initialized);
    }

    private void aJl() {
        this.fEa.cmA();
    }

    private void yE() {
        boolean bl2;
        Object object;
        int n2;
        assert (this.Initialized);
        SFInputResponse[] sFInputResponseArray = this.fEb.bUu();
        if (sFInputResponseArray != null && sFInputResponseArray.length > 0) {
            int n3 = sFInputResponseArray.length;
            for (n2 = 0; n2 < n3; ++n2) {
                object = sFInputResponseArray[n2];
                if (object == null) {
                    dkh.c(5, this.getClass().getSimpleName(), "readPipes() : Response is null");
                    assert (false);
                    continue;
                }
                bl2 = this.fDO.G(object);
                assert (bl2) : object;
            }
        }
        for (n2 = 0; n2 < this.kTD.size(); ++n2) {
            kot kot2 = (kot)this.kTD.get(n2);
            while (!kot2.isEmpty()) {
                object = (SFMessageBase)kot2.aRn();
                bl2 = this.fDN.G(object);
                if (bl2) continue;
            }
        }
    }

    private void aJm() {
        for (gbe gbe2 : this.fDZ) {
            if (gbe2.hcE != null) continue;
            return;
        }
        this.eBb = new asp(this.faQ, this.bao, this.bap, this.fDZ);
    }

    private gbe gx(SFGUID sFGUID) {
        for (gbe gbe2 : this.fDZ) {
            if (!gbe2.hcD.getGUID().equals(sFGUID)) continue;
            return gbe2;
        }
        return null;
    }

    private void b(gac gac2) {
        gbe gbe2 = this.gx(gac2.Td());
        if (gbe2 == null) {
            assert (false);
            return;
        }
        if (gac2.getErrorCode() != 0) {
            assert (false);
            return;
        }
        gbe2.hcE = gac2.aZU();
        this.aJm();
    }

    private void aD(boolean bl2) {
        this.bap.dIH.a(bl2, dlk.class, this.fEd);
        this.bap.dIH.a(bl2, gac.class, this.fEe);
        this.bao.dIH.a(bl2, gqh.class, this.fDR);
        this.bao.dIH.a(bl2, bwr.class, this.fDS);
        this.bao.dIH.a(bl2, dzj.class, this.fDT);
    }

    static /* synthetic */ boolean a(ewc ewc2, boolean bl2) {
        ewc2.bBf = bl2;
        return ewc2.bBf;
    }

    static /* synthetic */ boolean b(ewc ewc2, boolean bl2) {
        ewc2.cDL = bl2;
        return ewc2.cDL;
    }

    static /* synthetic */ boolean c(ewc ewc2, boolean bl2) {
        ewc2.cDK = bl2;
        return ewc2.cDK;
    }

    static /* synthetic */ gze a(ewc ewc2) {
        return ewc2.fDY;
    }

    static /* synthetic */ boolean b(ewc ewc2) {
        return ewc2.bBf;
    }

    static /* synthetic */ boolean c(ewc ewc2) {
        return ewc2.cDL;
    }

    static /* synthetic */ boolean d(ewc ewc2) {
        return ewc2.cDK;
    }

    static /* synthetic */ boolean d(ewc ewc2, boolean bl2) {
        ewc2.cDI = bl2;
        return ewc2.cDI;
    }

    static /* synthetic */ boolean e(ewc ewc2) {
        return ewc2.cDI;
    }

    static /* synthetic */ SFInputRouterForDarkfall$WindowState a(ewc ewc2, SFInputRouterForDarkfall$WindowState sFInputRouterForDarkfall$WindowState) {
        ewc2.eNy = sFInputRouterForDarkfall$WindowState;
        return ewc2.eNy;
    }

    static /* synthetic */ SFInputRouterForDarkfall$WindowState f(ewc ewc2) {
        return ewc2.eNy;
    }

    static /* synthetic */ boolean g(ewc ewc2) {
        return ewc2.Initialized;
    }

    static /* synthetic */ SFGUID h(ewc ewc2) {
        return ewc2.GUID;
    }

    static /* synthetic */ fno i(ewc ewc2) {
        return ewc2.fEc;
    }

    static /* synthetic */ ioy j(ewc ewc2) {
        return ewc2.fEa;
    }

    static /* synthetic */ gbe[] a(ewc ewc2, gbe[] gbeArray) {
        ewc2.fDZ = gbeArray;
        return gbeArray;
    }

    static /* synthetic */ gbe[] k(ewc ewc2) {
        return ewc2.fDZ;
    }

    static /* synthetic */ kki l(ewc ewc2) {
        return ewc2.bap;
    }

    static /* synthetic */ void m(ewc ewc2) {
        ewc2.aJm();
    }

    static /* synthetic */ asp n(ewc ewc2) {
        return ewc2.eBb;
    }

    static /* synthetic */ void a(ewc ewc2, gac gac2) {
        ewc2.b(gac2);
    }
}

