// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;

public abstract class SFPersistence {
    protected static final djs Out = djs.esX;

    public final SFPersistence newScope(String string) {
        return this.onNewScope(string);
    }

    public final boolean persist(String string, djv djv2) {
        assert (string != null);
        assert (djv2 != null);
        SFPersistence sFPersistence = this.onNewScope(string);
        return djv2.persistentPersist(sFPersistence);
    }

    public final IPersistable persist(String string, IPersistable iPersistable, IPersistor iPersistor) {
        SFPersistence sFPersistence = this.onNewScope(string);
        return iPersistor.persist(sFPersistence, iPersistable);
    }

    public final boolean isReading() {
        return this.onIsReading();
    }

    public final boolean isWriting() {
        return !this.onIsReading();
    }

    public final boolean persist(String string, boolean bl2) {
        Boolean bl3 = new Boolean(bl2);
        if ((bl3 = (Boolean)this.persistObject(string, bl3)) == null) {
            return bl2;
        }
        return bl3;
    }

    public final int persist(String string, int n2) {
        Integer n3 = new Integer(n2);
        if ((n3 = (Integer)this.persistObject(string, n3)) == null) {
            return n2;
        }
        return n3;
    }

    public final int persistHex(String string, int n2) {
        String string2 = Integer.toHexString(n2);
        if ((string2 = (String)this.persistObject(string, string2)) == null) {
            return n2;
        }
        try {
            return (int)Long.parseLong(string2, 16);
        }
        catch (Exception exception) {
            return Integer.parseInt(string2, 10);
        }
    }

    public final long persist(String string, long l2) {
        Long l3 = new Long(l2);
        if ((l3 = (Long)this.persistObject(string, l3)) == null) {
            return l2;
        }
        return l3;
    }

    public final Enum persist(String string, Enum enum_) {
        assert (enum_ != null);
        String string2 = enum_.toString();
        if ((string2 = this.persist(string, string2)) == null) {
            return enum_;
        }
        try {
            return Enum.valueOf(enum_.getDeclaringClass(), string2);
        }
        catch (Exception exception) {
            return enum_;
        }
    }

    public final float persist(String string, float f2) {
        Float f3 = new Float(f2);
        if ((f3 = (Float)this.persistObject(string, f3)) == null) {
            return f2;
        }
        return f3.floatValue();
    }

    public final double persist(String string, double d2) {
        Double d3 = new Double(d2);
        if ((d3 = (Double)this.persistObject(string, d3)) == null) {
            return d2;
        }
        return d3;
    }

    public final String persist(String string, String string2) {
        return (String)this.onPersistObject(string, string2, String.class);
    }

    public final boolean persistByReflection(Object object, Class clazz, boolean bl2, boolean bl3) {
        boolean bl4 = false;
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i2 = 0; i2 < fieldArray.length; ++i2) {
            Class<?> clazz2;
            Object object2;
            Field field = fieldArray[i2];
            int n2 = field.getModifiers();
            if (Modifier.isTransient(n2) || (Modifier.isStatic(n2) ? !bl2 : !bl3)) continue;
            String string = fieldArray[i2].getName();
            field.setAccessible(true);
            try {
                object2 = field.get(object);
            }
            catch (Exception exception) {
                assert (false);
                continue;
            }
            Class<?> clazz3 = clazz2 = object2 == null ? fieldArray[i2].getType() : object2.getClass();
            if (djv.class.isAssignableFrom(clazz2)) {
                bl4 |= this.persist(string, (djv)object2);
                continue;
            }
            Object object3 = this.onPersistObject(string, object2, clazz2);
            if (!this.isReading() || eoq.f(object2, object3)) continue;
            try {
                field.set(object, object3);
            }
            catch (Exception exception) {
                assert (false) : exception;
                continue;
            }
            assert (SFPersistence.fieldValueEquals(field, object, object3));
            bl4 = true;
        }
        return bl4;
    }

    public final Object persistObject(String string, Object object, Class clazz) {
        assert (eoq.ij(string));
        try {
            object = this.onPersistObject(string, object, clazz);
        }
        catch (Throwable throwable) {
            assert (false);
            Out.a(throwable);
        }
        return object;
    }

    public final Object persistObject(String string, Object object) {
        assert (object != null);
        return this.persistObject(string, object, object.getClass());
    }

    public abstract Object onPersistObject(String var1, Object var2, Class var3);

    public abstract SFPersistence onNewScope(String var1);

    public abstract boolean onIsReading();

    private static boolean fieldValueEquals(Field field, Object object, Object object2) {
        Object object3;
        try {
            object3 = field.get(object);
        }
        catch (Exception exception) {
            assert (false);
            return false;
        }
        return eoq.f(object2, object3);
    }
}

