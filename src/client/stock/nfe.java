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

public final class nfe {
    private static final nhy bsxz = nhy.btjl;
    private static final DecimalFormatSymbols bsya = new DecimalFormatSymbols(Locale.US);
    private static Exception bsyb = new Exception();

    public static String abr(Object object) {
        return nfe.aaa(object, object.getClass());
    }

    public static final DecimalFormat bqt(String string) {
        return new DecimalFormat(string, bsya);
    }

    public static final String dwr(int n) {
        bsyb.fillInStackTrace();
        StackTraceElement[] stackTraceElementArray = bsyb.getStackTrace();
        return stackTraceElementArray[n].toString();
    }

    public static final List dws(int n) {
        bsyb.fillInStackTrace();
        StackTraceElement[] stackTraceElementArray = bsyb.getStackTrace();
        ArrayList<String> arrayList = new ArrayList<String>(stackTraceElementArray.length);
        for (int i = n; i < stackTraceElementArray.length; ++i) {
            arrayList.add(stackTraceElementArray[i].toString());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static final boolean bpc(boolean bl) {
        assert (bl != !bl);
        return true;
    }

    public static final boolean dwt(int n) {
        assert (n != n + 1);
        return true;
    }

    public static final boolean axv(float f) {
        assert (f != f + 1.0f);
        return true;
    }

    public static final boolean ail(double d) {
        assert (d != d + 1.0);
        return true;
    }

    public static final boolean ahn(Object ... objectArray) {
        return true;
    }

    public static final boolean bpd(boolean bl) {
        return bl;
    }

    private static String aaa(Object object, Class clazz) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{");
        stringBuilder.append(clazz.getName());
        Class clazz2 = clazz.getSuperclass();
        if (clazz2 != Object.class) {
            stringBuilder.append(" super=");
            stringBuilder.append(nfe.aaa(object, clazz2));
        }
        stringBuilder.append(nfe.aab(object, clazz));
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String aab(Object object, Class clazz) {
        StringBuilder stringBuilder = new StringBuilder(4096);
        Field[] fieldArray = clazz.getDeclaredFields();
        boolean bl = false;
        for (int i = 0; i < fieldArray.length; ++i) {
            boolean bl2;
            Object object2;
            String string;
            Field field;
            block5: {
                field = fieldArray[i];
                int n = field.getModifiers();
                if (Modifier.isStatic(n)) continue;
                string = fieldArray[i].getName();
                object2 = null;
                bl2 = field.isAccessible();
                field.setAccessible(true);
                try {
                    object2 = fieldArray[i].get(object);
                }
                catch (Exception exception) {
                    if (bsyc) break block5;
                    throw new AssertionError();
                }
            }
            field.setAccessible(bl2);
            if (!bl) {
                stringBuilder.append(": ");
            } else {
                stringBuilder.append(", ");
            }
            stringBuilder.append(string + "=" + String.valueOf(object2));
            bl = true;
        }
        return stringBuilder.toString();
    }
}

