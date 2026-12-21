// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kid
implements ndk {
    final /* synthetic */ khy ayna;

    kid(khy khy2) {
        this.ayna = khy2;
    }

    @Override
    public void observeEvent() {
        long l;
        long l2;
        int n = this.ayna.pfo();
        if (n <= 0) {
            this.ayna.pfp();
            this.ayna.bdf(nfb.bstx.fjh());
            return;
        }
        long l3 = this.ayna.ayly == null ? 0L : this.ayna.ayly.piq;
        long l4 = this.ayna.ayly == null ? 0L : this.ayna.ayly.pip;
        if (l4 + (long)n > (l2 = 500000L)) {
            l = l2 - l4;
            if (l <= 0L) {
                this.ayna.pfp();
                this.ayna.bdf(nfb.bstz.fjh());
                return;
            }
            n = (int)l;
            if (this.ayna.ayjc != null) {
                this.ayna.ayjc.pvj().bao(String.valueOf(n));
            }
        }
        if ((l = (long)n * 2L) > l3) {
            this.ayna.pfp();
            this.ayna.bdf(nfb.bsty.fjh());
            return;
        }
        if (!this.ayna.aylm || this.ayna.ayln != n) {
            this.ayna.aylm = true;
            this.ayna.ayln = n;
            if (this.ayna.ayjd != null) {
                this.ayna.ayjd.setText(this.ayna.aad(n, l));
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(nfb.bsua.fjh()).append(" ").append(n).append(" pts / ").append(l).append(" gold").append(" - ").append(nfb.bstt.fjh()).append(": ").append(l3).append(", new total: ").append(l4 + (long)n).append("/").append(l2);
            this.ayna.bdf(stringBuilder.toString());
            return;
        }
        int n2 = this.ayna.ayln;
        this.ayna.pfp();
        if (this.ayna.ayiy.dfg(n2)) {
            this.ayna.bdf(nfb.bsub.fjh());
            if (this.ayna.ayjc != null) {
                this.ayna.ayjc.pvj().bao("");
            }
        } else {
            this.ayna.bdf(nfb.bsuc.fjh());
        }
    }
}

