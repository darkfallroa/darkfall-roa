// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGamelogicInfo;

public class ban
implements bam {
    List hmh;

    public ban(List list) {
        this.hmh = list;
    }

    @Override
    public boolean apr(int n) {
        for (Integer n2 : this.hmh) {
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return true;
        }
        return false;
    }

    public List ckj() {
        return this.hmh;
    }
}

