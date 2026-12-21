// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class ihh
extends kay {
    final nfm aqgk;
    private final SFComponentText aqgl;
    private final SFComponentText audk;
    private final lfp clla;
    final /* synthetic */ ihb aqgm;

    ihh(ihb ihb2, SFGuiDarkfall sFGuiDarkfall, nfm nfm2, SFPoint sFPoint, SFSize sFSize) {
        this.aqgm = ihb2;
        super(sFGuiDarkfall, null, sFPoint, sFSize);
        this.aqgk = nfm2;
        int n = 0;
        this.audk = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n, 4), new SFSize(160, 22), sFGuiDarkfall.awvu, "");
        this.aal(this.audk);
        this.aqgl = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n += 168, 4), new SFSize(160, 22), sFGuiDarkfall.awvu, "");
        this.aal(this.aqgl);
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n += 168, 0), new SFSize(80, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqxa.fjh());
        lfp2.pti().aaa(true, new ihi(this, ihb2));
        this.aal(lfp2);
        this.clla = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(n += 88, 0), new SFSize(80, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqxb.fjh());
        this.clla.pti().aaa(true, new ihj(this, ihb2));
        this.aal(this.clla);
        this.mzv();
    }

    void mzv() {
        lmn lmn2;
        boolean bl = this.aqgk.clld.length() > 0 && !rcq.cgr(this.aqgk.clld);
        this.clla.bga(bl);
        rct rct2 = rcq.cgq(this.aqgk.clld);
        this.audk.bdx(this.aqgk.clld.length() == 0 ? ihb.bav(this.aqgk.bsyt) : new nmc(rct2 == null ? "cosmetic_loading" : rct2.cljl).fjh());
        if (bl) {
            this.aqgl.bdx(new nmc("cosmetic_locked").fjh());
            return;
        }
        lmi lmi2 = this.aqgm.aqfw.beo(this.aqgk.bsyt);
        String string = lmi2 == null ? nfb.bqdr.fjh() : ((lmn2 = this.aqgm.aqfw.aaj(lmi2)) == null ? nfb.bqdr.fjh() : lmn2.qgx().fjh());
        this.aqgl.bdx(string);
    }
}

