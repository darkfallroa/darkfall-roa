// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class sho
extends kuh {
    private static final int cvrn = 28;
    private static final int cvro = 130;
    private static final int cvrp = 8;
    private static final int cvrq = 18;
    private final kvo cvrr;
    private final SFComponentText cvrs;
    private final SFComponentText cvrt;
    private final lfp cvru;
    private final lfr cvrv;
    private final kvo cvrw;
    private final SFComponentText cvrx;
    private final SFComponentText cvry;
    private final ndk cvrz = new shp(this);

    public sho(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axar);
        this.cvrr = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(28, 28), new nkh(28, 28, "gui/main_menu/mainmenu_button_party_normal.dds", true, true));
        this.cvrr.abw(sjj.cwby);
        this.aal(this.cvrr);
        this.cvrs = sie.aaa(sFGuiDarkfall, this, sie.aay(sFGuiDarkfall), nfb.cxyx.fjh());
        this.cvrt = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), nfb.cxyy.fjh());
        this.cvru = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(130, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxyz.fjh());
        this.aal(this.cvru);
        this.cvru.pti().aaa(true, this.cvrz);
        this.cvrv = new lfr((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(130, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cxza.fjh());
        this.aal(this.cvrv);
        this.cvrv.pti().aaa(true, ndk2);
        this.cvrw = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        this.cvrx = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), nfb.cxzb.fjh());
        this.cvry = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), nfb.cxzc.fjh());
        this.mrg();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    private void mrg() {
        int n = this.ovt();
        int n2 = 185;
        int n3 = Math.max(8, (this.ovu() - n2) * 2 / 5);
        int n4 = Math.max(1, n - 16);
        this.cvrr.ahl((n - 28) / 2, n3);
        this.cvrs.aaj(8, n3 += 36, n4, 18);
        this.cvrt.aaj(8, n3 += 22, n4, 18);
        int n5 = 268;
        int n6 = (n - n5) / 2;
        this.cvru.ahl(n6, n3 += 34);
        this.cvrv.ahl(n6 + 130 + 8, n3);
        int n7 = Math.min(n4, 320);
        sie.aaa(this.cvrw, (n - n7) / 2, n3 += 48, n7, 1);
        this.cvrx.aaj(8, n3 += 9, n4, 18);
        this.cvry.aaj(8, n3 += 18, n4, 18);
    }
}

