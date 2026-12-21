// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class ejy
implements hcz {
    static final /* synthetic */ boolean s;
    final /* synthetic */ gwf fpF;

    ejy(gwf gwf2) {
        this.fpF = gwf2;
    }

    @Override
    public final void w() {
        if (!s && !gwf.a(this.fpF)) {
            throw new AssertionError();
        }
        if (this.fpF.hKP != null) {
            gwf.a(this.fpF, new ljj(gwf.b((gwf)this.fpF).euw));
            gwf.b(this.fpF, new ljj(gwf.b((gwf)this.fpF).eux));
            gwf.a(this.fpF, this.fpF.fvt.a(this.fpF.hKP, null, new ljj[]{gwf.c(this.fpF), gwf.d(this.fpF)}, null, gwf.c(this.fpF), gwf.d(this.fpF), gwf.e(this.fpF)));
        } else {
            this.fpF.bja();
        }
    }

    static {
        s = !gwf.class.desiredAssertionStatus();
    }
}

