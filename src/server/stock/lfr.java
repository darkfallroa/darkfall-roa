// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class lfr
extends esw {
    public static lfr kXM = null;
    private Set dyC = kvs.cgA();
    private Set eiP = kvs.cgA();

    lfr() {
        assert (kXM == null);
        kXM = this;
    }

    public void ff(SFGUID sFGUID) {
        if (this.dyC.isEmpty()) {
            SFGUID sFGUID2 = new SFGUID(65534, bvd.cVZ.getObjectSpaceGUID(), bvd.cVZ.getObjectGUID());
            bzu bzu2 = (bzu)this.MessageDelegator.a(21771, this.getGUID(), sFGUID2);
            bzu2.awN = 1;
            bzu2.drF = Integer.MAX_VALUE;
            bzu2.awP = true;
            bzu2.drE = 5.0f;
            this.MessageDelegator.d(bzu2);
        }
        this.dyC.add(sFGUID);
    }

    public void en(SFGUID sFGUID) {
        if (!this.dyC.remove(sFGUID)) {
            // empty if block
        }
        if (this.dyC.isEmpty()) {
            for (SFGUID sFGUID2 : this.eiP) {
                bzu bzu2 = (bzu)this.MessageDelegator.a(21771, this.getGUID(), new SFGUID(sFGUID2.getNodeID(), bvd.cVZ.getObjectSpaceGUID(), bvd.cVZ.getObjectGUID()));
                bzu2.awN = 2;
                bzu2.ab = sFGUID2;
                bzu2.awP = false;
                this.MessageDelegator.d(bzu2);
            }
            this.eiP.clear();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 21772: {
                this.a((hsz)sFMessageBase);
                break;
            }
            case 21773: {
                this.a((ltv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void a(hsz hsz2) {
        if (hsz2.awN == 1) {
            this.eiP.add(hsz2.ab);
        }
    }

    private final void a(ltv ltv2) {
        for (SFGUID sFGUID : this.dyC) {
            ltv ltv3 = (ltv)this.MessageDelegator.a(21773, ltv2.cC(), sFGUID);
            ltv2.b(ltv3);
            this.MessageDelegator.y(ltv3);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 270: {
                this.b((dky)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void b(dky dky2) {
        if (this.dyC.contains(dky2.euc)) {
            this.en(dky2.euc);
        }
    }
}

