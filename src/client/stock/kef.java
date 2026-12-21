// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement;
import spenefett.gui.framework.SFWindowFrameless$ParameterButtonPlacement$Mode;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kef
extends lay
implements jzw {
    public static final int cwfr = 22;
    public static final int cwfs = 4;
    public static final int cwft = 4;
    public static final int cwfu = 7;
    public static final int cwfv = 6;
    private keg axue = null;
    private final kek axuf;
    protected final ndk axug;
    protected final boolean axuh;
    private boolean Initialized;
    private int axnh;
    private boolean axtq;
    private SFComponent axtr;
    final SFSize ckvp;
    final SFSize ckvq;
    private final SFComponentBorder ckvr;
    private final boolean ckvs;
    protected final SFWindowFrameless$ParameterButtonPlacement$Mode cwfw;
    private final kvo cwfx;
    private final SFComponentBorder cwfy;
    private int axts;

    public final boolean wcg() {
        return this.ckvr != null;
    }

    public final boolean wch() {
        return this.wcg() || this.ckvs;
    }

    public final SFComponentBorder wci() {
        return this.ckvr;
    }

    public kef(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kek kek2, keh ... kehArray) {
        this(kbr2, string, sFPoint, sFSize, kek2, kef.aaa(kehArray));
    }

    public kef(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kek kek2, List list) {
        super(kbr2, string, sFPoint, sFSize);
        ndk ndk2 = null;
        boolean bl = false;
        SFSize sFSize2 = null;
        SFSize sFSize3 = null;
        kkv kkv2 = null;
        boolean bl2 = false;
        SFWindowFrameless$ParameterButtonPlacement sFWindowFrameless$ParameterButtonPlacement = null;
        kkv kkv3 = null;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            keh keh2 = (keh)iterator.next();
            if (keh2 instanceof kej) {
                ndk2 = ((kej)keh2).axuk;
            } else if (keh2 instanceof kei) {
                bl = ((kei)keh2).axuj;
            } else if (keh2 instanceof sjl) {
                kkv3 = ((sjl)keh2).cwgc;
            } else if (keh2 instanceof SFWindowFrameless$ParameterButtonPlacement) {
                sFWindowFrameless$ParameterButtonPlacement = (SFWindowFrameless$ParameterButtonPlacement)keh2;
            } else if (keh2 instanceof rbm) {
                bl2 = ((rbm)keh2).ckvv;
            } else {
                if (!(keh2 instanceof rbn)) continue;
                rbn rbn2 = (rbn)keh2;
                sFSize2 = rbn2.ckvw;
                sFSize3 = rbn2.ckvx;
                kkv2 = rbn2.ckvy;
            }
            iterator.remove();
        }
        this.axuf = kek2;
        this.axug = ndk2;
        this.axuh = bl;
        this.ckvp = sFSize2;
        this.ckvq = sFSize3;
        this.ckvs = bl2;
        SFWindowFrameless$ParameterButtonPlacement$Mode sFWindowFrameless$ParameterButtonPlacement$Mode = this.cwfw = sFWindowFrameless$ParameterButtonPlacement != null ? sFWindowFrameless$ParameterButtonPlacement.cwfz : null;
        if (sFWindowFrameless$ParameterButtonPlacement != null && sFWindowFrameless$ParameterButtonPlacement.cwfz == SFWindowFrameless$ParameterButtonPlacement$Mode.STRIP && sFWindowFrameless$ParameterButtonPlacement.cwga != null) {
            this.cwfx = new kvo(kbr2, null, SFPoint.ZERO, new SFSize(sFSize.W, 22), sFWindowFrameless$ParameterButtonPlacement.cwga);
            this.aal(this.cwfx);
        } else {
            this.cwfx = null;
        }
        if (kkv3 != null) {
            this.cwfy = new SFComponentBorder(kbr2, null, SFPoint.ZERO, sFSize, kkv3);
            this.aal(this.cwfy);
        } else {
            this.cwfy = null;
        }
        if (kkv2 != null) {
            this.ckvr = new SFComponentBorder(kbr2, null, SFPoint.ZERO, sFSize, kkv2);
            this.aal(this.ckvr);
            this.ckvr.aaa(new rbl(this));
        } else {
            this.ckvr = null;
        }
        if (kek2.axvr != null) {
            this.axue = new keg(this, this.axfv, null, SFPoint.ZERO, null, kek2.axvr);
            this.axue.abw(kek2.axvs);
            this.aal(this.axue);
        }
    }

    public final void pdf() {
        this.lyt().anuw.aaa(this, this.axfv.ozi());
    }

    public final void pdg() {
        this.axug.observeEvent();
    }

    public final void aba(SFComponent sFComponent) {
        assert (!this.Initialized);
        assert (sFComponent != null);
        assert (this.axtr == null);
        this.axtr = sFComponent;
    }

    public final SFComponent pdh() {
        return this.axtr;
    }

    public final kek pdi() {
        return this.axuf;
    }

    public final void pdj() {
        if (this.wch()) {
            return;
        }
        if (this.axts > 0) {
            return;
        }
        ++this.axts;
        SFSize sFSize = this.axtr.ovl();
        this.aak(sFSize);
        --this.axts;
    }

    @Override
    public final SFRectangle getClientRect() {
        int n = 0;
        int n2 = this.cwfw == SFWindowFrameless$ParameterButtonPlacement$Mode.INSIDE ? 0 : (this.cwfw == SFWindowFrameless$ParameterButtonPlacement$Mode.STRIP ? 22 : 30);
        int n3 = 0;
        int n4 = 0;
        if (this.cwfy != null) {
            n += 4;
            n3 += 4;
            n2 += 7;
            n4 += 6;
        }
        int n5 = Math.max(0, this.ovt() - (n + n3));
        int n6 = Math.max(0, this.ovu() - (n2 + n4));
        return new SFRectangle(n, n2, n5, n6);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        assert (this.axtr != null);
        super.cnd();
        this.Initialized = true;
        this.axtr.aai(this.getClientRect());
        this.aal(this.axtr);
        if (this.cwfy != null) {
            this.cwfy.ovx();
        }
        if (this.ckvr != null) {
            this.ckvr.ovx();
        }
        this.pdj();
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

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.moy();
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

    @Override
    protected SFColorRGBA mph() {
        SFColorRGBA sFColorRGBA = super.mph();
        float f = this.mpk();
        if (!nfu.abs(f, 1.0f)) {
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a * f);
        }
        return sFColorRGBA;
    }

    protected float mpk() {
        return 1.0f;
    }

    protected boolean oti() {
        return this.axuh || this.owp();
    }

    protected static List aaa(keh[] kehArray) {
        return new ArrayList<keh>(Arrays.asList(kehArray));
    }

    protected void pda() {
    }

    protected void mpi() {
        if (this.cwfx != null) {
            this.cwfx.ahm(this.ovt(), 22);
        }
        if (this.cwfy != null) {
            this.cwfy.aak(this.ovl());
        }
        if (this.wch()) {
            SFSize sFSize = this.ovl();
            if (this.ckvr != null) {
                this.ckvr.aai(new SFRectangle(0, 0, sFSize.W, sFSize.H));
            }
            if (this.axtr != null) {
                this.axtr.aai(this.getClientRect());
            }
        }
    }

    protected void mpj() {
    }

    @Override
    public boolean agi(int n, int n2) {
        if (!super.agi(n, n2)) {
            return false;
        }
        for (SFComponent sFComponent : this.oxp()) {
            int n3;
            int n4;
            if (!sFComponent.ahn(n4 = sFComponent.aaa(this, SFDimension.HORIZONTAL, n), n3 = sFComponent.aaa(this, SFDimension.VERTICAL, n2))) continue;
            return true;
        }
        return false;
    }

    @Override
    public boolean aaa(kay kay2, boolean bl) {
        if (!bl) {
            SFPoint sFPoint = this.lyt().anuw.otr();
            this.abk(sFPoint);
            koo koo2 = (koo)kay2;
            koo2.aab(this);
        }
        return true;
    }

    @Override
    public void lyn() {
    }

    @Override
    public void lyp() {
    }

    @Override
    public void lyo() {
    }

    private SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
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
        if (this.axue != null) {
            this.axue.aak(this.ovl());
        }
    }

    static final SFRectangle aab(SFRectangle sFRectangle, SFPoint sFPoint, SFSize sFSize, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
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

    static final SFRectangle aab(SFRectangle sFRectangle, SFSize sFSize, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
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
    }
}

