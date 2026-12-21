// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bua
extends gtt {
    private final dck cQT;
    private final duq cQU;
    private boolean Initialized;

    public bua(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, duq duq2, String string2) {
        super(hnf2, string, sFPoint, sFSize, sFControlButton$Mode, duq2.eGj);
        assert (string2 != null);
        this.cQU = duq2;
        this.cQT = new dck(hnf2, null, SFPoint.ZERO, SFSize.llm, duq2.eqb, string2);
        this.c(this.cQT);
    }

    public void setText(String string) {
        this.cQT.D(string);
    }

    public String getText() {
        return this.cQT.getText();
    }

    public void b(evp evp2) {
        this.cQT.a(evp2);
    }

    public void s(SFColorRGBA sFColorRGBA) {
        this.cQT.b(sFColorRGBA);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.oZ();
        this.aKK();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void eJ() {
        assert (this.Initialized);
        super.eJ();
        this.oZ();
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.oZ();
    }

    private void oZ() {
        int n2 = this.cQU.eGk;
        int n3 = this.cQU.eGl;
        if (this.eE()) {
            n2 += this.cQU.eGo.W;
            n3 += this.cQU.eGo.H;
        }
        this.cQT.f(n2, n3, Math.max(0, this.getWidth() - (this.cQU.eGk + this.cQU.eGm)), Math.max(0, this.getHeight() - (this.cQU.eGl + this.cQU.eGn)));
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

