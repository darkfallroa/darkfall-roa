// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kzk
extends kzs {
    private static final int bawk = 0;
    private static final int bawl = 1;
    private static final int bawm = 2;
    private static final int bawn = 3;
    private final kzn bawo;
    private final nox bawp;
    private final kzm bawq;
    private final ndk bawr = new kzl(this);
    private boolean Initialized;

    public kzk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kzn kzn2, boolean bl, nox nox2) {
        this(kbr2, string, sFPoint, sFSize, kzn2, bl, nox2, new kzm());
    }

    private kzk(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kzn kzn2, boolean bl, nox nox2, kzm kzm2) {
        super(kbr2, string, sFPoint, sFSize, kzk.aab(kzn2), bl, kzk.aaa(kzn2), kzm2);
        this.bawo = kzn2;
        this.bawp = nox2;
        this.bawq = kzm2;
        this.prr();
    }

    public final int prq() {
        return this.bavh.oyc() - this.bavh.dea(2) + this.bawo.baxd;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.ahp(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.ahp(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        int n = this.bavh.oyc() - this.bavh.dea(2);
        int n2 = this.ovt() - n;
        int n3 = Math.max(n2, this.bawo.baxd);
        this.bavh.aho(2, n3);
        super.lzw();
    }

    void prr() {
        kzk.aaa(this.bawq.bbwi, null, this.bawp);
        this.bawq.pwj();
    }

    private static void aaa(nky nky2, kcn kcn2, nrq nrq2) {
        List list = nrq2.suc();
        for (int i = 0; i < list.size(); ++i) {
            kcn kcn3 = new kcn(nrq2.eam(i), nrq2.ean(i), (now)list.get(i));
            nky2.aaa((Object)kcn3, (Object)kcn2, null);
            if (!(kcn3.axov instanceof nrq)) continue;
            kzk.aaa(nky2, kcn3, (nrq)kcn3.axov);
        }
    }

    private static kzt[] aaa(kzn kzn2) {
        kzt[] kztArray = new kzt[]{new kzt(kzn2.baxb, kzn2.bawz), new kzt(kzn2.baxc, kzn2.baxa), new kzt(kzn2.baxe, kzn2.baxa)};
        assert (kztArray.length == 3);
        return kztArray;
    }

    private static kzv aab(kzn kzn2) {
        return new kzv(kzn2.bawv, kzn2.baww, kzn2.bawx, kzn2.bawy);
    }

    private void ahp(boolean bl) {
        this.bawp.sqw().aaa(bl, this.bawr);
    }
}

