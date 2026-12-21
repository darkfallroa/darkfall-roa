// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ccr {
    private double ohb = 30.0;
    private float ohc = 30.0f;
    private float ohd = 0.5f;
    private float ohe = 5.0f;
    private boolean ohf = false;
    private boolean ohg = false;
    private boolean ohh = false;
    private boolean cnla = false;
    private boolean ohi = true;
    private List ohj = ner.rzj();
    private boolean cjqy = false;
    private float cjqz = 0.0f;
    private int cjra = -1;
    private boolean cnlb = true;
    private boolean cnlc = true;

    public double flp() {
        return this.ohb;
    }

    public void adu(double d) {
        this.ohb = d;
    }

    public float flq() {
        return this.ohc;
    }

    public void ahd(float f) {
        this.ohc = f;
    }

    public float flr() {
        return this.ohd;
    }

    public void ahe(float f) {
        this.ohd = f;
    }

    public float fls() {
        return this.ohe;
    }

    public void ahf(float f) {
        this.ohe = f;
    }

    public List flt() {
        return this.ohj;
    }

    public boolean flu() {
        return this.ohf;
    }

    public void akp(boolean bl) {
        this.ohf = bl;
    }

    public boolean flv() {
        return this.ohg;
    }

    public void akq(boolean bl) {
        this.ohg = bl;
    }

    public boolean flw() {
        return this.ohh;
    }

    public void akr(boolean bl) {
        this.ohh = bl;
    }

    public boolean wvq() {
        return this.cnla;
    }

    public void bwn(boolean bl) {
        this.cnla = bl;
    }

    public void aks(boolean bl) {
        this.ohi = bl;
    }

    public boolean flx() {
        return this.ohi;
    }

    public boolean vuf() {
        return this.cjqy;
    }

    public void bui(boolean bl) {
        this.cjqy = bl;
    }

    public float vug() {
        return this.cjqz;
    }

    public void bdz(float f) {
        this.cjqz = f;
    }

    public int vuh() {
        return this.cjra;
    }

    public void epf(int n) {
        this.cjra = n;
    }

    public boolean wvr() {
        return this.cnlb;
    }

    public void bwo(boolean bl) {
        this.cnlb = bl;
    }

    public boolean wvs() {
        return this.cnlc;
    }

    public void bwp(boolean bl) {
        this.cnlc = bl;
    }

    public String toString() {
        return "SFDurabilityLossOnGankConfigurationInfo{TimeSinceItemLastAttachedInSeconds=" + this.ohb + ", DurabilityLossOnGankCooldownInSeconds=" + this.ohc + ", DurabilityFractionLostOnGank=" + this.ohd + ", DefaultMinimumDurability=" + this.ohe + ", EnabledInYellowTile=" + this.ohf + ", EnabledInRedTile=" + this.ohg + ", EnabledInBlueTile=" + this.ohh + ", EnabledInForeignCapitalTile=" + this.cnla + ", UseFractionOfCurrentDurabilityStrategy=" + this.ohi + ", ResourceTypeXMinimumDurabilityPairList=" + String.valueOf(this.ohj) + ", DestroyEnabled=" + this.cjqy + ", DestroyChanceOnDeath=" + this.cjqz + ", MaxItemsDestroyedPerDeath=" + this.cjra + ", DestroyOnlyOnPvpDeath=" + this.cnlb + ", SpareGearOnAllyKill=" + this.cnlc + "}";
    }
}

