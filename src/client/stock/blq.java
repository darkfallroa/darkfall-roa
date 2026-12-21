// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class blq
extends blm {
    @Override
    public boolean aad(Object object, String string) {
        if (object == null) {
            return false;
        }
        int n = 0;
        try {
            n = Integer.parseInt(object.toString());
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        int n2 = 0;
        try {
            n2 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        return n == n2;
    }
}

