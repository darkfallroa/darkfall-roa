// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class rcz
extends kay {
    final SFGuiDarkfall clkr;
    private final lev clks;
    private laz clkt;
    private final ndk clku = new rda(this);

    public rcz(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, "Spell cosmetics", sFPoint, sFSize);
        this.clkr = sFGuiDarkfall;
        this.clks = new lev((kbr)sFGuiDarkfall, "Spell cosmetics viewport", SFPoint.ZERO, sFSize, sFGuiDarkfall.axaf);
        this.aal(this.clks);
        this.wgb();
    }

    @Override
    public void cnd() {
        super.cnd();
        rcq.cljf.aaa(true, this.clku);
        this.clkr.mfz().clkq.amf(0, 0);
    }

    @Override
    public void cne() {
        rcq.cljf.aaa(false, this.clku);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.clks != null) {
            this.clks.aak(this.ovl());
        }
    }

    private static String cgy(String string) {
        return new nmc(string).fjh();
    }

    void wgb() {
        if (this.clkt != null) {
            this.clkt.ous();
        }
        rct[] rctArray = rcq.wft();
        int n = 0;
        for (rct rctArray2 : rctArray) {
            if (rctArray2.ccrg != 1) continue;
            ++n;
        }
        this.clkt = new laz(this.clkr, "Spell cosmetic rows", SFPoint.ZERO, new SFSize(600, Math.max(80, 60 + n * 68)), laz.bbdj);
        this.clks.pvk().ouf().aaa(this.clkt);
        String string = rcq.cljg;
        this.aac((String)(string.length() > 0 ? string : (n == 0 ? "cosmetic_empty" : "cosmetic_scroll_help")), 0, 0, 470);
        lfp lfp2 = this.aav("cosmetic_refresh", 480, 0);
        lfp2.pti().aaa(true, new rdb(this));
        int n2 = 48;
        for (rct rct2 : rctArray) {
            if (rct2.ccrg != 1) continue;
            this.aac(rct2.cljl, 0, n2, 330);
            this.aac(rct2.cljm, 0, n2 + 24, 450);
            this.aac(rct2.Active ? "cosmetic_active" : (rct2.cljo ? "cosmetic_owned" : "cosmetic_locked"), 340, n2, 110);
            lfp lfp3 = this.aav(rct2.Active ? "cosmetic_default" : "cosmetic_select", 480, n2);
            lfp3.bga(!rct2.cljo);
            lfp3.pti().aaa(true, new rdc(this, rct2));
            n2 += 68;
        }
    }

    private void aac(String string, int n, int n2, int n3) {
        this.clkt.aal(new SFComponentText(this.clkr, "Cosmetic label", new SFPoint(n, n2), new SFSize(n3, 24), this.clkr.awvu, rcz.cgy(string)));
    }

    private lfp aav(String string, int n, int n2) {
        lfp lfp2 = new lfp((kbr)this.clkr, "Cosmetic action", new SFPoint(n, n2), new SFSize(112, 28), SFControlButton$Mode.Click, this.clkr.awyx, rcz.cgy(string));
        this.clkt.aal(lfp2);
        return lfp2;
    }
}

