// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.dynamicloot.SFDynamicLootConstraint;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dfc
extends cgf
implements cgj {
    private final dff vls;
    private final dfd vlt;
    private static final double vlu = 15.0;
    private static final SFVector3 vlv = new SFVector3(0.0, -1.0, 0.0);
    private static final float vlw = 3000.0f;
    private SFGUID vlx;
    private int vly = -1;
    private double vlz = 0.0;
    private double vlg = 0.0;
    private mhp qbi = null;
    private fpa qbj = null;
    private static final boolean vma = false;

    public dfc(dff dff2, dfd dfd2) {
        this.vls = dff2;
        this.vlt = dfd2;
        this.vlz = -this.vlt.ihu();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.ihj();
    }

    public boolean ihg() {
        if (!this.ihh()) {
            return false;
        }
        if (this.vlx == null) {
            return false;
        }
        this.avq(this.vlx);
        this.vlx = null;
        return true;
    }

    private boolean ihh() {
        if (this.vlx != null) {
            return true;
        }
        return this.qbj != null;
    }

    private boolean ihi() {
        return this.qbi != null;
    }

    private void ihj() {
        if (this.ihh()) {
            if (this.vlz + (double)this.vlt.iht() < this.MessageDelegator.fcs().TotalTime && this.vlx != null) {
                this.avq(this.vlx);
                this.vlx = null;
            }
        } else if (!this.ihi() && this.vlz + (double)this.vlt.ihu() < this.MessageDelegator.fcs().TotalTime && this.vlg + 15.0 < this.MessageDelegator.fcs().TotalTime) {
            this.vlg = this.MessageDelegator.fcs().TotalTime;
            this.giy();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aac((fpb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aac(fpb fpb2) {
        assert (this.qbj != null);
        assert (this.vlx == null);
        assert (fpb2.lcj() != null);
        this.vlx = fpb2.lcj();
        this.vlz = this.MessageDelegator.fcs().TotalTime;
        this.qbj = null;
        this.vls.aaa(this.vlx, this);
    }

    private void avq(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = null;
        sFGUID2 = SFDarkfallConfig.sah() ? net.bpaz : net.acu(net.bpaz, this.vly);
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), sFGUID2);
        fpe2.awx(false);
        fpe2.bhl(sFGUID);
        this.MessageDelegator.abd(fpe2);
        this.vls.aab(sFGUID, this);
    }

    private SFVector3 gjx() {
        SFVector3 sFVector3;
        if (this.vlt.ihv() == SFDynamicLootConstraint.NONE || this.vlt.ihv() == SFDynamicLootConstraint.SEA || this.vlt.ihv() == SFDynamicLootConstraint.OCEAN_FLOOR) {
            float f = SFDarkfallConfig.bpkk.x / 2.0f;
            float f2 = SFDarkfallConfig.bpkk.z / 2.0f;
            float f3 = nhd.lerp(-f, f, (float)Math.random());
            float f4 = nhd.lerp(-f2, f2, (float)Math.random());
            sFVector3 = new SFVector3(f3, 1000.0f, f4);
        } else {
            float f = nhd.lerp(this.vlt.ihl(), this.vlt.ihm(), (float)Math.random());
            float f5 = nhd.lerp(this.vlt.ihn(), this.vlt.iho(), (float)Math.random());
            sFVector3 = new SFVector3(f, 1000.0f, f5);
        }
        return sFVector3;
    }

    private void giy() {
        SFVector3 sFVector3 = this.gjx();
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(vlv);
        mhp2.setLength(3000.0f);
        this.MessageDelegator.aaa(mhp2);
        this.qbi = mhp2;
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        assert (this.qbi != null);
        if (mrn2.aghs == null || mrn2.aghs.length == 0) {
            // empty if block
        }
        this.qbi = null;
        if (mrn2.ResourceTypes == null) {
            return;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            return;
        }
        if (mrn2.aghs == null) {
            return;
        }
        int n = 0;
        float f = SFDarkfallConfig.bpki.y;
        int n2 = -1;
        int n3 = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.aghs[i].y > f) {
                n = i;
                f = mrn2.aghs[i].y;
            }
            if (mrn2.ResourceTypes[i] == SFResourceConstants.vbm) {
                n2 = i;
                continue;
            }
            if (mrn2.ResourceTypes[i] != SFResourceConstants.ulk) continue;
            n3 = i;
        }
        float f2 = 0.0f;
        if (mrn2.ResourceTypes[n] == SFResourceConstants.vbm && n3 >= 0) {
            f2 = mrn2.aghs[n2].y - mrn2.aghs[n3].y;
        }
        if (this.vlt.gji() > 0.0f && mrn2.ResourceTypes[n] != SFResourceConstants.vbm) {
            return;
        }
        if (mrn2.ResourceTypes[n] == SFResourceConstants.vbm) {
            if (f2 < this.vlt.gji() || f2 > this.vlt.gjj()) {
                return;
            }
            if (!this.vlt.gjk() && n3 > -1) {
                n = n3;
            }
        }
        if (SFResourceConstants.bqu(this.vlt.ihp())) {
            if (mrn2.ResourceTypes[n] != SFResourceConstants.ulk) {
                return;
            }
        } else if (!(SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[n], SFResourceConstants.ulj) || SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[n], SFResourceConstants.uni) || SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[n], SFResourceConstants.ulk) || mrn2.ResourceTypes[n] == SFResourceConstants.vbm && this.vlt.gjk())) {
            return;
        }
        assert (mrn2.aghs[n] != null);
        if (!this.vlt.aab(mrn2.bncw[n], mrn2.aghs[n])) {
            return;
        }
        this.afe(mrn2.aghs[n]);
    }

    private void afe(SFVector3 sFVector3) {
        assert (this.qbj == null);
        SFGUID sFGUID = null;
        if (SFDarkfallConfig.sah()) {
            sFGUID = net.bpaz;
        } else {
            this.vly = this.vls.bsb();
            sFGUID = net.acu(net.bpaz, this.vly);
        }
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), sFGUID);
        fpa2.blt(0);
        fpa2.col(this.vlt.ihp());
        fpa2.aha(sFVector3);
        float f = (float)(Math.PI * Math.random());
        fpa2.abw(new nir(new SFVector3(0.0f, f, 0.0f)));
        fpa2.aww(true);
        fpa2.bhj(null);
        this.MessageDelegator.abd(fpa2);
        this.qbj = fpa2;
    }
}

