// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class kiy
extends jxq {
    public kiy() {
        super(true);
        this.ObjectType = 101;
        this.dc(Integer.MAX_VALUE);
        this.de(10);
        this.df(-100);
    }

    @Override
    public int ta() {
        return 2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17409: {
                this.c((lbp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void c(lbp lbp2) {
        int n2 = -1;
        n2 = this.a(lbp2);
        if (n2 == 1) {
            this.ac(lbp2.aBJ(), lbp2.aBI());
        }
        this.a(lbp2, n2, this.getGUID());
    }
}

