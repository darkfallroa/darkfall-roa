// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ldj
extends lev {
    private final kqa bbme;
    private final ldk bbmf;
    private boolean Initialized;

    public ldj(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ldk ldk2, List list) {
        super(kbr2, string, sFPoint, sFSize, ldk2.bbmh, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.bbmf = ldk2;
        this.bbme = new kqa(kbr2, null, SFPoint.ZERO, sFSize, this.bbmf.bbmi, list);
        this.pvk().ouf().aaa(this.bbme);
    }

    public final jzx puo() {
        return this.bbme.plj();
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
        return this.bbme.ddz(n);
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        return this.bbme.aab(n, bl, set2);
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (super.cwx(n)) {
            return true;
        }
        return this.bbme.ddy(n);
    }

    @Override
    public void lzw() {
        this.bbme.aak(new SFSize(this.ovt(), this.bbme.ovu()));
        super.lzw();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

