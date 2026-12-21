// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qfs
extends kgd {
    private final SFGuiDarkfall celb;
    final qfz celc;
    private final SFComponentText celd;
    private final lev cele;
    private final laz celf;
    private final SFComponentText celg;
    private final List celh = new ArrayList();
    final let celi;
    final let celj;
    private final lfp celk;
    private final lfp cell;
    private final lfp celm;
    private final SFComponentText celn;
    int celo = -1;
    private static final int celp = 60;
    private static final int celq = 300;
    private static final int celr = 16;
    private static final int cels = 30;
    private static final int celt = 14;
    private static final int celu = 8;
    private static final int celv = 24;
    private static final int celw = 26;
    private static final int celx = 96;
    private final kwy cely = new kwz(new kbp("Arial", 11, 600, false), jze.awkw, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false);
    private final qfy celz = new qft(this);
    private final ndk cema = new qfu(this);
    private final ndk cemb = new qfv(this);
    private final ndk cemc = new qfw(this);

    public qfs(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.celb = sFGuiDarkfall;
        this.celc = new qfz();
        int n = Math.max(0, this.ovt() - 32);
        int n2 = 8;
        this.celd = new SFComponentText(sFGuiDarkfall, "Notes header", new SFPoint(16, n2), new SFSize(n, 30), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.cetq.fjh());
        this.aal(this.celd);
        int n3 = n2 += 38;
        int n4 = Math.max(0, this.ovu() - n3 - 8);
        int n5 = Math.max(120, (int)((float)(n - 14) * 0.4f));
        int n6 = 16 + n5 + 14;
        int n7 = Math.max(0, n - n5 - 14);
        this.cele = new lev(sFGuiDarkfall, null, new SFPoint(16, n3), new SFSize(n5, n4), sFGuiDarkfall.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.cele.aaa(sFGuiDarkfall.awyn);
        this.aal(this.cele);
        SFSize sFSize2 = new SFSize(Math.max(0, n5 - 25), Math.max(0, n4 - 25));
        this.celf = new laz(sFGuiDarkfall, null, SFPoint.ZERO, sFSize2, sFGuiDarkfall.axac);
        this.cele.pvk().ouf().aaa(this.celf);
        this.celg = new SFComponentText(sFGuiDarkfall, null, new SFPoint(6, 6), new SFSize(Math.max(0, sFSize2.W - 12), 26), this.cely, nfb.cetv.fjh());
        this.celf.aal(this.celg);
        int n8 = n3;
        this.celi = new let(sFGuiDarkfall, null, new SFPoint(n6, n8), new SFSize(n7, 26), sFGuiDarkfall.axag, 60);
        this.aal(this.celi);
        int n9 = 24;
        int n10 = 24;
        int n11 = Math.max(60, n4 - 34 - (n9 + 8) - n10);
        this.celj = new let(sFGuiDarkfall, null, new SFPoint(n6, n8 += 34), new SFSize(n7, n11), sFGuiDarkfall.axah, 300);
        this.aal(this.celj);
        this.celk = new lfp((kbr)sFGuiDarkfall, "Notes new", new SFPoint(n6, n8 += n11 + 8), new SFSize(96, n9), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cetr.fjh());
        this.aal(this.celk);
        this.cell = new lfp((kbr)sFGuiDarkfall, "Notes save", new SFPoint(n6 + 96 + 8, n8), new SFSize(96, n9), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cets.fjh());
        this.aal(this.cell);
        this.celm = new lfp((kbr)sFGuiDarkfall, "Notes delete", new SFPoint(n6 + 208, n8), new SFSize(96, n9), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cett.fjh());
        this.aal(this.celm);
        this.celn = new SFComponentText(sFGuiDarkfall, "Notes status", new SFPoint(n6, n8 += n9 + 8), new SFSize(n7, n10), this.cely, "");
        this.aal(this.celn);
        this.celk.pti().aaa(true, this.cema);
        this.cell.pti().aaa(true, this.cemb);
        this.celm.pti().aaa(true, this.cemc);
        this.celc.aaa(this);
    }

    public void aaa(qdy qdy2) {
        int n;
        if (qdy2 == null) {
            return;
        }
        int n2 = qdy2.ceat.length;
        this.celg.bew(n2 != 0);
        this.eie(n2);
        int n3 = n2 == 0 ? 0 : 0;
        for (n = 0; n < this.celh.size(); ++n) {
            qfx qfx2 = (qfx)this.celh.get(n);
            if (n < n2) {
                String[] stringArray = qdy2.ceat[n];
                int n4 = qfs.cbv(stringArray.length > 0 ? stringArray[0] : "-1");
                String string = stringArray.length > 1 ? stringArray[1] : "";
                String string2 = stringArray.length > 2 ? stringArray[2] : "";
                qfx2.aaa(n4, string, string2, this.celz);
                qfx2.ddv(n3);
                n3 += 26;
                continue;
            }
            qfx2.clear();
        }
        n = Math.max(n2 * 26 + 6, this.cele.ovu() - 25);
        this.celf.aak(new SFSize(this.celf.ovt(), n));
    }

    public void aay(int n, String string, String string2) {
        this.celo = n;
        this.celi.pvj().bao(string == null ? "" : string);
        this.celj.pvj().bao(string2 == null ? "" : string2);
        this.bdd("");
    }

    public void eid(int n) {
        if (n == 3) {
            this.uwk();
        }
        this.bdd(nfb.cetx.fjh());
    }

    public void uwi() {
        this.bdd(nfb.cetw.fjh());
    }

    public void uwj() {
        this.bdd(nfb.cetv.fjh());
    }

    void uwk() {
        this.celo = -1;
        this.celi.pvj().bao("");
        this.celj.pvj().bao("");
    }

    void bdd(String string) {
        this.celn.bdx(string == null ? "" : string);
    }

    private void eie(int n) {
        int n2 = Math.max(0, this.celf.ovt());
        while (this.celh.size() < n) {
            qfx qfx2 = new qfx(this.celb, new SFPoint(0, 0), new SFSize(n2, 26));
            this.celf.aal(qfx2);
            this.celh.add(qfx2);
        }
    }

    private static int cbv(String string) {
        try {
            return Integer.parseInt(string.trim());
        }
        catch (NumberFormatException numberFormatException) {
            return -1;
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.celc.initialize();
    }

    @Override
    public void cne() {
        super.cne();
        if (this.celk != null) {
            this.celk.pti().aaa(false, this.cema);
        }
        if (this.cell != null) {
            this.cell.pti().aaa(false, this.cemb);
        }
        if (this.celm != null) {
            this.celm.pti().aaa(false, this.cemc);
        }
        this.celc.abg();
    }
}

