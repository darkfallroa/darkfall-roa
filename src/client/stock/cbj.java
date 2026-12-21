// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;

class cbj
implements Comparator {
    cbj() {
    }

    public int aaa(cbi cbi2, cbi cbi3) {
        return cbi2.obx.fjh().compareTo(cbi3.obx.fjh());
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((cbi)object, (cbi)object2);
    }
}

