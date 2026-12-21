// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFContainerViewManager$States;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class abk
extends esw
implements lct {
    private SFContainerViewManager$States adc = SFContainerViewManager$States.IDLE;
    private SFInventoryConstants.InventoryType add = null;
    private fxn ade = null;
    private SFGUID Mc = null;
    private hbe adf = null;
    private boolean adg = false;
    private boolean adh = false;
    private dsi adi = null;

    public SFInventoryConstants.InventoryType rJ() {
        return this.add;
    }

    public void a(SFInventoryConstants.InventoryType inventoryType) {
        this.add = inventoryType;
    }

    public kna rK() {
        return this.ade;
    }

    public void a(fxn fxn2) {
        this.ade = fxn2;
    }

    public SFGUID rL() {
        return this.Mc;
    }

    public void aM(SFGUID sFGUID) {
        this.Mc = sFGUID;
    }

    public hbe rM() {
        return this.adf;
    }

    public void d(hbe hbe2) {
        this.adf = hbe2;
    }

    public boolean rN() {
        return this.adg;
    }

    public void ay(boolean bl2) {
        this.adg = bl2;
    }

    public boolean rO() {
        return this.adh;
    }

    public void az(boolean bl2) {
        this.adh = bl2;
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        assert (this.adc == SFContainerViewManager$States.SESSION_INACTIVE);
        this.Active = false;
        this.MessageDelegator.bv(this.GUID);
    }

    @Override
    public final void initialize() {
        assert (this.adc == SFContainerViewManager$States.IDLE);
        super.initialize();
        if (this.adh) {
            this.rR();
            this.adc = SFContainerViewManager$States.SESSION_ACTIVE;
        }
        this.Active = false;
    }

    public final void cS(int n2) {
        switch (n2) {
            case 1: {
                if (this.adi == null || this.adi.eCG >= this.MessageDelegator.yx().TickCount) break;
                this.e(this.adi.NP, this.adi.iW);
                this.adi.eCG = this.MessageDelegator.yx().TickCount;
                break;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7944: {
                this.a((cnm)sFMessageBase);
                break;
            }
            case 12289: {
                this.a((baj)sFMessageBase);
                break;
            }
            case 12290: {
                this.a((csd)sFMessageBase);
                break;
            }
            case 9987: {
                this.a((egp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void nA() {
        if (this.adc != SFContainerViewManager$States.SESSION_ACTIVE) {
            return;
        }
        this.rQ();
        this.adc = SFContainerViewManager$States.SESSION_INACTIVE;
        this.Active = true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFContainerViewManager: GUID=");
        stringBuilder.append(this.GUID);
        if (this.adf != null) {
            stringBuilder.append(" '");
            stringBuilder.append(this.adf.h());
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }

    private float rP() {
        jyq jyq2 = this.ade.fo(this.Mc);
        if (jyq2 == null) {
            return 0.0f;
        }
        if (jyq2 instanceof cip) {
            return ((cip)jyq2).oN;
        }
        return ((buk)jyq2).getWeight();
    }

    private void a(cnm cnm2) {
        assert (this.Initialized);
        assert (this.Mc != null);
        Map map2 = null;
        map2 = this.adg ? this.ade.ccW().b(this.Mc, this.ade.aYk()) : this.ade.ccW().fm(this.Mc);
        ivz ivz2 = (ivz)this.MessageDelegator.a(7945, this.GUID, cnm2.cC());
        this.MessageDelegator.a(cnm2, ivz2);
        ivz2.jjO = map2;
        ivz2.Mc = this.Mc;
        ivz2.jjP = this.ade.ccV();
        ivz2.jjQ = this.rP();
        this.MessageDelegator.w(ivz2);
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
                if (this.adi != null) {
                    return;
                }
                this.adi = new dsi();
                this.adi.NP = baj2.cC();
                this.adi.iW = baj2.iW;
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
                if (this.adi == null) {
                    return;
                }
                this.adi = null;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(egp egp2) {
        if (!egp2.cC().equals(bvd.cXH)) {
            return;
        }
        if (this.adc == SFContainerViewManager$States.SESSION_ACTIVE) {
            this.nA();
            this.ade.hC(this.Mc);
        } else {
            dkh.c(5, "SFContainerViewManager", "handleStorageSessionEndRequestMessage() Session is not active: " + (Object)((Object)this.adc) + ". ContainerItemGUID =" + this.Mc + ", GUID = " + this.GUID);
        }
    }

    private void e(SFGUID sFGUID, int n2) {
        ghz ghz2 = (ghz)this.MessageDelegator.a(12291, this.GUID, sFGUID);
        ghz2.iW = n2;
        this.MessageDelegator.w(ghz2);
    }

    private void rQ() {
        assert (this.adc == SFContainerViewManager$States.SESSION_ACTIVE);
        assert (this.ade != null);
        assert (this.Mc != null);
        hoj hoj2 = (hoj)this.MessageDelegator.a(9986, this.GUID, bvd.cXH);
        hoj2.Mc = this.Mc;
        this.MessageDelegator.w(hoj2);
    }

    private void rR() {
        assert (this.adc == SFContainerViewManager$States.IDLE);
        assert (this.ade != null);
        assert (this.Mc != null);
        fwo fwo2 = (fwo)this.MessageDelegator.a(9985, this.GUID, bvd.cXH);
        fwo2.gWc = this.GUID;
        fwo2.aNO = this.ade.getGUID();
        fwo2.Mc = this.Mc;
        fwo2.adf = this.adf;
        fwo2.gWd = this.ade.ccU();
        fwo2.gWe = this.add;
        this.MessageDelegator.w(fwo2);
    }
}

