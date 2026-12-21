// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.Set;
import spenefett.gui.framework.IViewport;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFScrollMode;
import spenefett.gui.framework.components.SFComponentViewport$TypeOfBackgroundEnum;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentViewport
extends kay
implements IViewport {
    private final kcc bbal;
    private final kkd bbam;
    private final ldl[] bban = new ldl[SFDimension.ListOfValue.size()];
    private final kvo bbao;
    private final lap bbap;
    private final IViewport$ScrollbarUsage[] bbaq = new IViewport$ScrollbarUsage[SFDimension.ListOfValue.size()];
    private final ndk bbar = new laj(this);
    private final ndk bbas = new lak(this);
    private final ndk bbat = new lal(this);
    private final ndk bbau = new lam(this);
    private final ndk bbav = new lan(this);
    public boolean Initialized;
    boolean bbaw = false;
    boolean bbax = false;

    public SFComponentViewport(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lap lap2) {
        this(kbr2, string, sFPoint, sFSize, lap2, IViewport$ScrollbarUsage.IfNeeded, IViewport$ScrollbarUsage.IfNeeded);
    }

    public SFComponentViewport(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lap lap2, IViewport$ScrollbarUsage iViewport$ScrollbarUsage, IViewport$ScrollbarUsage iViewport$ScrollbarUsage2) {
        super(kbr2, string, sFPoint, sFSize);
        assert (lap2 != null);
        this.bbap = lap2;
        this.bbal = new kcc(new SFSize(2, 2), SFPoint.ZERO);
        this.bbaq[SFDimension.HORIZONTAL.ordinal()] = iViewport$ScrollbarUsage;
        this.bbaq[SFDimension.VERTICAL.ordinal()] = iViewport$ScrollbarUsage2;
        int n = ((ldn)this.bbap.bbbm.get((int)SFDimension.VERTICAL.ordinal())).bbnh.btyc.aaf(SFDimension.HORIZONTAL);
        int n2 = ((ldn)this.bbap.bbbm.get((int)SFDimension.HORIZONTAL.ordinal())).bbnh.btyc.aaf(SFDimension.VERTICAL);
        this.bbal.aaa(SFDimension.HORIZONTAL, 1, n);
        this.bbal.aaa(SFDimension.VERTICAL, 1, n2);
        this.pry();
        this.bbam = SFComponentViewport.aaa(kbr2, "Aperture Component", lap2.bbbk, lap2.bbbl, this.bbal.ahq(0, 0));
        this.bbal.aaa(0, 0, this.bbam);
        this.aal(this.bbam);
        this.aar(this.bbam);
        ldl ldl2 = new ldl(kbr2, null, SFPoint.ZERO, SFSize.btwg, (ldn)this.bbap.bbbm.get(SFDimension.VERTICAL.ordinal()), SFDimension.VERTICAL, this.bbam.aaa(SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), this.bbam.aaa(SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), this.bbas, this.bbam.aaa(SFDimension.VERTICAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), this.bbam.aaa(SFDimension.VERTICAL, SFScrollMode.LINE, SFDirection1D.FORWARD));
        this.bbal.aaa(0, 1, ldl2);
        this.aal(ldl2);
        this.bban[SFDimension.VERTICAL.ordinal()] = ldl2;
        ldl2 = new ldl(kbr2, null, SFPoint.ZERO, SFSize.btwg, (ldn)this.bbap.bbbm.get(SFDimension.HORIZONTAL.ordinal()), SFDimension.HORIZONTAL, this.bbam.aaa(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.BACKWARD), this.bbam.aaa(SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.BACKWARD), this.bbar, this.bbam.aaa(SFDimension.HORIZONTAL, SFScrollMode.PAGE, SFDirection1D.FORWARD), this.bbam.aaa(SFDimension.HORIZONTAL, SFScrollMode.LINE, SFDirection1D.FORWARD));
        this.bbal.aaa(1, 0, ldl2);
        this.aal(ldl2);
        this.bban[SFDimension.HORIZONTAL.ordinal()] = ldl2;
        this.bbao = new kvo(kbr2, null, SFPoint.ZERO, SFSize.btwg, this.bbap.bbbn);
        this.bbal.aaa(1, 1, this.bbao);
        this.aal(this.bbao);
    }

    public final IViewport$ScrollbarUsage aao(SFDimension sFDimension) {
        return this.bbaq[sFDimension.ordinal()];
    }

    public final void aaa(SFDimension sFDimension, IViewport$ScrollbarUsage iViewport$ScrollbarUsage) {
        if (this.bbaq[sFDimension.ordinal()] == iViewport$ScrollbarUsage) {
            return;
        }
        this.bbaq[sFDimension.ordinal()] = iViewport$ScrollbarUsage;
        if (this.Initialized) {
            this.prz();
        }
    }

    public final void prx() {
        this.bbam.phy();
        this.aak(this.bbam.ovl());
    }

    @Override
    public final int aab(SFDimension sFDimension) {
        return ((ldn)this.bbap.bbbm.get((int)sFDimension.other().ordinal())).bbnh.btyc.aaf(sFDimension);
    }

    @Override
    public final ldl aac(SFDimension sFDimension) {
        return this.bban[sFDimension.ordinal()];
    }

    @Override
    public final jzs ouf() {
        return this.bbam;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
        this.prz();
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
        this.prz();
    }

    @Override
    public boolean cww(int n) {
        assert (this.Initialized);
        if (super.cww(n)) {
            return true;
        }
        if (this.bbam.ddz(n)) {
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
        return this.bbam.aab(n, bl, set2);
    }

    @Override
    public boolean cwx(int n) {
        assert (this.Initialized);
        if (super.cwx(n)) {
            return true;
        }
        return this.bbam.ddy(n);
    }

    public void aap(SFDimension sFDimension) {
        int n = this.bban[sFDimension.ordinal()].pup();
        this.bbam.aah(sFDimension, n);
    }

    private void pry() {
        int n = 10;
        if (!this.bbal.aaa(this.ovl(), n)) {
            // empty if block
        }
    }

    public void prz() {
        this.aaa(SFDimension.HORIZONTAL, false);
        this.aaa(SFDimension.VERTICAL, false);
        this.pry();
        this.aaa(SFDimension.HORIZONTAL, true);
        this.aaa(SFDimension.VERTICAL, true);
        this.pry();
    }

    @Override
    public boolean aad(SFDimension sFDimension) {
        if (sFDimension == SFDimension.VERTICAL) {
            return this.bbaw;
        }
        return this.bbax;
    }

    private void aaa(SFDimension sFDimension, boolean bl) {
        int n;
        assert (this.Initialized);
        int n2 = this.bbam.aaj(sFDimension);
        boolean bl2 = false;
        switch (this.bbaq[sFDimension.ordinal()]) {
            case Never: {
                break;
            }
            case IfNeeded: {
                n = (bl ? this.bbam : this).aaf(sFDimension);
                if (n2 <= n) break;
                bl2 = true;
                break;
            }
            case Always: {
                bl2 = true;
                break;
            }
            default: {
                assert (false) : this.bbaq[sFDimension.ordinal()];
                break;
            }
        }
        if (sFDimension == SFDimension.HORIZONTAL) {
            this.bbax = bl2;
        } else if (sFDimension == SFDimension.VERTICAL) {
            this.bbaw = bl2;
        }
        n = bl2 ? this.aab(sFDimension) : 0;
        this.bbal.aaa(sFDimension.other(), 1, n);
        if (bl2) {
            this.bban[sFDimension.ordinal()].aip(n2, this.bbam.aah(sFDimension));
        }
    }

    private static kkd aaa(kbr kbr2, String string, SFComponentViewport$TypeOfBackgroundEnum sFComponentViewport$TypeOfBackgroundEnum, lbb lbb2, SFSize sFSize) {
        switch (sFComponentViewport$TypeOfBackgroundEnum.ordinal()) {
            default: {
                return SFComponentViewport.aaa(kbr2, string, SFComponentViewport$TypeOfBackgroundEnum.None, null, sFSize);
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
        this.bbam.ouz().aaa(bl, this.bbav);
        this.bbam.phu().ouz().aaa(bl, this.bbat);
        this.bbam.phu().ouy().aaa(bl, this.bbau);
    }
}

