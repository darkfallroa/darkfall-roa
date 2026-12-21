// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class ahx
extends cgf {
    private long dmq = 10L;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18945: {
                this.aaa((fyk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private ahv afv(int n) {
        if (!ahw.aft(n)) {
            nhv.aav(5, "SFKeyManager", "createKey() KeyType is invalid.");
            return null;
        }
        ahv ahv2 = new ahv(n, this.dmq++);
        return ahv2;
    }

    private void aaa(fyk fyk2) {
        ahv ahv2 = this.afv(fyk2.ehv);
        fyl fyl2 = (fyl)this.MessageDelegator.aap(18946, this.GUID, fyk2.aej());
        this.MessageDelegator.aab(fyk2, fyl2);
        fyl2.eic = ahv2;
        this.MessageDelegator.abd(fyl2);
    }
}

