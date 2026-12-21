// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fhb
extends fgl {
    private SFGUID ahji = null;
    private SFVector3 etk = null;
    private int ahjk = 0;
    private String afss = null;
    private SFGUID lux = null;
    private String luy = null;

    public SFGUID kzp() {
        return this.ahji;
    }

    public void bhe(SFGUID sFGUID) {
        this.ahji = sFGUID;
    }

    public SFVector3 kzq() {
        return this.etk;
    }

    public void agy(SFVector3 sFVector3) {
        this.etk = sFVector3;
    }

    public int kzr() {
        return this.ahjk;
    }

    public void cmy(int n) {
        this.ahjk = n;
    }

    public String kzs() {
        return this.afss;
    }

    public void avf(String string) {
        this.afss = string;
    }

    public SFGUID kzt() {
        return this.lux;
    }

    public void bhf(SFGUID sFGUID) {
        this.lux = sFGUID;
    }

    public String kzu() {
        return this.luy;
    }

    public void avg(String string) {
        this.luy = string;
    }

    fhb() {
        super(20006);
    }
}

