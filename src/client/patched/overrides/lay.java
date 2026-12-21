// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class lay
extends kay {
    private final kau bbdh = new kau(null);
    private boolean Initialized;
    private SFColorRGBA bagi = SFColorRGBA.COLORSHIFT_NEUTRAL;

    public lay(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(kbr2, string, sFPoint, sFSize);
    }

    public SFRectangle xye() {
        return new SFRectangle(0, 0, this.ovt(), this.ovu());
    }

    public final SFRectangle yqu() {
        SFRectangle sFRectangle = this.xye();
        sFRectangle.X += this.ovn();
        sFRectangle.Y += this.ovo();
        return sFRectangle;
    }

    public final boolean yqv() {
        SFRectangle sFRectangle = this.xye();
        return sFRectangle.X == 0 && sFRectangle.Y == 0 && sFRectangle.W == this.ovt() && sFRectangle.H == this.ovu();
    }

    public final SFColorRGBA psd() {
        return this.bagi;
    }

    public final boolean aca(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.bagi)) {
            return false;
        }
        this.bagi = sFColorRGBA;
        this.psg();
        return true;
    }

    public final SFColorRGBA pse() {
        return this.bbdh.our();
    }

    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        assert (this.ovj() instanceof kom);
        this.bal(true);
        this.psg();
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    public void lyq() {
        assert (this.Initialized);
        if (this.lzx()) {
            this.owt();
        }
        super.lyq();
    }

    protected void aaa(boolean bl, SFComponent sFComponent, int n) {
        assert (this.Initialized);
        assert (this.ovj() != this);
        super.aaa(bl, sFComponent, n);
        if (sFComponent instanceof kuo) {
            this.bbdh.aaa(bl, (kuo)sFComponent);
        }
    }

    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        if (!this.Initialized) {
            return;
        }
        if (this.owp()) {
            this.ovx();
        }
        this.psg();
    }

    protected boolean lzx() {
        if (this.owp()) {
            return false;
        }
        return !this.axfv.paf();
    }

    protected SFColorRGBA mph() {
        return this.bagi;
    }

    protected void psf() {
    }

    protected final void psg() {
        assert (this.Initialized);
        SFColorRGBA sFColorRGBA = this.mph();
        if (!this.bbdh.abn(sFColorRGBA)) {
            return;
        }
        this.psf();
    }

    protected final koo psh() {
        return (koo)this.owr();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc((boolean)bl));
    }

    public final kau localChatColors() {
        return this.bbdh;
    }
}

