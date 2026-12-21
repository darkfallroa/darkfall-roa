// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class iww
extends fdg
implements dvt {
    public static final iww jkL;
    private final List hYL;
    private final List hYM;
    static final /* synthetic */ boolean s;

    private iww() {
        super(jkL, null);
        this.hYL = null;
        this.hYM = null;
    }

    public iww(Class clazz, bpt bpt2) {
        super(jkL, clazz);
        if (!s && clazz.isArray()) {
            throw new AssertionError();
        }
        this.hYL = iww.c(clazz, bpt2);
        List list = lrm.bq(this.hYL);
        this.hYM = Collections.unmodifiableList(list);
    }

    public hri am(Object object) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isInstance(object)) {
            throw new AssertionError();
        }
        return new hri(this, object);
    }

    @Override
    public iya m(Object object) {
        return this.am(object);
    }

    @Override
    public Class az() {
        return this.cB;
    }

    @Override
    protected List ab(Object object) {
        if (!s && object == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isInstance(object)) {
            throw new AssertionError();
        }
        ArrayList<iya> arrayList = new ArrayList<iya>(this.hYL.size());
        for (gjj gjj2 : this.hYL) {
            iya iya2;
            hdu hdu2;
            Object object2;
            boolean bl2;
            if (gjj2.bkK instanceof iww) {
                bl2 = gjj2.tE.isAccessible();
                if (!bl2) {
                    gjj2.tE.setAccessible(true);
                }
                try {
                    object2 = gjj2.tE.get(object);
                }
                catch (Exception exception) {
                    if (!s) {
                        throw new AssertionError((Object)exception);
                    }
                    object2 = null;
                }
                if (!bl2) {
                    gjj2.tE.setAccessible(false);
                }
                hdu2 = (iww)gjj2.bkK;
                iya2 = object2 == null ? null : ((fdg)hdu2).Z(object2);
            } else if (gjj2.bkK instanceof aqy) {
                bl2 = gjj2.tE.isAccessible();
                if (!bl2) {
                    gjj2.tE.setAccessible(true);
                }
                try {
                    object2 = gjj2.tE.get(object);
                }
                catch (Exception exception) {
                    if (!s) {
                        throw new AssertionError((Object)exception);
                    }
                    object2 = null;
                }
                if (!bl2) {
                    gjj2.tE.setAccessible(false);
                }
                hdu2 = (aqy)gjj2.bkK;
                iya2 = object2 == null ? null : ((aqy)hdu2).x(object2);
            } else if (gjj2.bkK instanceof dvt) {
                object2 = (dvt)((Object)gjj2.bkK);
                iya2 = object2.m(object);
            } else {
                iya2 = gjj2.bkK.aeg();
            }
            arrayList.add(iya2);
        }
        return arrayList;
    }

    @Override
    protected Object BR() {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        try {
            return this.cB.newInstance();
        }
        catch (Exception exception) {
            if (!s) {
                throw new AssertionError();
            }
            return null;
        }
    }

    @Override
    protected final kee aa(Object object) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        return new hri(this, object);
    }

    @Override
    protected List iy() {
        return this.hYM;
    }

    private static final List c(Class clazz, bpt bpt2) {
        ArrayList<gjj> arrayList = new ArrayList<gjj>();
        while (clazz != null) {
            for (Field field : clazz.getDeclaredFields()) {
                if (Modifier.isStatic(field.getModifiers())) continue;
                chz chz2 = iww.a(field, bpt2);
                arrayList.add(new gjj(chz2, field));
            }
            clazz = clazz.getSuperclass();
        }
        return arrayList;
    }

    public static chz a(Field field, bpt bpt2) {
        Class<?> clazz = field.getType();
        if (clazz == Boolean.TYPE) {
            return new alg(field);
        }
        if (clazz == Double.TYPE) {
            return new gmr(field);
        }
        if (clazz == Float.TYPE) {
            return new me(field);
        }
        if (clazz == Integer.TYPE) {
            return new htw(field);
        }
        if (clazz == Long.TYPE) {
            return new jeo(field);
        }
        if (clazz == String.class) {
            return new ino(field);
        }
        if (Enum.class.isAssignableFrom(clazz)) {
            return new pn(field);
        }
        return fdg.b(clazz, bpt2);
    }

    @Override
    protected String BT() {
        return this.cB.getSimpleName();
    }

    static {
        s = !hri.class.desiredAssertionStatus();
        jkL = new iww();
    }
}

