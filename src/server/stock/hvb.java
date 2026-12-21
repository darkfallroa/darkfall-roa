// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hvb
extends rb {
    private int fsb;

    public final void AX(int n2) {
        if (n2 == this.fsb) {
            return;
        }
        this.fsb = n2;
        this.LJ.aKM();
    }

    @Override
    public int getSize() {
        return this.fsb;
    }
}

