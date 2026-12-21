// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class bmg
extends bmd {
    public void aaa(asq[] asqArray) {
        assert (asqArray != null);
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i] == null) continue;
            this.aaa(asqArray[i]);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                gze gze2 = (gze)sFMessageBase;
                this.aaa(gze2.ajzz);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                this.gql = ((asu)asq2).Value;
                break;
            }
            case 2: {
                this.kvf = ((asu)asq2).Value;
                break;
            }
            case 3: {
                this.gqn = ((asw)asq2).czi;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
    }
}

