// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class anj
extends amn {
    private SFGUID fid;
    private mbb fjz;
    private aqe fka;

    public anj() {
        super(SFPersistenceWorkerType.LOAD_CLAN_COMPONENT);
    }

    public void ahh(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadClanComponents", "setPersistenceGUID: Can't set GUID while working");
            assert (false);
            return;
        }
        this.fid = sFGUID;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fka = (aqe)this.aaj(new aqe());
    }

    @Override
    public void cleanUp() {
        this.aai(this.fka);
        this.fka = null;
        super.cleanUp();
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
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        this.fjz = this.fka.bsz();
        if (this.fjz instanceof mbw) {
            mbw mbw2 = (mbw)this.fjz;
            ghb ghb2 = (ghb)this.MessageDelegator.aap(7179, this.getGUID(), mbw2.esz);
            ghb2.fid = this.fka.bol();
            ghb2.fus = this.fjz;
            this.MessageDelegator.abc(ghb2);
        } else if (this.fjz instanceof mby) {
            mby mby2 = (mby)this.fjz;
            ghb ghb3 = (ghb)this.MessageDelegator.aap(7179, this.getGUID(), mby2.esz);
            ghb3.fid = this.fka.bol();
            ghb3.fus = this.fjz;
            this.MessageDelegator.abc(ghb3);
        } else if (this.fjz instanceof mbx) {
            mbx mbx2 = (mbx)this.fjz;
            ghb ghb4 = (ghb)this.MessageDelegator.aap(7179, this.getGUID(), mbx2.esz);
            ghb4.fid = this.fka.bol();
            ghb4.fus = this.fjz;
            this.MessageDelegator.abc(ghb4);
        } else {
            this.adx("Unexpected storage object " + String.valueOf(this.fjz));
        }
    }

    private void aaa(ghc ghc2) {
        if (ghc2.agf) {
            this.adx(null);
        } else {
            nhv.aav(5, "SFPersistenceWorkerLoadClanComponent", "handlePersistenceManagerApplyDataResponse: Object " + String.valueOf(this.fjz) + " could not be created");
            this.adx("Object " + String.valueOf(this.fid) + " not created");
        }
    }

    @Override
    protected void bmk() {
        this.fjz = null;
    }

    @Override
    protected void bmj() {
        if (this.fid == null) {
            this.adx("Persistence GUID is null");
            return;
        }
        this.fka.aaa(mbb.class, this.fid);
        this.fka.aem(false);
        this.aaa(this.fka);
    }
}

