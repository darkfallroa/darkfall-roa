// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dvy {
    public static final int eIa = 1;
    public static final int eIb = 2;
    public static final int eIc = 3;
    public static final int eId = 4;

    public static boolean po(int n2) {
        return hsj.bvJ().isDescendant(n2, lft.lcG);
    }

    public static boolean ax(int n2, int n3) {
        if (!igs.Cp(n3)) {
            assert (false);
            return false;
        }
        if (!dvy.po(n2)) {
            assert (false);
            return false;
        }
        if (n2 == lft.lcH) {
            return n3 == 1;
        }
        if (n2 == lft.lcI || n2 == lft.lcJ || n2 == lft.lcL) {
            return n3 == 2 || n3 == 3 || n3 == 5;
        }
        if (n2 == lft.lcM || n2 == lft.lcK) {
            return n3 == 6 || n3 == 4;
        }
        assert (false) : "Should never be here!";
        return false;
    }
}

