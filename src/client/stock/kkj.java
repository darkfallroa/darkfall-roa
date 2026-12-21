// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kkj
extends kkd {
    private final kvo ayvt;
    private boolean Initialized;

    public kkj(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2) {
        super(kbr2, string, sFPoint, sFSize, false);
        assert (lbb2 != null);
        this.ayvt = new kvo(kbr2, null, SFPoint.ZERO, sFSize, lbb2.bbdt);
        this.aal(this.ayvt);
        this.ayvt.abw(lbb2.bbdu);
    }

    public final kvo yqa() {
        return this.ayvt;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bat(true);
        this.mrg();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.mrg();
    }

    @Override
    protected SFComponent aac(SFPoint sFPoint, Class clazz) {
        SFComponent sFComponent = super.aac(sFPoint, clazz);
        if (sFComponent == this.ayvt && clazz.isAssignableFrom(laz.class)) {
            sFComponent = this.phu();
        }
        return sFComponent;
    }

    @Override
    protected int aak(SFDimension sFDimension) {
        int n = super.aak(sFDimension);
        return n + this.phu().aaq(sFDimension, this.aaf(sFDimension));
    }

    private void mrg() {
        this.ayvt.aak(this.ovl());
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

