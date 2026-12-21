// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class dtu
extends izr {
    public dtu() {
        super(false);
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                this.d((brv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 3: {
                this.oU(((cho)enm2).Value);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    private void d(brv brv2) {
        if (brv2.Li == null) {
            return;
        }
        enm[] enmArray = brv2.Li;
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.b(enmArray[i2]);
        }
    }
}

