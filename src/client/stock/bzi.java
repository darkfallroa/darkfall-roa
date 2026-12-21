// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bzi
extends cgf {
    private Map nur = ner.rzk();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11789: {
                this.aaa((fto)sFMessageBase);
                break;
            }
            case 11790: {
                this.aaa((ftm)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fto fto2) {
        if (fto2.aifc == 1) {
            if (!this.nur.containsKey(fto2.ofe)) {
                nhz nhz2 = new nhz();
                nhz2.bszv = fto2.aej();
                nhz2.bszw = fto2.nla;
                this.nur.put(fto2.ofe, nhz2);
            }
        } else if (fto2.aifc == 2 && this.nur.containsKey(fto2.ofe)) {
            this.nur.remove(fto2.ofe);
        }
    }

    private void aaa(ftm ftm2) {
        if (this.nur.containsKey(ftm2.lef())) {
            nhz nhz2 = (nhz)this.nur.get(ftm2.lef());
            if (ftm2.leg()) {
                ftm ftm3 = (ftm)this.MessageDelegator.aap(11790, ftm2.aej(), (SFGUID)nhz2.bszv);
                ftm3.avk(ftm2.lef());
                ftm3.axf(true);
                ftm3.avf(true);
                this.MessageDelegator.abd(ftm3);
                return;
            }
            ftn ftn2 = (ftn)this.MessageDelegator.aap(11791, this.GUID, ftm2.aej());
            ftn2.avl(ftm2.lef());
            ftn2.bht((SFGUID)nhz2.bszv);
            ftn2.arq((SFGUID)nhz2.bszw);
            this.MessageDelegator.abd(ftn2);
        } else {
            ftn ftn3 = (ftn)this.MessageDelegator.aap(11791, this.GUID, ftm2.aej());
            ftn3.avl(ftm2.lef());
            ftn3.bht(net.boys);
            ftn3.arq(net.boys);
            this.MessageDelegator.abd(ftn3);
        }
    }
}

