// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fgd
extends fgl {
    public static final int ahgz = 0;
    public static final int ahha = 1;
    public static final int ahhb = 2;
    public static final int ahhc = 3;
    public static final int ahhd = 4;
    private int rjq = 0;
    private bon ahhe = null;
    private boolean pex = false;
    private SFGUID pey = null;
    private String pez = null;

    public int kkn() {
        return this.rjq;
    }

    public void chy(int n) {
        this.rjq = n;
    }

    public bon kyx() {
        return this.ahhe;
    }

    public void aac(bon bon2) {
        this.ahhe = bon2;
    }

    public boolean kyy() {
        return this.pex;
    }

    public void awp(boolean bl) {
        this.pex = bl;
    }

    public SFGUID kyz() {
        return this.pey;
    }

    public void bhb(SFGUID sFGUID) {
        this.pey = sFGUID;
    }

    public String kza() {
        return this.pez;
    }

    public void avd(String string) {
        this.pez = string;
    }

    public fgd() {
        super(20000);
    }
}

