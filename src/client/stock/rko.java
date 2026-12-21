// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rko
extends rkk {
    private static final int[] cnks = new int[]{9, 10};

    public rko() {
        super(true);
    }

    @Override
    protected void aaa(fun fun2) {
        roc.aaa((ccb)this.nuz, this.MessageDelegator, this.GUID, fun2, cnks, "Slayer Master Aero");
    }

    @Override
    public void aaa(cbm cbm2) {
        super.aaa(cbm2);
        roc.aaa(this.MessageDelegator, this.GUID, cbm2, 7, 0);
    }
}

