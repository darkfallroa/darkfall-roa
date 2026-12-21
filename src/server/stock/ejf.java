// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class ejf
extends djb {
    private int lf = 0;

    public ejf() {
        super(4);
        this.hdM = SFStateObjectConstants$StateObjectTypes.STORAGE_OBJECT;
    }

    public void ac(int n2) {
        this.lf = n2;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
            case 3: {
                return "ServerNodeID";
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
                kyx2.Value = this.lf;
                return kyx2;
            }
        }
        return super.h(n2, n3);
    }
}

