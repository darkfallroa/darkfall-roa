// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class nhj {
    public abstract nhi dxm(int var1);

    public abstract int agv();

    public final nhi dxn(int n) {
        return this.dxm(n % this.agv());
    }

    public final nhi sgu() {
        int n = (int)(niu.six().dxw(1) * (float)this.agv());
        return this.dxm(n);
    }
}

