// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iyk
extends kay {
    private static final int civn = 60;
    private static final int civo = 6;
    private static final int civp = 368;
    private static final int civq = 30;
    private static final int clmu = 22;
    private static final int cuuu = 10;
    private List ccyb = ner.rzj();
    SFGuiDarkfall amkp;
    private SFSize erd;
    private SFComponentText civr;
    private iya assb;
    private kvo assc;
    private List assd = ner.rzj();
    private nkh civs;
    private int assf;
    private int assg;
    private int assh = 1;
    private int assi;
    private int assj = 6;
    private int assk = 0;
    private boolean assl = false;
    private String awba = "";
    private int afnb = 4;
    private final Map ccyc = ner.rzk();
    private final kwy civt = new kwz(new kbp("Ariel", 8, 700, false), new SFColorRGBA(new Color(58, 42, 26)), SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy clmv = new kwz(new kbp("Ariel", 9, 600, false), new SFColorRGBA(new Color(92, 70, 45)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final kwy clmw = new kwz(new kbp("Ariel", 11, 800, false), new SFColorRGBA(new Color(58, 42, 26)), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false);
    private final ndk assm = new iyl(this);
    private final Comparator civu = new iym(this);
    private final Comparator civv = new iyn(this);

    public iyk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kwt kwt2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.amkp = sFGuiDarkfall;
        this.erd = sFSize;
        this.assb = new iya(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, kwt2);
        this.aal(this.assb);
        this.civr = new SFComponentText(sFGuiDarkfall, null, new SFPoint(0, 368), new SFSize(60, 18), this.civt, nfb.ciwz.fjh().toUpperCase());
        this.aal(this.civr);
        this.civs = new nkh(60, 4, "gui/background/task_item_background.dds", false, false);
        this.yjf();
        this.bde(this.assl);
        this.nps();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdf(true);
    }

    @Override
    public void cne() {
        this.bdf(false);
        this.npr();
        super.cne();
    }

    public void setMode(int n) {
        if (this.afnb == n) {
            return;
        }
        this.afnb = n;
        this.assh = 1;
        this.bde(false);
    }

    public static boolean aaa(cce cce2) {
        return jrw.aaf(cce2);
    }

    int aab(cce cce2) {
        Integer n = (Integer)this.ccyc.get(cce2.ID);
        if (n != null) {
            return n;
        }
        int n2 = cce2.AvailabilityTimeWindow > 0L ? qbc.aai(cce2.ID, cce2.ofp) : -1;
        this.ccyc.put(cce2.ID, n2);
        return n2;
    }

    public int npn() {
        return this.ccyb.isEmpty() ? -1 : ((cce)this.ccyb.get((int)0)).ID;
    }

    public void dag(int n) {
        this.assb.dah(n);
        for (int i = 0; i < this.ccyb.size(); ++i) {
            if (((cce)this.ccyb.get((int)i)).ID != n) continue;
            this.dai(i / this.assj + 1);
            return;
        }
    }

    private boolean aac(cce cce2) {
        if (!jrw.aab(cce2, this.afnb)) {
            return false;
        }
        if (this.afnb != 2 && cce2.fft && !cce2.Repeatable) {
            return false;
        }
        if (qbc.acq(cce2.AvailabilityTimeWindow) || qbc.acv(cce2.AvailabilityTimeWindow)) {
            long l = eak.aab(System.currentTimeMillis(), cce2.AvailabilityTimeWindow);
            long l2 = eak.aab(cce2.ofo, cce2.AvailabilityTimeWindow);
            if (l2 != l) {
                return false;
            }
        }
        return true;
    }

    private boolean aad(cce cce2) {
        if (!this.assl || this.awba.isEmpty()) {
            return true;
        }
        String string = this.awba.toLowerCase();
        return cce2.fkl().toLowerCase().contains(string) || cce2.fkm().toLowerCase().contains(string) || cce2.fkn().toLowerCase().contains(string);
    }

    private boolean npo() {
        return this.afnb == 4 || this.afnb == 5;
    }

    private void ulx() {
        this.ccyb = ner.rzj();
        Map map2 = this.lyu().aogo.ons();
        for (cce cce2 : map2.values()) {
            if (cce2 == null || !this.aac(cce2) || !this.aad(cce2)) continue;
            this.ccyb.add(cce2);
        }
        Collections.sort(this.ccyb, this.npo() ? this.civu : this.civv);
        this.assi = this.ccyb.size();
        this.assk = this.assi / this.assj;
        if (this.assi % this.assj > 0) {
            ++this.assk;
        }
        if (this.assh > this.assk) {
            this.assh = Math.max(1, this.assk);
        }
    }

    public void npl() {
        this.ulx();
        this.assb.acd(this.npp());
    }

    public void bbm(String string) {
        this.assl = true;
        this.awba = string != null ? string : "";
        this.assh = 1;
        this.ulx();
        this.assb.acd(this.npp());
        this.npq();
        this.nps();
    }

    private void npm() {
        for (iyp iyp2 : this.assd) {
            boolean bl = iyp2.aopg == this.assh;
            iyp2.aab(bl ? this.clmw : this.clmv);
            if (!bl || this.assc == null) continue;
            this.assc.ahl(iyp2.ovn() + 6, this.assc.ovo());
        }
    }

    void dai(int n) {
        this.assh = n;
        this.bde(this.assl);
    }

    public void bde(boolean bl) {
        this.assl = bl;
        if (!bl) {
            this.awba = "";
        }
        this.npl();
        this.npq();
        this.nps();
    }

    private List npp() {
        int n = this.assj * this.assh;
        int n2 = n - this.assj;
        if (n > this.ccyb.size()) {
            n = this.ccyb.size();
        }
        if (n2 > n) {
            n2 = n;
        }
        ArrayList arrayList = ner.dwb(15);
        arrayList.addAll(this.ccyb.subList(n2, n));
        return arrayList;
    }

    private List npq() {
        ArrayList arrayList = ner.rzj();
        this.assf = sfm.acp(this.assh, this.assk, 10);
        this.assg = sfm.acq(this.assh, this.assk, 10);
        for (int i = this.assf; i <= this.assg; ++i) {
            arrayList.add(i);
        }
        return arrayList;
    }

    private void yjf() {
        this.assc = new kvo((kbr)this.amkp, null, new SFPoint(0, 385), new SFSize(18, 2), this.civs);
        this.assc.abw(new SFColorRGBA(0.35f, 0.25f, 0.14f, 0.9f));
        this.aal(this.assc);
        for (int i = 0; i < 10; ++i) {
            iyp iyp2 = new iyp(this, this.amkp, null, new SFPoint(0, 368), new SFSize(30, 22), this.clmv, "", 0);
            this.assd.add(iyp2);
            iyp2.ova().aaa(true, new iyo(this, iyp2));
            this.aal(iyp2);
        }
    }

    public void npr() {
        for (iyp iyp2 : this.assd) {
            iyp2.bdx("");
            iyp2.aopg = 0;
        }
    }

    private void nps() {
        List list = this.npq();
        int n = (this.erd.W - list.size() * 30) / 2 + 30;
        this.npr();
        this.civr.ahl(n - 68, 368);
        int n2 = 0;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (n2 >= this.assd.size()) break;
            iyp iyp2 = (iyp)this.assd.get(n2);
            iyp2.bdx(String.valueOf(n3));
            iyp2.aopg = n3;
            iyp2.ahl(n, 368);
            if (n3 == this.assh) {
                this.assc.ahl(n + 6, 385);
            }
            n += 30;
            ++n2;
        }
        this.assc.bew(this.assk < 1);
        this.civr.bew(this.assk < 1);
        this.npm();
    }

    private SFGuiManagerDarkfall lyu() {
        return this.amkp.mfz();
    }

    private void bdf(boolean bl) {
        this.lyu().aogo.onx().aaa(bl, this.assm);
    }
}

