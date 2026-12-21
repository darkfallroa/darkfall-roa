// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class jcd
implements ndq {
    final /* synthetic */ jbv athn;

    jcd(jbv jbv2) {
        this.athn = jbv2;
    }

    public void aaa(brf brf2) {
        jcj jcj2 = new jcj(this.athn.atgq, null, new SFPoint(0, this.athn.atgt), new SFSize(100, this.athn.atgu), brf2);
        this.athn.atgk.put(brf2.cav(), jcj2);
        this.athn.aal(jcj2);
        this.athn.nsr();
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((brf)object);
    }
}

