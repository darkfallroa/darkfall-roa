// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class fqm
extends qq {
    protected SFGUID gmV;
    protected SFGUID gmW;
    protected SFVector3 gmX;
    protected SFVector3 gmY;
    protected jei gmZ;
    protected jei gna;
    final /* synthetic */ lvd LC;

    public fqm(lvd lvd2, SFGUID sFGUID, SFGUID sFGUID2) {
        this.LC = lvd2;
        super(lvd2, null);
        this.gmX = new SFVector3();
        this.gmY = null;
        this.gmZ = new jei();
        this.gna = null;
        this.gmW = sFGUID2;
        this.gmV = sFGUID;
        this.p(this.gmX, this.gmZ);
    }

    public String toString() {
        return " move object:" + this.gmV + " from " + this.gmX + " to " + this.gmY;
    }

    @Override
    public void mn() {
        if (this.gmV == null) {
            return;
        }
        this.gmY = new SFVector3();
        this.gna = new jei();
        this.p(this.gmY, this.gna);
    }

    @Override
    public void perform() {
        if (this.gmV == null) {
            return;
        }
        this.q(this.gmY, this.gna);
    }

    @Override
    public void mm() {
        if (this.gmV == null) {
            return;
        }
        this.q(this.gmX, this.gmZ);
    }

    private void p(SFVector3 sFVector3, jei jei2) {
        SFGUID sFGUID;
        SFObjectSpaceManager sFObjectSpaceManager = lvd.a(this.LC);
        kof kof2 = sFObjectSpaceManager.br(sFGUID = lvd.c(this.LC).PU().blp());
        if (kof2 instanceof izh) {
            izh izh2 = (izh)kof2;
            sFVector3.copyFrom(izh2.getPosition());
            jei2.O(izh2.getRotation());
        } else {
            dkh.c(4, "SFUndoManager", " object is not world mesh object!!");
        }
    }

    private void q(SFVector3 sFVector3, jei jei2) {
        SFGUID sFGUID = lvd.c(this.LC).PU().blp();
        enl enl2 = (enl)lvd.c(this.LC).getMessageDelegator().a(1025, lvd.c(this.LC).getGUID(), sFGUID);
        enl2.qT(8);
        enl2.setPosition(sFVector3);
        enl2.setRotation(new jei(jei2));
        lvd.c(this.LC).getMessageDelegator().d(enl2);
    }

    @Override
    public boolean Y(SFGUID sFGUID) {
        if (this.gmV != null && sFGUID.equals(this.gmV)) {
            this.gmV = null;
            this.gmW = null;
            return true;
        }
        return false;
    }
}

