// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFDarkfallConfig;

public abstract class mdx
extends mdv {
    protected final List bjhl = SFDarkfallConfig.bpli ? Collections.synchronizedList(ner.rzo()) : ner.rzo();

    @Override
    public int qtc() {
        return 16;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final void abn(Object object) {
        List list = this.bjhl;
        synchronized (list) {
            if (!this.yug) {
                this.bjhl.add(object);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final Object qtt() {
        List list = this.bjhl;
        synchronized (list) {
            if (this.bjhl.isEmpty()) {
                return null;
            }
            return this.bjhl.remove(0);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final boolean isEmpty() {
        List list = this.bjhl;
        synchronized (list) {
            return this.bjhl.isEmpty();
        }
    }
}

