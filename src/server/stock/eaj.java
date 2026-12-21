// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class eaj {
    private final dll ery;
    private SFGUID fbg = null;
    private SFGUID fbh = null;
    private SFGUID fbi = null;

    public eaj(dll dll2) {
        this.ery = dll2;
    }

    public void cleanUp() {
        this.ayu();
        this.ayw();
        this.ayy();
    }

    public void c(biu biu2) {
        int n2 = biu2.NS();
        if ((n2 & 1) > 0) {
            this.ayt();
        } else {
            this.ayu();
        }
        if ((n2 & 2) > 0) {
            this.ayv();
        } else {
            this.ayw();
        }
        if ((n2 & 4) > 0) {
            this.ayx();
        } else {
            this.ayy();
        }
    }

    private int ayq() {
        int n2 = igs.Cv(this.ery.br());
        switch (n2) {
            case 1: 
            case 5: {
                return lut.lyt;
            }
            case 3: {
                return lut.lyu;
            }
            case 4: 
            case 6: {
                return lut.lyv;
            }
            case 2: {
                return lut.lyw;
            }
        }
        return lut.lyt;
    }

    private int ayr() {
        int n2 = igs.Cv(this.ery.br());
        switch (n2) {
            case 1: 
            case 5: {
                return lut.lyx;
            }
            case 3: {
                return lut.lyy;
            }
            case 4: 
            case 6: {
                return lut.lyz;
            }
            case 2: {
                return lut.lyA;
            }
        }
        return lut.lyx;
    }

    private int ays() {
        int n2 = igs.Cv(this.ery.br());
        switch (n2) {
            case 1: 
            case 3: 
            case 5: {
                return lut.lyB;
            }
            case 2: 
            case 4: 
            case 6: {
                return lut.lyC;
            }
        }
        return lut.lyB;
    }

    private void ayt() {
        if (this.fbg != null) {
            return;
        }
        int n2 = this.ayq();
        this.fbg = this.pG(n2);
    }

    private void ayu() {
        if (this.fbg != null) {
            this.fM(this.fbg);
            this.fbg = null;
        }
    }

    private void ayv() {
        if (this.fbh != null) {
            return;
        }
        int n2 = this.ayr();
        this.fbh = this.pG(n2);
    }

    private void ayw() {
        if (this.fbh != null) {
            this.fM(this.fbh);
            this.fbh = null;
        }
    }

    private void ayx() {
        if (this.fbi != null) {
            return;
        }
        int n2 = this.ays();
        this.fbi = this.pG(n2);
    }

    private void ayy() {
        if (this.fbi == null) {
            return;
        }
        this.fM(this.fbi);
        this.fbi = null;
    }

    private SFGUID pG(int n2) {
        if (this.ery.bu() == null) {
            return null;
        }
        SFGUID sFGUID = this.ery.getMessageDelegator().bk(bvd.cZb);
        gmp gmp2 = (gmp)this.ery.getMessageDelegator().a(13057, this.ery.getGUID(), bvd.cZb);
        gmp2.SpecialEffectType = n2;
        gmp2.kl = sFGUID;
        gmp2.TargetObjectGUID = this.ery.bu().getGUID();
        gmp2.TargetPosition = this.ery.bu().getPosition();
        this.ery.getMessageDelegator().w(gmp2);
        return sFGUID;
    }

    private void fM(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        cvu cvu2 = (cvu)this.ery.getMessageDelegator().a(13058, this.ery.getGUID(), bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = sFGUID;
        this.ery.getMessageDelegator().w(cvu2);
    }
}

