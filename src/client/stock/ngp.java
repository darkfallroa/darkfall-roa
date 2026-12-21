// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;

public class ngp {
    private final ngm btgg;
    private SFPoint btgh;
    private SFPoint btgi;
    private final ndk btgj = new ngq(this);

    public ngp(nde nde2) {
        this.btgg = new ngm(nde2);
    }

    public final ndi sfu() {
        return this.btgg.sfo();
    }

    public final ndi sfv() {
        return this.btgg.nnv();
    }

    public final void aaa(SFPoint sFPoint, SFPoint sFPoint2, float f) {
        this.btgh = sFPoint;
        this.btgi = sFPoint2;
        if (!this.btgg.sfp()) {
            this.bal(true);
        }
        this.btgg.aag(0.0, 1.0, f);
    }

    public final void sfw() {
        assert (this.btgg.sfp());
        this.btgg.sfs();
        this.bal(false);
    }

    public final SFPoint sfx() {
        assert (this.btgg.sfp());
        return this.btgi;
    }

    public final void sfy() {
        assert (this.btgg.sfp());
        this.btgg.sfr();
        assert (!this.btgg.sfp());
    }

    public final SFPoint sfz() {
        assert (this.btgg.sfp());
        return new SFPoint(this.aat(SFDimension.HORIZONTAL), this.aat(SFDimension.VERTICAL));
    }

    public final boolean sga() {
        return this.btgg.sfp();
    }

    private int aat(SFDimension sFDimension) {
        int n = this.btgh.getCoordinate(sFDimension);
        int n2 = this.btgi.getCoordinate(sFDimension);
        return n + (int)((double)(n2 - n) * this.btgg.sft());
    }

    void bal(boolean bl) {
        this.btgg.nnv().aaa(bl, this.btgj);
    }
}

