// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class hxx
extends esw
implements lct {
    private boolean vJ = true;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            aec aec2 = (aec)this.MessageDelegator.ef(1281);
            aec2.dn(1);
            aec2.aJ(true);
            this.MessageDelegator.a(aec2);
            this.vJ = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
    }
}

