// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iaq
extends kpb {
    public final iup apjn;
    private final ndn apjo;
    private final SFControlButton apjp;
    private boolean Initialized;

    public iaq(SFGuiDarkfall sFGuiDarkfall, String string, nlg nlg2, ndk ndk2) {
        this(sFGuiDarkfall, string, SFPoint.ZERO, sFGuiDarkfall.annr.aneu, sFGuiDarkfall.axat, nlg2, ndk2);
    }

    private iaq(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2, nlg nlg2, ndk ndk2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kpe2);
        this.pla();
        this.apjo = new iar(ndk2);
        int n = sFGuiDarkfall.annr.anev.X;
        int n2 = sFGuiDarkfall.annr.anev.Y;
        this.apjn = new iup(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(sFSize.W - sFGuiDarkfall.annr.anev.X * 2, sFGuiDarkfall.annr.amwx.H), this.mup().anon, 0.0, 0.0, 0.0, nlg2);
        this.aal(this.apjn);
        n2 += this.apjn.ovu();
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.apjp = new lfp(this.axfv, null, new SFPoint((this.ovt() - sFGuiDarkfall.annr.anex.W) / 2, n2 += 10), sFGuiDarkfall.annr.anex, SFControlButton$Mode.Click, this.mup().awyx, nfb.bqlh.fjh());
        this.apjp.pti().aaa(true, ndk2);
        this.aal(this.apjp);
        n2 += this.apjp.ovu();
        this.ddx(n2 += sFGuiDarkfall.annr.anev.Y);
    }

    public final void aai(double d, double d2) {
        this.apjn.aab(d, d, d2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected final SFGuiDarkfall mup() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.apjo, 27, SFKeyModifier.SetOfNone);
    }
}

