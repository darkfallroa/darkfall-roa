// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jfr
implements Comparator {
    jfr() {
    }

    public int aaa(jfw jfw2, jfw jfw3) {
        return jfw2.bkj().compareTo(jfw3.bkj());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jfw)object, (jfw)object2);
    }
}

