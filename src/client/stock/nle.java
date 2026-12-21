// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import spenefett.util.SFGUID;

public class nle {
    private static final nhw buab = new nhw("Util");

    public static final String bte(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        char c = Character.toUpperCase(string.charAt(0));
        if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_".indexOf(c) == -1) {
            c = '_';
        }
        stringBuilder.append(c);
        for (int i = 1; i < string.length(); ++i) {
            c = Character.toUpperCase(string.charAt(i));
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_0123456789".indexOf(c) == -1) {
                c = '_';
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    public static final boolean btf(String string) {
        assert (string != null);
        if (string.length() == 0) {
            return false;
        }
        char c = Character.toUpperCase(string.charAt(0));
        if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_".indexOf(c) == -1) {
            return false;
        }
        for (int i = 1; i < string.length(); ++i) {
            c = Character.toUpperCase(string.charAt(i));
            if ("ABCDEFGHIJKLMNOPQRSTUVWXYZ_0123456789".indexOf(c) != -1) continue;
            return false;
        }
        return true;
    }

    public static boolean aaj(Object object, Object object2) {
        if (object == object2) {
            return true;
        }
        if (object == null || object2 == null) {
            return false;
        }
        return object.equals(object2);
    }

    public static boolean aaa(Object[] objectArray, Object[] objectArray2) {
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
        for (int i = 0; i < objectArray.length; ++i) {
            if (nle.aaj(objectArray[i], objectArray2[i])) continue;
            return false;
        }
        return true;
    }

    public static void aaa(int n, byte[] byArray, int n2) {
        int n3 = 0;
        for (int i = 0; i < 4; ++i) {
            byArray[n2 + i] = (byte)(n >> n3 & 0xFF);
            n3 += 8;
        }
    }

    public static int dym(int n) {
        int n2 = 1;
        int n3 = 0;
        for (int i = 0; i < 32; ++i) {
            if ((n & n2) != 0) {
                ++n3;
            }
            n2 <<= 1;
        }
        return n3;
    }

    public static final Object aaa(Class clazz, Object[] objectArray, Class[] classArray) {
        try {
            Constructor constructor = clazz.getDeclaredConstructor(classArray);
            return constructor.newInstance(objectArray);
        }
        catch (Exception exception) {
            assert (false);
            return null;
        }
    }

    public static final String aab(Class clazz, int n) {
        Field[] fieldArray = clazz.getFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            int n2;
            block3: {
                if (fieldArray[i].getType() != Integer.TYPE || !Modifier.isStatic(fieldArray[i].getModifiers())) continue;
                n2 = 0;
                try {
                    n2 = fieldArray[i].getInt(null);
                }
                catch (IllegalAccessException illegalAccessException) {
                    if (buac) break block3;
                    throw new AssertionError((Object)illegalAccessException);
                }
            }
            if (n2 != n) continue;
            return fieldArray[i].getName();
        }
        return null;
    }

    public static Collection aaa(Class clazz, Class clazz2, Object object, boolean bl, boolean bl2, boolean bl3) {
        ArrayList arrayList = new ArrayList();
        nle.aaa(clazz, clazz2, object, bl, bl2, bl3, arrayList);
        return arrayList;
    }

    public static void aaa(Class clazz, Class clazz2, Object object, boolean bl, boolean bl2, boolean bl3, Collection collection) {
        Field[] fieldArray;
        for (Field field : fieldArray = bl3 ? clazz.getFields() : clazz.getDeclaredFields()) {
            Object object2;
            int n = field.getModifiers();
            if ((!Modifier.isStatic(n) ? !bl2 : !bl) || !clazz2.isAssignableFrom(field.getType())) continue;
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

    public static void aaa(boolean bl, njj njj2, SFGUID sFGUID, int n, int n2) {
        if (bl) {
            njj2.btqb.aah(geo.aac(njj2.btqa, sFGUID, n, n2));
        } else {
            njj2.btqb.aah(geu.aag(njj2.btqa, sFGUID, n));
        }
    }

    public static Collection aaa(Collection collection, Class clazz) {
        ncv ncv2 = new ncv(collection, new ncz(clazz));
        nct nct2 = new nct(ncv2);
        return nct2;
    }

    public static Collection aab(Collection collection, Class clazz) {
        return new ncv(collection, new ncz(clazz, true));
    }

    public static double aac(double d, int n) {
        if (n < 0) {
            return -1.0;
        }
        BigDecimal bigDecimal = new BigDecimal(d);
        bigDecimal = bigDecimal.setScale(n, RoundingMode.HALF_UP);
        return bigDecimal.doubleValue();
    }

    public static int[] afj(List list) {
        int[] nArray = new int[list.size()];
        int n = 0;
        for (Integer n2 : list) {
            nArray[n++] = n2;
        }
        return nArray;
    }
}

