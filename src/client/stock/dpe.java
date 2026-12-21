// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dpe {
    private String Name = "NoName";
    private String kyl = "NoMeshName";
    private SFVector3 ymo = new SFVector3();
    private dpk ymp = null;
    private dpj ymq = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String getMeshName() {
        return this.kyl;
    }

    public void setMeshName(String string) {
        this.kyl = string;
    }

    public SFVector3 jdz() {
        return this.ymo;
    }

    public void afl(SFVector3 sFVector3) {
        this.ymo = sFVector3;
    }

    public dpk jea() {
        return this.ymp;
    }

    public void aaa(dpk dpk2) {
        this.ymp = dpk2;
    }

    public dpj jeb() {
        return this.ymq;
    }

    public void aaa(dpj dpj2) {
        this.ymq = dpj2;
    }
}

