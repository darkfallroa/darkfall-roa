// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class gye
extends ffc {
    public gye(boolean bl2) {
        super(bl2);
        this.ObjectType = 127;
        this.fZS = 16;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11781: {
                this.a((ggz)sFMessageBase);
                break;
            }
            case 11782: {
                this.a((ard)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected abstract void a(ggz var1);

    protected abstract void a(ard var1);
}

