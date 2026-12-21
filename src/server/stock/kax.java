// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class kax {
    private static final djs Out = djs.esX;
    private static final DecimalFormatSymbols jYf = new DecimalFormatSymbols(Locale.US);
    private static Exception jYg = new Exception();

    public static String au(Object object) {
        return kax.b(object, object.getClass());
    }

    public static final DecimalFormat pY(String string) {
        return new DecimalFormat(string, jYf);
    }

    public static final String Gk(int n2) {
        jYg.fillInStackTrace();
        StackTraceElement[] stackTraceElementArray = jYg.getStackTrace();
        return stackTraceElementArray[n2].toString();
    }

    public static final List Gl(int n2) {
        jYg.fillInStackTrace();
        StackTraceElement[] stackTraceElementArray = jYg.getStackTrace();
        ArrayList<String> arrayList = new ArrayList<String>(stackTraceElementArray.length);
        for (int i2 = n2; i2 < stackTraceElementArray.length; ++i2) {
            arrayList.add(stackTraceElementArray[i2].toString());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static final boolean nt(boolean bl2) {
        assert (bl2 != !bl2);
        return true;
    }

    public static final boolean Gm(int n2) {
        assert (n2 != n2 + 1);
        return true;
    }

    public static final boolean iX(float f2) {
        assert (f2 != f2 + 1.0f);
        return true;
    }

    public static final boolean bD(double d2) {
        assert (d2 != d2 + 1.0);
        return true;
    }

    public static final boolean bz(Object ... objectArray) {
        return true;
    }

    public static final boolean nu(boolean bl2) {
        return bl2;
    }

    private static String b(Object object, Class clazz) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        stringBuilder.append(clazz.getName());
        Class clazz2 = clazz.getSuperclass();
        if (clazz2 != Object.class) {
            stringBuilder.append(" super=");
            stringBuilder.append(kax.b(object, clazz2));
        }
        stringBuilder.append(kax.c(object, clazz));
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String c(Object object, Class clazz) {
        StringBuilder stringBuilder = new StringBuilder(4096);
        Field[] fieldArray = clazz.getDeclaredFields();
        boolean bl2 = false;
        for (int i2 = 0; i2 < fieldArray.length; ++i2) {
            boolean bl3;
            Object object2;
            String string;
            Field field;
            block5: {
                field = fieldArray[i2];
                int n2 = field.getModifiers();
                if (Modifier.isStatic(n2)) continue;
                string = fieldArray[i2].getName();
                object2 = null;
                bl3 = field.isAccessible();
                field.setAccessible(true);
                try {
                    object2 = fieldArray[i2].get(object);
                }
                catch (Exception exception) {
                    if (s) break block5;
                    throw new AssertionError();
                }
            }
            field.setAccessible(bl3);
            if (!bl2) {
                stringBuilder.append(": ");
            } else {
                stringBuilder.append(", ");
            }
            stringBuilder.append(string + "=" + object2);
            bl2 = true;
        }
        return stringBuilder.toString();
    }
}

