// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;

public class awy
extends avx {
    private int hat = 0;

    public awy() {
        super(4);
        this.gyt = SFStateObjectConstants$StateObjectTypes.VENDOR_OBJECT;
    }

    public void anf(int n) {
        this.hat = n;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 3: {
                return "NPCType";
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
                asn2.Value = this.hat;
                return asn2;
            }
        }
        return super.abi(n, n2);
    }
}

