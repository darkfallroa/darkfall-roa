// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kqh
extends lgb {
    final /* synthetic */ kqg cwxi;

    public kqh(kqg kqg2, String[] stringArray) {
        this.cwxi = kqg2;
        super(stringArray);
    }

    public String aab(Object object, int n) {
        return (String)super.aaa(object, n);
    }

    public String dgb(int n) {
        return (String)super.cxb(n);
    }

    @Override
    public boolean aae(int n, Object object) {
        if (this.cwxi.cwxh != null && n >= 0 && n < this.cwxi.cwxh.length && this.cwxi.cwxh[n]) {
            return true;
        }
        return super.aae(n, object);
    }

    @Override
    public /* synthetic */ Object aaa(Object object, int n) {
        return this.aab(object, n);
    }

    @Override
    public /* synthetic */ Object cxb(int n) {
        return this.dgb(n);
    }
}

