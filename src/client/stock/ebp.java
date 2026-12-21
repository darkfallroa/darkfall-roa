// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class ebp
extends cgf {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 30209: {
                this.aaa((emw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(emw emw2) {
        ebc ebc2 = new ebc(emw2);
        ebc2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(ebc2);
        ebc2.eck();
    }
}

