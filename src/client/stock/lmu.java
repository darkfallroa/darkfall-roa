// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;

class lmu
implements ndf {
    final /* synthetic */ lmt bdlf;

    lmu(lmt lmt2) {
        this.bdlf = lmt2;
    }

    public void aaa(lne lne2) {
        if (lne2 instanceof lng) {
            this.bdlf.aab((lng)lne2);
        } else if (lne2 instanceof lnf) {
            this.bdlf.aaa((lnf)lne2, Collections.unmodifiableSet(this.bdlf.bdld));
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lne)object);
    }
}

