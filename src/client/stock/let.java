// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class let
extends lev {
    protected final kxb bbrg;
    private final leu bbrh;
    private boolean Initialized;

    public let(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, leu leu2, int n) {
        super(kbr2, string, sFPoint, sFSize, leu2.bbrj, IViewport$ScrollbarUsage.Never, leu2.bbrk.bato instanceof kwz ? IViewport$ScrollbarUsage.IfNeeded : IViewport$ScrollbarUsage.Never);
        this.bbrh = leu2;
        this.bbrg = new kxb(kbr2, null, SFPoint.ZERO, this.getClientRect().getSize(), this.bbrh.bbrk, n);
        this.pvk().ouf().aaa(this.bbrg);
    }

    public final kah pvj() {
        return this.bbrg.barz;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void pju() {
        super.pju();
    }

    @Override
    public boolean cww(int n) {
        assert (this.Initialized);
        if (super.cww(n)) {
            return true;
        }
        return this.bbrg.ddz(n);
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        return this.bbrg.aab(n, bl, set2);
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (super.cwx(n)) {
            return true;
        }
        return this.bbrg.ddy(n);
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        if (this.owp()) {
            this.bbrg.owt();
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

