// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ank
extends amn {
    private int fkc = 0;
    private int fkd = 0;
    private SFGUID fid;
    private aqe fke;
    private int dah = 0;
    private Map fkf = null;

    public ank() {
        super(SFPersistenceWorkerType.LOAD_CLAN_CONQUEST);
    }

    public void ahh(SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadClanConquest", "setPersistenceGUID() : Can't set persistence GUID while working!");
            assert (false);
            return;
        }
        this.fid = sFGUID;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7180: {
                this.aaa((ghc)sFMessageBase);
                break;
            }
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fke = (aqe)this.aaj(new aqe());
    }

    @Override
    protected void bmj() {
        if (this.fid == null) {
            this.adx("Persistence GUID is null!");
            return;
        }
        this.fkf = ner.rzk();
        this.fke.aaa(mbu.class, this.fid);
        this.fke.aem(true);
        this.aaa(this.fke);
        ++this.fkc;
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        --this.fkc;
        if (bl) {
            if (this.fkc == 0 && this.fkd == 0) {
                this.adx("Child Error");
            }
            return;
        }
        mbb mbb2 = ((aqe)amt2).bsz();
        SFGUID sFGUID = ((aqe)amt2).bol();
        SFGUID sFGUID2 = ((mbu)mbb2).esz;
        ghb ghb2 = (ghb)this.MessageDelegator.aap(7179, this.GUID, sFGUID2);
        ghb2.nhn = this.dah++;
        ghb2.acom = true;
        ghb2.fid = sFGUID;
        ghb2.fus = mbb2;
        this.MessageDelegator.abc(ghb2);
        ++this.fkd;
        this.fkf.put(ghb2.nhn, mbb2);
    }

    @Override
    public void cleanUp() {
        this.aai(this.fke);
        this.fke = null;
        super.cleanUp();
    }

    @Override
    protected void bmk() {
        if (this.fkf != null) {
            this.fkf.clear();
        }
        this.fkc = 0;
        this.fkd = 0;
    }

    private void aaa(ghc ghc2) {
        if (!ghc2.agf) {
            nhv.aav(5, "SFPersistenceWorkerLoadClanConquest", "handlePersistenceApplyDataObjectResponse() : Object " + String.valueOf(this.fkf.remove(ghc2.nhn)) + " could not be created!");
        }
        --this.fkd;
        if (this.fkc == 0 && this.fkd == 0) {
            this.adx(null);
        }
    }

    private void aac(gxy gxy2) {
        if (gxy2.akci == 7179) {
            nhv.aav(5, "SFPersistenceWorkerLoadClanConquest", "handleSystemMessageSendErrorMessage() : Object " + String.valueOf(this.fkf.remove(gxy2.lpc())) + " could not be created!... SFPersistenceManagerApplyDataRequestMessage failed to be delivered to " + String.valueOf(gxy2.lpe()));
            --this.fkd;
            if (this.fkc == 0 && this.fkd == 0) {
                this.adx(null);
            }
            return;
        }
        super.receiveMessage(gxy2);
    }
}

