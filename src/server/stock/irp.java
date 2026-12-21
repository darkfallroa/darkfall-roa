// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class irp
extends cyu {
    private int UL = 0;

    @Override
    public int oG() {
        return this.UL;
    }

    public void DI(int n2) {
        this.UL = n2;
    }

    @Override
    protected void c(cyu cyu2) {
        super.c(cyu2);
        irp irp2 = (irp)cyu2;
        irp2.DI(this.UL);
    }
}

