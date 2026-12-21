// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class eim
implements aps {
    final /* synthetic */ ibo fnj;

    eim(ibo ibo2) {
        this.fnj = ibo2;
    }

    public void a(ava ava2) {
        if (ava2.bjT == null) {
            return;
        }
        int n2 = this.fnj.iIJ.awn().ae(ava2.Name);
        if (n2 == -1) {
            return;
        }
        iww iww2 = (iww)((gxg)this.fnj.iIJ.awn().iv().get((int)n2)).bkK;
        hri hri2 = (hri)this.fnj.iIJ.bEQ().get(n2);
        hri hri3 = iww2.am(ava2.bjT);
        if (hri2 == null) {
            this.fnj.iIJ.d(n2, hri3);
        } else {
            if (hri2.jC == ava2.bjT) {
                return;
            }
            hri2.c(hri3);
        }
    }
}

