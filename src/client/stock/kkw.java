// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kkw
extends kay {
    final ndk ayzb = new kkx(this);
    private final ndk ayzc = new kky(this);
    SFGuiDarkfall amkp;
    kdw aqet;
    kdw ayzd;
    static final kuw ayze = new kuw(nfb.bqla);
    static final kuw ayzf = new kuw(nfb.bqlb);
    private static final kuw ayzg = new kuw(nfb.bqlc);
    private final ndk ayzh;
    kvo aoyk;
    private lfp ayzi;
    private lfp ayzj;
    private lfp ayzk;
    private lez ayzl;
    private lez ayzm;
    int aoyf = 1;
    int Gender = 0;
    String[] zqq = new String[]{"Alfar", "Mirdain", "Mahirim", "Dwarf", "Ork", "Human"};

    public kkw(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, ndk ndk2) {
        super(sFGuiDarkfall, null, sFPoint, new SFSize(640, 480));
        this.amkp = sFGuiDarkfall;
        this.ayzh = ndk2;
        this.aoyk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, null, new nkh(640, 480, "gui/character_alteration/" + this.zqq[this.aoyf].toLowerCase() + ".dds", true, true));
        this.aal(this.aoyk);
        this.ayzl = new lez((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 200, this.ovu() - 60), new SFSize(215, 15), sFGuiDarkfall.awys, nfb.brxv.fjh());
        this.ayzl.pti().aaa(true, new kkz(this));
        this.aal(this.ayzl);
        this.ayzm = new lez((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 140, this.ovu() - 60), new SFSize(215, 15), sFGuiDarkfall.awys, nfb.brxw.fjh());
        this.ayzm.pti().aaa(true, new kla(this));
        this.aal(this.ayzm);
        this.ayzi = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 100, this.ovu() - 30), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bryb.fjh());
        this.ayzi.pti().aaa(true, new klb(this));
        this.aal(this.ayzi);
        this.ayzj = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 205, this.ovu() - 30), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bryc.fjh());
        this.ayzj.pti().aaa(true, new klc(this));
        this.aal(this.ayzj);
        this.ayzk = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(this.ovt() - 310, this.ovu() - 30), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqlf.fjh());
        this.ayzk.pti().aaa(true, new kld(this));
        this.aal(this.ayzk);
    }

    void bay(String string) {
        this.amkp.aaa(string, null, new kuw[]{ayzg}, null, ayzg, ayzg, this.ayzc);
    }

    void dfq(int n) {
        if (n == 1) {
            this.ayzl.bgn(true);
            this.ayzm.bgn(false);
            this.Gender = 1;
        } else if (n == 2) {
            this.ayzl.bgn(false);
            this.ayzm.bgn(true);
            this.Gender = 2;
        }
    }

    void piz() {
        int n = SFDarkfallConstants.aaq(this.zqq[this.aoyf].toLowerCase());
        int n2 = this.Gender;
        if (n2 == 0) {
            this.bay(nfb.brxy.fjh());
            return;
        }
        this.amkp.mfz().aoha.ahc(n, n2);
        this.ayzh.observeEvent();
    }
}

