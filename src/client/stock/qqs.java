// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qqs
extends kuh {
    private static final int chea = 16;
    private static final int cvqu = 6;
    private static final int chdy = 30;
    private static final int cvqv = 74;
    private static final int cvqw = 50;
    private static final int cvqx = 64;
    private static final int cvqy = 6;
    private static final int chdu = 6;
    private final kvo cvqz;
    private final kvo cheb;
    private final SFComponentText chec;
    private final SFComponentText cvra;
    private final SFComponentText cvrb;
    private final lfp ched;
    SFGUID aizw;
    boolean chee;
    private final ndk chef = new qqt(this);

    public qqs(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvqz = sie.aaa(sFGuiDarkfall, this, sjj.cwck);
        this.cvqz.bew(true);
        this.cheb = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(16, 16), nkh.btxu);
        this.aal(this.cheb);
        this.chec = sie.aaa(sFGuiDarkfall, this, sie.aaz(sFGuiDarkfall), "");
        this.cvra = sie.aaa(sFGuiDarkfall, this, sie.abf(sFGuiDarkfall), "");
        this.cvrb = sie.aaa(sFGuiDarkfall, this, sie.abe(sFGuiDarkfall), "");
        this.ched = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(64, 20), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxzv.fjh());
        this.aal(this.ched);
        this.ched.pti().aaa(true, this.chef);
        this.ched.bew(true);
        this.mrg();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = this.ovu();
        sie.aaa(this.cvqz, 0, 0, n, n2);
        this.cheb.ahl(6, (n2 - 16) / 2);
        int n3 = n - 6 - 64;
        this.ched.ahl(n3, (n2 - 20) / 2);
        int n4 = (this.ched.ovr() ? n - 6 + 6 : n3) - 6 - 50;
        this.cvrb.aaj(n4, 0, 50, n2);
        int n5 = n4 - 6 - 74;
        this.cvra.aaj(n5, 0, 74, n2);
        this.chec.aaj(30, 0, Math.max(1, n5 - 6 - 30), n2);
    }

    public void aaa(SFGUID sFGUID, String string, int n, boolean bl, int n2) {
        this.aizw = sFGUID;
        this.chee = false;
        this.aaa(string, n, bl, n2, false);
    }

    public void aaa(String string, int n, boolean bl, int n2) {
        this.aizw = null;
        this.chee = true;
        this.aaa(string, n, bl, n2, true);
    }

    private void aaa(String string, int n, boolean bl, int n2, boolean bl2) {
        this.ekd(n2);
        this.chec.bdx(string == null ? "" : string);
        this.cvra.bdx((bl ? nfb.cxzi : nfb.cxzk).fjh());
        this.cvrb.bdx(nfb.cxzu.fjh().replace("%1", String.valueOf(n)).replace("%2", String.valueOf(15)));
        this.cvqz.bew(!bl2);
    }

    public void btr(boolean bl) {
        this.ched.bew(!bl);
        this.mrg();
    }

    private void ekd(int n) {
        this.cheb.aag(n > 0 ? new nkh(16, 16, "gui/mapindicator/mm_marker_party_" + n + ".dds") : nkh.btxu);
    }

    public void clear() {
        this.cheb.aag(nkh.btxu);
        this.aizw = null;
        this.chee = false;
        this.chec.bdx("");
        this.cvra.bdx("");
        this.cvrb.bdx("");
        this.cvqz.bew(true);
        this.ched.bew(true);
        this.mrg();
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

