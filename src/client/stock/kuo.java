// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class kuo
extends SFComponent {
    private final kad bagg;
    private boolean Initialized;
    private List bagh;
    private SFColorRGBA bagi;
    private SFColorRGBA bagj;

    public kuo(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kad kad2) {
        super(kbr2, string, sFPoint, sFSize);
        this.bagg = kad2;
        this.bagi = SFColorRGBA.COLORSHIFT_NEUTRAL;
        this.bagj = SFColorRGBA.COLORSHIFT_NEUTRAL;
    }

    public final kad poe() {
        return this.bagg;
    }

    public final SFColorRGBA pof() {
        assert (this.Initialized);
        return this.bagi;
    }

    public final void abw(SFColorRGBA sFColorRGBA) {
        this.bagi = sFColorRGBA;
        this.pok();
    }

    public final SFColorRGBA pog() {
        return this.bagj;
    }

    public final void aac(boolean bl, kau kau2) {
        assert (kau2.aab(this) == bl);
        if (bl) {
            assert (this.bagh == null || !this.bagh.contains(kau2));
            if (this.bagh == null) {
                this.bagh = new LinkedList();
            }
            this.bagh.add(kau2);
        } else {
            assert (this.bagh != null);
            assert (this.bagh.contains(kau2));
            this.bagh.remove(kau2);
            if (this.bagh.isEmpty()) {
                this.bagh = null;
            }
        }
        if (this.Initialized) {
            this.pok();
        }
    }

    public final void poh() {
        this.pok();
    }

    public final void poi() {
        this.pon();
        this.pom();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.bagj = this.pol();
        this.pom();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.pon();
        this.bal(false);
        super.cne();
        this.Initialized = false;
        assert (this.bagh == null);
    }

    @Override
    public void mpr() {
        assert (this.Initialized);
        super.mpr();
        this.bagg.abh(this.abj(SFPoint.ZERO));
    }

    @Override
    public void mum() {
        assert (this.Initialized);
        super.mum();
        this.bagg.aaf(this.ows());
    }

    @Override
    public void lzw() {
        super.lzw();
        this.bagg.aaa(this.ovl());
    }

    @Override
    public void owu() {
        assert (this.Initialized);
        super.owu();
        this.bagg.bev(!this.ovs());
    }

    @Override
    public void aei(List list) {
    }

    @Override
    public void aaa(boolean bl, kau kau2) {
        assert (this.Initialized);
        kau2.aaa(bl, this);
    }

    protected void poj() {
        assert (this.Initialized);
        this.bagg.abe(this.pog());
    }

    private void pok() {
        SFColorRGBA sFColorRGBA = this.pol();
        if (sFColorRGBA.equals(this.bagj)) {
            return;
        }
        this.bagj = sFColorRGBA;
        if (this.Initialized) {
            this.poj();
        }
    }

    private final SFColorRGBA pol() {
        SFColorRGBA sFColorRGBA = this.bagi;
        if (this.bagh != null) {
            for (kau kau2 : this.bagh) {
                SFColorRGBA sFColorRGBA2 = kau2.our();
                sFColorRGBA = sFColorRGBA.newShiftedBy(sFColorRGBA2);
            }
        }
        sFColorRGBA = sFColorRGBA.newShiftedBy(this.axfv.axkm.axmp);
        return sFColorRGBA;
    }

    private void pom() {
        this.bagg.abh(this.abj(SFPoint.ZERO));
        this.bagg.aaa(this.ovl());
        this.bagg.aaf(this.ows());
        this.bagg.bev(!this.ovs());
        this.bagg.abe(this.bagj);
        this.bagg.initialize();
    }

    private void pon() {
        this.bagg.abg();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

