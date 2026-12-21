// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class hur {
    private hur() {
    }

    public static boolean aaa(boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (!bl) {
            return true;
        }
        if (bl2) {
            return false;
        }
        return !bl3 || bl4;
    }

    public static boolean aaa(boolean bl, boolean bl2, int n, int n2, int n3, int n4) {
        return !bl && bl2 && n == n3 && n2 == n4;
    }
}

