// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class krq
implements Comparator {
    final /* synthetic */ krm azvi;

    krq(krm krm2) {
        this.azvi = krm2;
    }

    public int aaa(ngx ngx2, ngx ngx3) {
        return this.azvi.aaa(ngx2).compareToIgnoreCase(this.azvi.aaa(ngx3));
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((ngx)object, (ngx)object2);
    }
}

