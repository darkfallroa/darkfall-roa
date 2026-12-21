// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject.creature.monster;

import spenefett.gamelogic.framework.object.physicalobject.creature.monster.SFCollisionSchemeManagerMonster$SwapStates;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class SFCollisionSchemeManagerMonster {
    private static final boolean rfb = false;
    private final ctk rfc;
    private SFCollisionSchemeManagerMonster$SwapStates rfd = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
    private ddn rfe = null;
    private int rff = -1;

    public SFCollisionSchemeManagerMonster(ctk ctk2) {
        assert (ctk2 != null);
        this.rfc = ctk2;
    }

    public ddn hbu() {
        return this.rfe;
    }

    public void arl(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() CollisionSchemeID is invalid.");
            return;
        }
        if (this.rfe == null) {
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() CollisionSchemeInfo is null.");
            return;
        }
        assert (this.rfe.twi >= 0);
        ddp ddp2 = this.rfe.bpy(n);
        if (ddp2 == null) {
            ddp2 = this.rfe.twm;
        }
        if (ddp2.two.trim().equals("")) {
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() StaticCollisionSchemeName is invalid.");
            return;
        }
        if (ddp2.twp.trim().equals("")) {
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() DynamicCollisionSchemeName is invalid.");
            return;
        }
        switch (this.rfd.ordinal()) {
            case 0: {
                this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.rfe.twj = this.rfe.twi;
                this.rfe.twi = ddp2.grs;
                break;
            }
            case 1: {
                this.rfe.twj = this.rfe.twi;
                this.rfe.twi = ddp2.grs;
                break;
            }
            case 2: {
                if (this.rfe.twi == ddp2.grs) break;
                this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.rff = ddp2.grs;
                break;
            }
            case 3: {
                if (this.rfe.twi == ddp2.grs) {
                    this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.rff = -1;
                    break;
                }
                this.rff = ddp2.grs;
                break;
            }
            default: {
                nhv.aav(5, "SFCollisionSchemeManagerMonster", "changeCollisionScheme() Invalid swapstate provided: " + String.valueOf((Object)this.rfd));
                assert (false);
                return;
            }
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.rfd != SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST) {
            return;
        }
        if (this.rfc.gdz() == null) {
            return;
        }
        if (!this.rfc.gdz().isReadyToRun()) {
            return;
        }
        if (this.rfe == null) {
            return;
        }
        this.aax(this.rfe.ifi().two, this.rfe.ifi().twp);
        this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE;
    }

    public void aaa(msn msn2) {
        assert (this.rfe != null);
        assert (this.rfe.twi > 0);
        if (!msn2.bnei) {
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() CollisionScheme could not be swapped.");
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() Swap failed for: " + String.valueOf(this.rfe.ifi()));
            assert (this.rfe.twj >= 0);
            switch (this.rfd.ordinal()) {
                case 2: {
                    assert (this.rff < 0);
                    this.rfd = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
                    this.rfe.twi = this.rfe.twj;
                    this.rfe.twj = -1;
                    break;
                }
                case 3: {
                    assert (this.rff >= 0);
                    if (this.rff == this.rfe.twj) {
                        this.rfd = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
                        this.rfe.twi = this.rfe.twj;
                    } else {
                        this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                        this.rfe.twi = this.rff;
                    }
                    this.rfe.twj = -1;
                    this.rff = -1;
                    break;
                }
                default: {
                    nhv.aav(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.rfd.name() + "'");
                    return;
                }
            }
            return;
        }
        switch (this.rfd.ordinal()) {
            case 2: {
                assert (this.rff < 0);
                this.rfd = SFCollisionSchemeManagerMonster$SwapStates.NOT_SWAPPING;
                break;
            }
            case 3: {
                assert (this.rff >= 0);
                this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.rfe.twi = this.rff;
                this.rff = -1;
                break;
            }
            default: {
                nhv.aav(5, "SFCollisionSchemeManagerMonster", "handleCollisionSchemeResponse() Invalid swapstate found: '" + this.rfd.name() + "'");
                return;
            }
        }
        ddp ddp2 = this.rfe.ifi();
        if (this.rfc.gvu()) {
            this.bjb(ddp2.grs);
        } else if (this.rfc.hal()) {
            this.bja(ddp2.grs);
        }
    }

    public void initialize() {
        assert (this.rfe == null);
        this.hbv();
    }

    public void biz(int n) {
        assert (n >= 0);
        assert (this.rfc != null);
        assert (!this.rfc.gvu());
        assert (!this.rfc.hal());
        if (!this.rfc.isInitialized() && this.rfe == null) {
            this.hbv();
        }
        if (this.rfe == null || this.rfe.bpy(n) == null) {
            return;
        }
        assert (this.rfe.twj < 0);
        switch (this.rfd.ordinal()) {
            case 0: {
                this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
                this.rfe.twi = n;
                break;
            }
            case 1: {
                this.rfe.twi = n;
                break;
            }
            case 2: {
                if (this.rfe.twi == n) break;
                this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE_AND_RESENDING;
                this.rff = n;
                break;
            }
            case 3: {
                if (this.rfe.twi == n) {
                    this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SWAP_RESPONSE;
                    this.rff = -1;
                    break;
                }
                this.rff = n;
                break;
            }
            default: {
                nhv.aav(5, "SFCollisionSchemeManagerMonster", "notifyCollisionSchemeChanged() Invalid swapstate provided: " + String.valueOf((Object)this.rfd));
                assert (false);
                return;
            }
        }
    }

    private void hbv() {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(this.rfc.getResourceType());
        assert (njb2 != null) : this.rfc.getResourceType();
        this.rfe = (ddn)SFGamelogicInfo.scy().get(njb2.kfe());
        if (this.rfe == null) {
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "getCollisionSchemeInfo() No collisionscheminfo found for meshfile '" + njb2.kfe() + "'");
            return;
        }
        ddp ddp2 = this.rfe.ifj();
        if (ddp2 == null) {
            nhv.aav(5, "SFCollisionSchemeManagerMonster", "getCollisionSchemeInfo() No default collisionschememapping found.");
            assert (false);
            this.rfe = null;
            return;
        }
        this.rfe = this.rfe.ifh();
        this.rfe.twi = ddp2.grs;
        this.rfe.twj = -1;
        this.rfd = SFCollisionSchemeManagerMonster$SwapStates.AWAITING_SENDING_SWAP_REQUEST;
        assert (this.rfe.twm != null);
    }

    private void aax(String string, String string2) {
        assert (string != null);
        assert (string2 != null);
        assert (this.rfc.gdz() != null);
        assert (this.rfc.gdz().gau() != null);
        boolean bl = true;
        if (this.rfc.hal()) {
            // empty if block
        }
        mkp mkp2 = (mkp)this.rfc.getMessageDelegator().aae(3353);
        mkp2.afs = this.rfc.hap().getGUID();
        mkp2.acom = false;
        mkp2.ajnu = false;
        mkp2.eer = this.rfc.gdz().gau();
        mkp2.blsg = string;
        mkp2.blsh = string2;
        mkp2.blsi = "dummy.sfc";
        mkp2.blsf = bl;
        this.rfc.getMessageDelegator().aaa(mkp2);
    }

    private void bja(int n) {
        assert (n > 0);
        fhr fhr2 = (fhr)this.rfc.getMessageDelegator().aap(5123, this.rfc.getGUID(), this.rfc.fpd());
        fhr2.grs = n;
        this.rfc.getMessageDelegator().abd(fhr2);
    }

    private void bjb(int n) {
        assert (n > 0);
        hdx hdx2 = (hdx)this.rfc.getMessageDelegator().aap(12058, this.rfc.getGUID(), net.boyy);
        hdx2.afnn = 1;
        hdx2.grs = n;
        this.rfc.getMessageDelegator().abd(hdx2);
    }
}

