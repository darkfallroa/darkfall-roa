// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.globalmarket.SFComponentMarketOtherFilterSection;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jet
extends jgg {
    private jeo atny;
    private jeo atnz;
    private jeo atoa;
    public jeu atob;
    public SFComponentMarketOtherFilterSection atoc;

    public jet(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.atoa = new jeo(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(400, sFSize.H - 350), null);
        this.aal(this.atoa);
        this.atob = new jeu(sFGuiDarkfall, null, new SFPoint(5, 5), new SFSize(this.atoa.ovt() - 10, this.atoa.ovu() - 10));
        this.atoa.aal(this.atob);
        this.atnz = new jeo(sFGuiDarkfall, null, new SFPoint(0, this.atoa.ovo() + this.atoa.ovu() + 5), new SFSize(400, 30), nfb.brmg.fjh());
        this.aal(this.atnz);
        this.atny = new jeo(sFGuiDarkfall, null, new SFPoint(0, this.atnz.ovo() + this.atnz.ovu() + 5), new SFSize(400, 245), null);
        this.aal(this.atny);
        this.atoc = new SFComponentMarketOtherFilterSection(sFGuiDarkfall, null, new SFPoint(5, 5), new SFSize(this.atoa.ovt() - 10, this.atny.ovu() - 10));
        this.atny.aal(this.atoc);
    }

    @Override
    public void lzw() {
        this.mze();
        super.lzw();
    }

    private void mze() {
        SFSize sFSize = this.ovl();
        this.atoa.ahm(400, sFSize.H - 350);
        this.atob.ddx(this.atoa.ovu() - 10);
        this.atnz.abk(new SFPoint(0, this.atoa.ovo() + this.atoa.ovu() + 5));
        this.atnz.aak(new SFSize(400, 30));
        this.atny.abk(new SFPoint(0, this.atnz.ovo() + this.atnz.ovu() + 5));
        this.atny.aak(new SFSize(400, 245));
        this.atoc.aak(new SFSize(this.atoa.ovt() - 10, this.atny.ovu() - 10));
    }
}

