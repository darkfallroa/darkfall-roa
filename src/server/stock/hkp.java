// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class hkp
extends kot {
    protected List akp = kvs.cgD();

    @Override
    public int fa() {
        return 2;
    }

    public void ac(Object object) {
        if (!this.bhw) {
            this.akp.add(object);
        }
    }

    public Object getObject() {
        if (this.akp.isEmpty()) {
            return null;
        }
        return this.akp.remove(0);
    }

    @Override
    public boolean isEmpty() {
        return this.akp.isEmpty();
    }
}

