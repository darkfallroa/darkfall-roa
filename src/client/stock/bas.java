// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class bas
extends bar {
    private List hmr;

    public bas(List list) {
        this.hmr = list;
    }

    @Override
    public boolean apl(int n) {
        for (Integer n2 : this.hmr) {
            if (n2 != n) continue;
            return true;
        }
        return false;
    }

    @Override
    public List ckk() {
        return this.hmr;
    }
}

