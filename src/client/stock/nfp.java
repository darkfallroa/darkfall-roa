// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class nfp
implements ndi {
    private Collection bszo;
    private Collection bszp;

    public final boolean saz() {
        if (this.bszo == null) {
            return true;
        }
        return this.bszo.size() == 0;
    }

    @Override
    public void aaa(boolean bl, ndm ndm2) {
        assert (ndm2 != null);
        assert (this.aaa(ndm2) != bl);
        if (bl) {
            if (this.bszo == null) {
                this.bszo = new ArrayList();
                this.bszp = Collections.unmodifiableCollection(this.bszo);
            }
            this.bszo.add(ndm2);
        } else if (this.bszo != null) {
            this.bszo.remove(ndm2);
        }
        assert (this.aaa(ndm2) == bl);
    }

    @Override
    public boolean aaa(ndm ndm2) {
        if (this.bszo == null) {
            return false;
        }
        return this.bszo.contains(ndm2);
    }

    public final Collection sba() {
        if (this.bszo == null) {
            return Collections.emptyList();
        }
        return this.bszp;
    }

    public final Collection sbb() {
        if (this.bszo == null) {
            return Collections.emptyList();
        }
        return new ArrayList(this.bszo);
    }

    public final void sbc() {
        if (this.bszo == null) {
            return;
        }
        this.bszo.clear();
    }

    public String toString() {
        return null;
    }
}

