// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class snz
implements Runnable {
    final /* synthetic */ int cypq;
    final /* synthetic */ StringBuilder cypr;
    final /* synthetic */ sny cyps;

    snz(sny sny2, int n, StringBuilder stringBuilder) {
        this.cyps = sny2;
        this.cypq = n;
        this.cypr = stringBuilder;
    }

    @Override
    public void run() {
        if (this.cypq == 0) {
            this.cypr.append("\nCarved. The viewport still shows the old terrain --\n");
            this.cypr.append("reload the tile to see it, then run:  makelevel.cmd ").append(this.cyps.cypo).append('\n');
        } else {
            this.cypr.append("\nNothing was written -- the terrain is unchanged.\n");
        }
        this.cyps.cypp.csf(this.cypr.toString());
        this.cyps.cypp.cypk.setEnabled(true);
    }
}

