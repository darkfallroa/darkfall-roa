// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class riv {
    private riv() {
    }

    public static void aaa(aiq aiq2, int n, int n2) {
        if (aiq2 == null) {
            return;
        }
        if (aiq2.axp() != null) {
            riv.aac(aiq2.axp(), n).aet(n2);
        }
        if (aiq2.axi() != null && aiq2.axi().gvx() != null) {
            riv.aac(aiq2.axi().gvx(), n).aet(n2);
        }
    }

    public static int aab(aiq aiq2, int n, int n2) {
        if (aiq2 == null || aiq2.axp() == null) {
            return n2;
        }
        afx afx2 = aiq2.axp().adi(n);
        return afx2 == null ? n2 : afx2.aop();
    }

    private static afx aac(afo afo2, int n) {
        afx afx2 = afo2.adi(n);
        if (afx2 == null) {
            afx2 = new afx();
            afx2.setType(n);
            afo2.aab(afx2);
        }
        return afx2;
    }
}

