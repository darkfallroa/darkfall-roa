// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fuc
extends fub {
    public afm[] caq;
    public int ResourceType;
    public int gjm;

    @Override
    public void aaa(fub fub2) {
        super.aaa(fub2);
        if (fub2 instanceof fuc) {
            this.caq = ((fuc)fub2).caq;
            this.gjm = ((fuc)fub2).gjm;
            this.ResourceType = ((fuc)fub2).ResourceType;
        }
    }

    fuc() {
        super(11794);
    }
}

