// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jju {
    public static final nhw aujn = hhq.akxy;
    private final njj aujo;
    private final nfo aujp = new nfo();
    private final jjw aujq = new jjw(this);
    SFGUID aujr;
    SFGUID aujs;
    private final ndf aujt = new jjv(this);

    public jju(njj njj2) {
        this.aujo = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    public final ndi nzz() {
        return this.aujp;
    }

    public final jjw oaa() {
        return this.aujq.oac();
    }

    public final void oab() {
        if (this.aujr == null || this.aujs == null) {
            return;
        }
        this.aujo.btqb.aah(eqw.aaa(this.aujo.btqa, this.aujr, this.aujs));
    }

    void aaa(boolean bl, boolean bl2, String string, double d, double d2, int n, int n2, String string2, long l) {
        this.aujq.afzj = bl;
        this.aujq.afzi = bl2;
        this.aujq.afzl = string;
        this.aujq.StartTime = d;
        this.aujq.ity = d2;
        this.aujq.itd = n;
        this.aujq.itv = n2;
        this.aujq.afzk = string2;
        this.aujq.afzn = l;
        this.aujp.say();
    }

    private void bal(boolean bl) {
        this.aujo.btpz.aab(bl, esx.class, this.aujt);
    }
}

