// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public abstract class iul
extends eoz {
    protected final List akp = hip.iep ? Collections.synchronizedList(kvs.cgD()) : kvs.cgD();

    @Override
    public int fa() {
        return 16;
    }

    public final void ac(Object object) {
        if (!this.bhw) {
            this.akp.add(object);
        }
    }

    public final Object getObject() {
        if (this.akp.isEmpty()) {
            return null;
        }
        return this.akp.remove(0);
    }

    @Override
    public final boolean isEmpty() {
        return this.akp.isEmpty();
    }
}

