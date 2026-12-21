// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bdk
extends hda {
    private boolean ckN = false;
    private boolean ckO = false;

    public boolean JG() {
        return this.ckN;
    }

    public void cl(boolean bl2) {
        this.ckN = bl2;
    }

    public boolean JH() {
        return this.ckO;
    }

    public void cm(boolean bl2) {
        this.ckO = bl2;
    }

    @Override
    protected void a(hda hda2) {
        super.a(hda2);
        bdk bdk2 = (bdk)hda2;
        bdk2.cl(this.ckN);
    }
}

