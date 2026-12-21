// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class crd
extends cra {
    public crd() {
        super(true);
        this.ObjectType = 148;
        this.bhs(Integer.MAX_VALUE);
        this.bhu(1000);
        this.bhv(0);
    }

    @Override
    public int bvu() {
        return 6;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17409: {
                this.aab((eoj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(eoj eoj2) {
        int n = -1;
        n = this.aaa(eoj2);
        if (n == 1) {
            this.abx(eoj2.kpx(), eoj2.kpy());
        }
        this.aaa(eoj2, n, this.getGUID());
    }
}

