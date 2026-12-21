// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kqx
extends kqw {
    public static final int azry = 0;
    public static final int azrz = 1;
    public static final int azsa = 2;
    public static final int azsb = 3;
    public static final int azsc = 4;
    public static final int azsd = 5;
    private final kqy[] azse = new kqy[5];
    private boolean Initialized;

    public final SFComponent dge(int n) {
        assert (this.Initialized);
        if (this.azse[n] == null) {
            return null;
        }
        return this.azse[n].azsg;
    }

    public final void aac(boolean bl, SFComponent sFComponent, int n) {
        assert (this.Initialized);
        assert (this.aap(sFComponent));
        if (bl) {
            assert (this.abd(sFComponent) == -1);
            assert (this.azse[n] == null);
            this.azse[n] = new kqy(this, sFComponent);
        } else {
            assert (this.abd(sFComponent) == n);
            this.azse[n].plr();
            assert (this.azse[n] == null);
        }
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
    protected void plq() {
        int n;
        int n2;
        SFSize sFSize;
        int n3 = this.ovt();
        int n4 = this.ovu();
        SFPoint sFPoint = new SFPoint(0, 0);
        if (this.azse[0] != null) {
            sFSize = this.azse[0].azsg.owl();
            n2 = sFSize.W;
            n = sFSize.H;
            if (n > n4) {
                n = n4;
            }
            sFPoint = new SFPoint(sFPoint.X, n);
            n4 -= n;
            n2 = n3;
            this.azse[0].azsg.ahm(n2, n);
            this.azse[0].azsg.abk(SFPoint.ZERO);
        }
        if (this.azse[4] != null) {
            sFSize = this.azse[4].azsg.owl();
            n2 = sFSize.W;
            n = sFSize.H;
            if (n > n4) {
                n = n4;
            }
            n2 = n3;
            this.azse[4].azsg.aak(new SFSize(n2, n));
            this.azse[4].azsg.ahl(0, sFPoint.Y + (n4 -= n));
        }
        if (this.azse[3] != null) {
            sFSize = this.azse[3].azsg.owl();
            n2 = sFSize.W;
            n = sFSize.H;
            if (n2 > n3) {
                n2 = n3;
            }
            sFPoint = new SFPoint(n2, sFPoint.Y);
            n3 -= n2;
            n = n4;
            this.azse[3].azsg.ahm(n2, n);
            this.azse[3].azsg.ahl(0, sFPoint.Y);
        }
        if (this.azse[1] != null) {
            sFSize = this.azse[1].azsg.owl();
            n2 = sFSize.W;
            n = sFSize.H;
            if (n2 > n3) {
                n2 = n3;
            }
            n3 -= n2;
            n = n4;
            this.azse[1].azsg.ahm(n2, n);
            this.azse[1].azsg.ahl(sFPoint.Y + n4, sFPoint.Y);
        }
        if (this.azse[2] != null) {
            this.azse[2].azsg.ahm(n3, n4);
            this.azse[2].azsg.ahl(sFPoint.X, sFPoint.Y);
        }
    }

    protected kqx(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(kbr2, string, sFPoint, sFSize);
    }

    protected final void abc(SFComponent sFComponent) {
        int n = this.abd(sFComponent);
        assert (n != -1);
        this.azse[n] = null;
    }

    private int abd(SFComponent sFComponent) {
        for (int i = 0; i < this.azse.length; ++i) {
            if (this.azse[i] == null || this.azse[i].azsg != sFComponent) continue;
            return i;
        }
        return -1;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

