// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class inh
extends jov
implements lct {
    public static final int iYV = 1;
    private glc iYW = null;
    private boolean iYX = false;
    private glc iYY = null;
    private boolean iYZ = false;
    private boolean iZa = false;
    private double iZb = 0.0;
    private boolean dCw = false;
    private boolean dGY = false;
    private dsi iZc = null;

    public inh(int n2) {
        super(n2, false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.dGY) {
            if (this.iZa && this.iZb <= sFGameTime.TotalTime) {
                this.bGZ();
                this.cS(1);
            }
        } else {
            if (this.iYW == null || !this.iYW.aOg()) {
                return;
            }
            if (this.iYY == null || !this.iYY.aOg()) {
                return;
            }
            this.dGY = true;
            if (hip.bqA() && !this.dGS) {
                return;
            }
            this.iYW.eR().rK().a(new elj(this));
            this.iYY.eR().rK().d(SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER);
            this.iYY.eR().rK().a(new eli(this));
            this.bHb();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 12289: {
                this.a((baj)sFMessageBase);
                break;
            }
            case 12290: {
                this.a((csd)sFMessageBase);
                break;
            }
            case 4871: {
                this.a((cjs)sFMessageBase);
                break;
            }
            case 4878: {
                this.b((ixw)sFMessageBase);
                break;
            }
            case 4879: {
                this.a((ady)sFMessageBase);
                break;
            }
            case 18438: {
                this.a((aav)sFMessageBase);
                break;
            }
            case 18440: {
                this.a((ew)sFMessageBase);
                break;
            }
            case 18441: {
                this.a((ldf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void dX(SFGUID sFGUID) {
        if (this.dGT.equals(sFGUID)) {
            assert (this.iYW == null);
            this.iYW = (glc)this.br(sFGUID);
        } else if (this.dGU.equals(sFGUID)) {
            assert (this.iYY == null);
            this.iYY = (glc)this.br(sFGUID);
        } else {
            return;
        }
        this.Active = true;
    }

    private void bGY() {
        this.iZa = true;
        this.iZb = this.MessageDelegator.yx().TotalTime + 1.0;
    }

    private void bGZ() {
        this.iZa = false;
        this.iZb = 0.0;
    }

    private float bHa() {
        assert (this.dGY);
        if (this.iYW == null) {
            return 0.0f;
        }
        if (this.iYY == null) {
            return 0.0f;
        }
        if (this.iYY.eR() == null) {
            return 0.0f;
        }
        if (this.iYY.eR().rK() == null) {
            return 0.0f;
        }
        float f2 = this.aaZ().vK().eR().rK().ccW().apn();
        float f3 = this.iYW.eR().rK().ccW().apn();
        float f4 = this.iYY.eR().rK().ccW().apn();
        return f2 - f3 + f4;
    }

    private void a(baj baj2) {
        if (baj2.iW <= 0) {
            return;
        }
        if (baj2.bsq <= 0) {
            return;
        }
        switch (baj2.bsq) {
            case 1: {
                if (this.iZc != null) {
                    return;
                }
                this.iZc = new dsi();
                this.iZc.NP = baj2.cC();
                this.iZc.iW = baj2.iW;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(csd csd2) {
        if (csd2.bsq <= 0) {
            return;
        }
        switch (csd2.bsq) {
            case 1: {
                if (this.iZc == null) {
                    return;
                }
                this.iZc = null;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(cjs cjs2) {
        assert (this.dwf == SFSessionHandler$States.NO_SESSION);
        if (cjs2.dGT == null) {
            return;
        }
        if (cjs2.dGU == null) {
            return;
        }
        if (cjs2.dGV == null) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STARTED;
        this.dGS = cjs2.dGS;
        this.dGT = bvd.i(cjs2.dGT, this.GUID.getNodeID());
        this.dGU = bvd.i(cjs2.dGU, this.GUID.getNodeID());
        this.dGV = cjs2.dGV;
        this.dY(this.dGT);
        this.dY(this.dGU);
    }

    private void b(ixw ixw2) {
        ixw ixw3;
        assert (this.dwf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.abb();
        if (!ixw2.cC().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.dwf = SFSessionHandler$States.SESSION_STOPPED;
        if (hip.bqA() && !this.dGS) {
            this.dGT = null;
            this.dGU = null;
            this.abc();
            return;
        }
        if (this.iYW != null) {
            ixw2.l(this.GUID);
            ixw2.hD(this.dGT);
            this.MessageDelegator.w(ixw2);
        }
        if (this.iYY != null) {
            ixw3 = (ixw)ixw2.clone();
            ixw3.l(this.GUID);
            ixw3.hD(this.dGU);
            this.MessageDelegator.w(ixw3);
        }
        if (this.dCw) {
            ixw3 = (ixw)this.MessageDelegator.a(4878, this.GUID, bvd.cXH);
            this.MessageDelegator.w(ixw3);
        }
        this.dGT = null;
        this.dGU = null;
        this.abc();
    }

    private void a(ady ady2) {
        if (this.dwf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.dwf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        ady2.l(this.GUID);
        ady2.hD(this.abb());
        this.MessageDelegator.w(ady2);
        if (!hip.bqA() && !this.dGS) {
            this.iYW = null;
            this.iYY = null;
            return;
        }
        ixw ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, bvd.cXH);
        this.MessageDelegator.w(ixw2);
        ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, this.dGT);
        this.MessageDelegator.w(ixw2);
        ixw2 = (ixw)this.MessageDelegator.a(4878, this.GUID, this.dGU);
        this.MessageDelegator.w(ixw2);
        this.iYW = null;
        this.iYY = null;
        this.dCw = false;
    }

    private void a(ldf ldf2) {
        switch (ldf2.RV) {
            case 1: {
                this.iYX = ldf2.ib;
                this.iYZ = ldf2.ib;
                break;
            }
            case 2: {
                if (this.iYZ == ldf2.ib) {
                    return;
                }
                this.iYZ = ldf2.ib;
                break;
            }
            case 3: {
                if (this.iYX == ldf2.ib) {
                    return;
                }
                this.iYX = ldf2.ib;
                break;
            }
            default: {
                return;
            }
        }
        if (this.dGY) {
            this.bGY();
            this.cS(1);
        }
    }

    private void a(aav aav2) {
        assert (this.dGY);
        ipa ipa2 = (ipa)this.MessageDelegator.a(18439, this.GUID, aav2.cC());
        ipa2.iYX = this.iYX;
        ipa2.iYZ = this.iYZ;
        ipa2.iZa = this.iZa;
        ipa2.jaW = this.aaZ().vK().eR().rK().ccV();
        ipa2.jaX = this.bHa();
        this.MessageDelegator.w(ipa2);
    }

    private void a(ew ew2) {
        assert (this.dGY);
        assert (this.iYW != null);
        assert (this.iYY != null);
        if (this.iZa) {
            this.cS(1);
            return;
        }
        if (this.iYX == ew2.ib) {
            this.cS(1);
            return;
        }
        if (this.iYY.eR() == null) {
            this.cS(1);
            return;
        }
        if (this.iYY.eR().rK() == null) {
            this.cS(1);
            return;
        }
        this.iYX = ew2.ib;
        this.bGY();
        ew2.l(this.GUID);
        ew2.hD(this.abb());
        if (this.iYX) {
            ew2.ic = this.iYW.eR().rK().ccW().apb();
            ew2.id = this.iYY.eR().rK().ccW().apb();
            if (ew2.ic.length == 0 && ew2.id.length == 0) {
                this.iYX = false;
                this.bGZ();
                this.cS(1);
                return;
            }
        }
        this.MessageDelegator.w(ew2);
        this.cS(1);
    }

    private void cS(int n2) {
        switch (n2) {
            case 1: {
                if (this.iZc == null || this.iZc.eCG >= this.MessageDelegator.yx().TickCount) break;
                this.e(this.iZc.NP, this.iZc.iW);
                this.iZc.eCG = this.MessageDelegator.yx().TickCount;
                break;
            }
        }
    }

    private void e(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        ghz ghz2 = (ghz)this.MessageDelegator.a(12291, this.GUID, sFGUID);
        ghz2.iW = n2;
        this.MessageDelegator.w(ghz2);
    }

    private void bHb() {
        assert (this.iYW != null);
        assert (this.iYY != null);
        assert (this.dGY);
        assert (!this.dCw);
        dhk dhk2 = (dhk)this.MessageDelegator.a(18437, this.GUID, bvd.cXH);
        dhk2.nt = this.GUID;
        dhk2.dGV = this.dGV;
        abk abk2 = this.iYW.hU(this.GUID);
        assert (abk2 != null);
        dhk2.ero = abk2.getGUID();
        dhk2.erp = abk2.rK().getGUID();
        dhk2.erq = abk2.rL();
        dhk2.err = abk2.rK().ccU();
        dhk2.ers = abk2.rJ();
        abk abk3 = this.iYY.hU(this.GUID);
        assert (abk3 != null);
        dhk2.ert = abk3.getGUID();
        dhk2.eru = abk3.rK().getGUID();
        dhk2.erv = abk3.rL();
        dhk2.erw = abk3.rK().ccU();
        dhk2.erx = abk3.rJ();
        this.MessageDelegator.w(dhk2);
        this.dCw = true;
    }

    static /* synthetic */ boolean a(inh inh2, boolean bl2) {
        inh2.iYX = bl2;
        return inh2.iYX;
    }

    static /* synthetic */ boolean b(inh inh2, boolean bl2) {
        inh2.iYZ = bl2;
        return inh2.iYZ;
    }

    static /* synthetic */ void a(inh inh2) {
        inh2.bGY();
    }

    static /* synthetic */ void a(inh inh2, int n2) {
        inh2.cS(n2);
    }
}

