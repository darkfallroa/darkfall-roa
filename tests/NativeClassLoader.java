package com.bigpicturegames.loader;
// Stand-in for JNI delegation only. Never add to client classpath outside this test.
public class NativeClassLoader extends ClassLoader {
    public NativeClassLoader(ClassLoader parent){super(parent);}
}
