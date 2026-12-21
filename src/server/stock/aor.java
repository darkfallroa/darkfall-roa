// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class aor
extends etv {
    private dox aH;
    private SFGUID jR;
    private SFGUID aNb;
    private SFGUID bT;
    private boolean fm;

    public aor() {
        super(SFPersistenceWorkerType.CREATE_OBJECT);
    }

    public void a(dox dox2, SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerCreateObject", "setObjectAndGUID: Can't set object and guid while working");
            assert (false);
            return;
        }
        this.aH = dox2;
        this.jR = sFGUID;
    }

    public void bA(SFGUID sFGUID) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerCreateObject", "setManagerGUID: Can't set manager GUID while working");
            assert (false);
            return;
        }
        this.aNb = sFGUID;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7180: {
                this.a((clz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void x() {
        this.bT = null;
        this.fm = false;
    }

    @Override
    protected void y() {
        if (this.aNb == null) {
            this.pI("ManagerGUID is null");
            return;
        }
        if (this.jR == null) {
            this.pI("PersistenceGUID is null");
            return;
        }
        if (this.aH == null) {
            this.pI("Storable is null");
            return;
        }
        asf asf2 = (asf)this.MessageDelegator.a(7179, this.getGUID(), this.aNb);
        asf2.jR = this.jR;
        asf2.aH = this.aH;
        this.MessageDelegator.d(asf2);
    }

    private void a(clz clz2) {
        if (clz2.fm) {
            this.bT = clz2.bT;
            this.pI(null);
        } else {
            this.pI("Manager " + this.aNb + " could not create object from " + this.aH + " with guid " + this.jR);
        }
    }

    public dox AU() {
        return this.aH;
    }

    public SFGUID AV() {
        return this.jR;
    }

    public SFGUID AW() {
        return this.aNb;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public boolean AX() {
        return this.fm;
    }
}

