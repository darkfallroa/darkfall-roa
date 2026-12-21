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

public class koc
extends kay {
    private List cwwy;
    private final kau azjh = new kau(null);
    private final kod azji;
    private boolean Initialized;
    private boolean azjj;
    private boolean azjk;
    private boolean azjl;
    private boolean azjm;
    private SFColorRGBA cwwz;

    public final void aaa(kdu ... kduArray) {
        if (kduArray == null || kduArray.length == 0) {
            this.cwwy = null;
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        for (kdu kdu2 : kduArray) {
            if (kdu2 == null) continue;
            linkedList.add(kdu2);
        }
        this.cwwy = linkedList.isEmpty() ? null : linkedList;
    }

    @Override
    public void lzu() {
        super.lzu();
        if (this.cwwy == null) {
            return;
        }
        this.axfv.aaa(null, this.cwwy);
    }

    public koc(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kod kod2) {
        super(kbr2, string, sFPoint, sFSize);
        assert (kod2 != null);
        this.azji = kod2;
    }

    public final boolean pjr() {
        return this.azjm;
    }

    public boolean bga(boolean bl) {
        if (bl == this.azjm) {
            return false;
        }
        this.azjm = bl;
        if (this.Initialized) {
            this.pju();
        }
        return true;
    }

    public final boolean pjs() {
        assert (this.Initialized);
        return this.azjj;
    }

    public final boolean pjt() {
        assert (this.Initialized);
        this.pkd();
        return this.azjk;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        if (this.azjk) {
            return;
        }
        if (this.azjm) {
            this.pjz();
            return;
        }
        this.oxc();
        this.pkc();
        this.pkd();
        super.lyq();
    }

    @Override
    public void lxz() {
        assert (this.Initialized);
        if (this.oxe()) {
            this.oxd();
        }
        this.pkc();
        this.pkd();
        super.lxz();
    }

    @Override
    public void mgl() {
        assert (this.Initialized);
        super.mgl();
        this.pkc();
        this.pkd();
    }

    @Override
    public void mug() {
        assert (this.Initialized);
        super.mug();
        this.pkb();
    }

    @Override
    public void lxy() {
        assert (this.Initialized);
        super.lxy();
        this.pkb();
    }

    @Override
    public void muh() {
        assert (this.Initialized);
        super.muh();
        this.pkb();
    }

    @Override
    protected void aaa(boolean bl, SFComponent sFComponent, int n) {
        super.aaa(bl, sFComponent, n);
        if (sFComponent instanceof kuo) {
            this.azjh.aaa(bl, (kuo)sFComponent);
        }
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        this.pkc();
    }

    protected void pju() {
        this.pka();
    }

    protected void pjv() {
        this.pka();
    }

    public void pjw() {
    }

    protected void pjx() {
        this.pka();
    }

    public void pjy() {
        this.pkc();
    }

    protected void pjz() {
        this.axfv.aaa(this.azji.azjq);
    }

    protected void pka() {
        SFColorRGBA sFColorRGBA = this.mph();
        if (this.cwwz != null && sFColorRGBA != null) {
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r * this.cwwz.r, sFColorRGBA.g * this.cwwz.g, sFColorRGBA.b * this.cwwz.b, sFColorRGBA.a * this.cwwz.a);
        }
        this.azjh.abn(sFColorRGBA);
    }

    public final void ado(SFColorRGBA sFColorRGBA) {
        this.cwwz = sFColorRGBA;
        this.pka();
    }

    public SFColorRGBA mph() {
        if (this.azjm) {
            return this.azji.azjo;
        }
        if (this.azjl) {
            return this.azji.azjp;
        }
        return SFColorRGBA.COLORSHIFT_NEUTRAL;
    }

    private final void pkb() {
        boolean bl = this.own();
        if (bl != this.azjj) {
            this.azjj = bl;
            this.pjy();
        }
    }

    private final void pkc() {
        boolean bl = this.owm();
        if (bl != this.azjl) {
            this.azjl = bl;
            this.pjx();
        }
    }

    private final void pkd() {
        boolean bl;
        boolean bl2 = bl = this.axfv.pad() && this.oxe();
        if (bl != this.azjk) {
            this.azjk = bl;
            this.pjw();
        }
    }

    protected final void pke() {
        boolean bl = this.azjj;
        this.azjj = false;
        this.pkd();
        this.azjj = bl;
        this.pkd();
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

