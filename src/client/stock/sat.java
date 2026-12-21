// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sat
implements ndk {
    final /* synthetic */ irh cttr;

    sat(irh irh2) {
        this.cttr = irh2;
    }

    @Override
    public final void observeEvent() {
        boolean bl;
        if (this.cttr.ctry) {
            this.cttr.ctry = false;
            this.cttr.yez();
        }
        if (this.cttr.ctru && ++this.cttr.ctrx >= 30) {
            this.cttr.ctrx = 0;
            if (!this.cttr.aiz(this.cttr.yey()).equals(this.cttr.ctrw)) {
                this.cttr.yez();
            }
        }
        if ((bl = this.cttr.nir()) != this.cttr.ctsv) {
            this.cttr.ctsv = bl;
            this.cttr.niq();
        }
    }
}

