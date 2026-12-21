// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qhy
extends kuh {
    private static final int ceye = 240;
    private static final int ceyf = 110;
    private static final int ceyg = 10;
    private static final int ceyh = 24;
    private static final int ceyi = 80;
    private static final int ceyj = 24;
    private final SFGuiDarkfall ceyk;
    private final hzc ceyl;
    private final kdw ceym;
    private final let ceyn;
    private final ndn ceyo = new qhz(this);
    private final ndn ceyp = new qia(this);

    public static kdw aaa(SFGuiDarkfall sFGuiDarkfall, hzc hzc2, SFComponent sFComponent) {
        kee kee2 = sFGuiDarkfall.axcu;
        SFSize sFSize = new SFSize(240, 110);
        SFSize sFSize2 = sFSize.aau(kee2.axud.piq());
        SFPoint sFPoint = sFGuiDarkfall.ozp().aaa(sFComponent, new SFPoint(0, sFComponent.ovu()));
        SFSize sFSize3 = sFGuiDarkfall.axln.ovl();
        int n = Math.max(0, Math.min(sFPoint.X, sFSize3.W - sFSize2.W));
        int n2 = Math.max(0, Math.min(sFPoint.Y, sFSize3.H - sFSize2.H));
        sFPoint = new SFPoint(n, n2);
        kdw kdw2 = new kdw((kbr)sFGuiDarkfall, null, sFPoint, sFSize2, kee2, new kea[0]);
        qhy qhy2 = new qhy(sFGuiDarkfall, kdw2, hzc2);
        kdw2.aaz(qhy2);
        sFGuiDarkfall.aaa("Rename Chat Tab Popup", (SFComponent)kdw2);
        qhy2.owt();
        return kdw2;
    }

    private qhy(SFGuiDarkfall sFGuiDarkfall, kdw kdw2, hzc hzc2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(240, 110), sFGuiDarkfall.axar);
        this.ceyk = sFGuiDarkfall;
        this.ceym = kdw2;
        this.ceyl = hzc2;
        int n = 10;
        this.aal(new SFComponentText(this.ceyk, null, new SFPoint(10, n), new SFSize(220, 24), this.ceyk.awvu, nfb.cgnu.fjh()));
        this.ceyn = new let(this.ceyk, null, new SFPoint(10, n += 28), new SFSize(220, 24), this.ceyk.axag, 40);
        this.ceyn.pvj().bao(this.ceyl.getDisplayName());
        this.aal(this.ceyn);
        lfp lfp2 = new lfp((kbr)this.ceyk, null, new SFPoint(150, n += 34), new SFSize(80, 24), SFControlButton$Mode.Click, this.ceyk.awyx, nfb.bqlh.fjh());
        lfp2.pti().aaa(true, new qib(this));
        this.aal(lfp2);
        lfp lfp3 = new lfp((kbr)this.ceyk, null, new SFPoint(62, n), new SFSize(80, 24), SFControlButton$Mode.Click, this.ceyk.awyx, nfb.bqlc.fjh());
        lfp3.pti().aaa(true, new qic(this));
        this.aal(lfp3);
        this.aar(this.ceyn);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.aaa(true, this.ceyo, 13, SFKeyModifier.SetOfNone);
        this.aaa(true, this.ceyp, 27, SFKeyModifier.SetOfNone);
    }

    @Override
    public void cne() {
        this.aaa(false, this.ceyo, 13, SFKeyModifier.SetOfNone);
        this.aaa(false, this.ceyp, 27, SFKeyModifier.SetOfNone);
        super.cne();
    }

    void uxo() {
        String string = this.ceyn.pvj().mvl().trim();
        if (!string.isEmpty()) {
            this.ceyl.setDisplayName(string);
        }
        this.close();
    }

    void close() {
        if (this.ceym != null && this.ceym.ouu() && this.ceym.ovj() != null) {
            this.ceyk.aav(this.ceym);
        }
    }
}

