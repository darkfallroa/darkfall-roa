// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ce
implements hcz {
    final /* synthetic */ vq dj;

    ce(vq vq2) {
        this.dj = vq2;
    }

    @Override
    public void w() {
        hcl hcl2 = (hcl)vq.a(this.dj).aGP().bTL();
        ljj ljj2 = hcl2.aOa();
        int n2 = -1;
        for (int i2 = 0; i2 < vq.b(this.dj).length; ++i2) {
            if (ljj2 != vq.b(this.dj)[i2]) continue;
            n2 = i2;
            break;
        }
        dyz dyz2 = new dyz(vq.c(this.dj), n2);
        vq.d((vq)this.dj).cN().aHS.a(dyz2);
    }
}

