// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dpq
extends cgf {
    private SFGUID yoh = null;
    private boolean her = false;
    private boolean yoi = false;
    private SFVector3 Position = null;
    private SFVector3 sde = null;
    private nir Rotation = null;
    private nir yoj = null;

    public void ibs() {
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.ayg(false);
        mnc2.bls(false);
        mnc2.avf(true);
        mnc2.bjk(false);
        mnc2.bll(this.getGUID());
        mnc2.blu(this.getGUID());
        mnc2.apw(this.yoh);
        mnc2.dtj(1);
        mnc2.dtk(1);
        mnc2.dth(1);
        mnc2.dti(3);
        mnc2.cby(10);
        this.her = true;
        this.MessageDelegator.aaa(mnc2);
    }

    public void eyz() {
        if (!this.her) {
            return;
        }
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.dth(2);
        mnc2.apw(this.jfw());
        mnc2.bll(this.getGUID());
        mnc2.blu(this.getGUID());
        mnc2.bjk(false);
        mnc2.avf(true);
        this.her = false;
        this.MessageDelegator.aaa(mnc2);
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.ibs();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        this.eyz();
        this.CleanedUp = true;
    }

    public SFGUID jfw() {
        return this.yoh;
    }

    public void bch(SFGUID sFGUID) {
        this.yoh = sFGUID;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 512) {
            if (sFResponseBase.kph() != 0) {
                assert (false);
                this.her = false;
            }
        } else if (sFResponseBase.roa() == 516) {
            this.aab((mtk)sFResponseBase);
        }
    }

    private void aab(mtk mtk2) {
        this.yoi = true;
        this.sde = this.Position;
        this.yoj = this.Rotation;
        this.Position = mtk2.getPosition();
        this.Rotation = mtk2.getRotation();
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.dth(4);
        mnc2.apw(this.jfw());
        mnc2.bll(this.getGUID());
        mnc2.blu(this.getGUID());
        mnc2.bjk(false);
        mnc2.avf(true);
        this.MessageDelegator.aaa(mnc2);
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public SFVector3 jfx() {
        return this.sde;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.sde = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public nir jfy() {
        return this.yoj;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
        this.yoj = nir2;
    }

    public boolean jfz() {
        return this.her;
    }

    public boolean jga() {
        return this.yoi;
    }
}

