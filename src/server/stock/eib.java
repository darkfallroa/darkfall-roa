// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eib
extends fcj {
    private final fbc fnd;

    public eib(fbc fbc2) {
        super(fbc2);
        this.fnd = fbc2;
    }

    @Override
    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        super.a(n2, n3, n4, n5, n6, n7, n8, n9);
        this.fnd.c(n2, n3, n4, n5, n6 + this.fWe, n7, n8 - this.fWe, n9);
    }
}

