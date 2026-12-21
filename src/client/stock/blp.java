// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class blp
extends blm {
    @Override
    public boolean aad(Object object, String string) {
        if (object == null) {
            return false;
        }
        return object.toString().toLowerCase().endsWith(string.toLowerCase());
    }
}

