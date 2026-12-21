// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class mhy
extends mid {
    public static final int bkto = 1;
    public static final int bktp = 2;
    public static final int bktq = 4;
    public static final int bktr = 8;
    public static final int bkts = 16;
    public static final int bktt = 32;
    private int bktu;
    private SFColorRGBA bktv;
    private SFColorRGBA bktw;
    private float bktx;
    private float bkty;
    private String bktz;
    private float bkua;

    public mhy() {
        this.clt(1804);
    }

    public int rdq() {
        return this.bktu;
    }

    public void dpu(int n) {
        this.bktu = n;
    }

    public String rdr() {
        return this.bktz;
    }

    public void blv(String string) {
        this.bktz = string;
    }

    public float rds() {
        return this.bktx;
    }

    public void awq(float f) {
        this.bktx = f;
    }

    public float rdt() {
        return this.bkty;
    }

    public void awr(float f) {
        this.bkty = f;
    }

    public float rdu() {
        return this.bkua;
    }

    public void aws(float f) {
        this.bkua = f;
    }

    public SFColorRGBA rdv() {
        return this.bktv;
    }

    public void ack(SFColorRGBA sFColorRGBA) {
        this.bktv = sFColorRGBA;
    }

    public SFColorRGBA rdw() {
        return this.bktw;
    }

    public void acl(SFColorRGBA sFColorRGBA) {
        this.bktw = sFColorRGBA;
    }
}

