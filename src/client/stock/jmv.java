// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jmv {
    public static final nhw auxw = hhq.akxy;
    private final njj auxx;
    private final SFManagerForCharacter auxy;
    final nfo auxz = new nfo();
    private final ndf auya = new jmw(this);
    private final ndf auyb = new jmx(this);
    hkk[] ahyg;

    public jmv(njj njj2, SFManagerForCharacter sFManagerForCharacter) {
        this.auxx = njj2;
        this.auxy = sFManagerForCharacter;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        assert (this.auxz.saz());
    }

    public final boolean ohi() {
        return this.ahyg != null;
    }

    public final hkk[] ohj() {
        assert (this.ohi());
        return this.ahyg;
    }

    public final ndi ohk() {
        return this.auxz;
    }

    public final void dci(int n) {
        assert (this.ohi());
        gkj gkj2 = gkj.aad(this.auxx.btqa);
        gkj2.bfa(this.auxy.aumn);
        gkj2.ajgf = n;
        this.auxx.btqb.aah(gkj2);
    }

    public final void ohl() {
        assert (this.ohi());
        gkn gkn2 = gkn.aap(this.auxx.btqa, this.auxy.aumn);
        this.auxx.btqb.aah(gkn2);
    }

    private void bal(boolean bl) {
        this.auxx.btpz.aab(bl, fqh.class, this.auya);
        this.auxx.btpz.aab(bl, gkm.class, this.auyb);
    }
}

