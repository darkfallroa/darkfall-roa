// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ass
extends asq {
    public nir gnn = null;

    public ass() {
        super(30);
    }

    @Override
    public Object bzj() {
        return this.gnn == null ? null : new nir(this.gnn);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        ass ass2 = (ass)asq2;
        if (this.gnn != null) {
            ass2.gnn = new nir(this.gnn);
        }
    }
}

