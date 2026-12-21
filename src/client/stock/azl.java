// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class azl {
    private int hfv;
    private int hfw;
    private float hfx;
    private int asm;

    public int chf() {
        return this.hfv;
    }

    public void aof(int n) {
        this.hfv = n;
    }

    public int chg() {
        return this.hfw;
    }

    public void aog(int n) {
        this.hfw = n;
    }

    public float chh() {
        return this.hfx;
    }

    public void acf(float f) {
        this.hfx = f;
    }

    public int agy() {
        return this.asm;
    }

    public void abz(int n) {
        this.asm = n;
    }

    public String toString() {
        return "SFEnchantableGemInfo{GemResourceType=" + this.hfv + ", TargetGemResourceType=" + this.hfw + ", MaxQuality=" + this.hfx + "}";
    }
}

