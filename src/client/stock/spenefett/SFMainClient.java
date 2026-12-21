// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett;

import java.util.Locale;

public class SFMainClient
extends abf {
    public static void main(String[] stringArray) {
        System.out.println("sun.arch.data.model = " + System.getProperty("sun.arch.data.model"));
        System.loadLibrary("SFMiddleWare");
        nsf.sum().run(1);
    }

    public static int cfx(String string) {
        if (string == null) {
            return 2;
        }
        switch (string.trim().toLowerCase(Locale.ROOT)) {
            case "debug": {
                return 0;
            }
            case "verbose": {
                return 1;
            }
            case "info": {
                return 2;
            }
            case "notice": {
                return 3;
            }
            case "warning": {
                return 4;
            }
            case "error": {
                return 5;
            }
        }
        return 2;
    }
}

