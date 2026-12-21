// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.message.SFMessageBase;

public class bay
extends cgf {
    private final bav hnt;
    private List hnu = ner.rzo();
    private List hnv = null;
    private int hnw = 0;
    private boolean hnx;

    bay(bav bav2) {
        this.hnt = bav2;
    }

    public boolean bln() {
        return !this.hnu.isEmpty();
    }

    private void afp(boolean bl) {
        this.hnw = 0;
        this.hnx = true;
        mbd mbd2 = new mbd();
        this.hnt.aaa(mbd2);
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.fox = this.hnt.bol().getObjectSpaceGUID();
        gjg2.Sequence = this.hnt.bol().getObjectGUID();
        gjg2.aae(SFPersistenceStorableCategory.ALLIANCE);
        gjg2.fus = mbd2;
        this.MessageDelegator.abc(gjg2);
        ++this.hnw;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7193: {
                this.aaa((gja)sFMessageBase);
                break;
            }
            case 7192: {
                this.aaa((gjh)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(gja gja2) {
        if (!this.hnu.isEmpty()) {
            if (this.hnv == null) {
                this.hnv = ner.rzo();
            }
            this.hnv.add(gja2);
            return;
        }
        this.hnu.add(gja2);
        this.afp(gja2.ajep);
    }

    public void aaa(gjh gjh2) {
        --this.hnw;
        if (this.hnw < 0) {
            this.hnw = 0;
        }
        if (!gjh2.agf) {
            this.hnx = false;
        }
        if (this.hnw > 0) {
            return;
        }
        for (Object object : this.hnu) {
            gic gic2 = (gjb)this.MessageDelegator.aap(7194, ((SFMessageBase)object).ess(), ((SFMessageBase)object).aej());
            gic2.nhn = ((gja)object).nhn;
            gic2.agf = this.hnx;
            this.MessageDelegator.abc(gic2);
        }
        this.hnu.clear();
        if (this.hnv == null || this.hnv.isEmpty()) {
            return;
        }
        boolean bl = false;
        for (gic gic2 : this.hnv) {
            if (((gja)gic2).ajep) {
                bl = true;
            }
            this.hnu.add(gic2);
        }
        this.afp(bl);
    }

    public void cko() {
        nhv.brk("~ [Alliance] TODO !!");
    }

    @Override
    public void cleanUp() {
        if (!this.hnu.isEmpty()) {
            nhv.aav(4, "SFAllianceSaver", "cleanUp: Alliance " + String.valueOf(this.hnt.getGUID()) + " removed while saving, failing all pending requests");
            for (gja gja2 : this.hnu) {
                gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, gja2.ess(), gja2.aej());
                gjb2.nhn = gja2.nhn;
                gjb2.agf = false;
                this.MessageDelegator.abc(gjb2);
            }
            this.hnu.clear();
        }
        super.cleanUp();
    }
}

