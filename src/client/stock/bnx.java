// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;

public class bnx
extends cgf {
    private final ana lkk = new ana();
    private final bnl lkl;
    private List lkm = ner.rzo();
    private List lkn = null;
    private int lko = 0;
    private boolean agf;

    bnx(bnl bnl2) {
        this.lkl = bnl2;
    }

    public boolean bln() {
        return !this.lkm.isEmpty();
    }

    private void afp(boolean bl) {
        assert (this.lko == 0);
        this.lko = 0;
        this.agf = true;
        mbb mbb2 = new mbq();
        this.lkl.aaa((mbq)mbb2);
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.fox = this.lkl.efp().getObjectSpaceGUID();
        gjg2.Sequence = this.lkl.efp().getObjectGUID();
        gjg2.aae(SFPersistenceStorableCategory.CLAN);
        gjg2.fus = mbb2;
        this.MessageDelegator.abc(gjg2);
        ++this.lko;
        mbb2 = new mbw();
        this.lkl.leb.aaa((mbw)mbb2);
        if (this.lkl.leb.efp() == null) {
            return;
        }
        gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.fox = this.lkl.leb.efp().getObjectSpaceGUID();
        gjg2.Sequence = this.lkl.leb.efp().getObjectGUID();
        gjg2.aae(SFPersistenceStorableCategory.CLAN_COMPONENT);
        gjg2.fus = mbb2;
        this.MessageDelegator.abc(gjg2);
        ++this.lko;
        mbb2 = new mby();
        this.lkl.lec.aaa((mby)mbb2);
        gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.fox = this.lkl.lec.efp().getObjectSpaceGUID();
        gjg2.Sequence = this.lkl.lec.efp().getObjectGUID();
        gjg2.aae(SFPersistenceStorableCategory.CLAN_COMPONENT);
        gjg2.fus = mbb2;
        this.MessageDelegator.abc(gjg2);
        ++this.lko;
        mbb2 = new mbx();
        this.lkl.led.aaa((mbx)mbb2);
        gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.fox = this.lkl.led.efp().getObjectSpaceGUID();
        gjg2.Sequence = this.lkl.led.efp().getObjectGUID();
        gjg2.aae(SFPersistenceStorableCategory.CLAN_COMPONENT);
        gjg2.fus = mbb2;
        this.MessageDelegator.abc(gjg2);
        ++this.lko;
        mbb2 = new mbu();
        this.lkl.ldz.aab(mbb2);
        gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.fox = this.lkl.efp().getObjectSpaceGUID();
        gjg2.Sequence = 0;
        gjg2.aae(SFPersistenceStorableCategory.CLAN_CONQUEST);
        gjg2.fus = mbb2;
        this.MessageDelegator.abc(gjg2);
        ++this.lko;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7193: {
                this.aaa((gja)sFMessageBase);
                break;
            }
            case 7192: {
                this.aac((gjh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(gja gja2) {
        if (!this.lkm.isEmpty()) {
            if (this.lkn == null) {
                this.lkn = ner.rzo();
            }
            this.lkn.add(gja2);
            return;
        }
        this.lkm.add(gja2);
        this.afp(gja2.ajep);
    }

    public void aac(gjh gjh2) {
        --this.lko;
        if (this.lko < 0) {
            nhv.aav(5, "SFClanSaver", "handlePersistenceManagerStoreObjectResponse: PendingStoreRequests==" + this.lko);
            this.lko = 0;
        }
        if (!gjh2.agf) {
            this.agf = false;
        }
        if (this.lko > 0) {
            return;
        }
        for (Object object : this.lkm) {
            gic gic2 = (gjb)this.MessageDelegator.aap(7194, ((SFMessageBase)object).ess(), ((SFMessageBase)object).aej());
            gic2.nhn = ((gja)object).nhn;
            gic2.agf = this.agf;
            this.MessageDelegator.abc(gic2);
        }
        this.lkm.clear();
        if (this.lkn == null || this.lkn.isEmpty()) {
            return;
        }
        boolean bl = false;
        for (gic gic2 : this.lkn) {
            if (((gja)gic2).ajep) {
                bl = true;
            }
            this.lkm.add(gic2);
        }
        this.afp(bl);
    }

    public void ehc() {
        gja gja2 = (gja)this.MessageDelegator.aap(7193, this.GUID, this.GUID);
        this.aaa(gja2);
    }

    @Override
    public void cleanUp() {
        if (!this.lkm.isEmpty()) {
            nhv.aav(4, "SFClanSaver", "cleanUp: Clan " + String.valueOf(this.lkl.getGUID()) + " removed while saving, failing all pending requests");
            for (gja gja2 : this.lkm) {
                gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, gja2.ess(), gja2.aej());
                gjb2.nhn = gja2.nhn;
                gjb2.agf = false;
                this.MessageDelegator.abc(gjb2);
            }
            this.lkm.clear();
        }
        super.cleanUp();
    }
}

