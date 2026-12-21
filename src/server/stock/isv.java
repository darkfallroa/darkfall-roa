// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class isv
extends cvv {
    private final kxi fcd;
    protected final ins jfK;

    public isv(kxi kxi2, SFPoint sFPoint, SFSize sFSize) {
        super(kxi2.ffv.aK, null, sFPoint, sFSize, kxi2.ffv.aK.kEq.Tq, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Never);
        this.fcd = kxi2;
        this.jfK = new ins(this.fcd.ffv.aK, (String)null, SFPoint.ZERO, kxi2.ffv.aK.kEq.knJ, 2048);
        this.akR().bPe().a(this.jfK);
    }

    public String Dq() {
        return this.jfK.Uy().Dq();
    }

    public void om(String string) {
        this.jfK.Uy().iJ(string);
    }

    public void setCaretPosition(int n2) {
        this.jfK.Uy().setCaretPosition(n2);
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        if (super.a(n2, bl2, set)) {
            return true;
        }
        return this.jfK.b(n2, bl2, set);
    }

    @Override
    protected boolean bL(int n2) {
        if (super.bL(n2)) {
            return true;
        }
        return this.jfK.rl(n2);
    }

    @Override
    protected boolean ar(int n2) {
        this.fcd.Iv(n2);
        return true;
    }
}

