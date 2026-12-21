// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hmv {
    private boolean Initialized = false;
    private int Value = 0;
    private int JV = 0;
    final /* synthetic */ axl ipJ;

    private hmv(axl axl2) {
        this.ipJ = axl2;
    }

    public void zP(int n2) {
        if (!this.Initialized) {
            this.Initialized = true;
            this.Value = n2;
            this.JV = n2;
            return;
        }
        this.Value = n2;
    }

    public float bsC() {
        int n2 = this.Value - this.JV;
        this.JV = this.Value;
        return (float)n2 / (float)axl.a(this.ipJ);
    }

    /* synthetic */ hmv(axl axl2, ire ire2) {
        this(axl2);
    }
}

