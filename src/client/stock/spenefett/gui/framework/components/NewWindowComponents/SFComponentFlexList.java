// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentFlexList$CROSS_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentFlexList$MAIN_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentFlexList$ORIENTATION;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentFlexList
extends kay {
    private boolean axzn = false;
    protected List tcg;
    protected int axzo = 5;
    private SFComponentFlexList$CROSS_AXIS_RESIZE_MODE axzp;
    private SFComponentFlexList$MAIN_AXIS_RESIZE_MODE axzq;
    private SFComponentFlexList$ORIENTATION axzr;
    private kkv axzs;
    private SFColorRGBA axzt;
    private SFColorRGBA axzu;
    private final nfr axzv = new nfr();
    private final nfo axzw = new nfo();
    private final nfr axzx = new nfr();

    public SFComponentFlexList(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this(kbr2, string, sFPoint, sFSize, SFComponentFlexList$CROSS_AXIS_RESIZE_MODE.NONE, SFComponentFlexList$MAIN_AXIS_RESIZE_MODE.NONE);
    }

    public SFComponentFlexList(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFComponentFlexList$CROSS_AXIS_RESIZE_MODE sFComponentFlexList$CROSS_AXIS_RESIZE_MODE, SFComponentFlexList$MAIN_AXIS_RESIZE_MODE sFComponentFlexList$MAIN_AXIS_RESIZE_MODE) {
        this(kbr2, string, sFPoint, sFSize, sFComponentFlexList$CROSS_AXIS_RESIZE_MODE, sFComponentFlexList$MAIN_AXIS_RESIZE_MODE, SFComponentFlexList$ORIENTATION.HORIZONTAL);
    }

    public SFComponentFlexList(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, SFComponentFlexList$CROSS_AXIS_RESIZE_MODE sFComponentFlexList$CROSS_AXIS_RESIZE_MODE, SFComponentFlexList$MAIN_AXIS_RESIZE_MODE sFComponentFlexList$MAIN_AXIS_RESIZE_MODE, SFComponentFlexList$ORIENTATION sFComponentFlexList$ORIENTATION) {
        super(kbr2, string, sFPoint, sFSize);
        this.axzq = sFComponentFlexList$MAIN_AXIS_RESIZE_MODE;
        this.axzp = sFComponentFlexList$CROSS_AXIS_RESIZE_MODE;
        this.axzr = sFComponentFlexList$ORIENTATION;
        this.tcg = new ArrayList();
    }

    private void nny() {
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < this.tcg.size(); ++i) {
            kay kay2 = (kay)this.tcg.get(i);
            if (this.axzp == SFComponentFlexList$CROSS_AXIS_RESIZE_MODE.RESIZE_CHILDREN_ON_CROSS_AXIS) {
                if (this.axzr == SFComponentFlexList$ORIENTATION.VERTICAL) {
                    kay2.ddw(this.ovt());
                } else {
                    kay2.ddx(this.ovu());
                }
            }
            this.aaa(kay2, i);
            kay2.ddu(n);
            kay2.ddv(n2);
            if (this.axzr == SFComponentFlexList$ORIENTATION.VERTICAL) {
                n2 += kay2.ovu() + this.axzo;
                continue;
            }
            n += kay2.ovt() + this.axzo;
        }
        if (this.axzp == SFComponentFlexList$CROSS_AXIS_RESIZE_MODE.RESIZE_CROSS_AXIS_TO_LARGEST_CHILD) {
            this.pei();
        }
        if (this.axzq == SFComponentFlexList$MAIN_AXIS_RESIZE_MODE.RESIZE_TO_FIT_ALL_CHILDREN) {
            if (this.axzr == SFComponentFlexList$ORIENTATION.VERTICAL) {
                this.ddx(n2 - this.axzo);
            } else {
                this.ddw(n - this.axzo);
            }
        }
    }

    public void aag(kay kay2) {
        int n = this.tcg.size();
        this.aaa(n, kay2);
    }

    public void aaa(int n, kay kay2) {
        this.tcg.add(n, kay2);
        this.aal(kay2);
        this.nny();
        this.axzw.say();
    }

    public kay dep(int n) {
        return this.abm(n, true);
    }

    public kay abm(int n, boolean bl) {
        kay kay2 = (kay)this.tcg.get(n);
        this.tcg.remove(n);
        if (bl) {
            kay2.ous();
        } else {
            this.aaa((SFComponent)kay2, true);
        }
        this.axzv.abt(n);
        this.nny();
        return kay2;
    }

    public kay aah(kay kay2) {
        return this.aac(kay2, true);
    }

    public kay aac(kay kay2, boolean bl) {
        int n = -1;
        for (int i = 0; i < this.tcg.size(); ++i) {
            if (this.tcg.get(i) != kay2) continue;
            n = i;
            break;
        }
        if (n < 0) {
            return null;
        }
        return this.abm(n, bl);
    }

    public int ped() {
        return this.tcg.size();
    }

    public kay deq(int n) {
        if (this.tcg.size() <= n) {
            return null;
        }
        return (kay)this.tcg.get(n);
    }

    public void aab(kkv kkv2) {
        this.axzs = kkv2;
    }

    public void abt(SFColorRGBA sFColorRGBA) {
        this.axzt = sFColorRGBA;
    }

    public void abu(SFColorRGBA sFColorRGBA) {
        this.axzu = sFColorRGBA;
    }

    public nfr pee() {
        return this.axzv;
    }

    public nfo pef() {
        return this.axzw;
    }

    public nfr peg() {
        return this.axzx;
    }

    public int peh() {
        return this.axzo;
    }

    public void der(int n) {
        this.axzo = n;
    }

    private void aaa(kay kay2, int n) {
        kay2.abo(null);
        kay2.aaa((kkv)null);
        kay2.aaa(this.des(n), ((SFGuiDarkfall)this.axfv).annr.awhl);
        kay2.aaa(this.axzs);
    }

    public void aaa(SFComponentFlexList$CROSS_AXIS_RESIZE_MODE sFComponentFlexList$CROSS_AXIS_RESIZE_MODE) {
        this.axzp = sFComponentFlexList$CROSS_AXIS_RESIZE_MODE;
        if (this.axzn) {
            this.nny();
        }
    }

    public void aaa(SFComponentFlexList$MAIN_AXIS_RESIZE_MODE sFComponentFlexList$MAIN_AXIS_RESIZE_MODE) {
        this.axzq = sFComponentFlexList$MAIN_AXIS_RESIZE_MODE;
        if (this.axzn) {
            this.nny();
        }
    }

    private void pei() {
        if (this.tcg.size() < 1) {
            return;
        }
        int n = 0;
        int n2 = 0;
        if (this.axzr == SFComponentFlexList$ORIENTATION.VERTICAL) {
            for (kay kay2 : this.tcg) {
                n = Math.max(n, kay2.ovt());
            }
            this.ddw(n);
        } else {
            for (kay kay3 : this.tcg) {
                n2 = Math.max(n2, kay3.ovu());
            }
            this.ddx(n2);
        }
    }

    @Override
    public void cnd() {
        this.axzn = true;
        super.cnd();
        this.nny();
    }

    @Override
    public void cne() {
        super.cne();
        this.axzn = false;
    }

    private SFColorRGBA des(int n) {
        if (this.axzu == null) {
            return this.axzt;
        }
        return n % 2 == 0 ? this.axzt : this.axzu;
    }

    @Override
    public void lzw() {
        super.lzw();
        this.axzx.abt(this.ovl());
    }
}

