// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class blo
extends blm {
    @Override
    public boolean aad(Object object, String string) {
        if (object == null) {
            return false;
        }
        return object.toString().toLowerCase().contains(string.toLowerCase());
    }
}

