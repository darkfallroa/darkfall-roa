// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class izv
extends cpl {
    public void b(enm[] enmArray) {
        assert (enmArray != null);
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (enmArray[i2] == null) continue;
            this.b(enmArray[i2]);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11033: {
                brv brv2 = (brv)sFMessageBase;
                this.b(brv2.Li);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.fG = ((cho)enm2).Value;
                break;
            }
            case 2: {
                this.dSw = ((cho)enm2).Value;
                break;
            }
            case 3: {
                this.aHb = ((gne)enm2).blw;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
    }
}

