// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFScrollMode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kkd
extends kay
implements jzs {
    private final boolean ayuz;
    private final List ayva = Collections.unmodifiableList(Arrays.asList(new kki(this, SFDimension.VERTICAL, SFScrollMode.END, SFDirection1D.BACKWARD), new kki(this, SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), new kki(this, SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), new kki(this, SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), new kki(this, SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.FORWARD), new kki(this, SFDimension.VERTICAL, SFScrollMode.END, SFDirection1D.FORWARD), new kki(this, SFDimension.HORIZONTAL, SFScrollMode.END, SFDirection1D.BACKWARD), new kki(this, SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), new kki(this, SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), new kki(this, SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), new kki(this, SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.FORWARD), new kki(this, SFDimension.HORIZONTAL, SFScrollMode.END, SFDirection1D.FORWARD)));
    private final kca ayvb = new kca();
    private final ndk ayvc = new kke(this);
    private final ndk ayvd = new kkf(this);
    private final ndk ayve = new kkg(this);
    boolean Initialized;
    laz ayvf;

    public kkd(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, boolean bl) {
        super(kbr2, string, sFPoint, sFSize);
        this.ayuz = bl;
    }

    public final laz phu() {
        return this.ayvf;
    }

    @Override
    public final void aaa(laz laz2) {
        assert (!this.Initialized);
        assert (this.ayvf == null);
        assert (laz2 != null);
        this.ayvf = laz2;
        this.aal(this.ayvf);
        this.aar(this.ayvf);
    }

    public final int aah(SFDimension sFDimension) {
        assert (this.Initialized);
        if (this.ayvf == null) {
            return 0;
        }
        int n = this.ayvf.aae(sFDimension);
        return -n;
    }

    public final SFPoint phv() {
        assert (this.Initialized);
        return new SFPoint(this.aah(SFDimension.HORIZONTAL), this.aah(SFDimension.VERTICAL));
    }

    public final int aai(SFDimension sFDimension) {
        assert (this.Initialized);
        if (this.ayvf == null) {
            return 0;
        }
        int n = this.ayvf.ovq().getCoordinate(sFDimension);
        return -n;
    }

    public final SFPoint phw() {
        assert (this.Initialized);
        if (this.ayvf == null) {
            return SFPoint.ZERO;
        }
        return this.ayvf.ovq();
    }

    public final void aaa(SFPoint sFPoint, SFPoint sFPoint2) {
        int n = sFPoint.X - sFPoint2.X;
        int n2 = sFPoint.Y - sFPoint2.Y;
        this.aia(n, n2);
    }

    public final void abu(SFPoint sFPoint) {
        this.aia(sFPoint.X, sFPoint.Y);
    }

    public final void aia(int n, int n2) {
        int n3 = this.aak(SFDimension.HORIZONTAL, n);
        int n4 = this.aak(SFDimension.VERTICAL, n2);
        this.ayvf.ahl(-n3, -n4);
    }

    public final void aah(SFDimension sFDimension, int n) {
        int n2 = this.aak(sFDimension, n);
        int n3 = this.ayvf.ovq().getCoordinate(sFDimension.other());
        SFPoint sFPoint = new SFPoint(sFDimension, -n2, n3);
        this.ayvf.abk(sFPoint);
    }

    public final void aaa(SFDimension sFDimension, int n, boolean bl) {
        assert (this.Initialized);
        n = this.aak(sFDimension, n);
        if (bl) {
            this.ayvf.aaa(sFDimension, -n, (float)this.axfv.ozj());
        } else {
            int n2 = this.ovq().getCoordinate(sFDimension.other());
            SFPoint sFPoint = new SFPoint(sFDimension, -n, n2);
            this.ayvf.abk(sFPoint);
        }
    }

    public final int aaj(SFDimension sFDimension) {
        if (this.ayvf == null) {
            return 0;
        }
        int n = this.ayvf.aaf(sFDimension);
        assert (n >= 0);
        return n;
    }

    public final SFSize phx() {
        assert (this.Initialized);
        return new SFSize(this.aaj(SFDimension.HORIZONTAL), this.aaj(SFDimension.VERTICAL));
    }

    @Override
    public final void aaa(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, int n) {
        assert (this.Initialized);
        assert (sFDirection1D != SFDirection1D.NONE);
        int n2 = this.aai(sFDimension);
        for (int i = 0; i < n; ++i) {
            n2 = this.aab(sFDimension, sFScrollMode, sFDirection1D, n2);
        }
        this.aah(sFDimension, n2);
    }

    @Override
    public final SFSize otl() {
        assert (this.Initialized);
        return this.ovl();
    }

    @Override
    public final ndi otk() {
        return this.ouz();
    }

    public final void aaj(SFRectangle sFRectangle) {
        assert (this.Initialized);
        for (SFDimension sFDimension : SFDimension.values()) {
            int n = sFRectangle.getCoordinate(sFDimension);
            int n2 = sFRectangle.getExtent(sFDimension);
            int n3 = this.aai(sFDimension);
            n3 = this.aab(sFDimension, n3, n + n2);
            n3 = this.aab(sFDimension, n3, n);
            this.aah(sFDimension, n3);
        }
    }

    public final int aab(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, int n) {
        assert (this.Initialized);
        assert (sFDirection1D != SFDirection1D.NONE);
        block0 : switch (sFScrollMode) {
            case LINE: {
                n = this.ayvf.aab(sFDimension, sFDirection1D, n);
                break;
            }
            case PAGE: {
                int n2;
                int n3 = n;
                int n4 = this.aaf(sFDimension);
                while ((n2 = this.ayvf.aab(sFDimension, sFDirection1D, n)) != n) {
                    n = n2;
                    int n5 = Math.abs(n - n3);
                    if (n5 < n4) continue;
                    n = this.ayvf.aab(sFDimension, sFDirection1D.opposite(), n);
                    if (n5 <= n4) break block0;
                    n = this.ayvf.aab(sFDimension, sFDirection1D.opposite(), n);
                    break block0;
                }
                break;
            }
            case END: {
                n = sFDirection1D == SFDirection1D.BACKWARD ? this.aau(sFDimension) : this.aak(sFDimension);
                break;
            }
            default: {
                assert (false) : sFScrollMode;
                break;
            }
        }
        return n;
    }

    public final int aai(SFDimension sFDimension, int n) {
        int n2 = this.ayvf.aae(sFDimension);
        int n3 = n + n2;
        return n3;
    }

    public final SFPoint abv(SFPoint sFPoint) {
        return new SFPoint(this.aai(SFDimension.HORIZONTAL, sFPoint.X), this.aai(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final int aaj(SFDimension sFDimension, int n) {
        int n2 = this.ayvf.aae(sFDimension);
        int n3 = -n2 + n;
        return n3;
    }

    public final SFPoint abw(SFPoint sFPoint) {
        return new SFPoint(this.aaj(SFDimension.HORIZONTAL, sFPoint.X), this.aaj(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final void phy() {
        this.aak(this.ayvf.ovl());
    }

    public final ndk aaa(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D) {
        return this.aab(sFDimension, sFScrollMode, sFDirection1D);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        assert (this.ayvf != null);
        super.cnd();
        this.Initialized = true;
        this.bat(true);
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
        this.pia();
        this.ayvf.aap(this.ovl());
    }

    @Override
    public boolean cww(int n) {
        assert (this.Initialized);
        if (super.cww(n)) {
            return true;
        }
        if (this.ayvf.ddz(n)) {
            return true;
        }
        SFDirection1D sFDirection1D = n > 0 ? SFDirection1D.BACKWARD : SFDirection1D.FORWARD;
        int n2 = Math.abs(n) * this.axfv.pac();
        this.aaa(SFDimension.VERTICAL, SFScrollMode.LINE, sFDirection1D, n2);
        return true;
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        if (this.ayvf.aab(n, bl, set2)) {
            return true;
        }
        return this.ayvb.aab(n, set2);
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (super.cwx(n)) {
            return true;
        }
        return this.ayvf.ddy(n);
    }

    protected void nii() {
        assert (this.Initialized);
        this.pia();
    }

    protected void phz() {
        assert (this.Initialized);
        this.pia();
    }

    protected int aau(SFDimension sFDimension) {
        return 0;
    }

    protected int aak(SFDimension sFDimension) {
        int n = this.aaj(sFDimension) - this.aaf(sFDimension);
        n = Math.max(0, n);
        return n;
    }

    protected void bfv(boolean bl) {
        SFDirection1D sFDirection1D = SFDirection1D.FORWARD;
        if (this.ayuz) {
            sFDirection1D = sFDirection1D.opposite();
        }
        SFDirection1D sFDirection1D2 = sFDirection1D.opposite();
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.LINE, sFDirection1D2, 38, SFKeyModifier.SetOfNone);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D2, 33, SFKeyModifier.SetOfNone);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D2, 38, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D2, 33, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D2, 36, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.LINE, sFDirection1D, 40, SFKeyModifier.SetOfNone);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D, 34, SFKeyModifier.SetOfNone);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.PAGE, sFDirection1D, 40, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D, 34, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.VERTICAL, SFScrollMode.END, sFDirection1D, 35, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.HORIZONTAL, SFScrollMode.LINE, sFDirection1D2, 37, SFKeyModifier.SetOfNone);
        this.aaa(bl, SFDimension.HORIZONTAL, SFScrollMode.PAGE, sFDirection1D2, 37, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.HORIZONTAL, SFScrollMode.END, sFDirection1D2, 36, SFKeyModifier.SetOfNone);
        this.aaa(bl, SFDimension.HORIZONTAL, SFScrollMode.LINE, sFDirection1D, 39, SFKeyModifier.SetOfNone);
        this.aaa(bl, SFDimension.HORIZONTAL, SFScrollMode.PAGE, sFDirection1D, 39, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, SFDimension.HORIZONTAL, SFScrollMode.END, sFDirection1D, 35, SFKeyModifier.SetOfNone);
    }

    private void aaa(boolean bl, SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D, int n, Set set2) {
        kki kki2 = this.aab(sFDimension, sFScrollMode, sFDirection1D);
        this.ayvb.aab(bl, kki2, n, set2);
    }

    private int aak(SFDimension sFDimension, int n) {
        int n2 = this.aau(sFDimension);
        n = Math.max(n2, n);
        n = Math.min(n, this.aak(sFDimension));
        if (this.ayvf.ouu()) {
            n = this.ayvf.aab(sFDimension, SFDirection1D.NONE, n);
        }
        assert (n >= n2 && n <= this.aaj(sFDimension)) : n;
        return n;
    }

    private int aab(SFDimension sFDimension, int n, int n2) {
        int n3;
        assert (this.Initialized);
        if (n2 < n) {
            return n2;
        }
        int n4 = this.aaf(sFDimension);
        if (n2 > n + n4 && (n3 = this.ayvf.aab(sFDimension, SFDirection1D.NONE, n = n2 - n4)) < n) {
            n = this.ayvf.aab(sFDimension, SFDirection1D.FORWARD, n);
        }
        return n;
    }

    private void pia() {
        if (this.ayvf.ovh()) {
            this.ayvf.ovi();
        }
        SFPoint sFPoint = this.phv();
        this.abu(sFPoint);
    }

    private kki aab(SFDimension sFDimension, SFScrollMode sFScrollMode, SFDirection1D sFDirection1D) {
        for (kki kki2 : this.ayva) {
            if (kki2.ayvo != sFDimension || kki2.ayvp != sFScrollMode || kki2.ayvq != sFDirection1D) continue;
            return kki2;
        }
        return null;
    }

    private void bat(boolean bl) {
        this.ayvf.ouy().aaa(bl, this.ayvc);
        this.ayvf.ouz().aaa(bl, this.ayvd);
        this.ayvf.psj().aaa(bl, this.ayve);
        this.bfv(bl);
    }

    @Override
    public /* synthetic */ SFComponent otj() {
        return this.phu();
    }
}

