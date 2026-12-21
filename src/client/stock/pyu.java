// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class pyu
extends pyp {
    protected SFGUID cbyo;
    protected SFGUID cbyp;
    protected SFVector3 jhq;
    protected SFVector3 bmiu;
    protected nir cbyq;
    protected nir bmiv;
    final /* synthetic */ pyo cbyr;

    public pyu(pyo pyo2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.cbyr = pyo2;
        super(pyo2);
        this.jhq = new SFVector3();
        this.bmiu = null;
        this.cbyq = new nir();
        this.bmiv = null;
        this.cbyp = sFGUID2;
        this.cbyo = sFGUID;
        this.aba(this.jhq, this.cbyq);
    }

    public String toString() {
        return " move object:" + String.valueOf(this.cbyo) + " from " + String.valueOf(this.jhq) + " to " + String.valueOf(this.bmiu);
    }

    @Override
    public void uic() {
        if (this.cbyo == null) {
            return;
        }
        this.bmiu = new SFVector3();
        this.bmiv = new nir();
        this.aba(this.bmiu, this.bmiv);
    }

    @Override
    public void uia() {
        if (this.cbyo == null) {
            return;
        }
        this.abb(this.bmiu, this.bmiv);
    }

    @Override
    public void uib() {
        if (this.cbyo == null) {
            return;
        }
        this.abb(this.jhq, this.cbyq);
    }

    private void aba(SFVector3 sFVector3, nir nir2) {
        SFGUID sFGUID;
        SFObjectSpaceManager sFObjectSpaceManager = this.cbyr.kbs();
        SFObject sFObject = sFObjectSpaceManager.aad(sFGUID = this.cbyr.bxkw.alc().jvu());
        if (sFObject instanceof duw) {
            duw duw2 = (duw)sFObject;
            sFVector3.copyFrom(duw2.getPosition());
            nir2.acm(duw2.getRotation());
        } else {
            nhv.aav(4, "SFUndoManager", " object is not world mesh object!!");
        }
    }

    private void abb(SFVector3 sFVector3, nir nir2) {
        SFGUID sFGUID = this.cbyr.bxkw.alc().jvu();
        gda gda2 = (gda)this.cbyr.bxkw.getMessageDelegator().aap(1025, this.cbyr.bxkw.getGUID(), sFGUID);
        gda2.cqj(8);
        gda2.setPosition(sFVector3);
        gda2.setRotation(new nir(nir2));
        this.cbyr.bxkw.getMessageDelegator().abc(gda2);
    }

    @Override
    public boolean bny(SFGUID sFGUID) {
        if (this.cbyo != null && sFGUID.equals(this.cbyo)) {
            this.cbyo = null;
            this.cbyp = null;
            return true;
        }
        return false;
    }
}

