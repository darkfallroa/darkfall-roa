// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.creature.player;

import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.physicalobject.creature.player.SFCollisionSchemeManager$SwapStates;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class SFCollisionSchemeManager {
    private static final boolean rhd = false;
    private final cuu rhe;
    private SFCollisionSchemeManager$SwapStates rhf = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
    private ddm rhg = null;
    private int rff = -1;

    public SFCollisionSchemeManager(cuu cuu2) {
        assert (cuu2 != null);
        this.rhe = cuu2;
    }

    public ddm hcs() {
        return this.rhg;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.rhf != SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST) {
            return;
        }
        if (this.rhe.gdz() == null) {
            return;
        }
        if (!this.rhe.gdz().isReadyToRun()) {
            return;
        }
        if (this.rhg == null) {
            return;
        }
        this.aax(this.rhg.iff().two, this.rhg.iff().twp);
        this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
    }

    public void aaa(msn msn2) {
        ddo ddo2;
        assert (this.rhg != null);
        assert (this.rhg.twi >= 0);
        if (!msn2.bnei) {
            nhv.aav(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() CollisionScheme could not be swapped.");
            nhv.aav(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() Swap failed for: " + String.valueOf(this.rhg.iff()));
            assert (this.rhg.twj >= 0);
            switch (this.rhf.ordinal()) {
                case 2: {
                    assert (this.rff < 0);
                    this.rhf = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
                    this.rhg.twi = this.rhg.twj;
                    this.rhg.twj = -1;
                    break;
                }
                case 3: {
                    assert (this.rff >= 0);
                    if (this.rff == this.rhg.twj) {
                        this.rhf = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
                        this.rhg.twi = this.rhg.twj;
                    } else {
                        this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                        this.rhg.twi = this.rff;
                    }
                    this.rhg.twj = -1;
                    this.rff = -1;
                    break;
                }
                default: {
                    nhv.aav(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.rhf.name() + "'");
                    return;
                }
            }
            return;
        }
        if (!this.rhe.gvu() && this.rhe.hal()) {
            ddo2 = this.rhg.iff();
            if (ddo2.hdp == 5) {
                switch (ddo2.hdt) {
                    case 3: {
                        this.rhe.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_CROUCHING);
                        break;
                    }
                    case 6: {
                        this.rhe.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STANDING);
                    }
                }
            }
        }
        switch (this.rhf.ordinal()) {
            case 2: {
                assert (this.rff < 0);
                this.rhf = SFCollisionSchemeManager$SwapStates.NOT_SWAPPING;
                break;
            }
            case 3: {
                assert (this.rff >= 0);
                this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.rhg.twi = this.rff;
                this.rff = -1;
                break;
            }
            default: {
                nhv.aav(5, "SFCollisionSchemeManager", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.rhf.name() + "'");
                return;
            }
        }
        if (this.rhe.gvu()) {
            ddo2 = this.rhg.iff();
            this.bjg(ddo2.grs);
        }
    }

    public void initialize() {
        assert (this.rhg == null);
        this.hbv();
    }

    public void biz(int n) {
        assert (n >= 0);
        assert (this.rhe != null);
        assert (!this.rhe.gvu());
        assert (!this.rhe.hal());
        if (!this.rhe.isInitialized() && this.rhg == null) {
            this.hbv();
            if (this.rhg == null) {
                nhv.aav(5, "SFCollisionSchemeManager", "notifyCollisionSchemeChanged() No collisionschemeinfo found.");
                return;
            }
        }
        assert (this.rhg.twj < 0);
        switch (this.rhf.ordinal()) {
            case 0: {
                this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.rhg.twi = n;
                break;
            }
            case 1: {
                this.rhg.twi = n;
                break;
            }
            case 2: {
                if (this.rhg.twi == n) break;
                this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.rff = n;
                break;
            }
            case 3: {
                if (this.rhg.twi == n) {
                    this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.rff = -1;
                    break;
                }
                this.rff = n;
                break;
            }
            default: {
                nhv.aav(5, "SFCollisionSchemeManager", "notifyCollisionSchemeChanged() Invalid swapstate provided: " + String.valueOf((Object)this.rhf));
                assert (false);
                return;
            }
        }
    }

    public void bij(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() LifeMode is invalid.");
            return;
        }
        if (this.rhg == null) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() CollisionSchemeInfo is null.");
            return;
        }
        assert (this.rhg.twi >= 0);
        ddo ddo2 = this.rhg.bpw(n);
        if (ddo2 == null) {
            ddo2 = this.rhg.twk;
        }
        if (ddo2.two.trim().equals("")) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() StaticCollisionSchemeName is invalid.");
            return;
        }
        if (ddo2.twp.trim().equals("")) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() DynamicCollisionSchemeName is invalid.");
            return;
        }
        switch (this.rhf.ordinal()) {
            case 0: {
                this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.rhg.twj = this.rhg.twi;
                this.rhg.twi = ddo2.grs;
                break;
            }
            case 1: {
                this.rhg.twj = this.rhg.twi;
                this.rhg.twi = ddo2.grs;
                break;
            }
            case 2: {
                if (this.rhg.twi == ddo2.grs) break;
                this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.rff = ddo2.grs;
                break;
            }
            case 3: {
                if (this.rhg.twi == ddo2.grs) {
                    this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.rff = -1;
                    break;
                }
                this.rff = ddo2.grs;
                break;
            }
            default: {
                nhv.aav(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() Invalid swapstate provided: " + String.valueOf((Object)this.rhf));
                assert (false);
                return;
            }
        }
    }

    public void bik(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() PostureMode is invalid.");
            return;
        }
        if (this.rhg == null) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() CollisionSchemeInfo is null.");
            return;
        }
        assert (this.rhg.twi >= 0);
        ddo ddo2 = this.rhg.bpx(n);
        if (ddo2 == null) {
            if (this.rhg.twi == this.rhg.twk.grs) {
                return;
            }
            ddo2 = this.rhg.twk;
        }
        if (ddo2.two.trim().equals("")) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyLifeModeChanged() StaticCollisionSchemeName is invalid.");
            return;
        }
        if (ddo2.twp.trim().equals("")) {
            nhv.aav(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() DynamicCollisionSchemeName is invalid.");
            return;
        }
        switch (this.rhf.ordinal()) {
            case 0: {
                this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.rhg.twj = this.rhg.twi;
                this.rhg.twi = ddo2.grs;
                break;
            }
            case 1: {
                this.rhg.twj = this.rhg.twi;
                this.rhg.twi = ddo2.grs;
                break;
            }
            case 2: {
                if (this.rhg.twi == ddo2.grs) break;
                this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.rff = ddo2.grs;
                break;
            }
            case 3: {
                if (this.rhg.twi == ddo2.grs) {
                    this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.rff = -1;
                    break;
                }
                this.rff = ddo2.grs;
                break;
            }
            default: {
                nhv.aav(5, "SFCollisionSchemeManager", "notifyPostureModeChanged() Invalid swapstate provided: " + String.valueOf((Object)this.rhf));
                assert (false);
                return;
            }
        }
    }

    public void hct() {
        int n = 6;
        this.bik(n);
    }

    private void hbv() {
        int n;
        ddo ddo2;
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.rhe.getResourceType());
        assert (njb2 != null) : this.rhe.getResourceType();
        this.rhg = (ddm)SFGamelogicInfo.scx().get(njb2.kfe());
        if (this.rhg == null) {
            if (SFResourceConstants.buq(this.rhe.getResourceType())) {
                nhv.aav(5, "SFCollisionSchemeManager", "getCollisionSchemeInfo() No collisionscheminfo found for meshfile '" + njb2.kfe() + "'");
                return;
            }
            ddn ddn2 = (ddn)SFGamelogicInfo.scy().get(njb2.kfe());
            if (ddn2 == null) {
                nhv.aav(5, "SFCollisionSchemeManager", "getCollisionSchemeInfo() No collisionscheminfomonster found for meshfile '" + njb2.kfe() + "'");
                return;
            }
            this.rhg = ddn2.ifg();
        }
        if ((ddo2 = this.rhg.bpx(n = 6)) == null) {
            nhv.aav(5, "SFCollisionSchemeManager", "getCollisionSchemeInfo() No collisionschememapping found for posturemode '" + SFObjectStateConstants.bgc(n) + "'");
            assert (false);
            this.rhg = null;
            return;
        }
        this.rhg = this.rhg.ife();
        this.rhg.twi = ddo2.grs;
        this.rhg.twj = -1;
        this.rhf = SFCollisionSchemeManager$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
        assert (this.rhg.twk != null);
    }

    private void aax(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        assert (this.rhe.gdz() != null);
        assert (this.rhe.gdz().gau() != null);
        boolean bl = this.rhe.gvu() || this.rhg.twj < 0;
        mkp mkp2 = (mkp)this.rhe.getMessageDelegator().aae(3353);
        mkp2.afs = this.rhe.hap().getGUID();
        mkp2.acom = false;
        mkp2.ajnu = false;
        mkp2.eer = this.rhe.gdz().gau();
        mkp2.blsg = string;
        mkp2.blsh = string2;
        mkp2.blsi = "dummy.sfc";
        mkp2.blsf = bl;
        this.rhe.getMessageDelegator().aaa(mkp2);
    }

    private void bjg(int n) {
        assert (n >= 0);
        hek hek2 = (hek)this.rhe.getMessageDelegator().aap(12046, this.rhe.getGUID(), net.boyy);
        hek2.afnn = 1;
        hek2.grs = n;
        this.rhe.getMessageDelegator().abd(hek2);
    }
}

