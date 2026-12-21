// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class jfh
implements Comparator {
    jfh() {
    }

    public int aaa(jfw jfw2, jfw jfw3) {
        return Float.compare(jfw2.nuu(), jfw3.nuu());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((jfw)object, (jfw)object2);
    }
}

