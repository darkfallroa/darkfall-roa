// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class ge {
    private final Map kv = new HashMap();
    private final jtl kw = new jtl();

    public final void clear() {
        this.kw.clear();
        this.kv.clear();
    }

    public final void a(Object object, ge ge2, Object object2) {
        assert (object == null || this.contains(object)) : object;
        assert (object2 == null || ge2.contains(object2)) : object2;
        Object object3 = ge2.a(object2);
        while (object3 != null) {
            this.a(object3, object, null);
            this.a(object3, ge2, object3);
            object3 = ge2.b(object3);
        }
    }

    public final int ev() {
        return this.kv.size();
    }

    public final Object ew() {
        dqe dqe2 = (dqe)this.kw.bUt();
        if (dqe2 == null) {
            return null;
        }
        return dqe2.ezK;
    }

    public final Object a(Object object) {
        dqe dqe2;
        assert (object == null || this.contains(object)) : object;
        if (object == null) {
            dqe2 = (dqe)this.kw.bUt();
            assert (dqe2 == null || dqe2.iCE == null);
        } else {
            dqe dqe3 = this.k(object);
            dqe2 = (dqe)dqe3.iCF;
            assert (dqe2 == null || dqe2.iCE == dqe3);
        }
        if (dqe2 == null) {
            return null;
        }
        return dqe2.ezK;
    }

    public final Object b(Object object) {
        assert (object != null);
        assert (this.contains(object)) : object;
        dqe dqe2 = this.k(object);
        dqe dqe3 = (dqe)dqe2.iCG;
        if (dqe3 == null) {
            return null;
        }
        assert (dqe3.iCE == dqe2.iCE);
        return dqe3.ezK;
    }

    public final Object a(Object object, int n2) {
        dqe dqe2;
        assert (object == null || this.contains(object)) : object;
        if (object == null) {
            dqe2 = (dqe)this.kw.bUt();
            assert (dqe2 == null || dqe2.iCE == null);
        } else {
            dqe dqe3 = this.k(object);
            dqe2 = (dqe)dqe3.iCF;
            assert (dqe2 == null || dqe2.iCE == dqe3);
        }
        if (dqe2 == null) {
            return null;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            dqe2 = (dqe)dqe2.iCG;
            if (dqe2 != null) continue;
            return null;
        }
        return dqe2.ezK;
    }

    public final Object getParent(Object object) {
        assert (object != null);
        assert (this.contains(object)) : object;
        dqe dqe2 = this.k(object);
        dqe dqe3 = (dqe)dqe2.iCE;
        if (dqe3 == null) {
            return null;
        }
        return dqe3.ezK;
    }

    public final boolean contains(Object object) {
        assert (object != null);
        return this.j(object) != null;
    }

    public final boolean a(Object object, Object object2, boolean bl2) {
        assert (object != null);
        dqe dqe2 = this.j(object);
        if (dqe2 == null) {
            return false;
        }
        if (object2 == null) {
            return true;
        }
        dqe dqe3 = (dqe)dqe2.iCE;
        if (dqe3 == null) {
            return false;
        }
        if (dqe3.ezK.equals(object2)) {
            return true;
        }
        if (!bl2) {
            return false;
        }
        dqe3 = (dqe)dqe3.iCE;
        while (dqe3 != null) {
            if (dqe3.ezK.equals(object2)) {
                return true;
            }
            dqe3 = (dqe)dqe3.iCE;
        }
        return false;
    }

    public final boolean c(Object object) {
        assert (object == null || this.contains(object));
        return this.a(object) == null;
    }

    public final int b(Object object, Object object2) {
        assert (object == null || this.contains(object));
        assert (object2 == null || this.contains(object2) && this.a(object, object2, true));
        if (object == null) {
            return 0;
        }
        dqe dqe2 = this.j(object);
        dqe dqe3 = object2 == null ? null : this.j(object2);
        int n2 = 0;
        while (dqe2 != null && dqe2 != dqe3) {
            dqe2 = (dqe)dqe2.iCE;
            ++n2;
        }
        return n2;
    }

    public final int d(Object object) {
        assert (object != null);
        assert (this.contains(object)) : object;
        dqe dqe2 = this.j(object);
        return this.kw.a(dqe2);
    }

    public final void a(Object object, Object object2, Object object3) {
        assert (object != null);
        assert (!this.contains(object)) : object;
        assert (object2 == null || this.contains(object2)) : object2;
        assert (object3 == null || this.getParent(object3).equals(object2)) : object3;
        dqe dqe2 = object2 == null ? null : this.k(object2);
        dqe dqe3 = object3 == null ? null : this.k(object3);
        dqe dqe4 = new dqe(null);
        dqe4.ezK = object;
        this.kw.a((hvy)dqe4, dqe2, dqe3);
        this.kv.put(object, dqe4);
    }

    public final void e(Object object) {
        assert (object != null);
        assert (this.contains(object)) : object;
        assert (this.a(object) == null);
        dqe dqe2 = this.k(object);
        this.kw.b(dqe2);
        this.kv.remove(object);
    }

    public final void f(Object object) {
        Object object2;
        assert (object != null);
        assert (this.contains(object)) : object;
        while ((object2 = this.a(object)) != null) {
            this.f(object2);
        }
        this.e(object);
    }

    public final void b(Object object, Object object2, Object object3) {
        assert (object != null);
        assert (this.contains(object)) : object;
        assert (object2 == null || this.contains(object2)) : object2;
        assert (object3 == null || this.getParent(object3).equals(object2)) : object3;
        dqe dqe2 = this.k(object);
        this.kw.b(dqe2);
        dqe dqe3 = object2 == null ? null : this.k(object2);
        dqe dqe4 = null;
        if (object3 != null) {
            dqe4 = this.k(object3);
        }
        this.kw.a((hvy)dqe2, dqe3, dqe4);
    }

    public final ge g(Object object) {
        assert (object != null);
        assert (this.contains(object)) : object;
        dqe dqe2 = this.k(object);
        dqe dqe3 = new dqe(null);
        dqe3.ezK = object;
        ge ge2 = new ge();
        ge2.kw.a((hvy)dqe3, null, null);
        this.a(dqe2, ge2, dqe3);
        assert (ge2.d(object) == this.d(object));
        return ge2;
    }

    public final ge h(Object object) {
        assert (object != null);
        assert (this.contains(object)) : object;
        dqe dqe2 = this.k(object);
        this.kw.b(dqe2);
        this.a(dqe2);
        ge ge2 = new ge();
        ge2.kw.a((hvy)dqe2, null, null);
        ge2.b(dqe2);
        return ge2;
    }

    public final void a(ge ge2, Object object, Object object2) {
        assert (ge2 != this);
        assert (object == null || this.contains(object)) : object;
        assert (object2 == null || this.getParent(object2).equals(object)) : object2;
        dqe dqe2 = (dqe)ge2.kw.bUt();
        dqe dqe3 = object == null ? null : this.k(object);
        dqe dqe4 = null;
        if (object2 != null) {
            dqe4 = this.k(object2);
        }
        this.kw.a((hvy)dqe2, dqe3, dqe4);
        this.b(dqe2);
    }

    public final void c(Object object, Object object2) {
        assert (object != null);
        assert (this.contains(object)) : object;
        assert (object2 != null);
        assert (!this.contains(object2)) : object2;
        dqe dqe2 = this.k(object);
        dqe2.ezK = object2;
        this.kv.remove(object);
        this.kv.put(object2, dqe2);
    }

    public final void a(PrintStream printStream, String string, Object object) {
        assert (false);
        Object object2 = this.a(object);
        while (object2 != null) {
            printStream.println(string + object2.toString());
            this.a(printStream, string + "    ", object2);
            object2 = this.b(object2);
        }
    }

    public final void dump(String string) {
        assert (false);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(string);
            PrintStream printStream = new PrintStream(fileOutputStream);
            this.a(printStream, "", null);
            fileOutputStream.close();
        }
        catch (Exception exception) {
            assert (false) : exception;
            return;
        }
    }

    public final void a(Object object, Comparator comparator, boolean bl2) {
        dqe dqe2 = object == null ? null : this.k(object);
        this.kw.a((hvy)dqe2, new eyn(comparator), bl2);
    }

    public final int getChildCount(Object object) {
        dqe dqe2 = object == null ? null : this.k(object);
        return this.kw.d(dqe2);
    }

    public final ArrayList i(Object object) {
        dqe dqe2 = object == null ? null : this.k(object);
        ArrayList arrayList = this.kw.c(dqe2);
        ArrayList<Object> arrayList2 = new ArrayList<Object>(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            arrayList2.add(((dqe)arrayList.get((int)i2)).ezK);
        }
        return arrayList2;
    }

    public final Object[] a(Object object, Class clazz) {
        ArrayList arrayList = this.i(object);
        Object[] objectArray = this.a(clazz, arrayList.size());
        arrayList.toArray(objectArray);
        return objectArray;
    }

    private Object[] a(Class clazz, int n2) {
        return (Object[])Array.newInstance(clazz, n2);
    }

    private dqe j(Object object) {
        assert (object != null);
        dqe dqe2 = (dqe)this.kv.get(object);
        assert (dqe2 == null || dqe2.ezK.equals(object)) : object;
        return dqe2;
    }

    private dqe k(Object object) {
        if (object == null) {
            return (dqe)this.kw.bUt();
        }
        dqe dqe2 = this.j(object);
        assert (dqe2 != null) : object;
        return dqe2;
    }

    public final void a(dqe dqe2) {
        assert (dqe2 != null);
        assert (this.contains(dqe2.ezK));
        dqe dqe3 = (dqe)dqe2.iCF;
        while (dqe3 != null) {
            this.a(dqe3);
            dqe3 = (dqe)dqe3.iCG;
        }
        this.kv.remove(dqe2.ezK);
    }

    private void a(dqe dqe2, ge ge2, dqe dqe3) {
        ge2.kv.put(dqe3.ezK, dqe3);
        dqe dqe4 = null;
        dqe dqe5 = (dqe)dqe2.iCF;
        while (dqe5 != null) {
            dqe dqe6 = new dqe(null);
            dqe6.iCE = dqe3;
            dqe6.ezK = dqe5.ezK;
            if (dqe4 == null) {
                assert (dqe3.iCF == null);
                dqe3.iCF = dqe6;
            } else {
                assert (dqe3.iCF != null);
                dqe4.iCG = dqe6;
            }
            this.a(dqe5, ge2, dqe6);
            dqe4 = dqe6;
            dqe5 = (dqe)dqe5.iCG;
        }
    }

    public final void b(dqe dqe2) {
        assert (dqe2 != null);
        assert (!this.contains(dqe2.ezK));
        this.kv.put(dqe2.ezK, dqe2);
        dqe dqe3 = (dqe)dqe2.iCF;
        while (dqe3 != null) {
            this.b(dqe3);
            dqe3 = (dqe)dqe3.iCG;
        }
    }
}

