// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gqb
extends gqf {
    public static int ajpd = 1;
    public static int ajpe = 2;
    public static int ajpf = 4;
    public static int ajpg = 8;
    public static int ajph = 16;
    private int ajpi = 0;
    private SFGUID eer = null;
    private int gpt = 0;
    private String oia = null;
    private int qnt = 0;
    private int aaqr = 0;
    private boolean ajpj = false;
    private boolean ajpk = false;

    gqb() {
        super(6913);
    }

    public void ayk(boolean bl) {
        this.ajpk = bl;
    }

    public boolean lmc() {
        return this.ajpk;
    }

    public int lmd() {
        return this.ajpi;
    }

    public void ctb(int n) {
        this.ajpi = n;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public int grl() {
        return this.gpt;
    }

    public void alc(int n) {
        this.gpt = n;
    }

    public String gtz() {
        return this.oia;
    }

    public void setShaderName(String string) {
        this.oia = string;
    }

    public int gra() {
        return this.qnt;
    }

    public void bgu(int n) {
        this.qnt = n;
    }

    public int kfb() {
        return this.aaqr;
    }

    public void cgq(int n) {
        this.aaqr = n;
    }

    public boolean lme() {
        return this.ajpj;
    }

    public void ayl(boolean bl) {
        this.ajpj = bl;
    }
}

