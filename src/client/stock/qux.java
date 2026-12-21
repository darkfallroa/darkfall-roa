// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsArenaSize;
import spenefett.gamelogic.framework.object.beneathroots.SFBeneathTheRootsTier;

public class qux {
    private List cjcg = ner.rzj();
    private List cjch = ner.rzj();
    private Map cjci = ner.rzk();
    private double cjcj = 600.0;
    private double cjck = 1200.0;
    private double cjcl = 900.0;
    private double cjcm = 480.0;
    private double cjcn = 90.0;
    private double cjco = 120.0;
    private float cjcp = 0.2f;
    private float cjcq = 5.0f;
    private float cjcr = 50.0f;
    private int cjcs = 24;
    private String cjct = "r_Beneath Roots Storm Marker";
    private double cjcu = 480.0;
    private float cjcv = 0.15f;
    private double cjcw = 0.5;
    private double cjcx = 10.0;
    private double cjcy = 100.0;
    private double cjcz = 50.0;
    private double cjda = 30.0;
    private int cjdb = 5;
    private int cjdc = 0;
    private float cjdd = -1.0f;
    private int cjde = 1000;
    private int cjdf = 32;
    private int cjdg = 5;
    private List cjdh = ner.rzj();

    public qux() {
        this.cjdh.add(new qva("Unranked", 0, 999, 1.0f));
        this.cjdh.add(new qva("Bronze", 1000, 1299, 1.0f));
        this.cjdh.add(new qva("Silver", 1300, 1599, 1.15f));
        this.cjdh.add(new qva("Gold", 1600, 1899, 1.3f));
        this.cjdh.add(new qva("Platinum", 1900, Integer.MAX_VALUE, 1.5f));
    }

    public List vpa() {
        return this.cjcg;
    }

    public void aaa(quw quw2) {
        this.cjcg.add(quw2);
    }

    public quw eny(int n) {
        for (quw quw2 : this.cjcg) {
            if (quw2.vnr() != n) continue;
            return quw2;
        }
        return null;
    }

    public List vpb() {
        return this.cjch;
    }

    public void aab(qvf qvf2) {
        this.cjch.add(qvf2);
    }

    public Map vpc() {
        return this.cjci;
    }

    public void aaa(String string, qvd qvd2) {
        this.cjci.put(string.toUpperCase(), qvd2);
    }

    public qvf aaa(SFBeneathTheRootsTier sFBeneathTheRootsTier, SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        for (qvf qvf2 : this.cjch) {
            if (qvf2.vrp() != sFBeneathTheRootsTier || qvf2.vns() != sFBeneathTheRootsArenaSize) continue;
            return qvf2;
        }
        return null;
    }

    public List aab(SFBeneathTheRootsArenaSize sFBeneathTheRootsArenaSize) {
        ArrayList arrayList = ner.rzj();
        for (quw quw2 : this.cjcg) {
            if (quw2.vns() != sFBeneathTheRootsArenaSize) continue;
            arrayList.add(quw2);
        }
        return arrayList;
    }

    public double vpd() {
        return this.cjcj;
    }

    public void bde(float f) {
        this.cjcj = (double)f * 60.0;
    }

    public double vpe() {
        return this.cjck;
    }

    public void bdf(float f) {
        this.cjck = (double)f * 60.0;
    }

    public double vpf() {
        return this.cjcl;
    }

    public void bdg(float f) {
        this.cjcl = (double)f * 60.0;
    }

    public double vpg() {
        return this.cjcm;
    }

    public void bdh(float f) {
        this.cjcm = (double)f * 60.0;
    }

    public double vph() {
        return this.cjcn;
    }

    public void bdi(float f) {
        this.cjcn = (double)f * 60.0;
    }

    public double vpi() {
        return this.cjco;
    }

    public void bdj(float f) {
        this.cjco = (double)f * 60.0;
    }

    public float vpj() {
        return this.cjcp;
    }

    public void bdk(float f) {
        this.cjcp = f;
    }

    public float vpk() {
        return this.cjcq;
    }

    public void bdl(float f) {
        this.cjcq = f;
    }

    public float vpl() {
        return this.cjcr;
    }

    public void bdm(float f) {
        this.cjcr = f;
    }

    public int vpm() {
        return this.cjcs;
    }

    public void enz(int n) {
        this.cjcs = n;
    }

    public String vpn() {
        return this.cjct;
    }

    public void cfa(String string) {
        this.cjct = string;
    }

    public double vpo() {
        return this.cjcu;
    }

    public void bdn(float f) {
        this.cjcu = (double)f * 60.0;
    }

    public float vpp() {
        return this.cjcv;
    }

    public void bdo(float f) {
        this.cjcv = f;
    }

    public double vpq() {
        return this.cjcw;
    }

    public void bdp(float f) {
        this.cjcw = f;
    }

    public double vpr() {
        return this.cjcx;
    }

    public void ald(double d) {
        this.cjcx = d;
    }

    public double vps() {
        return this.cjcy;
    }

    public void ale(double d) {
        this.cjcy = d;
    }

    public double vpt() {
        return this.cjcz;
    }

    public void alf(double d) {
        this.cjcz = d;
    }

    public double vpu() {
        return this.cjda;
    }

    public void alg(double d) {
        this.cjda = d;
    }

    public int vpv() {
        return this.cjdb;
    }

    public void eoa(int n) {
        this.cjdb = n;
    }

    public int vpw() {
        return this.cjdc;
    }

    public void eob(int n) {
        this.cjdc = n;
    }

    public float vpx() {
        return this.cjdd;
    }

    public void bdq(float f) {
        this.cjdd = f;
    }

    public int vpy() {
        return this.cjde;
    }

    public void eoc(int n) {
        this.cjde = n;
    }

    public int vpz() {
        return this.cjdf;
    }

    public void eod(int n) {
        this.cjdf = n;
    }

    public int vqa() {
        return this.cjdg;
    }

    public void eoe(int n) {
        this.cjdg = n;
    }

    public List vqb() {
        return this.cjdh;
    }

    public void ahh(List list) {
        this.cjdh = list;
    }

    public qva eof(int n) {
        for (qva qva2 : this.cjdh) {
            if (n < qva2.vql() || n > qva2.vqm()) continue;
            return qva2;
        }
        if (!this.cjdh.isEmpty()) {
            return (qva)this.cjdh.get(this.cjdh.size() - 1);
        }
        return null;
    }

    public double vqc() {
        return this.cjcj + Math.random() * (this.cjck - this.cjcj);
    }
}

