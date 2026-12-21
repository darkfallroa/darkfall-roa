// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jeb
extends SFControlButton {
    private kvo atlo;
    private final nki atlp = new nki(12, 12, "gui/global_market/market_sortasc.dds", "gui/global_market/market_sortdesc.dds", true, true);
    public boolean atlq;
    private int atlr;

    public jeb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFControlButton$Mode sFControlButton$Mode, lcp lcp2, String string2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFControlButton$Mode, lcp2);
        kvo kvo2 = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(4, 20), new nkh(64, 32, "gui/button/matrix/middle_normal.dds", true, true));
        this.aal(kvo2);
        kvo kvo3 = new kvo(this.axfv, null, new SFPoint(4, 0), new SFSize(this.ovt() - 8, 20), new nkh(64, 32, "gui/button/matrix/middle_normal.dds", true, true));
        this.aal(kvo3);
        int n = kvo3.ovn() + kvo3.ovt();
        kvo kvo4 = new kvo(this.axfv, null, new SFPoint(n, 0), new SFSize(4, 20), new nkh(64, 32, "gui/button/matrix/middle_normal.dds", true, true));
        this.aal(kvo4);
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(kvo3.ovn(), 0), new SFSize(kvo3.ovt(), 20), sFGuiDarkfall.awtu, string2);
        this.aal(sFComponentText);
        this.atlo = new kvo(this.axfv, null, new SFPoint(this.ovt() - 15, 4), new SFSize(12, 12), this.atlp.dyk(0));
        this.aal(this.atlo);
        this.atlo.bew(true);
    }

    public void nts() {
        this.atlo.bew(true);
        this.atlr = 0;
        this.atlq = false;
    }

    public void ntt() {
        if (this.atlq) {
            switch (this.atlr) {
                case 0: {
                    this.atlr = 1;
                    this.atlo.aag(this.atlp.dyk(0));
                    this.atlo.bew(false);
                    break;
                }
                case 1: {
                    this.atlr = 2;
                    this.atlo.aag(this.atlp.dyk(1));
                    this.atlo.bew(false);
                    break;
                }
                case 2: {
                    this.atlr = 1;
                    this.atlo.aag(this.atlp.dyk(0));
                    this.atlo.bew(false);
                    break;
                }
            }
        }
    }

    public int ntu() {
        return this.atlr;
    }
}

