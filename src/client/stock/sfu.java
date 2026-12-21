// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class sfu {
    private final List cvhi = new ArrayList();

    private int cqq(String string) {
        for (int i = 0; i < this.cvhi.size(); ++i) {
            if (!((sft)this.cvhi.get((int)i)).cvhd.equals(string)) continue;
            return i;
        }
        return -1;
    }

    public boolean aaa(sft sft2) {
        if (this.cqq(sft2.cvhd) >= 0) {
            return false;
        }
        this.cvhi.add(sft2);
        return true;
    }

    public boolean cqr(String string) {
        int n = this.cqq(string);
        if (n < 0) {
            return false;
        }
        this.cvhi.remove(n);
        return true;
    }

    public void clear() {
        this.cvhi.clear();
    }

    public int size() {
        return this.cvhi.size();
    }

    public sft[] ykw() {
        return this.cvhi.toArray(new sft[this.cvhi.size()]);
    }
}

