// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kys
extends kay {
    private final SFComponentText baui;
    private final kvo bauj;
    private boolean Initialized;

    public kys(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kyt kyt2, SFPoint sFPoint2, String string2) {
        super(kbr2, string, sFPoint, sFSize);
        assert (kyt2 != null);
        assert (sFPoint2 != null);
        assert (string2 != null);
        this.bauj = new kvo(kbr2, null, sFPoint2, sFSize, kyt2.baum);
        this.aal(this.bauj);
        this.baui = new SFComponentText(kbr2, null, SFPoint.ZERO, sFSize, kyt2.baul, string2);
        this.aal(this.baui);
    }

    public final String prd() {
        assert (this.Initialized);
        return this.baui.pqo();
    }

    public final void bdz(String string) {
        assert (this.Initialized);
        this.baui.bdx(string);
    }

    public final void aad(kwy kwy2) {
        assert (this.Initialized);
        this.baui.aab(kwy2);
    }

    public final SFColorRGBA pre() {
        return this.baui.pof();
    }

    public final void aby(SFColorRGBA sFColorRGBA) {
        this.baui.abw(sFColorRGBA);
        this.bauj.abw(sFColorRGBA);
    }

    public final nkh prf() {
        assert (this.Initialized);
        return this.bauj.pph();
    }

    public final void aai(nkh nkh2) {
        assert (this.Initialized);
        this.bauj.aag(nkh2);
    }

    public final SFPoint prg() {
        assert (this.Initialized);
        return this.bauj.ovm();
    }

    public final void ach(SFPoint sFPoint) {
        assert (this.Initialized);
        assert (sFPoint.X >= 0);
        assert (sFPoint.Y >= 0);
        SFRectangle sFRectangle = new SFRectangle(this.ovw());
        sFRectangle.X -= sFPoint.X;
        sFRectangle.W += sFPoint.X;
        sFRectangle.Y -= sFPoint.Y;
        sFRectangle.H += sFPoint.Y;
        this.bauj.aai(sFRectangle);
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
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        SFSize sFSize = this.ovl();
        this.bauj.aak(sFSize);
        this.baui.aak(sFSize);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

