// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class duc
extends hty
implements gog {
    public static final float eFL = 5.0f;
    public static final float eFM = 600.0f;
    public static final float eFN = 7200.0f;
    public static final float eFO = 15.0f;
    public static final boolean eFP = true;
    private int eFQ = 0;
    private boolean eFR = false;
    private boolean eFS = false;
    private ft[] eFT = null;
    private gkw[] eFU = null;
    private boolean eFV = false;
    private SFGUID dt = null;
    private double mN = 0.0;

    public duc() {
        this.setObjectType(117);
    }

    public int avI() {
        return this.eFQ;
    }

    public void oP(int n2) {
        this.eFQ = n2;
    }

    public void gn(boolean bl2) {
        this.eFR = bl2;
    }

    public boolean avJ() {
        return this.eFS;
    }

    public void go(boolean bl2) {
        this.eFS = bl2;
        if (this.Initialized && this.dt != null) {
            this.avK();
        }
    }

    public void b(ft[] ftArray) {
        this.eFT = ftArray;
    }

    public void a(gkw[] gkwArray) {
        this.eFU = gkwArray;
    }

    public void ad(double d2) {
        this.mN = d2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.eFV) {
            this.avL();
        }
    }

    public void c(ft[] ftArray) {
        int n2;
        if (this.eFT == null) {
            this.eFT = ftArray;
            return;
        }
        ft[] ftArray2 = new ft[this.eFT.length + ftArray.length];
        int n3 = 0;
        for (n2 = 0; n2 < ftArray.length; ++n2) {
            ftArray2[n3] = ftArray[n2];
            ++n3;
        }
        for (n2 = 0; n2 < this.eFT.length; ++n2) {
            ftArray2[n3] = this.eFT[n2];
            ++n3;
        }
        this.eFT = ftArray2;
    }

    @Override
    public void initialize() {
        assert (this.dt == null);
        assert (this.mN > 0.0);
        super.initialize();
        this.eR().rK().nU(true);
        boolean bl2 = true;
        if (this.eFR) {
            bl2 = false;
        } else if (!this.eR().rK().isEmpty()) {
            bl2 = false;
        } else if (this.eFT != null) {
            bl2 = false;
        } else if (this.eFU != null) {
            bl2 = false;
        }
        if (bl2) {
            this.H(5.0);
            this.avM();
        } else {
            this.H(this.mN);
            if (this.eFT != null && this.eFT.length > 0) {
                this.a(this.eFT);
            }
            if (this.eFU != null) {
                ft[] ftArray = new ft[this.eFU.length];
                int n2 = this.eFU.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    ftArray[i2] = new ft();
                    ftArray[i2].ResourceType = this.eFU[i2].ResourceType;
                    ftArray[i2].jW = this.eFU[i2].jW;
                }
                this.a(ftArray);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4354: {
                this.a((dzr)sFMessageBase);
                break;
            }
            case 4357: {
                this.a((idt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void f(gcu gcu2) {
        super.f(gcu2);
        duc duc2 = (duc)gcu2;
        duc2.oP(this.eFQ);
        duc2.gn(this.eFR);
        duc2.ad(this.mN);
    }

    private void avK() {
        if (this.dt == null) {
            return;
        }
        if (this.eFR && !this.eFS) {
            return;
        }
        if (!this.eR().rK().isEmpty()) {
            return;
        }
        this.avN();
        this.H(5.0);
        this.avM();
    }

    private void avL() {
        assert (this.eR().rK() != null);
        if (this.eR().rK().ccX().bnt()) {
            return;
        }
        this.MessageDelegator.bv(this.eR().getGUID());
        this.MessageDelegator.bv(this.GUID);
    }

    private void a(dzr dzr2) {
        if (dzr2.dt == null) {
            dkh.c(5, "SFStorageObjectCorpse", "handleTimerCreateResponse() TimerGUID is null.");
            return;
        }
        this.dt = dzr2.dt;
    }

    private void a(idt idt2) {
        this.dt = null;
        if (this.eR() == null) {
            dkh.c(5, "SFStorageObjectCorpse", "handleTimerTimeoutMessage() InventoryManager is null.");
            return;
        }
        if (this.eR().rK() == null) {
            dkh.c(5, "SFStorageObjectCorpse", "handleTimerTimeoutMessage() Inventory is null.");
            return;
        }
        this.eFV = true;
        if (!this.vP) {
            this.avM();
        }
    }

    private void avM() {
        this.vP = true;
        this.eR().rK().ccX().bns();
        this.bxk();
    }

    private void a(ft[] ftArray) {
        assert (ftArray != null);
        assert (ftArray.length > 0);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.bt = lmr.lnS;
        itz2.SourceObjectGUID = this.GUID;
        itz2.TargetObjectGUID = this.GUID;
        itz2.ctM = ftArray;
        itz2.ctN = false;
        itz2.jhq = true;
        this.MessageDelegator.w(itz2);
    }

    private void H(double d2) {
        assert (this.dt == null);
        assert (d2 > 0.0);
        bbw bbw2 = (bbw)this.MessageDelegator.a(4353, this.GUID, this.MessageDelegator.getGUID());
        bbw2.bwt = 1;
        bbw2.bT = this.GUID;
        bbw2.StartTime = 0.0;
        bbw2.mN = d2;
        this.MessageDelegator.w(bbw2);
    }

    private void avN() {
        assert (this.dt != null);
        cju cju2 = (cju)this.MessageDelegator.a(4355, this.GUID, this.MessageDelegator.getGUID());
        cju2.bwt = 1;
        cju2.dt = this.dt;
        cju2.dGW = false;
        this.MessageDelegator.w(cju2);
        this.dt = null;
    }

    @Override
    public final void a(gkw gkw2) {
        if (this.vP) {
            this.vP = false;
            this.avN();
            this.H(this.mN);
            this.eR().rK().ccX().bnr();
        }
    }

    @Override
    public final void a(gkw gkw2, int n2) {
    }

    @Override
    public final void b(gkw gkw2, int n2) {
    }

    @Override
    public final void b(gkw gkw2) {
        this.avK();
    }
}

