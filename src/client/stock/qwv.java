// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGamelogicInfo;

public class qwv {
    private boolean cjrb = false;
    private float cjrc = 0.0f;
    private float cjrd = 0.0f;
    private List cjre = ner.rzj();
    private List cjrf = ner.rzj();
    private boolean cjrg = false;
    private boolean cjrh = false;
    private float cjri = 1.0f;
    private float cjrj = 1.0f;
    private float cjrk = 0.0f;
    private float cjrl = 0.0f;
    private float cjrm = 1.0f;
    private List cjrn = ner.rzj();
    private List cjro = ner.rzj();
    private List cnlh = ner.rzj();

    public boolean vui() {
        return this.cjrb;
    }

    public void buj(boolean bl) {
        this.cjrb = bl;
    }

    public void bea(float f) {
        this.cjrc = f;
    }

    public void beb(float f) {
        this.cjrd = f;
    }

    public List vuj() {
        return this.cjre;
    }

    public List vuk() {
        return this.cjrf;
    }

    public float epg(int n) {
        return this.aaa(this.cjre, n, this.cjrc);
    }

    public float eph(int n) {
        return this.aaa(this.cjrf, n, this.cjrd);
    }

    private float aaa(List list, int n, float f) {
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            nhz nhz2 = (nhz)list.get(i);
            if (!SFGamelogicInfo.sby().adz(n, (Integer)nhz2.bszv)) continue;
            return ((Float)nhz2.bszw).floatValue();
        }
        return f;
    }

    public boolean vul() {
        return this.cjrg;
    }

    public void buk(boolean bl) {
        this.cjrg = bl;
    }

    public boolean vum() {
        return this.cjrh;
    }

    public void bul(boolean bl) {
        this.cjrh = bl;
    }

    public float vun() {
        return this.cjri;
    }

    public void bec(float f) {
        this.cjri = f;
    }

    public float vuo() {
        return this.cjrj;
    }

    public void bed(float f) {
        this.cjrj = f;
    }

    public float vup() {
        return this.cjrk;
    }

    public void bee(float f) {
        this.cjrk = f;
    }

    public float vuq() {
        return this.cjrl;
    }

    public void bef(float f) {
        this.cjrl = f;
    }

    public List vur() {
        return this.cjrn;
    }

    public float epi(int n) {
        return this.aaa(this.cjrn, n, 1.0f);
    }

    public float vus() {
        return this.cjrm;
    }

    public void beg(float f) {
        this.cjrm = f;
    }

    public List vut() {
        return this.cjro;
    }

    public float beh(float f) {
        float f2 = -1.0f;
        float f3 = 1.0f;
        int n = this.cjro.size();
        for (int i = 0; i < n; ++i) {
            nhz nhz2 = (nhz)this.cjro.get(i);
            float f4 = ((Float)nhz2.bszv).floatValue();
            if (!(f >= f4) || !(f4 > f2)) continue;
            f2 = f4;
            f3 = ((Float)nhz2.bszw).floatValue();
        }
        return f3;
    }

    public List wwe() {
        return this.cnlh;
    }

    public float bfk(float f) {
        float f2 = -1.0f;
        float f3 = 0.0f;
        float f4 = -1.0f;
        float f5 = 0.0f;
        int n = this.cnlh.size();
        for (int i = 0; i < n; ++i) {
            nhz nhz2 = (nhz)this.cnlh.get(i);
            float f6 = ((Float)nhz2.bszv).floatValue();
            if (f6 <= f && f6 > f2) {
                f2 = f6;
                f3 = ((Float)nhz2.bszw).floatValue();
            }
            if (!(f6 > f) || !(f4 < 0.0f) && !(f6 < f4)) continue;
            f4 = f6;
            f5 = ((Float)nhz2.bszw).floatValue();
        }
        if (f2 < 0.0f) {
            return 0.0f;
        }
        if (f4 < 0.0f) {
            return f3;
        }
        return f3 + (f - f2) / (f4 - f2) * (f5 - f3);
    }

    public String toString() {
        return "SFItemDurabilityConfigurationInfo{EffectivenessScalingEnabled=" + this.cjrb + ", DefaultMaxPowerReduction=" + this.cjrc + ", DefaultScalingStartLossFraction=" + this.cjrd + ", MaxPowerReductionOverrides=" + this.cjre.size() + ", ScalingStartOverrides=" + this.cjrf.size() + ", RepairServiceEnabled=" + this.cjrg + ", RepairWearEnabled=" + this.cjrh + ", RepairCostMultiplier=" + this.cjri + ", MinimumRepairCost=" + this.cjrj + ", RepairWearFraction=" + this.cjrk + ", WornOutFloorFraction=" + this.cjrl + ", RepairRateLimitSeconds=" + this.cjrm + ", RepairCostTierMultipliers=" + this.cjrn.size() + ", RankCostMultipliers=" + this.cjro.size() + ", EnchantMaterialValues=" + this.cnlh.size() + "}";
    }
}

