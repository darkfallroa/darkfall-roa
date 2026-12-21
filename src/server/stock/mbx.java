// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mbx {
    public static final boolean lId = false;
    public static final boolean lIe = false;
    public static final boolean lIf = false;
    public static final boolean lIg = false;
    public static final boolean lIh = false;
    public static final boolean lIi = false;
    public static final boolean lIj = false;
    public static final boolean lIk = false;
    public static final boolean lIl = false;
    public static final boolean lIm = false;

    public static boolean Kc(int n2) {
        if (hsj.bvK().isDescendant(n2, arc.aSK) && !hsj.bvK().isDescendant(n2, arc.aSG)) {
            return true;
        }
        if (hsj.bvK().isDescendant(n2, arc.cJE)) {
            return true;
        }
        if (hsj.bvK().isDescendant(n2, arc.aSG)) {
            if (hsj.bvK().isDescendant(n2, arc.aSg)) {
                return true;
            }
            return n2 == arc.aSf;
        }
        return false;
    }
}

