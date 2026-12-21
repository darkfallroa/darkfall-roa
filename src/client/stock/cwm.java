// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class cwm
extends cwl {
    public cwm() {
        super(false);
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                this.aac((gze)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                this.apa(((asu)asq2).Value);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    private void aac(gze gze2) {
        if (gze2.ajzz == null) {
            return;
        }
        asq[] asqArray = gze2.ajzz;
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(asqArray[i]);
        }
    }
}

