// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class sar
implements ndk {
    final /* synthetic */ irh cttp;

    sar(irh irh2) {
        this.cttp = irh2;
    }

    @Override
    public final void observeEvent() {
        this.cttp.ctru = !this.cttp.ctru;
        this.cttp.ctrv = 0;
        this.cttp.yez();
    }
}

