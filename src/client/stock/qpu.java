// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;

class qpu
implements ndk {
    final /* synthetic */ ldp[] croe;
    final /* synthetic */ SFComponentText crof;
    final /* synthetic */ qpr cjxm;

    qpu(qpr qpr2, ldp[] ldpArray, SFComponentText sFComponentText) {
        this.cjxm = qpr2;
        this.croe = ldpArray;
        this.crof = sFComponentText;
    }

    @Override
    public void observeEvent() {
        if (this.croe[0] == null) {
            return;
        }
        int n = (int)Math.round(this.croe[0].puv());
        if (n == this.cjxm.cgzp.cgyh.crpq) {
            return;
        }
        this.cjxm.cgzp.cgyh.crpq = n;
        this.crof.bdx(n + " px");
        this.cjxm.cgzp.xtv();
    }
}

