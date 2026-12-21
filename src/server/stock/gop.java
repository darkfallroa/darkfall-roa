// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFCollisionSchemeManager$SwapStates;
import spenefett.util.SFGameTime;

public class gop {
    private static final boolean bX = false;
    private final knc hwS;
    private SFCollisionSchemeManager$SwapStates hwT = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
    private gbo hwU = null;
    private int hwV = -1;

    public gop(knc knc2) {
        assert (knc2 != null);
        this.hwS = knc2;
    }

    public gbo bhq() {
        return this.hwU;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.hwT != SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST) {
            return;
        }
        if (this.hwS.bu() == null) {
            return;
        }
        if (!this.hwS.bu().isReadyToRun()) {
            return;
        }
        if (this.hwU == null) {
            return;
        }
        this.L(this.hwU.bav().cCK, this.hwU.bav().cCL);
        this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
    }

    public void a(oc oc2) {
        ble ble2;
        assert (this.hwU != null);
        assert (this.hwU.hce >= 0);
        if (!oc2.IS) {
            dkh.c(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() CollisionScheme could not be swapped.");
            dkh.c(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() Swap failed for: " + this.hwU.bav());
            assert (this.hwU.hcf >= 0);
            switch (this.hwT) {
                case AWAITING_SWAP_RESPONSE: {
                    assert (this.hwV < 0);
                    this.hwT = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
                    this.hwU.hce = this.hwU.hcf;
                    this.hwU.hcf = -1;
                    break;
                }
                case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                    assert (this.hwV >= 0);
                    if (this.hwV == this.hwU.hcf) {
                        this.hwT = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
                        this.hwU.hce = this.hwU.hcf;
                    } else {
                        this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                        this.hwU.hce = this.hwV;
                    }
                    this.hwU.hcf = -1;
                    this.hwV = -1;
                    break;
                }
                default: {
                    dkh.c(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.hwT.name() + "'");
                    return;
                }
            }
            return;
        }
        if (!this.hwS.isServerObject() && this.hwS.eS()) {
            ble2 = this.hwU.bav();
            if (ble2.JK == 5) {
                switch (ble2.NF) {
                    case 3: {
                        this.hwS.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_CROUCHING);
                        break;
                    }
                    case 6: {
                        this.hwS.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STANDING);
                    }
                }
            }
        }
        switch (this.hwT) {
            case AWAITING_SWAP_RESPONSE: {
                assert (this.hwV < 0);
                this.hwT = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
                break;
            }
            case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                assert (this.hwV >= 0);
                this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.hwU.hce = this.hwV;
                this.hwV = -1;
                break;
            }
            default: {
                dkh.c(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.hwT.name() + "'");
                return;
            }
        }
        if (this.hwS.isServerObject()) {
            ble2 = this.hwU.bav();
            this.wQ(ble2.cl);
        }
    }

    public void initialize() {
        assert (this.hwU == null);
        this.bhs();
    }

    public void wP(int n2) {
        assert (n2 >= 0);
        assert (this.hwS != null);
        assert (!this.hwS.isServerObject());
        assert (!this.hwS.eS());
        if (!this.hwS.isInitialized() && this.hwU == null) {
            this.bhs();
            if (this.hwU == null) {
                dkh.c(5, "SFCollisionSchemeManager", "notifyCollisionSchemeChanged() No collisionschemeinfo found.");
                return;
            }
        }
        assert (this.hwU.hcf < 0);
        switch (this.hwT) {
            case NOT_SWAPPING: {
                this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.hwU.hce = n2;
                break;
            }
            case AWAITING_SENDING_SWAP_REQUEST: {
                this.hwU.hce = n2;
                break;
            }
            case AWAITING_SWAP_RESPONSE: {
                if (this.hwU.hce == n2) break;
                this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.hwV = n2;
                break;
            }
            case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                if (this.hwU.hce == n2) {
                    this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.hwV = -1;
                    break;
                }
                this.hwV = n2;
                break;
            }
            default: {
                dkh.c(5, "SFCollisionSchemeManager", "notifyCollisionSchemeChanged() Invalid swapstate provided: " + (Object)((Object)this.hwT));
                assert (false);
                return;
            }
        }
    }

    public void w(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() LifeMode is invalid.");
            return;
        }
        if (this.hwU == null) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() CollisionSchemeInfo is null.");
            return;
        }
        assert (this.hwU.hce >= 0);
        ble ble2 = this.hwU.vd(n2);
        if (ble2 == null) {
            ble2 = this.hwU.hcP;
        }
        if (ble2.cCK.trim().equals("")) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() StaticCollisionSchemeName is invalid.");
            return;
        }
        if (ble2.cCL.trim().equals("")) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() DynamicCollisionSchemeName is invalid.");
            return;
        }
        switch (this.hwT) {
            case NOT_SWAPPING: {
                this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.hwU.hcf = this.hwU.hce;
                this.hwU.hce = ble2.cl;
                break;
            }
            case AWAITING_SENDING_SWAP_REQUEST: {
                this.hwU.hcf = this.hwU.hce;
                this.hwU.hce = ble2.cl;
                break;
            }
            case AWAITING_SWAP_RESPONSE: {
                if (this.hwU.hce == ble2.cl) break;
                this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.hwV = ble2.cl;
                break;
            }
            case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                if (this.hwU.hce == ble2.cl) {
                    this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.hwV = -1;
                    break;
                }
                this.hwV = ble2.cl;
                break;
            }
            default: {
                dkh.c(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() Invalid swapstate provided: " + (Object)((Object)this.hwT));
                assert (false);
                return;
            }
        }
    }

    public void cF(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() PostureMode is invalid.");
            return;
        }
        if (this.hwU == null) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() CollisionSchemeInfo is null.");
            return;
        }
        assert (this.hwU.hce >= 0);
        ble ble2 = this.hwU.ve(n2);
        if (ble2 == null) {
            if (this.hwU.hce == this.hwU.hcP.cl) {
                return;
            }
            ble2 = this.hwU.hcP;
        }
        if (ble2.cCK.trim().equals("")) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() StaticCollisionSchemeName is invalid.");
            return;
        }
        if (ble2.cCL.trim().equals("")) {
            dkh.c(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() DynamicCollisionSchemeName is invalid.");
            return;
        }
        switch (this.hwT) {
            case NOT_SWAPPING: {
                this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.hwU.hcf = this.hwU.hce;
                this.hwU.hce = ble2.cl;
                break;
            }
            case AWAITING_SENDING_SWAP_REQUEST: {
                this.hwU.hcf = this.hwU.hce;
                this.hwU.hce = ble2.cl;
                break;
            }
            case AWAITING_SWAP_RESPONSE: {
                if (this.hwU.hce == ble2.cl) break;
                this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.hwV = ble2.cl;
                break;
            }
            case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                if (this.hwU.hce == ble2.cl) {
                    this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.hwV = -1;
                    break;
                }
                this.hwV = ble2.cl;
                break;
            }
            default: {
                dkh.c(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() Invalid swapstate provided: " + (Object)((Object)this.hwT));
                assert (false);
                return;
            }
        }
    }

    public void bhr() {
        int n2 = 6;
        this.cF(n2);
    }

    private void bhs() {
        int n2;
        ble ble2;
        cex cex2 = (cex)hsj.bvJ().pi(this.hwS.br());
        assert (cex2 != null) : this.hwS.br();
        this.hwU = (gbo)hsj.bwj().get(cex2.bv());
        if (this.hwU == null) {
            if (lft.Kn(this.hwS.br())) {
                dkh.c(5, "SFCollisionSchemeManager", "getCollisionSchemeInfo() No collisionscheminfo found for meshfile '" + cex2.bv() + "'");
                return;
            }
            gax gax2 = (gax)hsj.bwk().get(cex2.bv());
            if (gax2 == null) {
                dkh.c(5, "SFCollisionSchemeManager", "getCollisionSchemeInfo() No collisionscheminfomonster found for meshfile '" + cex2.bv() + "'");
                return;
            }
            this.hwU = gax2.bai();
        }
        if ((ble2 = this.hwU.ve(n2 = 6)) == null) {
            dkh.c(5, "SFCollisionSchemeManager", "getCollisionSchemeInfo() No collisionschememapping found for posturemode '" + bwm.jQ(n2) + "'");
            assert (false);
            this.hwU = null;
            return;
        }
        this.hwU = this.hwU.bau();
        this.hwU.hce = ble2.cl;
        this.hwU.hcf = -1;
        this.hwT = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
        assert (this.hwU.hcP != null);
    }

    private void L(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        assert (this.hwS.bu() != null);
        assert (this.hwS.bu().Jr() != null);
        boolean bl2 = this.hwS.isServerObject() || this.hwU.hcf < 0;
        hal hal2 = (hal)this.hwS.getMessageDelegator().ef(3353);
        hal2.ada = this.hwS.eQ().getGUID();
        hal2.jse = false;
        hal2.awP = false;
        hal2.bT = this.hwS.bu().Jr();
        hal2.hQn = string;
        hal2.hQo = string2;
        hal2.hQp = "dummy.sfc";
        hal2.hQm = bl2;
        this.hwS.getMessageDelegator().a(hal2);
    }

    private void wQ(int n2) {
        assert (n2 >= 0);
        bh bh2 = (bh)this.hwS.getMessageDelegator().a(12046, this.hwS.getGUID(), bvd.cVY);
        bh2.RV = 1;
        bh2.cl = n2;
        this.hwS.getMessageDelegator().w(bh2);
    }
}

