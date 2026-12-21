// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFGUID;

public class jpt {
    public static final nhw avjv = hhq.akxy;
    private final int avjw;
    final nfo avjx = new nfo();
    private final njj avjy;
    private final ndf avjz = new jpu(this);
    private final SFGUID avka;
    List avkb = Collections.emptyList();

    public jpt(SFGUID sFGUID, njj njj2, int n) {
        this.avka = sFGUID;
        this.avjy = njj2;
        this.avjw = n;
        this.bal(true);
        this.omz();
    }

    public void dispose() {
        this.bal(false);
        assert (this.avjx.saz());
    }

    public final ndi omw() {
        return this.avjx;
    }

    public final SFGUID omx() {
        return this.avka;
    }

    public final List omy() {
        return this.avkb;
    }

    public final void omz() {
        this.avjy.btqb.aah(ful.aam(this.avjy.btqa, this.avka));
    }

    private void bal(boolean bl) {
        this.avjy.btpz.aab(bl, fum.class, this.avjz);
        nle.aaa(bl, this.avjy, this.avka, 1, this.avjw);
    }
}

