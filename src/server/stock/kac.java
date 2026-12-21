// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kac
extends alc {
    private final dck gkK;
    private final att cIJ;
    private boolean Initialized;

    public kac(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, iwf iwf2, SFPoint sFPoint2, String string2) {
        super(hnf2, string, sFPoint, sFSize);
        assert (iwf2 != null);
        assert (sFPoint2 != null);
        assert (string2 != null);
        this.cIJ = new att(hnf2, (String)null, sFPoint2, sFSize, iwf2.jbc);
        this.c(this.cIJ);
        this.gkK = new dck(hnf2, null, SFPoint.ZERO, sFSize, iwf2.eqb, string2);
        this.c(this.gkK);
    }

    public final String getText() {
        assert (this.Initialized);
        return this.gkK.getText();
    }

    public final void setText(String string) {
        assert (this.Initialized);
        this.gkK.D(string);
    }

    public final void b(evp evp2) {
        assert (this.Initialized);
        this.gkK.a(evp2);
    }

    public final SFColorRGBA F() {
        return this.gkK.F();
    }

    public final void b(SFColorRGBA sFColorRGBA) {
        this.gkK.b(sFColorRGBA);
        this.cIJ.b(sFColorRGBA);
    }

    public final lzk bWi() {
        assert (this.Initialized);
        return this.cIJ.kS();
    }

    public final void e(lzk lzk2) {
        assert (this.Initialized);
        this.cIJ.b(lzk2);
    }

    public final SFPoint bWj() {
        assert (this.Initialized);
        return this.cIJ.aFX();
    }

    public final void K(SFPoint sFPoint) {
        assert (this.Initialized);
        assert (sFPoint.X >= 0);
        assert (sFPoint.Y >= 0);
        SFRectangle sFRectangle = new SFRectangle(this.Se());
        sFRectangle.X -= sFPoint.X;
        sFRectangle.W += sFPoint.X;
        sFRectangle.Y -= sFPoint.Y;
        sFRectangle.H += sFPoint.Y;
        this.cIJ.j(sFRectangle);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        SFSize sFSize = this.getSize();
        this.cIJ.e(sFSize);
        this.gkK.e(sFSize);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

