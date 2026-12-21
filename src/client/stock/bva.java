// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bva
extends cgf {
    public static bva ndq = null;
    private Set ddi = ner.rzl();
    private Set ndr = ner.rzl();

    bva() {
        assert (ndq == null);
        ndq = this;
    }

    public void api(SFGUID sFGUID) {
        if (this.ddi.isEmpty()) {
            SFGUID sFGUID2 = new SFGUID(65534, net.boyz.getObjectSpaceGUID(), net.boyz.getObjectGUID());
            gvg gvg2 = (gvg)this.MessageDelegator.aap(21771, this.getGUID(), sFGUID2);
            gvg2.ajyf = 1;
            gvg2.emw = Integer.MAX_VALUE;
            gvg2.ajnu = true;
            gvg2.emv = 5.0f;
            this.MessageDelegator.abc(gvg2);
        }
        this.ddi.add(sFGUID);
    }

    public void afd(SFGUID sFGUID) {
        if (!this.ddi.remove(sFGUID)) {
            // empty if block
        }
        if (this.ddi.isEmpty()) {
            for (SFGUID sFGUID2 : this.ndr) {
                gvg gvg2 = (gvg)this.MessageDelegator.aap(21771, this.getGUID(), new SFGUID(sFGUID2.getNodeID(), net.boyz.getObjectSpaceGUID(), net.boyz.getObjectGUID()));
                gvg2.ajyf = 2;
                gvg2.dhk = sFGUID2;
                gvg2.ajnu = false;
                this.MessageDelegator.abc(gvg2);
            }
            this.ndr.clear();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 21772: {
                this.aaa((gvh)sFMessageBase);
                break;
            }
            case 21773: {
                this.aab((gvf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void aaa(gvh gvh2) {
        if (gvh2.ajyf == 1) {
            this.ndr.add(gvh2.dhk);
        }
    }

    private final void aab(gvf gvf2) {
        for (SFGUID sFGUID : this.ddi) {
            gvf gvf3 = (gvf)this.MessageDelegator.aap(21773, gvf2.aej(), sFGUID);
            gvf2.aac(gvf3);
            this.MessageDelegator.abg(gvf3);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                this.aaa((lzy)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(lzy lzy2) {
        if (this.ddi.contains(lzy2.acon)) {
            this.afd(lzy2.acon);
        }
    }
}

