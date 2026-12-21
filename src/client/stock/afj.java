// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class afj
extends afi {
    private Map bgr = ner.rzk();
    private List bgs = new ArrayList();
    private final aiq bgt;
    private int bgu = 1;
    private Map bgv = ner.rzk();

    public afj(aiq aiq2) {
        super(true);
        this.bgt = aiq2;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            default: 
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 29698: {
                this.aaa((env)sFMessageBase);
                break;
            }
            case 29699: {
                this.amv();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(env env2) {
        afh afh2 = new afh();
        afh2.bgp = env2.bgp;
        afh2.bgq = env2.bgq;
        afh2.ahu = env2.ahu;
        if (this.bgs.contains(afh2)) {
            return;
        }
        this.bgs.add(afh2);
        Collections.sort(this.bgs);
        if (this.bgs.size() > 5) {
            this.bgs.remove(this.bgs.size() - 1);
        }
        this.amv();
    }

    private void amv() {
        if (this.bgs.isEmpty()) {
            return;
        }
        SFGUID sFGUID = new SFGUID(this.bgt.axt(), net.bpct.getObjectSpaceGUID(), net.bpct.getObjectGUID());
        enw enw2 = (enw)this.MessageDelegator.aap(29697, this.getGUID(), sFGUID);
        enw2.afrq = this.bgs.toArray(new afh[0]);
        this.MessageDelegator.abd(enw2);
    }
}

