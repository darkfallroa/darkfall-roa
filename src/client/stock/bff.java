// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class bff {
    private bfg itt;
    private boolean itu = false;
    private int StageNumber = 0;
    private int itv = 0;
    private double itw = -1.0;
    private double itx = 0.0;
    private double ity = 0.0;
    private double itz = 0.0;
    private int iua = 10;
    private int iub = 5;
    public Map iuc;
    public Map iud = ner.rzk();
    Map iue = ner.rzk();

    public bff(int n, int n2, double d, Map map2, String string, int n3, int n4) {
        this.StageNumber = n;
        this.itx = d * 60.0;
        this.itv = n2;
        this.itt = new bfg(this, string, n3, n4);
        for (Map.Entry entry : map2.entrySet()) {
            this.iud.put((String)entry.getKey(), 100);
            int n5 = SFResourceConstants.aql((String)entry.getKey());
            this.iue.put(n5, (Integer)entry.getValue());
        }
        this.iuc = ner.dwc(this.iua);
    }

    public void abv(double d) {
        this.itw = d;
        this.ity = this.itw + this.itx;
        this.itu = true;
    }

    public boolean dhd() {
        return this.itu;
    }

    public boolean abw(double d) {
        return d > this.ity;
    }

    public int dgv() {
        return this.iub;
    }

    public int dgt() {
        return this.iua;
    }

    public int dhe() {
        return this.StageNumber;
    }

    public int dhf() {
        return this.itv;
    }

    public int arv(int n) {
        return (Integer)this.iue.get(n);
    }

    public boolean arw(int n) {
        return this.iue.containsKey(n);
    }

    public double dhg() {
        return this.ity;
    }

    public double dhh() {
        return this.itw;
    }

    public void reset() {
        this.itw = -1.0;
        this.itu = false;
    }

    public bfg dhi() {
        return this.itt;
    }
}

