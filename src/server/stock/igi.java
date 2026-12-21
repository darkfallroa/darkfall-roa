// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;

public class igi
extends ClassLoader {
    private HashMap iQk = null;
    private ClassLoader iQl = null;
    public static ClassLoader iQm = igi.class.getClassLoader();
    private static Class iQn = null;

    public igi(ClassLoader classLoader) {
        super(classLoader);
        System.loadLibrary("SFMiddleWare");
        iQm = this;
        this.iQl = classLoader;
    }

    private static native byte[] nv(String var0);

    public igi() {
        this(igi.class.getClassLoader());
    }

    private Class nw(String string) {
        byte[] byArray = igi.nv(string);
        Class<?> clazz = null;
        if (byArray != null) {
            clazz = this.defineClass(string, byArray, 0, byArray.length);
        }
        return clazz;
    }

    protected synchronized Class loadClass(String string, boolean bl2) {
        Class<?> clazz = null;
        if (this.iQk != null) {
            clazz = (Class<?>)this.iQk.get(string);
        }
        if (clazz == null) {
            clazz = this.nw(string);
            if (this.iQk == null) {
                this.iQk = new HashMap();
            }
            this.iQk.put(string, clazz);
        }
        if (clazz == null) {
            clazz = this.iQl.loadClass(string);
            if (this.iQk == null) {
                this.iQk = new HashMap();
            }
            this.iQk.put(string, clazz);
        }
        if (clazz == null) {
            throw new ClassNotFoundException();
        }
        if (bl2) {
            this.resolveClass(clazz);
        }
        return clazz;
    }
}

