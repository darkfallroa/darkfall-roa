// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class adt {
    private String Name;
    private int asm;
    private int aso;
    private int asp;
    private int asq;
    private int asr;
    private boolean ass = true;

    public adt() {
    }

    public adt(adt adt2) {
        this.aso = adt2.aso;
        this.asp = adt2.asp;
        this.asq = adt2.asq;
        this.asr = adt2.asr;
        this.asm = adt2.asm;
        this.Name = adt2.Name;
    }

    public int agy() {
        return this.asm;
    }

    public void abz(int n) {
        assert (false) : "Not Supported";
        this.asm = n;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int aha() {
        return this.asp;
    }

    public void aca(int n) {
        this.asp = n;
    }

    public int ahb() {
        return this.aso;
    }

    public int ahc() {
        int n = this.asr - this.asq;
        return n;
    }

    public void acb(int n) {
        this.aso = n;
    }

    public int ahd() {
        return this.asq;
    }

    public void acc(int n) {
        this.asr = this.asq = n;
    }

    public boolean ahe() {
        return this.ass;
    }

    public void aap(boolean bl) {
        this.ass = bl;
    }

    public int ahf() {
        return this.asr;
    }

    public void acd(int n) {
        this.asr = n;
    }

    public String toString() {
        return "(Stat) Name = " + this.Name;
    }
}

