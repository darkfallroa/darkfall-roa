// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public abstract class dvn
extends iie {
    public dvn(mm mm2, List list) {
        super(mm2, list);
    }

    public final mm awn() {
        return (mm)this.bER();
    }

    public final iya hx(String string) {
        int n2 = this.awn().ae(string);
        if (n2 == -1) {
            return null;
        }
        return (iya)this.bEQ().get(n2);
    }

    @Override
    protected String pl(int n2) {
        return ((gxg)this.awn().iv().get((int)n2)).Name;
    }

    @Override
    protected chz pm(int n2) {
        return ((gxg)this.awn().iv().get((int)n2)).bkK;
    }
}

