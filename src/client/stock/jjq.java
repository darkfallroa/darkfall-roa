// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class jjq {
    public static final nhw aujb = hhq.akxy;
    private final njj aujc;
    private final nfo aujd = new nfo();
    private List auje = ner.rzj();
    private SFGuiManagerDarkfall aujf;
    private boolean aujg = false;
    private boolean aujh = false;
    private static final long cvhj = 60000000000L;
    private final long cvhk = System.nanoTime();
    private final ndf auji = new jjr(this);

    public jjq(njj njj2, SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aujc = njj2;
        this.aujf = sFGuiManagerDarkfall;
        this.bal(true);
        this.nzx();
    }

    public void dispose() {
        this.aujg = true;
        this.bal(false);
        this.auje.clear();
    }

    public nfo nzu() {
        return this.aujd;
    }

    public List nzv() {
        return this.auje;
    }

    void aab(enw enw2) {
        if (this.aujg || this.aujf == null || this.aujf.mkz() == null) {
            return;
        }
        this.auje.clear();
        if (enw2.afrq != null) {
            Collections.addAll(this.auje, enw2.afrq);
        }
        if (!this.aujh && !this.auje.isEmpty()) {
            int n;
            this.aujh = true;
            if (System.nanoTime() - this.cvhk > 60000000000L) {
                this.aujd.say();
                return;
            }
            nra nra2 = this.aujf.mkz().anvb.med();
            int n2 = n = nra2.sti();
            for (afh afh2 : this.auje) {
                if (afh2 == null || afh2.bgp <= n2) continue;
                n2 = afh2.bgp;
            }
            if (n2 > n) {
                this.aujf.mkz().antx.bay(true);
            }
        }
        this.aujd.say();
    }

    public void nzw() {
        int n;
        if (this.aujg || this.aujf == null || this.aujf.mkz() == null) {
            return;
        }
        nra nra2 = this.aujf.mkz().anvb.med();
        int n2 = n = nra2.sti();
        for (afh afh2 : this.auje) {
            if (afh2 == null || afh2.bgp <= n2) continue;
            n2 = afh2.bgp;
        }
        if (n2 > n) {
            nra2.eag(n2);
        }
    }

    private void nzx() {
        enx enx2 = (enx)this.aujc.btqa.atl(29699);
        enx2.aal(net.bpct);
        enx2.bfa(net.dgh);
        this.aujc.btqb.aah(enx2);
    }

    private void bal(boolean bl) {
        this.aujc.btpz.aab(bl, enw.class, this.auji);
    }
}

