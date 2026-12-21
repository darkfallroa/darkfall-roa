// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;

public class bra
extends cgf {
    public static final String mix = bra.class.getSimpleName();
    private Map miy = ner.rzk();
    private int dah = 1;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33283: {
                this.aaa((fkc)sFMessageBase);
                break;
            }
            case 18946: {
                this.aaa((fyl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fkc fkc2) {
        nhv.acv(mix, "handleDuelCreateRequest() Handling message");
        int n = this.dah++;
        this.miy.put(n, fkc2);
        fyk fyk2 = (fyk)this.MessageDelegator.aap(18945, this.GUID, net.bozp);
        fyk2.nhn = n;
        fyk2.ehv = 7;
        this.MessageDelegator.abd(fyk2);
    }

    private void aaa(fyl fyl2) {
        nhv.acv(mix, "handleKeyCreateResponse() Handling keyResponse");
        if (fyl2.nhn == -1) {
            return;
        }
        if (fyl2.eic == null) {
            return;
        }
        fkc fkc2 = (fkc)this.miy.remove(fyl2.nhn);
        if (fkc2 == null) {
            return;
        }
        brd brd2 = new brd(fyl2.eic, fkc2);
        brd2.setGUID(this.MessageDelegator.kbu());
        fkd fkd2 = (fkd)this.MessageDelegator.aap(33284, this.getGUID(), fkc2.aej());
        fkd2.hft = brd2.getGUID();
        this.MessageDelegator.abd(fkd2);
        this.MessageDelegator.aaa(brd2);
    }
}

