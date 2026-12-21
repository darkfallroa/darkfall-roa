// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import spenefett.util.SFGUID;

public class eoq {
    private static final aej aP = new aej("Util");

    public static final String ii(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        char c2 = Character.toUpperCase(string.charAt(0));
        if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_".indexOf(c2) == -1) {
            c2 = '_';
        }
        stringBuilder.append(c2);
        for (int i2 = 1; i2 < string.length(); ++i2) {
            c2 = Character.toUpperCase(string.charAt(i2));
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_0123456789".indexOf(c2) == -1) {
                c2 = '_';
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public static final boolean ij(String string) {
        assert (string != null);
        char c2 = Character.toUpperCase(string.charAt(0));
        if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_".indexOf(c2) == -1) {
            return false;
        }
        for (int i2 = 1; i2 < string.length(); ++i2) {
            c2 = Character.toUpperCase(string.charAt(i2));
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_0123456789".indexOf(c2) != -1) continue;
            return false;
        }
        return true;
    }

    public static boolean f(Object object, Object object2) {
        if (object == object2) {
            return true;
        }
        if (object == null || object2 == null) {
            return false;
        }
        return object.equals(object2);
    }

    public static boolean a(Object[] objectArray, Object[] objectArray2) {
        if (objectArray == objectArray2) {
            return true;
        }
        if (objectArray == null || objectArray2 == null) {
            return false;
        }
        assert (objectArray.getClass().getComponentType() == objectArray2.getClass().getComponentType());
        if (objectArray.length != objectArray2.length) {
            return false;
        }
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            if (eoq.f(objectArray[i2], objectArray2[i2])) continue;
            return false;
        }
        return true;
    }

    public static void a(int n2, byte[] byArray, int n3) {
        int n4 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            byArray[n3 + i2] = (byte)(n2 >> n4 & 0xFF);
            n4 += 8;
        }
    }

    public static int rc(int n2) {
        int n3 = 1;
        int n4 = 0;
        for (int i2 = 0; i2 < 32; ++i2) {
            if ((n2 & n3) != 0) {
                ++n4;
            }
            n3 <<= 1;
        }
        return n4;
    }

    public static final Object a(Class clazz, Object[] objectArray, Class[] classArray) {
        try {
            Constructor constructor = clazz.getDeclaredConstructor(classArray);
            return constructor.newInstance(objectArray);
        }
        catch (Exception exception) {
            assert (false);
            return null;
        }
    }

    public static final String b(Class clazz, int n2) {
        Field[] fieldArray = clazz.getFields();
        for (int i2 = 0; i2 < fieldArray.length; ++i2) {
            int n3;
            block3: {
                if (fieldArray[i2].getType() != Integer.TYPE || !Modifier.isStatic(fieldArray[i2].getModifiers())) continue;
                n3 = 0;
                try {
                    n3 = fieldArray[i2].getInt(null);
                }
                catch (IllegalAccessException illegalAccessException) {
                    if (s) break block3;
                    throw new AssertionError((Object)illegalAccessException);
                }
            }
            if (n3 != n2) continue;
            return fieldArray[i2].getName();
        }
        return null;
    }

    public static Collection a(Class clazz, Class clazz2, Object object, boolean bl2, boolean bl3, boolean bl4) {
        ArrayList arrayList = new ArrayList();
        eoq.a(clazz, clazz2, object, bl2, bl3, bl4, arrayList);
        return arrayList;
    }

    public static void a(Class clazz, Class clazz2, Object object, boolean bl2, boolean bl3, boolean bl4, Collection collection) {
        Field[] fieldArray;
        for (Field field : fieldArray = bl4 ? clazz.getFields() : clazz.getDeclaredFields()) {
            Object object2;
            int n2 = field.getModifiers();
            if ((!Modifier.isStatic(n2) ? !bl3 : !bl2) || !clazz2.isAssignableFrom(field.getType())) continue;
            field.setAccessible(true);
            try {
                object2 = field.get(object);
            }
            catch (IllegalAccessException illegalAccessException) {
                assert (false) : illegalAccessException.getMessage();
                continue;
            }
            if (object2 == null) continue;
            collection.add(object2);
        }
    }

    public static void a(boolean bl2, kki kki2, SFGUID sFGUID, int n2, int n3) {
        if (bl2) {
            kki2.kyU.l(baj.a(kki2.kyT, sFGUID, n2, n3));
        } else {
            kki2.kyU.l(csd.b(kki2.kyT, sFGUID, n2));
        }
    }

    public static Collection a(Collection collection, Class clazz) {
        avb avb2 = new avb(collection, new jnn(clazz));
        ibu ibu2 = new ibu(avb2);
        return ibu2;
    }

    public static Collection b(Collection collection, Class clazz) {
        return new avb(collection, new jnn(clazz, true));
    }
}

