// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hwx
extends hus {
    private final SFComponentText aoxv;
    private final SFControlButton aoxw;
    private boolean Initialized;
    private final ndn aoxx = new hwy(this);
    private final ndk aoxy = new hwz(this);

    public hwx(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anoz, new kea[0]);
        this.aoxv = new SFComponentText(this.axfv, "TextField", SFPoint.ZERO, new SFSize(100, 16), this.lyt().awwd, "Test");
        this.aal(this.aoxv);
        this.aoxw = new lff(this.axfv, "Button", SFPoint.ZERO, new SFSize(100, 32), SFControlButton$Mode.Click, this.lyt().awyw);
        this.aal(this.aoxw);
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

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        if (this.mqm()) {
            return this.axfv.axla;
        }
        return super.mpq();
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        if (this.mqm()) {
            this.lyt().anuw.aaa(this, this.axfv.ozi());
        }
        super.lyq();
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    private boolean mqm() {
        assert (this.Initialized);
        return this.aab(this.ovk(), SFControlButton.class) == null;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.aoxx, 27, SFKeyModifier.SetOfNone);
        this.aoxw.pti().aaa(bl, this.aoxy);
    }
}

