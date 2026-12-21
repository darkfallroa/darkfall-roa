// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class awt
extends avx {
    private int adp = 0;

    public awt() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.STORAGE_OBJECT;
    }

    public void amh(int n) {
        this.adp = n;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "ServerNodeID";
            }
        }
        return super.ald(n);
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 3: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.adp;
                return asn2;
            }
        }
        return super.abi(n, n2);
    }
}

