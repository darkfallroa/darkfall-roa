// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class drc
extends drb {
    private Set ywq = ner.rzl();
    private Map ywr = ner.rzk();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25601: {
                this.aaa((hch)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hch hch2) {
        hci hci2 = (hci)this.MessageDelegator.aap(25602, this.getGUID(), hch2.aej());
        this.MessageDelegator.aab(hch2, hci2);
        assert (hch2.ywl != null);
        if (hch2.ywl == null) {
            hci2.agf = false;
            this.MessageDelegator.abd(hci2);
            return;
        }
        lvc lvc2 = new lvc();
        dra dra2 = lvc2.bja(hch2.ywl);
        if (dra2 == null) {
            assert (false);
            hci2.agf = false;
            this.MessageDelegator.abd(hci2);
            return;
        }
        if (this.ywq.contains(dra2.jlr())) {
            assert (false);
            hci2.agf = false;
            this.MessageDelegator.abd(hci2);
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.kbu();
        hci2.agf = true;
        this.MessageDelegator.abd(hci2);
        drd drd2 = new drd();
        drd2.setGUID(sFGUID);
        this.ywr.put(sFGUID, drd2);
        this.MessageDelegator.aaa(drd2);
        drd2.aaa(dra2);
    }
}

