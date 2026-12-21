// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class doi
implements hcz {
    final /* synthetic */ aut duX;

    doi(aut aut2) {
        this.duX = aut2;
    }

    @Override
    public final void w() {
        aur aur2 = (aur)aut.b(this.duX).getSelectedItem();
        if (aur2 == null) {
            return;
        }
        if (aut.b((aut)this.duX).aJI.J(aur2)) {
            boolean bl2 = aut.b((aut)this.duX).aJI.K(aur2);
            aut.b(this.duX).a(aur2, !bl2, true);
        } else if (!this.duX.cN().aHJ.a(aut.c(this.duX), aur2)) {
            this.duX.fvt.a(this.duX.cM().kCZ.arn);
        } else {
            this.duX.cN().aHJ.a(aut.d(this.duX), aur2, 0);
        }
    }
}

