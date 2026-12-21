// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.Set;
import spenefett.gui.framework.IViewport;
import spenefett.gui.framework.SFScrollMode;
import spenefett.gui.framework.components.SFComponentViewslit$TypeOfBackgroundEnum;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentViewslit
extends kay
implements IViewport {
    private final kcc bbbq;
    private final kkd bbbr;
    private final lft bbbs;
    private final lft bbbt;
    private final lau bbbu;
    private final ndk bbbv = new laq(this);
    private final ndk bbbw = new lar(this);
    private final ndk bbbx = new las(this);
    public boolean Initialized;
    private int cxbi = 0;

    public SFComponentViewslit(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lau lau2) {
        super(kbr2, string, sFPoint, sFSize);
        assert (lau2 != null);
        this.bbbu = lau2;
        this.bbbq = new kcc(new SFSize(3, 1), SFPoint.ZERO);
        this.bbbq.aaa(SFDimension.HORIZONTAL, 1, this.bbbu.bbcj.btyc.W);
        this.bbbq.aaa(SFDimension.HORIZONTAL, 2, this.bbbu.bbck.btyc.W);
        this.pry();
        this.bbbr = SFComponentViewslit.aaa(kbr2, lau2.bbcg, lau2.bbch, this.bbbq.ahq(0, 0));
        this.bbbq.aaa(0, 0, this.bbbr);
        this.aal(this.bbbr);
        this.aar(this.bbbr);
        this.bbbs = new lft(kbr2, null, SFPoint.ZERO, SFSize.btwg, SFControlButton$Mode.Keyboard, this.bbbu.bbci, this.bbbu.bbcj);
        this.bbbq.aaa(0, 1, this.bbbs);
        this.aal(this.bbbs);
        this.bbbt = new lft(kbr2, null, SFPoint.ZERO, SFSize.btwg, SFControlButton$Mode.Keyboard, this.bbbu.bbci, this.bbbu.bbck);
        this.bbbq.aaa(0, 2, this.bbbt);
        this.aal(this.bbbt);
    }

    @Override
    public final jzs ouf() {
        return this.bbbr;
    }

    @Override
    public boolean aad(SFDimension sFDimension) {
        return false;
    }

    @Override
    public final int aab(SFDimension sFDimension) {
        switch (sFDimension) {
            case HORIZONTAL: {
                boolean bl;
                int n = this.bbbr.aaj(SFDimension.HORIZONTAL);
                boolean bl2 = bl = n > this.bbbr.aaf(SFDimension.HORIZONTAL);
                if (!bl) {
                    return 0;
                }
                return this.bbbu.bbcj.btyc.W + this.bbbu.bbck.btyc.H;
            }
            case VERTICAL: {
                return 0;
            }
        }
        assert (false) : sFDimension;
        return 0;
    }

    @Override
    public final ldl aac(SFDimension sFDimension) {
        return null;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
        this.psb();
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
        this.pry();
    }

    @Override
    public boolean cww(int n) {
        assert (this.Initialized);
        if (super.cww(n)) {
            return true;
        }
        if (this.bbbr.ddz(n)) {
            return true;
        }
        return true;
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        return this.bbbr.aab(n, bl, set2);
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (super.cwx(n)) {
            return true;
        }
        return this.bbbr.ddy(n);
    }

    public void psb() {
        int n = this.bbbr.aaj(SFDimension.HORIZONTAL);
        boolean bl = n > this.bbbr.aaf(SFDimension.HORIZONTAL);
        this.bbbq.aaa(SFDimension.HORIZONTAL, 1, bl ? this.bbbu.bbcj.btyc.W : 0);
        this.bbbq.aaa(SFDimension.HORIZONTAL, 2, bl ? this.bbbu.bbck.btyc.W : 0);
        if (bl) {
            int n2 = this.bbbr.aah(SFDimension.HORIZONTAL);
            int n3 = this.ouf().otl().W;
            this.bbbs.bga(n2 == 0);
            this.bbbt.bga(n2 >= n - n3);
        }
        this.pry();
    }

    public final void fru(int n) {
        if (n == this.cxbi) {
            return;
        }
        this.cxbi = Math.max(0, n);
        this.pry();
    }

    public final void yqt() {
        this.pry();
    }

    private void pry() {
        int n = 3;
        SFSize sFSize = new SFSize(Math.max(1, this.ovt() - this.cxbi), this.ovu());
        if (!this.bbbq.aaa(sFSize, n)) {
            // empty if block
        }
    }

    private static kkd aaa(kbr kbr2, SFComponentViewslit$TypeOfBackgroundEnum sFComponentViewslit$TypeOfBackgroundEnum, lbb lbb2, SFSize sFSize) {
        String string = null;
        switch (sFComponentViewslit$TypeOfBackgroundEnum.ordinal()) {
            default: {
                return SFComponentViewslit.aaa(kbr2, SFComponentViewslit$TypeOfBackgroundEnum.None, null, sFSize);
            }
            case 0: {
                return new kkd(kbr2, string, SFPoint.ZERO, sFSize, false);
            }
            case 1: {
                return new kkj(kbr2, string, SFPoint.ZERO, sFSize, lbb2);
            }
            case 2: 
        }
        return new kkk(kbr2, string, SFPoint.ZERO, sFSize, lbb2);
    }

    private void bat(boolean bl) {
        this.bbbr.ouz().aaa(bl, this.bbbx);
        this.bbbr.phu().ouz().aaa(bl, this.bbbv);
        this.bbbr.phu().ouy().aaa(bl, this.bbbw);
        this.bbbs.pti().aaa(bl, this.bbbr.aaa(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.BACKWARD));
        this.bbbt.pti().aaa(bl, this.bbbr.aaa(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.FORWARD));
    }
}

