// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGamelogicInfo;

public class bat
extends bar {
    protected List hmr;

    public bat(List list) {
        this.hmr = list;
    }

    @Override
    public boolean apl(int n) {
        for (Integer n2 : this.hmr) {
            if (!SFGamelogicInfo.sbz().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    @Override
    public List ckk() {
        return this.hmr;
    }
}

