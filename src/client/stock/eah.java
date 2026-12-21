// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class eah
extends eaf {
    public eah() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28418: {
                this.aaa((gut)sFMessageBase);
                break;
            }
            case 28419: {
                this.aaa((gus)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gut gut2) {
    }

    private void aaa(gus gus2) {
    }
}

