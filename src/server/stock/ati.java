// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ati
extends jac {
    public boolean aeo = false;
    public SFGUID aNd = null;
    public int azg = -1;
    public String qo = null;
    public int bcm = -1;
    public SFVector3 aik = null;

    ati() {
        super(17413);
    }

    public SFGUID AY() {
        return this.aNd;
    }

    public void bB(SFGUID sFGUID) {
        this.aNd = sFGUID;
    }

    public int ta() {
        return this.azg;
    }

    public void dP(int n2) {
        this.azg = n2;
    }

    public boolean rV() {
        return this.aeo;
    }

    public void aA(boolean bl2) {
        this.aeo = bl2;
    }

    public String wC() {
        return this.qo;
    }

    public void ca(String string) {
        this.qo = string;
    }

    public int DH() {
        return this.bcm;
    }

    public void fO(int n2) {
        this.bcm = n2;
    }

    public SFVector3 tg() {
        return this.aik;
    }

    public void v(SFVector3 sFVector3) {
        this.aik = sFVector3;
    }
}

