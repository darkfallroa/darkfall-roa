// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.controls;

import java.util.LinkedList;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class SFControlButton
extends koc {
    private final SFControlButton$Mode bbir;
    private final nfo bbis = new nfo();
    private final kdu bbit;
    private final ndk bbiu = new lcm(this);
    private final ndk bbiv = new lcn(this);
    public boolean cxcs = true;
    private final ndn bbiw = new lco(this);
    public boolean Initialized;
    public final lcp bbix;
    private boolean bbiy;
    private boolean bbiz;
    public int bbja;

    public final void cat(boolean bl) {
        this.cxcs = bl;
    }

    public SFControlButton(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lcp lcp2) {
        this(kbr2, string, sFPoint, sFSize, sFControlButton$Mode, lcp2, null);
    }

    public SFControlButton(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lcp lcp2, kdu kdu2) {
        super(kbr2, string, sFPoint, sFSize, lcp2.bbjh);
        this.bbir = sFControlButton$Mode;
        this.bbix = lcp2;
        this.bbit = kdu2;
    }

    public final ndi pti() {
        return this.bbis;
    }

    public final SFControlButton$Mode ptj() {
        assert (this.Initialized);
        return this.bbir;
    }

    public final boolean ptk() {
        assert (this.Initialized);
        assert (this.bbir == SFControlButton$Mode.Toggle) : this.bbir;
        return this.bbiy;
    }

    public final boolean bgn(boolean bl) {
        assert (this.bbir == SFControlButton$Mode.Toggle);
        if (bl == this.bbiy) {
            return false;
        }
        this.bbiy = bl;
        if (this.Initialized) {
            this.pjv();
        }
        return true;
    }

    public final boolean ptl() {
        assert (this.Initialized);
        return this.bbiz;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.bbja > 0) {
            this.bgo(false);
            this.bbja = 0;
        }
        if (this.bbiz) {
            this.ptq();
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        if (!this.pjr()) {
            return this.axfv.axkp;
        }
        return super.mpq();
    }

    @Override
    public void mgl() {
        if (this.bbir == SFControlButton$Mode.Click && this.bbiz) {
            this.ptq();
        }
        super.mgl();
    }

    @Override
    public void pjw() {
        super.pjw();
        this.pto();
    }

    @Override
    public void pjy() {
        this.pto();
        super.pjy();
    }

    @Override
    public SFColorRGBA mph() {
        if (!this.pjr() && this.bbiz) {
            return this.bbix.bbji;
        }
        return super.mph();
    }

    @Override
    public void lzu() {
        super.lzu();
        if (this.bbit != null) {
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            linkedList.add(this.bbit);
            this.axfv.aaa(null, linkedList);
        }
    }

    public void ptm() {
        this.pka();
        if (this.bbir == SFControlButton$Mode.Keyboard) {
            this.axfv.axlm.aab(this.bbiz, this.bbiu);
        }
        if (this.bbiz) {
            this.axfv.aaa(this.bbix.bbjk);
        } else if (!this.ovz()) {
            this.axfv.aaa(this.bbix.bbjl);
        } else {
            this.axfv.aaa(this.bbix.bbjm);
        }
        switch (this.bbir.ordinal()) {
            case 0: {
                if (this.bbiz || !this.pjs()) break;
                this.ptp();
                break;
            }
            case 1: {
                if (!this.bbiz) break;
                this.ptp();
                break;
            }
            case 2: {
                if (!this.bbiz) break;
                this.ptp();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public void lys() {
        this.bbis.say();
    }

    protected final boolean ptn() {
        if (this.bbiz) {
            return true;
        }
        return this.bbir == SFControlButton$Mode.Toggle && this.bbiy;
    }

    private final void pto() {
        boolean bl;
        boolean bl2 = bl = this.pjt() && this.pjs();
        if (bl != this.bbiz) {
            this.bbiz = bl;
            this.ptm();
        }
    }

    private final void ptp() {
        if (this.bbja > 0) {
            return;
        }
        this.bbja = 3;
        this.bgo(true);
    }

    protected final void ptq() {
        assert (this.Initialized);
        assert (this.bbiz || this.bbiy);
        this.pke();
    }

    public final void bgo(boolean bl) {
        this.axfv.axkj.rym().aaa(bl, this.bbiv);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
        this.aaa(bl, this.bbiw, 32, SFKeyModifier.SetOfNone);
    }
}

