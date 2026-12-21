// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class ul
extends esw
implements lct {
    private clq So = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 10266: {
                this.a((aii)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(aii aii2) {
        boolean bl2 = aii2.aAM;
        if (bl2) {
            this.So = new clq();
            this.So.setGUID(this.MessageDelegator.DT());
            this.So.fm(aii2.aAN);
            this.So.ez(aii2.aAP);
            int[] nArray = aii2.aAO;
            double d2 = 0.0;
            if (nArray != null && nArray.length == 3) {
                d2 = (double)nArray[0] * 3600.0 + (double)nArray[1] * 60.0 + (double)nArray[2];
            }
            this.So.B(aii2.StartTime + d2);
            this.MessageDelegator.a(this.So);
        } else {
            this.nU();
        }
    }

    private void nU() {
        if (this.So != null) {
            this.MessageDelegator.bv(this.So.getGUID());
            this.So = null;
        }
    }
}

