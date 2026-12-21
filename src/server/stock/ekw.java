// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class ekw
extends fli {
    private int dTj = 0;
    private float dTk = 1.0f;
    private int lf = 0;

    public ekw() {
        super(4);
        this.hdM = SFStateObjectConstants$StateObjectTypes.INTERACTION_MANAGER;
    }

    public void qA(int n2) {
        this.dTj = n2;
    }

    public void fE(float f2) {
        this.dTk = f2;
    }

    public void ac(int n2) {
        this.lf = n2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 1: {
                return "InteractionBitmask";
            }
            case 2: {
                return "BuyAdjustmentValue";
            }
            case 3: {
                return "ServerNodeID";
            }
        }
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2.caC() != 12039) {
            return;
        }
        cqf cqf2 = (cqf)cps2;
        boolean bl2 = false;
        if ((cqf2.RV & 1) > 0 && this.dTj != cqf2.dTj) {
            this.dTj = cqf2.dTj;
            this.bg(1, n2);
            bl2 = true;
        }
        if ((cqf2.RV & 2) > 0 && this.dTk != cqf2.dTk) {
            this.dTk = cqf2.dTk;
            this.bg(2, n2);
            bl2 = true;
        }
        if (bl2) {
            this.baU();
        }
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.dTj;
                return kyx2;
            }
            case 2: {
                fmq fmq2 = new fmq();
                fmq2.tj = n2;
                fmq2.ake = this.dTk;
                return fmq2;
            }
            case 3: {
                kyx kyx3 = new kyx();
                kyx3.tj = n2;
                kyx3.Value = this.lf;
                return kyx3;
            }
        }
        return super.h(n2, n3);
    }
}

