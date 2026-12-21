// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;

public class cvg {
    private final cuv rvp;
    private SFGUID rvq = null;
    private SFGUID rvr = null;
    private SFGUID rvs = null;

    public cvg(cuv cuv2) {
        this.rvp = cuv2;
    }

    public void cleanUp() {
        this.hhw();
        this.hhy();
        this.hia();
    }

    public void gpw() {
        this.hhw();
        this.hhy();
        this.hia();
    }

    public void aae(afx afx2) {
        int n = afx2.aop();
        if ((n & 1) > 0) {
            this.hhv();
        } else {
            this.hhw();
        }
        if ((n & 2) > 0) {
            this.hhx();
        } else {
            this.hhy();
        }
        if ((n & 4) > 0) {
            this.hhz();
        } else {
            this.hia();
        }
    }

    private int hhs() {
        int n = SFDarkfallConstants.aar(this.rvp.getResourceType());
        switch (n) {
            case 1: 
            case 5: {
                return SFSpecialEffectConstants.ygn;
            }
            case 3: {
                return SFSpecialEffectConstants.ygo;
            }
            case 4: 
            case 6: {
                return SFSpecialEffectConstants.ygp;
            }
            case 2: {
                return SFSpecialEffectConstants.ygq;
            }
        }
        return SFSpecialEffectConstants.ygn;
    }

    private int hht() {
        int n = SFDarkfallConstants.aar(this.rvp.getResourceType());
        switch (n) {
            case 1: 
            case 5: {
                return SFSpecialEffectConstants.ygr;
            }
            case 3: {
                return SFSpecialEffectConstants.ygs;
            }
            case 4: 
            case 6: {
                return SFSpecialEffectConstants.ygt;
            }
            case 2: {
                return SFSpecialEffectConstants.ygu;
            }
        }
        return SFSpecialEffectConstants.ygr;
    }

    private int hhu() {
        int n = SFDarkfallConstants.aar(this.rvp.getResourceType());
        switch (n) {
            case 1: 
            case 3: 
            case 5: {
                return SFSpecialEffectConstants.ygv;
            }
            case 2: 
            case 4: 
            case 6: {
                return SFSpecialEffectConstants.ygw;
            }
        }
        return SFSpecialEffectConstants.ygv;
    }

    private void hhv() {
        if (this.rvq != null) {
            return;
        }
        int n = this.hhs();
        this.rvq = this.bkd(n);
    }

    private void hhw() {
        if (this.rvq != null) {
            this.axb(this.rvq);
            this.rvq = null;
        }
    }

    private void hhx() {
        if (this.rvr != null) {
            return;
        }
        int n = this.hht();
        this.rvr = this.bkd(n);
    }

    private void hhy() {
        if (this.rvr != null) {
            this.axb(this.rvr);
            this.rvr = null;
        }
    }

    private void hhz() {
        if (this.rvs != null) {
            return;
        }
        int n = this.hhu();
        this.rvs = this.bkd(n);
    }

    private void hia() {
        if (this.rvs == null) {
            return;
        }
        this.axb(this.rvs);
        this.rvs = null;
    }

    private SFGUID bkd(int n) {
        if (this.rvp.gdz() == null) {
            return null;
        }
        SFGUID sFGUID = this.rvp.getMessageDelegator().azx(net.bpfw);
        gsk gsk2 = (gsk)this.rvp.getMessageDelegator().aap(13057, this.rvp.getGUID(), net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = sFGUID;
        gsk2.TargetObjectGUID = this.rvp.gdz().getGUID();
        gsk2.TargetPosition = this.rvp.gdz().gav();
        this.rvp.getMessageDelegator().abd(gsk2);
        return sFGUID;
    }

    private void axb(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        gsm gsm2 = (gsm)this.rvp.getMessageDelegator().aap(13058, this.rvp.getGUID(), net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        this.rvp.getMessageDelegator().abd(gsm2);
    }
}

