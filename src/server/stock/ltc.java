// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ltc
extends lce {
    @Override
    public boolean a(Object object, String string) {
        if (object == null) {
            return false;
        }
        int n2 = 0;
        try {
            n2 = Integer.parseInt(object.toString());
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        int n3 = 0;
        try {
            n3 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return n2 >= n3;
    }
}

