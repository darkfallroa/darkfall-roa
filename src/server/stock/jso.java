// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class jso {
    private String Name = "NoName";
    private String afr = "NoMeshName";
    private SFVector3 jPI = new SFVector3();
    private bly jPJ = null;
    private igx jPK = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String getMeshName() {
        return this.afr;
    }

    public void setMeshName(String string) {
        this.afr = string;
    }

    public SFVector3 bUd() {
        return this.jPI;
    }

    public void cF(SFVector3 sFVector3) {
        this.jPI = sFVector3;
    }

    public bly bUe() {
        return this.jPJ;
    }

    public void b(bly bly2) {
        this.jPJ = bly2;
    }

    public igx bUf() {
        return this.jPK;
    }

    public void b(igx igx2) {
        this.jPK = igx2;
    }
}

