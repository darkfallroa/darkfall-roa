// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class krh
extends lxm {
    private SFGUID kb = null;
    private SFGUID aNd = null;
    private float bwi = 0.0f;
    private float bwj = 0.0f;
    private int bwk = 0;
    private int bwl = 0;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;
    private String fG = null;

    krh() {
        super(18700);
    }

    public SFGUID AY() {
        return this.aNd;
    }

    public void bB(SFGUID sFGUID) {
        this.aNd = sFGUID;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }

    public SFVector3 zl() {
        return this.aHb;
    }

    public void E(SFVector3 sFVector3) {
        this.aHb = sFVector3;
    }

    public float zn() {
        return this.aHc;
    }

    public void bp(float f2) {
        this.aHc = f2;
    }

    public int Ij() {
        return this.bwk;
    }

    public void gR(int n2) {
        this.bwk = n2;
    }

    public float Ik() {
        return this.bwj;
    }

    public void bW(float f2) {
        this.bwj = f2;
    }

    public int Il() {
        return this.bwl;
    }

    public void gU(int n2) {
        this.bwl = n2;
    }

    public float Im() {
        return this.bwi;
    }

    public void bX(float f2) {
        this.bwi = f2;
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        this.fG = string;
    }
}

