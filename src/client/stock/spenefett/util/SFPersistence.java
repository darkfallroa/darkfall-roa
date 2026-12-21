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
    protected static final nhy Out = nhy.btjl;

    public final SFPersistence newScope(String string) {
        return this.onNewScope(string);
    }

    public final boolean persist(String string, ndu ndu2) {
        assert (string != null);
        assert (ndu2 != null);
        SFPersistence sFPersistence = this.onNewScope(string);
        return ndu2.persistentPersist(sFPersistence);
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

    public final boolean persist(String string, boolean bl) {
        Boolean bl2 = new Boolean(bl);
        if ((bl2 = (Boolean)this.persistObject(string, bl2)) == null) {
            return bl;
        }
        return bl2;
    }

    public final int persist(String string, int n) {
        Integer n2 = new Integer(n);
        if ((n2 = (Integer)this.persistObject(string, n2)) == null) {
            return n;
        }
        return n2;
    }

    public final int persistHex(String string, int n) {
        String string2 = Integer.toHexString(n);
        if ((string2 = (String)this.persistObject(string, string2)) == null) {
            return n;
        }
        try {
            return (int)Long.parseLong(string2, 16);
        }
        catch (Exception exception) {
            return Integer.parseInt(string2, 10);
        }
    }

    public final long persist(String string, long l) {
        Long l2 = new Long(l);
        if ((l2 = (Long)this.persistObject(string, l2)) == null) {
            return l;
        }
        return l2;
    }

    public final ndw persist(String string, ndw ndw2) {
        assert (ndw2 != null);
        String string2 = ndw2.toString();
        if ((string2 = this.persist(string, string2)) == null) {
            return ndw2;
        }
        try {
            return (ndw)Enum.valueOf(ndw2.getEnumClass(), string2);
        }
        catch (Exception exception) {
            return ndw2;
        }
    }

    public final float persist(String string, float f) {
        Float f2 = new Float(f);
        if ((f2 = (Float)this.persistObject(string, f2)) == null) {
            return f;
        }
        return f2.floatValue();
    }

    public final double persist(String string, double d) {
        Double d2 = new Double(d);
        if ((d2 = (Double)this.persistObject(string, d2)) == null) {
            return d;
        }
        return d2;
    }

    public final String persist(String string, String string2) {
        return (String)this.onPersistObject(string, string2, String.class);
    }

    public final boolean persistByReflection(Object object, Class clazz, boolean bl, boolean bl2) {
        boolean bl3 = false;
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Class<?> clazz2;
            Object object2;
            Field field = fieldArray[i];
            int n = field.getModifiers();
            if (Modifier.isTransient(n) || (Modifier.isStatic(n) ? !bl : !bl2)) continue;
            String string = fieldArray[i].getName();
            field.setAccessible(true);
            try {
                object2 = field.get(object);
            }
            catch (Exception exception) {
                assert (false);
                continue;
            }
            Class<?> clazz3 = clazz2 = object2 == null ? fieldArray[i].getType() : object2.getClass();
            if (ndu.class.isAssignableFrom(clazz2)) {
                bl3 |= this.persist(string, (ndu)object2);
                continue;
            }
            Object object3 = this.onPersistObject(string, object2, clazz2);
            if (!this.isReading() || nle.aaj(object2, object3)) continue;
            try {
                field.set(object, object3);
            }
            catch (Exception exception) {
                assert (false) : exception;
                continue;
            }
            assert (SFPersistence.fieldValueEquals(field, object, object3));
            bl3 = true;
        }
        return bl3;
    }

    public final Object persistObject(String string, Object object, Class clazz) {
        assert (nle.btf(string));
        try {
            object = this.onPersistObject(string, object, clazz);
        }
        catch (Throwable throwable) {
            assert (false);
            Out.aac(throwable);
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
        return nle.aaj(object2, object3);
    }
}

