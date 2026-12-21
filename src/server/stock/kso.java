// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.creature.monster.SFCollisionSchemeManagerMonster$SwapStates;
import spenefett.util.SFGameTime;

public class kso {
    private static final boolean bX = false;
    private final iwl Xj;
    private SFCollisionSchemeManagerMonster$SwapStates kJz = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
    private gax kJA = null;
    private int hwV = -1;

    public kso(iwl iwl2) {
        assert (iwl2 != null);
        this.Xj = iwl2;
    }

    public gax cfS() {
        return this.kJA;
    }

    public void HY(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() CollisionSchemeID is invalid.");
            return;
        }
        if (this.kJA == null) {
            dkh.c(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() CollisionSchemeInfo is null.");
            return;
        }
        assert (this.kJA.hce >= 0);
        far far2 = this.kJA.vb(n2);
        if (far2 == null) {
            far2 = this.kJA.hcg;
        }
        if (far2.cCK.trim().equals("")) {
            dkh.c(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() StaticCollisionSchemeName is invalid.");
            return;
        }
        if (far2.cCL.trim().equals("")) {
            dkh.c(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() DynamicCollisionSchemeName is invalid.");
            return;
        }
        switch (this.kJz) {
            case NOT_SWAPPING: {
                this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.kJA.hcf = this.kJA.hce;
                this.kJA.hce = far2.cl;
                break;
            }
            case AWAITING_SENDING_SWAP_REQUEST: {
                this.kJA.hcf = this.kJA.hce;
                this.kJA.hce = far2.cl;
                break;
            }
            case AWAITING_SWAP_RESPONSE: {
                if (this.kJA.hce == far2.cl) break;
                this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.hwV = far2.cl;
                break;
            }
            case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                if (this.kJA.hce == far2.cl) {
                    this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.hwV = -1;
                    break;
                }
                this.hwV = far2.cl;
                break;
            }
            default: {
                dkh.c(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() Invalid swapstate provided: " + (Object)((Object)this.kJz));
                assert (false);
                return;
            }
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.kJz != SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST) {
            return;
        }
        if (this.Xj.bu() == null) {
            return;
        }
        if (!this.Xj.bu().isReadyToRun()) {
            return;
        }
        if (this.kJA == null) {
            return;
        }
        this.L(this.kJA.bak().cCK, this.kJA.bak().cCL);
        this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE;
    }

    public void a(oc oc2) {
        assert (this.kJA != null);
        assert (this.kJA.hce > 0);
        if (!oc2.IS) {
            dkh.c(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() CollisionScheme could not be swapped.");
            dkh.c(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() Swap failed for: " + this.kJA.bak());
            assert (this.kJA.hcf >= 0);
            switch (this.kJz) {
                case AWAITING_SWAP_RESPONSE: {
                    assert (this.hwV < 0);
                    this.kJz = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
                    this.kJA.hce = this.kJA.hcf;
                    this.kJA.hcf = -1;
                    break;
                }
                case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                    assert (this.hwV >= 0);
                    if (this.hwV == this.kJA.hcf) {
                        this.kJz = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
                        this.kJA.hce = this.kJA.hcf;
                    } else {
                        this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                        this.kJA.hce = this.hwV;
                    }
                    this.kJA.hcf = -1;
                    this.hwV = -1;
                    break;
                }
                default: {
                    dkh.c(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.kJz.name() + "'");
                    return;
                }
            }
            return;
        }
        switch (this.kJz) {
            case AWAITING_SWAP_RESPONSE: {
                assert (this.hwV < 0);
                this.kJz = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
                break;
            }
            case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                assert (this.hwV >= 0);
                this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.kJA.hce = this.hwV;
                this.hwV = -1;
                break;
            }
            default: {
                dkh.c(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.kJz.name() + "'");
                return;
            }
        }
        far far2 = this.kJA.bak();
        if (this.Xj.isServerObject()) {
            this.Ia(far2.cl);
        } else {
            this.HZ(far2.cl);
        }
    }

    public void initialize() {
        assert (this.kJA == null);
        this.bhs();
    }

    public void wP(int n2) {
        assert (n2 >= 0);
        assert (this.Xj != null);
        assert (!this.Xj.isServerObject());
        assert (!this.Xj.eS());
        if (!this.Xj.isInitialized() && this.kJA == null) {
            this.bhs();
        }
        assert (this.kJA.hcf < 0);
        switch (this.kJz) {
            case NOT_SWAPPING: {
                this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.kJA.hce = n2;
                break;
            }
            case AWAITING_SENDING_SWAP_REQUEST: {
                this.kJA.hce = n2;
                break;
            }
            case AWAITING_SWAP_RESPONSE: {
                if (this.kJA.hce == n2) break;
                this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.hwV = n2;
                break;
            }
            case AWAITING_SWAP_RESPONSE_AND_RESENDING: {
                if (this.kJA.hce == n2) {
                    this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.hwV = -1;
                    break;
                }
                this.hwV = n2;
                break;
            }
            default: {
                dkh.c(5, "SFCollisionSchemeManagerMonster", "notifyCollisionSchemeChanged() Invalid swapstate provided: " + (Object)((Object)this.kJz));
                assert (false);
                return;
            }
        }
    }

    private void bhs() {
        cex cex2 = (cex)hsj.bvJ().pi(this.Xj.br());
        assert (cex2 != null) : this.Xj.br();
        this.kJA = (gax)hsj.bwk().get(cex2.bv());
        if (this.kJA == null) {
            dkh.c(5, "SFCollisionSchemeManagerMonster", "getCollisionSchemeInfo() No collisionscheminfo found for meshfile '" + cex2.bv() + "'");
            return;
        }
        far far2 = this.kJA.bal();
        if (far2 == null) {
            dkh.c(5, "SFCollisionSchemeManagerMonster", "getCollisionSchemeInfo() No default collisionschememapping found.");
            assert (false);
            this.kJA = null;
            return;
        }
        this.kJA = this.kJA.baj();
        this.kJA.hce = far2.cl;
        this.kJA.hcf = -1;
        this.kJz = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
        assert (this.kJA.hcg != null);
    }

    private void L(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        assert (this.Xj.bu() != null);
        assert (this.Xj.bu().Jr() != null);
        boolean bl2 = true;
        if (this.Xj.eS()) {
            // empty if block
        }
        hal hal2 = (hal)this.Xj.getMessageDelegator().ef(3353);
        hal2.ada = this.Xj.eQ().getGUID();
        hal2.jse = false;
        hal2.awP = false;
        hal2.bT = this.Xj.bu().Jr();
        hal2.hQn = string;
        hal2.hQo = string2;
        hal2.hQp = "dummy.sfc";
        hal2.hQm = bl2;
        this.Xj.getMessageDelegator().a(hal2);
    }

    private void HZ(int n2) {
        assert (n2 > 0);
        bpz bpz2 = (bpz)this.Xj.getMessageDelegator().a(5123, this.Xj.getGUID(), this.Xj.atH());
        bpz2.cl = n2;
        this.Xj.getMessageDelegator().w(bpz2);
    }

    private void Ia(int n2) {
        assert (n2 > 0);
        bjf bjf2 = (bjf)this.Xj.getMessageDelegator().a(12058, this.Xj.getGUID(), bvd.cVY);
        bjf2.RV = 1;
        bjf2.cl = n2;
        this.Xj.getMessageDelegator().w(bjf2);
    }
}

