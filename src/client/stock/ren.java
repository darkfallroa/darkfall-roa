// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ren
extends awv {
    public ren() {
        super(9);
    }

    private static boolean evh(int n) {
        return n == 6 || n == 7;
    }

    @Override
    public String ald(int n) {
        if (ren.evh(n)) {
            return "Unused";
        }
        return super.ald(n);
    }

    @Override
    protected asq abi(int n, int n2) {
        if (ren.evh(n)) {
            asu asu2 = new asu();
            asu2.dhv = n;
            asu2.Value = "";
            return asu2;
        }
        return super.abi(n, n2);
    }
}

