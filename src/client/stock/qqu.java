// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qqu
extends kay {
    public static final int chek = 10;
    private static final int chei = 22;
    private static final int cvrc = 26;
    private static final int cvrd = 70;
    private final SFComponentText chen;
    private final kvo cvre;
    private final qqs[] cheo = new qqs[10];
    private final kvo cvrf;
    private final SFComponentText cvrg;
    private final SFComponentText cvrh;
    private int kym;

    public qqu(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.chen = sie.aaa(sFGuiDarkfall, this, sie.aaz(sFGuiDarkfall), "");
        this.cvre = sie.aaa(sFGuiDarkfall, this, sjj.cwbu);
        for (int i = 0; i < this.cheo.length; ++i) {
            this.cheo[i] = new qqs(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(Math.max(1, sFSize.W), 24));
            this.aal(this.cheo[i]);
            this.cheo[i].bew(true);
        }
        this.cvrf = sie.aaa(sFGuiDarkfall, this, sjj.cwcw);
        this.cvrg = sie.aaa(sFGuiDarkfall, this, sie.aay(sFGuiDarkfall), nfb.cxzs.fjh());
        this.cvrh = sie.aaa(sFGuiDarkfall, this, sie.abd(sFGuiDarkfall), nfb.cxzt.fjh());
        this.mrg();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    public int ynd() {
        return this.kym == 0 ? 92 : 22 + this.kym * 26;
    }

    private void mrg() {
        int n = this.ovt();
        this.chen.aaj(0, 0, n, 18);
        sie.aaa(this.cvre, 0, 18, n, 1);
        for (int i = 0; i < this.cheo.length; ++i) {
            this.cheo[i].ahm(Math.max(1, n), 24);
            this.cheo[i].ahl(0, 22 + i * 26);
        }
        sie.aaa(this.cvrf, 0, 24, n, 64);
        this.cvrg.aaj(0, 34, n, 18);
        this.cvrh.aaj(0, 56, n, 18);
    }

    public void aaa(List list, boolean bl, String string, int n) {
        int n2;
        this.kym = n2 = list == null ? 0 : Math.min(list.size(), this.cheo.length);
        this.chen.bdx(nfb.cxzr.fjh().replace("%1", String.valueOf(n2)));
        boolean bl2 = n2 == 0;
        this.cvrf.bew(!bl2);
        this.cvrg.bew(!bl2);
        this.cvrh.bew(!bl2);
        for (int i = 0; i < this.cheo.length; ++i) {
            if (i >= n2) {
                this.cheo[i].clear();
                this.cheo[i].bew(true);
                continue;
            }
            qqi qqi2 = (qqi)list.get(i);
            if (qqi2.chcu) {
                this.cheo[i].aaa(qqi2.chcq, qqi2.chcr, qqi2.chcs, qqi2.chct);
            } else {
                this.cheo[i].aaa(qqi2.chcp, qqi2.chcq, qqi2.chcr, qqi2.chcs, qqi2.chct);
            }
            this.cheo[i].btr(qqi2.chcu ? !bl : bl && !qqi2.chcs);
            this.cheo[i].bew(false);
        }
    }
}

