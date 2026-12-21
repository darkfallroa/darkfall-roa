// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ktt {
    private String Name;
    private int fVV;
    private int kKB;
    private int kKC;
    private int kKD;
    private int kKE;
    private boolean eeV = true;

    public ktt() {
    }

    public ktt(ktt ktt2) {
        this.kKB = ktt2.kKB;
        this.kKC = ktt2.kKC;
        this.kKD = ktt2.kKD;
        this.kKE = ktt2.kKE;
        this.fVV = ktt2.fVV;
        this.Name = ktt2.Name;
    }

    public int bTr() {
        return this.fVV;
    }

    public void FJ(int n2) {
        assert (false) : "Not Supported";
        this.fVV = n2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int cgl() {
        return this.kKC;
    }

    public void If(int n2) {
        this.kKC = n2;
    }

    public int cgm() {
        return this.kKB;
    }

    public int cgn() {
        int n2 = this.kKE - this.kKD;
        return n2;
    }

    public void Ig(int n2) {
        this.kKB = n2;
    }

    public int cgo() {
        return this.kKD;
    }

    public void Ih(int n2) {
        this.kKE = this.kKD = n2;
    }

    public boolean isSelected() {
        return this.eeV;
    }

    public void setSelected(boolean bl2) {
        this.eeV = bl2;
    }

    public int cgp() {
        return this.kKE;
    }

    public void Ii(int n2) {
        this.kKE = n2;
    }

    public String toString() {
        return "(Stat) Name = " + this.Name;
    }
}

