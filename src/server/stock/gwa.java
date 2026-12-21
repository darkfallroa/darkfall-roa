// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class gwa
extends esw {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23297: {
                this.a((dav)sFMessageBase);
                break;
            }
            case 23304: {
                this.a((day)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(dav dav2) {
        ect ect2 = new ect();
        ect2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(ect2);
        ect2.receiveMessage(dav2);
    }

    private void a(day day2) {
        lzq lzq2 = new lzq();
        lzq2.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(lzq2);
        lzq2.receiveMessage(day2);
    }
}

