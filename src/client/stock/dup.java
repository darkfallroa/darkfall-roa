// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import spenefett.gamelogic.framework.object.worldevent.SFWorldEventTier;

public class dup {
    private SFWorldEventTier zjm;
    private String DisplayName;
    private boolean Enabled = false;
    private int zjn;
    private int zjo;
    private double zjp;
    private double zjq;
    private double zjr;
    private double zjs;
    private double zjt;
    private List zju = ner.rzj();
    private int zjv = -1;
    private int zjw = -1;
    private float zjx;
    private float zjy;
    private float zjz;
    private float zka;
    private int zkb = 50;
    private float zkc = 0.0f;
    private float zkd = 800.0f;

    public SFWorldEventTier jpp() {
        return this.zjm;
    }

    public void aaa(SFWorldEventTier sFWorldEventTier) {
        this.zjm = sFWorldEventTier;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public void setEnabled(boolean bl) {
        this.Enabled = bl;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
    }

    public int jpq() {
        return this.zjn;
    }

    public void cej(int n) {
        this.zjn = n;
    }

    public int jpr() {
        return this.zjo;
    }

    public void cek(int n) {
        this.zjo = n;
    }

    public double jps() {
        return this.zjp;
    }

    public void aot(float f) {
        this.zjp = (double)f * 60.0;
    }

    public double jpt() {
        return this.zjq;
    }

    public void aou(float f) {
        this.zjq = (double)f * 60.0;
    }

    public double jpu() {
        return this.zjr;
    }

    public void aov(float f) {
        this.zjr = (double)f * 60.0;
    }

    public double jpv() {
        return this.zjs;
    }

    public void aow(float f) {
        this.zjs = (double)f * 60.0;
    }

    public double jpw() {
        return this.zjt;
    }

    public void aox(float f) {
        this.zjt = (double)f * 60.0;
    }

    public List jpx() {
        return this.zju;
    }

    public void aab(duu duu2) {
        this.zju.add(duu2);
    }

    public float jpy() {
        return this.zjx;
    }

    public void aoy(float f) {
        this.zjx = f;
    }

    public float jpz() {
        return this.zjy;
    }

    public void aoz(float f) {
        this.zjy = f;
    }

    public float jqa() {
        return this.zjz;
    }

    public void apa(float f) {
        this.zjz = f;
    }

    public float jqb() {
        return this.zka;
    }

    public void apb(float f) {
        this.zka = f;
    }

    public int jqc() {
        return this.zkb;
    }

    public void cel(int n) {
        this.zkb = n;
    }

    public float jqd() {
        return this.zkc;
    }

    public void apc(float f) {
        this.zkc = f;
    }

    public float jqe() {
        return this.zkd;
    }

    public void apd(float f) {
        this.zkd = f;
    }

    public int jqf() {
        return this.zjn + (int)(Math.random() * (double)(this.zjo - this.zjn + 1));
    }

    public double jqg() {
        return this.zjp + Math.random() * (this.zjq - this.zjp);
    }

    public double jqh() {
        return this.zjr + Math.random() * (this.zjs - this.zjr);
    }

    public int jqi() {
        return this.zjv;
    }

    public void cem(int n) {
        this.zjv = n;
    }

    public int jqj() {
        return this.zjw;
    }

    public void cen(int n) {
        this.zjw = n;
    }

    public boolean jqk() {
        return this.zjv >= 0 && this.zjw >= 0;
    }

    public boolean jql() {
        if (!this.jqk()) {
            return true;
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
        int n = calendar.get(11);
        if (this.zjv <= this.zjw) {
            return n >= this.zjv && n < this.zjw;
        }
        return n >= this.zjv || n < this.zjw;
    }

    public duu jqm() {
        if (this.zju.isEmpty()) {
            return null;
        }
        int n = 0;
        for (Object object : this.zju) {
            n += ((duu)object).jqq();
        }
        if (n <= 0) {
            return (duu)this.zju.get((int)(Math.random() * (double)this.zju.size()));
        }
        int n2 = (int)(Math.random() * (double)n);
        for (duu duu2 : this.zju) {
            if ((n2 -= duu2.jqq()) >= 0) continue;
            return duu2;
        }
        return (duu)this.zju.get(this.zju.size() - 1);
    }
}

