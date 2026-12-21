// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;

class rvv
implements ndk {
    final /* synthetic */ hwa csfy;

    rvv(hwa hwa2) {
        this.csfy = hwa2;
    }

    @Override
    public final void observeEvent() {
        if (this.csfy.aovf == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "observeEvent() : MainMenuComponent is null!");
            return;
        }
        this.csfy.aovf.nhh();
        this.csfy.aak(this.csfy.mqa());
        if (this.csfy.aovf.nhm()) {
            int n = this.csfy.ovm().X;
            int n2 = this.csfy.ovm().Y;
            int n3 = this.csfy.lyt().anux.ovt() - (n + this.csfy.aovf.ovt());
            if (n3 < 0) {
                this.csfy.aaa(new SFPoint(n + n3, n2), (float)this.csfy.lyt().ozj());
            }
        }
    }
}

