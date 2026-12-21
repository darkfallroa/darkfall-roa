// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentSortableList$CROSS_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.SFComponentSortableList$MAIN_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.SFComponentSortableList$ORIENTATION;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentSortableList
extends kay
implements jzv {
    private boolean Initialized = false;
    private boolean bajk = false;
    protected List bajl;
    protected int bajm = 5;
    private SFComponentSortableList$CROSS_AXIS_RESIZE_MODE bajn;
    private SFComponentSortableList$MAIN_AXIS_RESIZE_MODE bajo;
    private SFComponentSortableList$ORIENTATION bajp;
    private kkv bajq;
    private SFColorRGBA bajr;
    private final nfr bajs = new nfr();
    private final nfr bajt = new nfr();

    public SFComponentSortableList(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this(kbr2, string, sFPoint, sFSize, SFComponentSortableList$CROSS_AXIS_RESIZE_MODE.NONE, SFComponentSortableList$MAIN_AXIS_RESIZE_MODE.NONE);
    }

    public SFComponentSortableList(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFComponentSortableList$CROSS_AXIS_RESIZE_MODE sFComponentSortableList$CROSS_AXIS_RESIZE_MODE, SFComponentSortableList$MAIN_AXIS_RESIZE_MODE sFComponentSortableList$MAIN_AXIS_RESIZE_MODE) {
        this(kbr2, string, sFPoint, sFSize, sFComponentSortableList$CROSS_AXIS_RESIZE_MODE, sFComponentSortableList$MAIN_AXIS_RESIZE_MODE, SFComponentSortableList$ORIENTATION.HORIZONTAL);
    }

    public SFComponentSortableList(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFComponentSortableList$CROSS_AXIS_RESIZE_MODE sFComponentSortableList$CROSS_AXIS_RESIZE_MODE, SFComponentSortableList$MAIN_AXIS_RESIZE_MODE sFComponentSortableList$MAIN_AXIS_RESIZE_MODE, SFComponentSortableList$ORIENTATION sFComponentSortableList$ORIENTATION) {
        super(kbr2, string, sFPoint, sFSize);
        this.bajo = sFComponentSortableList$MAIN_AXIS_RESIZE_MODE;
        this.bajn = sFComponentSortableList$CROSS_AXIS_RESIZE_MODE;
        this.bajp = sFComponentSortableList$ORIENTATION;
        this.bajl = new ArrayList();
    }

    public void aha(int n, int n2) {
        assert (this.Initialized);
        if (this.poz()) {
            return;
        }
        huk huk2 = (huk)this.bajl.get(n);
        huk huk3 = (huk)this.bajl.get(n2);
        huk2.cxw(n2);
        huk3.cxw(n);
        this.bajl.set(n2, huk2);
        this.bajl.set(n, huk3);
        this.bajt.abt(new SFPoint(n, n2));
        this.nny();
    }

    public boolean poz() {
        return this.bajk;
    }

    public void bgg(boolean bl) {
        this.bajk = bl;
    }

    private void nny() {
        int n = 0;
        int n2 = 0;
        for (huk huk2 : this.bajl) {
            if (this.bajn == SFComponentSortableList$CROSS_AXIS_RESIZE_MODE.RESIZE_CHILDREN_ON_CROSS_AXIS) {
                if (this.bajp == SFComponentSortableList$ORIENTATION.VERTICAL) {
                    huk2.ddw(this.ovt());
                } else {
                    huk2.ddx(this.ovu());
                }
                this.aab(huk2);
            }
            huk2.ddu(n);
            huk2.ddv(n2);
            if (this.bajp == SFComponentSortableList$ORIENTATION.VERTICAL) {
                n2 += huk2.ovu() + this.bajm;
                continue;
            }
            n += huk2.ovt() + this.bajm;
        }
        if (this.bajn == SFComponentSortableList$CROSS_AXIS_RESIZE_MODE.RESIZE_CROSS_AXIS_TO_LARGEST_CHILD) {
            this.pei();
        }
        if (this.bajo == SFComponentSortableList$MAIN_AXIS_RESIZE_MODE.RESIZE_TO_FIT_ALL_CHILDREN) {
            if (this.bajp == SFComponentSortableList$ORIENTATION.VERTICAL) {
                this.ddx(n2 - this.bajm);
            } else {
                this.ddw(n - this.bajm);
            }
        }
    }

    public void abe(SFComponent sFComponent) {
        int n = this.bajl.size();
        this.aaa(n, sFComponent);
    }

    public void aaa(int n, SFComponent sFComponent) {
        assert (n <= this.bajl.size());
        assert (n >= 0);
        huk huk2 = new huk(this.axfv, String.format("sortableListItem%d", n), SFPoint.ZERO, sFComponent.ovl(), ((SFGuiDarkfall)this.axfv).awym, this, n, sFComponent);
        huk2.aaa(this.bajq);
        huk2.abo(this.bajr);
        this.bajl.add(n, huk2);
        if (n != this.bajl.size()) {
            for (int i = 0; i < n; ++i) {
                ((huk)this.bajl.get(i)).cxw(i);
            }
        }
        this.aal(huk2);
        this.nny();
    }

    public void ppa() {
        for (int i = this.bajl.size() - 1; i >= 0; --i) {
            this.dhj(i);
        }
    }

    public void dhj(int n) {
        assert (n <= this.bajl.size());
        assert (n >= 0);
        huk huk2 = (huk)this.bajl.get(n);
        this.bajl.remove(n);
        if (n < this.bajl.size()) {
            for (int i = 0; i < this.bajl.size(); ++i) {
                ((huk)this.bajl.get(i)).cxw(i);
            }
        }
        huk2.ous();
        this.bajs.abt(n);
        this.nny();
    }

    public void aab(kkv kkv2) {
        this.bajq = kkv2;
    }

    public void abx(SFColorRGBA sFColorRGBA) {
        this.bajr = sFColorRGBA;
    }

    public nfr pee() {
        return this.bajs;
    }

    public nfr ppb() {
        return this.bajt;
    }

    public int ppc() {
        return this.bajm;
    }

    public void dhk(int n) {
        this.bajm = n;
    }

    private void aab(huk huk2) {
        huk2.abo(null);
        huk2.aaa((kkv)null);
        huk2.abo(this.bajr);
        huk2.aaa(this.bajq);
    }

    public void aaa(SFComponentSortableList$CROSS_AXIS_RESIZE_MODE sFComponentSortableList$CROSS_AXIS_RESIZE_MODE) {
        this.bajn = sFComponentSortableList$CROSS_AXIS_RESIZE_MODE;
        if (this.Initialized) {
            this.nny();
        }
    }

    public void aaa(SFComponentSortableList$MAIN_AXIS_RESIZE_MODE sFComponentSortableList$MAIN_AXIS_RESIZE_MODE) {
        this.bajo = sFComponentSortableList$MAIN_AXIS_RESIZE_MODE;
        if (this.Initialized) {
            this.nny();
        }
    }

    private void pei() {
        if (this.bajl.size() < 1) {
            return;
        }
        int n = 0;
        int n2 = 0;
        if (this.bajp == SFComponentSortableList$ORIENTATION.VERTICAL) {
            for (huk huk2 : this.bajl) {
                n = Math.max(n, huk2.ovt());
            }
            this.ddw(n);
        } else {
            for (huk huk3 : this.bajl) {
                n2 = Math.max(n2, huk3.ovu());
            }
            this.ddx(n2);
        }
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        assert (this.Initialized);
        if (sFComponent instanceof huk) {
            return ((huk)sFComponent).moq() == this;
        }
        return false;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.nny();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }
}

