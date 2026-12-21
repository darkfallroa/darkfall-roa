// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jfq
implements Comparator {
    jfq() {
    }

    public int aaa(jfw jfw2, jfw jfw3) {
        return Integer.valueOf(jfw2.nuw()).compareTo(jfw3.nuw());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jfw)object, (jfw)object2);
    }
}

