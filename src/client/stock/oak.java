// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class oak
extends oat {
    final /* synthetic */ String bwms;

    oak(oac oac2, String string) {
        this.bwms = string;
        super(oac2);
    }

    @Override
    public void aaa(dea dea2, boolean bl, int n) {
        if (dea2.getResourceName().toLowerCase().contains(this.bwms)) {
            this.bwna = true;
        }
    }
}

