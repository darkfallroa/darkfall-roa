// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lfi
extends kay {
    public static final int bbtc = 0;
    public static final int bbtd = 1;
    public static final int bbte = 2;
    public static final int bbtf = 4;
    public static final int bbtg = 8;
    private final how bbth = new how();
    private final List bbti = new ArrayList();
    private final SFSize bbtj;
    private final SFColorRGBA bbtk;
    private int bbtl = 0;
    private double bbtm = 0.0;

    public lfi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, int n) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, jze.awkw, n);
    }

    public lfi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFColorRGBA sFColorRGBA) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, sFColorRGBA, 0);
    }

    public lfi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFColorRGBA sFColorRGBA, int n) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.bbtj = sFSize;
        this.bbtl = n;
        this.ddx(sFSize.H);
        this.bbtk = sFColorRGBA;
    }

    public lez cdr(String string) {
        return this.abh(string, false);
    }

    public lez abh(String string, boolean bl) {
        lez lez2 = new lez(this.axfv, "checkbox", SFPoint.ZERO, new SFSize(this.bbtj.W, this.bbtj.H), this.aaa(bl, ((SFGuiDarkfall)this.axfv).awvu), string);
        this.bbti.add(lez2);
        if (this.cxd(1)) {
            lez2.ahl(this.bbti.size() * this.bbtj.W - this.bbtj.W, 0);
        } else {
            lez2.ahl(0, this.bbti.size() * this.bbtj.H - this.bbtj.H);
        }
        this.aal(lez2);
        lez2.bgn(this.cxd(8));
        if (this.cxd(1)) {
            this.ddw(this.bbtj.W * this.bbti.size());
        } else {
            this.ddx(this.bbtj.H * this.bbti.size());
        }
        return lez2;
    }

    public ndi pvq() {
        return this.bbth;
    }

    private lfa aaa(boolean bl, kwy kwy2) {
        if (bl) {
            return new lfa(((SFGuiDarkfall)this.axfv).awyr, ((SFGuiDarkfall)this.axfv).awtk.awno, ((SFGuiDarkfall)this.axfv).awtk.awnp, kwy2);
        }
        return new lfa(((SFGuiDarkfall)this.axfv).awyr, ((SFGuiDarkfall)this.axfv).awtk.awnn, ((SFGuiDarkfall)this.axfv).awtk.awnp, kwy2);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdb(true);
    }

    @Override
    public void cne() {
        this.bdb(false);
        super.cne();
    }

    void aaa(lez lez2) {
        int n = 0;
        int n2 = 0;
        for (lez lez3 : this.bbti) {
            if (!lez3.ptk()) continue;
            ++n2;
        }
        for (lez lez3 : this.bbti) {
            if (lez2 == lez3) {
                if (lez3.ptk() && this.cxd(2) && n2 == 1) {
                    return;
                }
                if (this.axfv.axkj.ryj() < this.bbtm) {
                    return;
                }
                this.bbtm = this.axfv.axkj.ryj() + 0.1;
                lez3.bgn(!lez3.ptk());
                int n3 = n;
                if (!lez3.ptk()) {
                    n3 = -1;
                }
                this.bbth.cxc(n3);
            } else if (!this.cxd(4)) {
                lez3.bgn(false);
            }
            ++n;
        }
    }

    public int[] pvr() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        int n = 0;
        for (lez lez2 : this.bbti) {
            if (lez2.ptk()) {
                arrayList.add(n);
            }
            ++n;
        }
        int[] nArray = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            nArray[i] = (Integer)arrayList.get(i);
        }
        return nArray;
    }

    public void dga(int n) {
        lez lez2 = (lez)this.bbti.get(n);
        if (lez2 != null) {
            lez2.bgn(true);
        }
    }

    public void dip(int n) {
        lez lez2 = (lez)this.bbti.get(n);
        if (lez2 != null) {
            lez2.bgn(false);
        }
    }

    public void reset() {
        for (lez lez2 : this.bbti) {
            lez2.bgn(false);
        }
    }

    private boolean cxd(int n) {
        return (this.bbtl & n) != 0;
    }

    private void bdb(boolean bl) {
        for (lez lez2 : this.bbti) {
            lez2.pti().aaa(bl, new lfj(this, lez2));
        }
    }
}

