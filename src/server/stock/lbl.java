// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class lbl
extends djb {
    private int Nn = 0;

    public lbl() {
        super(4);
        this.hdM = SFStateObjectConstants$StateObjectTypes.VENDOR_OBJECT;
    }

    public void tY(int n2) {
        this.Nn = n2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "NPCType";
            }
        }
        return super.av(n2);
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 3: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.Nn;
                return kyx2;
            }
        }
        return super.h(n2, n3);
    }
}

