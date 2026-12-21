// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class flv
implements gve {
    private Collection ggV;
    private Collection ggW;

    public final boolean isEmpty() {
        if (this.ggV == null) {
            return true;
        }
        return this.ggV.size() == 0;
    }

    @Override
    public void a(boolean bl2, cru cru2) {
        assert (cru2 != null);
        assert (this.a(cru2) != bl2);
        if (bl2) {
            if (this.ggV == null) {
                this.ggV = new ArrayList();
                this.ggW = Collections.unmodifiableCollection(this.ggV);
            }
            this.ggV.add(cru2);
        } else {
            this.ggV.remove(cru2);
        }
        assert (this.a(cru2) == bl2);
    }

    @Override
    public boolean a(cru cru2) {
        if (this.ggV == null) {
            return false;
        }
        return this.ggV.contains(cru2);
    }

    public final Collection aQO() {
        if (this.ggV == null) {
            return Collections.emptyList();
        }
        return this.ggW;
    }

    public final Collection aQP() {
        if (this.ggV == null) {
            return Collections.emptyList();
        }
        return new ArrayList(this.ggV);
    }

    public final void clear() {
        if (this.ggV == null) {
            return;
        }
        this.ggV.clear();
    }

    public String toString() {
        return null;
    }
}

