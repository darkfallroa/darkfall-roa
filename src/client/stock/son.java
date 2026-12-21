// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class son
implements Runnable {
    final /* synthetic */ int cyrn;
    final /* synthetic */ sog cyro;
    final /* synthetic */ int cyrp;
    final /* synthetic */ int cyrq;

    son(int n, sog sog2, int n2, int n3) {
        this.cyrn = n;
        this.cyro = sog2;
        this.cyrp = n2;
        this.cyrq = n3;
    }

    @Override
    public void run() {
        if (this.cyrn >= 0) {
            this.cyro.cyqw.setSelectedIndex(this.cyrn);
            this.cyro.csf("Anchor face: " + sog.cyqn[this.cyrn] + ".  0 to snap.");
        } else if (this.cyrp >= 0) {
            this.cyro.cyqx.setSelectedIndex(this.cyrp);
            this.cyro.csf("Mover will " + String.valueOf(this.cyro.cyqx.getSelectedItem()) + ".  0 to snap.");
        } else if (this.cyrq == 181) {
            this.cyro.ytn();
        } else if (this.cyrq == 55) {
            this.cyro.yto();
        } else if (this.cyrq == 82) {
            this.cyro.ytq();
        } else {
            this.cyro.ytp();
        }
    }
}

