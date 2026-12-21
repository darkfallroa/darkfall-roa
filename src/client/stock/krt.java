// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class krt
implements Comparator {
    final /* synthetic */ krm azvo;

    krt(krm krm2) {
        this.azvo = krm2;
    }

    public int aaa(ngx ngx2, ngx ngx3) {
        return this.azvo.aaa(ngx2).compareToIgnoreCase(this.azvo.aaa(ngx3));
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((ngx)object, (ngx)object2);
    }
}

