// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lgn
extends lgl {
    private int axih;

    public final void diz(int n) {
        if (n == this.axih) {
            return;
        }
        this.axih = n;
        this.bbwl.say();
    }

    @Override
    public int getSize() {
        return this.axih;
    }
}

