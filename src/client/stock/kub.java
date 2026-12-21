// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kub
extends kay {
    private final kcc baeg;
    private boolean Initialized;

    public kub(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFSize sFSize2, SFPoint sFPoint2) {
        super(kbr2, string, sFPoint, sFSize);
        this.baeg = new kcc(sFSize2, sFPoint2);
    }

    public final int pnc() {
        return this.baeg.getRowCount();
    }

    public final int pnd() {
        return this.baeg.aag(SFDimension.HORIZONTAL);
    }

    public final int aan(SFDimension sFDimension) {
        return this.baeg.aag(sFDimension);
    }

    public final SFComponent aij(int n, int n2) {
        assert (this.Initialized);
        return this.baeg.ahp(n, n2);
    }

    public final void aac(int n, int n2, SFComponent sFComponent) {
        assert (n >= 0 && n < this.pnc()) : n;
        assert (n2 >= 0 && n2 < this.pnd()) : n2;
        assert (this.baeg.ahp(n, n2) == null);
        if (sFComponent != null) {
            this.aal(sFComponent);
        }
        this.baeg.aaa(n, n2, sFComponent);
    }

    public final SFComponent aad(int n, int n2, SFComponent sFComponent) {
        assert (this.Initialized);
        assert (n >= 0 && n < this.pnc()) : n;
        assert (n2 >= 0 && n2 < this.pnd()) : n2;
        if (sFComponent != null) {
            this.aal(sFComponent);
        }
        this.baeg.aab(n, n2, sFComponent);
        if (sFComponent != null) {
            this.pne();
        }
        return sFComponent;
    }

    public final int aao(SFDimension sFDimension, int n) {
        assert (this.Initialized);
        return this.baeg.aag(sFDimension, n);
    }

    public final boolean aac(SFDimension sFDimension, int n, int n2) {
        if (!this.baeg.aaa(sFDimension, n, n2)) {
            return false;
        }
        if (this.Initialized) {
            this.pne();
        }
        return true;
    }

    public final SFSize aik(int n, int n2) {
        return this.baeg.ahq(n, n2);
    }

    public final SFPoint ail(int n, int n2) {
        return this.baeg.ahr(n, n2);
    }

    public final void pne() {
        int n = 3;
        if (!this.baeg.aaa(this.ovl(), n)) {
            // empty if block
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.pne();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.pne();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

