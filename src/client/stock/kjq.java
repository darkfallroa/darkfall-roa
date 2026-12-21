// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjq
extends key {
    private final SFGuiDarkfall ayub;

    public kjq(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize, new kez(sFGuiDarkfall.awtk.awmb, SFColorRGBA.COLORSHIFT_NEUTRAL));
        this.ayub = sFGuiDarkfall;
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, "debugname", SFPoint.ZERO, new SFSize(100, 40), sFGuiDarkfall.awvu, "Hello World");
        this.aal(sFComponentText);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public boolean cww(int n) {
        return super.cww(n);
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        return super.aad(sFSize);
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void mps() {
        super.mps();
    }

    private void bal(boolean bl) {
    }
}

