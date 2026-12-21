// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class ciy
extends cgf
implements cgj {
    private cix pla = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 10266: {
                this.aaa((gmq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gmq gmq2) {
        boolean bl = gmq2.ajlf;
        if (bl) {
            this.pla = new cix();
            this.pla.setGUID(this.MessageDelegator.kbu());
            this.pla.alh(new nmc(gmq2.khc).fjh());
            this.pla.aly(gmq2.pkz);
            int[] nArray = gmq2.ajlg;
            double d = 0.0;
            if (nArray != null && nArray.length == 3) {
                d = (double)nArray[0] * 3600.0 + (double)nArray[1] * 60.0 + (double)nArray[2];
            }
            this.pla.adz(gmq2.StartTime + d);
            this.MessageDelegator.aaa(this.pla);
        } else {
            this.fyg();
        }
    }

    private void fyg() {
        if (this.pla != null) {
            this.MessageDelegator.aoi(this.pla.getGUID());
            this.pla = null;
        }
    }
}

