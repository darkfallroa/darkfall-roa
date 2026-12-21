// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class khm {
    private final gcu acg;
    private boolean krL = true;
    private SFGUID krM = null;

    public khm(gcu gcu2) {
        assert (gcu2 != null);
        this.acg = gcu2;
    }

    public void cleanUp() {
        this.caY();
    }

    public void i(dsy dsy2) {
        if (dsy2.getType() != 1280) {
            return;
        }
        exf exf2 = (exf)dsy2;
        this.setActive(exf2.getBooleanValue());
    }

    private void setActive(boolean bl2) {
        if (bl2) {
            if (!this.krL) {
                this.caW();
            }
            this.caY();
        }
        if (!bl2) {
            if (this.krL) {
                this.caV();
            }
            this.caX();
        }
        this.krL = bl2;
    }

    private SFGUID a(int n2, SFVector3 sFVector3, SFGUID sFGUID) {
        SFGUID sFGUID2 = this.acg.getMessageDelegator().bk(bvd.cUT);
        gmp gmp2 = (gmp)this.acg.getMessageDelegator().a(13057, this.acg.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setTargetPosition(sFVector3);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.fL(sFGUID2);
        gmp2.kt(true);
        gmp2.setPower(0.0f);
        this.acg.getMessageDelegator().w(gmp2);
        return sFGUID2;
    }

    private void caV() {
        if (this.acg.bu() == null) {
            return;
        }
        this.a(lut.lxQ, this.acg.bu().getPosition(), this.acg.bu().getGUID());
    }

    private void caW() {
        if (this.acg.bu() == null) {
            return;
        }
        this.a(lut.lxR, this.acg.bu().getPosition(), this.acg.bu().getGUID());
    }

    private void caX() {
        if (this.krM != null) {
            return;
        }
        if (this.acg.bu() == null) {
            return;
        }
        this.krM = this.a(lut.lxS, this.acg.bu().getPosition(), this.acg.bu().getGUID());
    }

    private void caY() {
        if (this.krM == null) {
            return;
        }
        cvu cvu2 = (cvu)this.acg.getMessageDelegator().a(13058, this.acg.getGUID(), bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.krM;
        this.acg.getMessageDelegator().w(cvu2);
        this.krM = null;
    }
}

