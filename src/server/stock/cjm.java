// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class cjm
extends esw {
    private long dGP = 10L;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 18945: {
                this.a((lck)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private aer lB(int n2) {
        if (!awq.gm(n2)) {
            dkh.c(5, "SFKeyManager", "createKey() KeyType is invalid.");
            return null;
        }
        aer aer2 = new aer(n2, this.dGP++);
        return aer2;
    }

    private void a(lck lck2) {
        aer aer2 = this.lB(lck2.gYN);
        kkk kkk2 = (kkk)this.MessageDelegator.a(18946, this.GUID, lck2.cC());
        this.MessageDelegator.a(lck2, kkk2);
        kkk2.cHt = aer2;
        this.MessageDelegator.w(kkk2);
    }
}

