// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;

class jpu
implements ndf {
    final /* synthetic */ jpt avkd;

    jpu(jpt jpt2) {
        this.avkd = jpt2;
    }

    public void aaa(fum fum2) {
        cbi[] cbiArray = fum2.aige;
        if (cbiArray == null) {
            cbiArray = new cbi[]{};
        }
        this.avkd.avkb = Collections.unmodifiableList(Arrays.asList(cbiArray));
        this.avkd.avjx.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fum)object);
    }
}

