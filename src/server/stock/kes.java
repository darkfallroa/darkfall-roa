// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kes
extends enm {
    public aad[] knI = null;

    public kes() {
        super(1);
    }

    @Override
    public Object dK() {
        return this.knI;
    }

    @Override
    protected void a(enm enm2) {
        assert (this.knI != null);
        super.a(enm2);
        kes kes2 = (kes)enm2;
        aad[] aadArray = new aad[this.knI.length];
        int n2 = this.knI.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            aadArray[i2] = this.knI[i2].ra();
        }
        kes2.knI = aadArray;
    }
}

