// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class gzh
implements eck {
    protected final eys pw = new eys();
    public final ge eHq;

    public gzh(ge ge2) {
        this.eHq = ge2;
    }

    @Override
    public final gve gO() {
        return this.pw;
    }

    public final void notifyChanged() {
        this.pw.aKM();
    }

    @Override
    public int e(Object object, Object object2) {
        return this.eHq.b(object, object2);
    }

    @Override
    public Object Q(Object object) {
        return this.eHq.getParent(object);
    }

    @Override
    public boolean R(Object object) {
        return this.eHq.contains(object);
    }

    @Override
    public Object S(Object object) {
        return this.eHq.a(object);
    }

    @Override
    public Object T(Object object) {
        return this.eHq.b(object);
    }

    @Override
    public abstract int getFieldCount();

    @Override
    public abstract Object b(Object var1, int var2);
}

