// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class npd
extends npa {
    private final npj bvez = new npe(this);
    private final npk bvfa = new npf(this);

    public npd(npg npg2) {
        this(npg2, npg2.srm());
    }

    private npd(npg npg2, ArrayList arrayList) {
        super(npg2, (List)arrayList);
        this.ahp(true);
    }

    public npd(npd npd2) {
        this(npd2.srn());
        this.aai(npd2);
    }

    public final npg srn() {
        assert (this.sra());
        return (npg)this.sqv();
    }

    public final void aaa(int n, now now2) {
        assert (this.sra());
        assert (((noz)this.srn().srd().get((int)n)).bveo.aaa(now2.sqv()));
        if (this.aad(n, now2)) {
            this.srb();
        }
    }

    public final void aaa(String string, now now2) {
        assert (this.sra());
        assert (this.srn().bua(string) != -1);
        int n = this.srn().bua(string);
        this.aaa(n, now2);
    }

    public final void aab(String string, now now2) {
        int n = this.srn().aac(string, now2);
        this.aaa(n, now2);
    }

    @Override
    protected void lxh() {
        this.ahp(false);
    }

    private void ahp(boolean bl) {
        this.srn().sro().aaa(bl, this.bvez);
        this.srn().srp().aaa(bl, this.bvfa);
    }
}

