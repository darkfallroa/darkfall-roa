// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package com.bigpicturegames.loader;

import java.util.HashMap;

public class NativeClassLoader
extends ClassLoader {
    private HashMap Classes = null;
    private ClassLoader Parent = null;
    public static ClassLoader Instance = NativeClassLoader.class.getClassLoader();
    private static Class HashMapClass = null;

    public NativeClassLoader(ClassLoader classLoader) {
        super(classLoader);
        System.loadLibrary("SFMiddleWare");
        Instance = this;
        this.Parent = classLoader;
    }

    private static native byte[] loadClassBytes(String var0);

    public NativeClassLoader() {
        this(NativeClassLoader.class.getClassLoader());
    }

    private Class loadClassNative(String string) {
        byte[] byArray = NativeClassLoader.loadClassBytes(string);
        Class<?> clazz = null;
        if (byArray != null) {
            clazz = this.defineClass(string, byArray, 0, byArray.length);
        }
        return clazz;
    }

    protected synchronized Class loadClass(String string, boolean bl) {
        Class<?> clazz = null;
        if (this.Classes != null) {
            clazz = (Class<?>)this.Classes.get(string);
        }
        if (clazz == null) {
            clazz = this.loadClassNative(string);
            if (this.Classes == null) {
                this.Classes = new HashMap();
            }
            this.Classes.put(string, clazz);
        }
        if (clazz == null) {
            clazz = this.Parent.loadClass(string);
            if (this.Classes == null) {
                this.Classes = new HashMap();
            }
            this.Classes.put(string, clazz);
        }
        if (clazz == null) {
            throw new ClassNotFoundException();
        }
        if (bl) {
            this.resolveClass(clazz);
        }
        return clazz;
    }
}

