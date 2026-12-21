// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public abstract class gpg
extends iie {
    public gpg(erp erp2, List list) {
        super(erp2, list);
        assert (this.aK(list));
    }

    public final erp bhD() {
        return (erp)this.bLE();
    }

    @Override
    protected String pl(int n2) {
        return "[" + n2 + "]";
    }

    @Override
    protected chz pm(int n2) {
        assert (kax.Gm(n2));
        return this.bhD().fzb;
    }

    private boolean aK(List list) {
        chz chz2 = this.bhD().fzb;
        for (int i2 = 0; i2 < list.size(); ++i2) {
            iya iya2 = (iya)list.get(i2);
            if (iya2 != null) assert (iya2.c(chz2));
        }
        return true;
    }
}

