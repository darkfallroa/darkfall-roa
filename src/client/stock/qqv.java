// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qqv
extends kay {
    private static final int cheq = 4;
    private static final int cher = 18;
    private static final int ches = 16;
    private static final int chet = 80;
    private static final int cheu = 60;
    private static final int chev = 148;
    private static final int chew = 24;
    public static final int chex = 46;
    final lez chfa;
    final lfp chfb;
    private final lfp chfc;
    private final SFComponentText[] chfd;
    final ldl chfe;
    List chff = new ArrayList();
    private List abvb = new ArrayList();
    boolean chfg;
    int arxl;
    boolean chfh = true;
    private final Calendar chfi = Calendar.getInstance();
    boolean chdq;
    private final ndk chfj = new qqw(this);
    private final ndk chfk = new qqx(this);
    private final ndk chfl = new qqy(this);
    private final ndk chfm = new qqz(this);
    private final ndk chfn = new qra(this);
    private final ndk chfo = new qrb(this);
    private final ndk chfp = new qrc(this);
    private final ndk chfq = new qrd(this);

    private static String yne() {
        return nfb.cyad.fjh();
    }

    private static String ynf() {
        return nfb.cyae.fjh();
    }

    public qqv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        int n = Math.max(0, sFSize.W - 4 - 148);
        this.chfa = new lez((kbr)sFGuiDarkfall, null, new SFPoint(4, 4), new SFSize(n, 18), sFGuiDarkfall.awys, nfb.cxzz.fjh());
        this.aal(this.chfa);
        this.chfa.pti().aaa(true, this.chfj);
        this.chfb = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(sFSize.W - 4 - 80, 4), new SFSize(80, 18), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cyab.fjh());
        this.aal(this.chfb);
        this.chfb.pti().aaa(true, this.chfk);
        this.chfc = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(sFSize.W - 4 - 80 - 4 - 60, 4), new SFSize(60, 18), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.cyaa.fjh());
        this.aal(this.chfc);
        this.chfc.pti().aaa(true, this.chfl);
        this.chfe = new ldl(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.awzw, SFDimension.VERTICAL, this.chfm, this.chfn, this.chfq, this.chfo, this.chfp);
        this.aal(this.chfe);
        this.chfd = new SFComponentText[qqv.ekf(sFSize.H) + 24];
        for (int i = 0; i < this.chfd.length; ++i) {
            this.chfd[i] = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sie.aba(sFGuiDarkfall), "");
            this.aal(this.chfd[i]);
        }
    }

    public void btq(boolean bl) {
        this.chdq = bl;
        this.chfa.bga(!bl);
    }

    public void bts(boolean bl) {
        this.chfa.bgn(bl);
    }

    public void acg(List list) {
        this.abvb = list == null ? new ArrayList() : list;
        this.vhg();
    }

    void vhg() {
        this.chff = this.chfg ? this.lyt().mfz().aogl.vhd() : this.vhh();
        this.czp(this.chfh ? Integer.MAX_VALUE : this.arxl);
    }

    private List vhh() {
        ArrayList<CallSite> arrayList = new ArrayList<CallSite>(this.abvb.size());
        int n = this.abvb.size();
        for (int i = 0; i < n; ++i) {
            qqj qqj2 = (qqj)this.abvb.get(i);
            arrayList.add((CallSite)((Object)(this.acz(qqj2.chda) + " " + qqj2.chdc)));
        }
        return arrayList;
    }

    private String acz(long l) {
        this.chfi.setTimeInMillis(l);
        return "[" + qqv.eke(this.chfi.get(11)) + ":" + qqv.eke(this.chfi.get(12)) + ":" + qqv.eke(this.chfi.get(13)) + "]";
    }

    private static String eke(int n) {
        return n < 10 ? "0" + n : Integer.toString(n);
    }

    void czp(int n) {
        int n2 = Math.max(0, this.vhi() - this.vhj());
        if (n > n2) {
            n = n2;
        }
        if (n < 0) {
            n = 0;
        }
        this.arxl = n;
        this.chfh = !this.chfg && this.arxl >= n2;
        this.chfe.aip(this.vhi(), this.arxl);
        this.vhk();
    }

    private int vhi() {
        return this.chff.size() * 16;
    }

    int vhj() {
        return Math.max(16, this.ovu() - 30);
    }

    private static int ekf(int n) {
        int n2 = n - 30;
        return Math.max(1, n2 / 16);
    }

    private void vhk() {
        int n = ((SFGuiDarkfall)this.axfv).awzw.bbni.btyc.W;
        int n2 = 26;
        int n3 = this.vhj();
        this.chfe.aaj(this.ovt() - n, n2, n, n3);
        int n4 = Math.max(0, this.ovt() - 4 - n - 4);
        int n5 = Math.min(this.chfd.length, qqv.ekf(this.ovu()));
        int n6 = this.arxl / 16;
        boolean bl = this.chff.isEmpty();
        for (int i = 0; i < this.chfd.length; ++i) {
            if (i >= n5) {
                this.chfd[i].bew(true);
                continue;
            }
            this.chfd[i].aaj(4, n2 + i * 16, n4, 16);
            this.chfd[i].bew(false);
            if (bl) {
                this.chfd[i].bdx(i == 0 ? (this.chfg ? qqv.ynf() : qqv.yne()) : "");
                continue;
            }
            int n7 = n6 + i;
            this.chfd[i].bdx(n7 < this.chff.size() ? (String)this.chff.get(n7) : "");
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.czp(this.chfh ? Integer.MAX_VALUE : this.arxl);
    }

    @Override
    public void lzw() {
        super.lzw();
        int n = Math.max(0, this.ovt() - 4 - 148);
        this.chfa.aaj(4, 4, n, 18);
        this.chfb.aaj(this.ovt() - 4 - 80, 4, 80, 18);
        this.chfc.aaj(this.ovt() - 4 - 80 - 4 - 60, 4, 60, 18);
        this.czp(this.chfh ? Integer.MAX_VALUE : this.arxl);
    }

    @Override
    public boolean cww(int n) {
        if (n == 0) {
            return true;
        }
        this.czp(this.arxl - n * 16);
        return true;
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }
}

