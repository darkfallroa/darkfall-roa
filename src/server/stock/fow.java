// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fow
extends alc {
    private final dck gkK;
    private final dck gkL;
    private boolean Initialized;

    public fow(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, aht aht2, String string2) {
        super(hnf2, string, sFPoint, sFSize);
        this.gkL = new dck(this.fvt, null, SFPoint.ZERO.newTranslated(aht2.axP), sFSize, fow.a(aht2, true), string2);
        this.c(this.gkL);
        this.gkK = new dck(this.fvt, null, SFPoint.ZERO, sFSize, fow.a(aht2, false), string2);
        this.c(this.gkK);
    }

    public final String getText() {
        return this.gkK.getText();
    }

    public final boolean D(String string) {
        assert (string != null);
        if (!this.gkK.D(string)) {
            return false;
        }
        this.gkL.D(string);
        return true;
    }

    public final evp aSj() {
        return this.gkK.aou();
    }

    public final void a(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        this.gkK.b(sFColorRGBA);
        this.gkL.b(sFColorRGBA2);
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
        this.gkL.e(sFSize);
        this.gkK.e(sFSize);
    }

    @Override
    public String toString() {
        return null;
    }

    private static evp a(aht aht2, boolean bl2) {
        SFColorRGBA sFColorRGBA = bl2 ? aht2.axL : aht2.axK;
        return new hbq(aht2.axJ, sFColorRGBA, aht2.axM, aht2.axN, aht2.axO);
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

