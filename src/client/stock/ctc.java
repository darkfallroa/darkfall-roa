// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ctc
extends csq {
    public ctc(ctn ctn2) {
        super(ctn2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20481: {
                this.aaa((gcf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(gck gck2) {
        if (gck2.pql == null) {
            return;
        }
        if (this.isScheduledForRemoval()) {
            return;
        }
        if (this.rcd.gdz() == null) {
            return;
        }
        SFGUID sFGUID = this.rcd.gdz().getGUID();
        this.aaa(sFGUID, gck2.pql);
        SFVector3 sFVector3 = gck2.pql.shh();
        nir nir2 = gck2.pql.shj();
        this.rcd.gdz().aak(sFVector3, nir2);
    }

    private void aaa(gcf gcf2) {
        if (gcf2.glg <= 0) {
            return;
        }
        enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.rcd.gwd());
        enh2.pou = gcf2.glg;
        this.MessageDelegator.abf(enh2);
    }
}

