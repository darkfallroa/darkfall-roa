// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ele
extends eli {
    public int ConfigType = 0;
    public boolean afmx = false;

    ele() {
        super(13322);
    }

    public static int aug(String string) {
        if ("speed_very_fast".equalsIgnoreCase(string)) {
            return 36;
        }
        if ("speed_fast".equalsIgnoreCase(string)) {
            return 37;
        }
        if ("speed_normal".equalsIgnoreCase(string)) {
            return 38;
        }
        if ("speed_slow".equalsIgnoreCase(string)) {
            return 39;
        }
        if ("speed_very_slow".equalsIgnoreCase(string)) {
            return 40;
        }
        if ("idle".equalsIgnoreCase(string)) {
            return 33;
        }
        if ("spawning".equalsIgnoreCase(string)) {
            return 32;
        }
        if ("despawning".equalsIgnoreCase(string)) {
            return 31;
        }
        if ("chatter".equalsIgnoreCase(string)) {
            return 34;
        }
        if ("br".equalsIgnoreCase(string)) {
            return 30;
        }
        return 0;
    }
}

