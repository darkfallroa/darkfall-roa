// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentViewport;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class ixn
implements kag {
    public final String asop;
    public SFComponentViewport asoq;
    ipc asor;
    cdj[] arjk;
    final /* synthetic */ ixm asos;

    ixn(ixm ixm2, String string) {
        this.asos = ixm2;
        this.asop = string;
    }

    @Override
    public String mth() {
        return this.asop;
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        this.asoq = new SFComponentViewport(this.asos.axfv, "", sFPoint, sFSize, this.asos.pxr.awzx);
        this.asor = new ipc(this.asos.axfv, "Tab " + this.asop, SFPoint.ZERO, sFSize, this.asos.pxr.axau);
        this.asoq.ouf().aaa(this.asor);
        this.asor.aae(this.arjk);
        return this.asoq;
    }

    void aae(cdj[] cdjArray) {
        this.arjk = cdjArray;
        if (this.asor != null) {
            this.asor.aae(this.arjk);
        }
    }
}

