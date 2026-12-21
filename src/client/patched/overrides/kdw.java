// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kdw
extends lay {
    private final kee axti;
    public final SFSize axtj;
    public final SFSize axtk;
    public final SFComponentBorder axtl;
    final nfo axtm = new nfo();
    protected final ndk axtn;
    private final ndk axto = new kdx(this);
    private final ndk axtp = new kdy(this);
    private boolean Initialized;
    private int axnh;
    private boolean axtq;
    private SFComponent axtr;
    protected int axts;

    public kdw(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kee kee2, kea ... keaArray) {
        this(kbr2, string, sFPoint, sFSize, kee2, true, new ArrayList<kea>(Arrays.asList(keaArray)));
    }

    private kdw(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kee kee2, boolean bl, List list) {
        this(kbr2, string, sFPoint, sFSize, kee2, list);
        assert (nfe.bpc((boolean)bl));
        assert (list.size() == 0);
    }

    public kdw(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kee kee2, List list) {
        super(kbr2, string, sFPoint, sFSize);
        SFSize sFSize2 = null;
        SFSize sFSize3 = null;
        ndk ndk2 = null;
        SFComponentBorder sFComponentBorder = null;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            kea kea2 = (kea)iterator.next();
            if (kea2 instanceof ked) {
                ked ked2 = (ked)kea2;
                sFSize2 = ked2.axub;
                sFSize3 = ked2.axuc;
            } else if (kea2 instanceof kec) {
                ndk2 = ((kec)kea2).axua;
            } else {
                if (!(kea2 instanceof keb)) continue;
                sFComponentBorder = ((keb)kea2).axtz;
            }
            iterator.remove();
        }
        if (sFSize2 == null) {
            sFSize2 = new SFSize(0, 0);
        }
        assert (kee2 != null);
        assert (sFSize2 == null || sFSize.W >= sFSize2.W);
        assert (sFSize2 == null || sFSize.H >= sFSize2.H);
        assert (sFSize3 == null || sFSize.W <= sFSize3.W);
        assert (sFSize3 == null || sFSize.H <= sFSize3.H);
        this.axti = kee2;
        this.axtj = sFSize2;
        this.axtk = sFSize3;
        this.axtn = ndk2;
        if (sFComponentBorder == null) {
            sFComponentBorder = new SFComponentBorder(kbr2, null, SFPoint.ZERO, sFSize, kee2.axud);
        }
        this.axtl = sFComponentBorder;
        this.aal((SFComponent)this.axtl);
        this.axtl.aaa((kku)new kdz(this));
    }

    public final void pcr() {
        this.axtn.observeEvent();
    }

    public ndi pcs() {
        return this.axtm;
    }

    public boolean pct() {
        return this.axtl.pik().pct();
    }

    public final void aaz(SFComponent sFComponent) {
        assert (!this.Initialized);
        assert (sFComponent != null);
        assert (this.axtr == null);
        this.axtr = sFComponent;
    }

    public SFComponent pcu() {
        return this.axtr;
    }

    public final int pcv() {
        return this.axti.axud.pim();
    }

    public final int pcw() {
        return this.axti.axud.pin();
    }

    public final SFRectangle getClientRect() {
        int n = this.axti.axud.pim();
        int n2 = this.axti.axud.pin();
        int n3 = this.axti.axud.pio();
        int n4 = this.axti.axud.pip();
        int n5 = Math.max(0, this.ovt() - (n + n3));
        int n6 = Math.max(0, this.ovu() - (n2 + n4));
        return new SFRectangle(n, n2, n5, n6);
    }

    public final SFPoint pcx() {
        int n = this.axti.axud.pim();
        int n2 = this.axti.axud.pin();
        return new SFPoint(n, n2);
    }

    public final SFSize pcy() {
        int n = this.axti.axud.pim();
        int n2 = this.axti.axud.pin();
        int n3 = this.axti.axud.pio();
        int n4 = this.axti.axud.pip();
        return new SFSize(this.ovt() - (n + n3), this.ovu() - (n2 + n4));
    }

    public final kee pcz() {
        return this.axti;
    }

    public void mox() {
        if (this.axts > 0) {
            return;
        }
        ++this.axts;
        SFSize sFSize = this.axtr.ovl();
        sFSize = sFSize.aau(this.axti.axud.piq());
        this.aak(sFSize);
        --this.axts;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        assert (this.axtr != null);
        super.cnd();
        this.Initialized = true;
        this.axtr.aai(this.getClientRect());
        this.aal(this.axtr);
        this.mox();
        this.bat(true);
        this.moy();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        this.Initialized = false;
    }

    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.moy();
    }

    public SFSize aad(SFSize sFSize) {
        if (this.axtj != null) {
            sFSize = SFSize.aab((SFSize)sFSize, (SFSize)this.axtj);
        }
        sFSize = SFSize.aab((SFSize)sFSize, (SFSize)this.axti.axud.piu());
        if (this.axtk != null) {
            sFSize = SFSize.aaa((SFSize)sFSize, (SFSize)this.axtk);
        }
        sFSize = SFSize.aaa((SFSize)sFSize, (SFSize)this.axfv.axln.ovl());
        SFSize sFSize2 = this.axti.axud.piq();
        sFSize = sFSize.aav(sFSize2);
        sFSize = this.axtr.aad(sFSize);
        sFSize = sFSize.aau(sFSize2);
        return sFSize;
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        if (!this.Initialized) {
            return;
        }
        if (this.owp()) {
            this.axtr.owt();
        }
    }

    protected void pda() {
    }

    protected void mpi() {
        SFRectangle sFRectangle = this.ovw();
        this.axtl.aai(sFRectangle);
        sFRectangle = this.getClientRect();
        sFRectangle = this.axtl.aaa((SFComponent)this, sFRectangle);
        this.axtr.aai(sFRectangle);
    }

    protected void mpj() {
    }

    public boolean agi(int n, int n2) {
        if (!super.agi(n, n2)) {
            return false;
        }
        for (SFComponent sFComponent : this.oxp()) {
            int n3;
            int n4;
            if (!sFComponent.ahn(n4 = sFComponent.aaa((SFComponent)this, SFDimension.HORIZONTAL, n), n3 = sFComponent.aaa((SFComponent)this, SFDimension.VERTICAL, n2))) continue;
            return true;
        }
        return false;
    }

    private void moy() {
        if (this.axnh > 0) {
            this.axtq = true;
            return;
        }
        ++this.axnh;
        this.mpi();
        --this.axnh;
        if (this.axnh == 0 && this.axtq) {
            this.axtq = false;
            this.moy();
        }
    }

    void pdb() {
        if (this.axts < 10) {
            ++this.axts;
            this.aak(this.axtl.ovl());
            --this.axts;
        } else assert (false);
    }

    static final SFRectangle aaa(SFRectangle sFRectangle, SFPoint sFPoint, SFSize sFSize, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        int n;
        assert (!bl || !bl2);
        assert (!bl3 || !bl4);
        int n2 = sFRectangle.X;
        int n3 = sFRectangle.Y;
        int n4 = sFRectangle.X + sFRectangle.W;
        int n5 = sFRectangle.Y + sFRectangle.H;
        if (bl) {
            n = -sFPoint.Y;
            if ((n3 -= n) < 0) {
                n3 = 0;
            }
        } else if (bl2 && (n5 += (n = sFPoint.Y)) > sFSize.H) {
            n5 = sFSize.H;
        }
        if (bl4) {
            n = -sFPoint.X;
            if ((n2 -= n) < 0) {
                n2 = 0;
            }
        } else if (bl3 && (n4 += (n = sFPoint.X)) > sFSize.W) {
            n4 = sFSize.W;
        }
        return new SFRectangle(n2, n3, n4 - n2, n5 - n3);
    }

    static final SFRectangle aaa(SFRectangle sFRectangle, SFSize sFSize, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        assert (!bl || !bl2);
        assert (!bl3 || !bl4);
        int n = sFRectangle.X;
        int n2 = sFRectangle.Y;
        int n3 = sFRectangle.X + sFRectangle.W;
        int n4 = sFRectangle.Y + sFRectangle.H;
        if (bl) {
            n2 = n4 - sFSize.H;
        } else if (bl2) {
            n4 = n2 + sFSize.H;
        }
        if (bl4) {
            n = n3 - sFSize.W;
        } else if (bl3) {
            n3 = n + sFSize.W;
        }
        SFRectangle sFRectangle2 = new SFRectangle(n, n2, n3 - n, n4 - n2);
        assert (sFRectangle2.W == sFSize.W);
        assert (sFRectangle2.H == sFSize.H);
        return sFRectangle2;
    }

    private void bat(boolean bl) {
        this.axtl.ouz().aaa(bl, (ndm)this.axto);
        this.axtr.ouz().aaa(bl, (ndm)this.axtp);
    }
}

