// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public abstract class nox
extends nrq {
    public nox(noy noy2, List list) {
        super(noy2, list);
    }

    public final noy src() {
        return (noy)this.sud();
    }

    public final now btz(String string) {
        int n = this.src().bua(string);
        if (n == -1) {
            return null;
        }
        return (now)this.suc().get(n);
    }

    @Override
    protected String dzu(int n) {
        return ((noz)this.src().srd().get((int)n)).bvep;
    }

    @Override
    protected nov dzv(int n) {
        return ((noz)this.src().srd().get((int)n)).bveo;
    }
}

