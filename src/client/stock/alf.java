// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class alf {
    private SFPoint erc;
    private SFSize erd;
    private boolean ere;
    private String erf;
    private String erg;
    private float erh;
    private boolean eri;
    private boolean erj;

    public alf(SFPoint sFPoint, SFSize sFSize, String string, String string2, boolean bl, float f, boolean bl2, boolean bl3) {
        if (string.isEmpty()) {
            nhv.aav(5, this.getClass().getName(), "Window persistent name is blank. Cancelled creation.");
            return;
        }
        this.erc = sFPoint;
        this.erd = sFSize;
        this.erf = string;
        this.erg = string2;
        this.ere = bl;
        this.erh = f;
        this.eri = bl2;
        this.erj = bl3;
    }

    public SFPoint bic() {
        return this.erc;
    }

    public SFSize bid() {
        return this.erd;
    }

    public String bie() {
        return this.erf;
    }

    public String bif() {
        return this.erg;
    }

    public boolean big() {
        return this.ere;
    }

    public float bih() {
        return this.erh;
    }

    public boolean bii() {
        return this.eri;
    }

    public boolean bij() {
        return this.erj;
    }

    public void aac(SFPoint sFPoint) {
        this.erc = sFPoint;
    }

    public void aaa(SFSize sFSize) {
        this.erd = sFSize;
    }

    public void ads(String string) {
        this.erf = string;
    }

    public void adt(String string) {
        this.erg = string;
    }

    public void aec(boolean bl) {
        this.ere = bl;
    }

    public void abf(float f) {
        this.erh = f;
    }

    public void aed(boolean bl) {
        this.eri = bl;
    }

    public void aee(boolean bl) {
        this.erj = bl;
    }
}

