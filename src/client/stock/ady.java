// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class ady
extends cgf
implements cgj {
    private boolean aih = true;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            mgq mgq2 = (mgq)this.MessageDelegator.aae(1281);
            mgq2.dow(1);
            mgq2.axr(true);
            this.MessageDelegator.aaa(mgq2);
            this.aih = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
    }
}

