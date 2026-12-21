// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class apr
extends amu {
    private mbb fus;
    private SFGUID fid;
    private SFGUID fut;
    private SFGUID eer;
    private boolean agf;

    public apr() {
        super(SFPersistenceWorkerType.CREATE_OBJECT);
    }

    public void aac(mbb mbb2, SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerCreateObject", "setObjectAndGUID: Can't set object and guid while working");
            assert (false);
            return;
        }
        this.fus = mbb2;
        this.fid = sFGUID;
    }

    public void ahl(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerCreateObject", "setManagerGUID: Can't set manager GUID while working");
            assert (false);
            return;
        }
        this.fut = sFGUID;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7180: {
                this.aaa((ghc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void bmk() {
        this.eer = null;
        this.agf = false;
    }

    @Override
    protected void bmj() {
        if (this.fut == null) {
            this.adx("ManagerGUID is null");
            return;
        }
        if (this.fid == null) {
            this.adx("PersistenceGUID is null");
            return;
        }
        if (this.fus == null) {
            this.adx("Storable is null");
            return;
        }
        ghb ghb2 = (ghb)this.MessageDelegator.aap(7179, this.getGUID(), this.fut);
        ghb2.fid = this.fid;
        ghb2.fus = this.fus;
        this.MessageDelegator.abc(ghb2);
    }

    private void aaa(ghc ghc2) {
        if (ghc2.agf) {
            this.eer = ghc2.eer;
            this.adx(null);
        } else {
            this.adx("Manager " + String.valueOf(this.fut) + " could not create object from " + String.valueOf(this.fus) + " with guid " + String.valueOf(this.fid));
        }
    }

    public mbb bsd() {
        return this.fus;
    }

    public SFGUID bol() {
        return this.fid;
    }

    public SFGUID bse() {
        return this.fut;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public boolean bsg() {
        return this.agf;
    }
}

