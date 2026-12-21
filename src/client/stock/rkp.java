// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rkp
extends rkl {
    private static final int[] cnkz = new int[]{6, 11, 14};

    public rkp() {
        super(true);
    }

    @Override
    protected void aaa(fun fun2) {
        roc.aaa((ccb)this.nuz, this.MessageDelegator, this.GUID, fun2, cnkz, "The contract board");
    }

    @Override
    public void aaa(cbm cbm2) {
        super.aaa(cbm2);
        roc.aaa(this.MessageDelegator, this.GUID, cbm2, 7, 1);
        roc.aaa(this.MessageDelegator, this.GUID, cbm2, 12, 0);
    }
}

