// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class acv {
    private String ahw = null;
    private String ahx = null;
    private List ahy = ner.rzj();
    private List ahz = ner.rzj();

    public String abm() {
        return this.ahw;
    }

    public void aai(String string) {
        this.ahw = string;
    }

    public String abn() {
        return this.ahx;
    }

    public void aaj(String string) {
        this.ahx = string;
    }

    public List abo() {
        return this.ahz;
    }

    public void aaa(cgg cgg2) {
        this.ahz.add(cgg2);
    }

    public void abp() {
        this.ahz.clear();
    }

    public void aaa(duz duz2) {
        this.ahy.add(duz2);
    }

    public List abq() {
        return this.ahy;
    }

    public void abr() {
        this.ahy.clear();
    }

    public void abs() {
        this.ahw = null;
        this.ahx = null;
        this.ahy.clear();
    }
}

