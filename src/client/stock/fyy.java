// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;
import spenefett.util.SFVector3;

public class fyy
extends fyw {
    public static final int aioj = 1;
    public static final int aiok = 2;
    public static final int aiol = 4;
    public static final int aiom = 8;
    public static final int aion = 16;
    public static final int aioo = 32;
    public static final int aiop = 64;
    public static final int aioq = 128;
    public static final int aior = 256;
    public static final int aios = 512;
    public static final int aiot = 1024;
    public static final int aiou = 2048;
    public static final int aiov = 4096;
    public static final int aiow = 8192;
    protected int afrw = 0;
    protected SFColor zvz = new SFColor();
    protected SFColor zwa = new SFColor();
    protected SFColor zwb = new SFColor();
    protected float Range = 0.0f;
    protected float zwk = 0.0f;
    protected float zwz = 0.0f;
    protected float zxa = 0.0f;
    protected SFVector3 zwj = new SFVector3();
    protected SFVector3 Direction = new SFVector3();
    protected SFVector3 Position = new SFVector3();
    protected boolean aiox = false;

    fyy() {
        super(1537);
    }

    public int lgb() {
        return this.afrw;
    }

    public void cpt(int n) {
        this.afrw = n;
    }

    public SFColor jwn() {
        return this.zvz;
    }

    public void aaa(SFColor sFColor) {
        this.zvz = sFColor;
    }

    public SFColor jwj() {
        return this.zwa;
    }

    public void aab(SFColor sFColor) {
        this.zwa = sFColor;
    }

    public SFColor jwk() {
        return this.zwb;
    }

    public void aac(SFColor sFColor) {
        this.zwb = sFColor;
    }

    public SFVector3 jho() {
        return this.Direction;
    }

    public void agl(SFVector3 sFVector3) {
        this.Direction = sFVector3;
    }

    public float getRange() {
        return this.Range;
    }

    public void setRange(float f) {
        this.Range = f;
    }

    public SFVector3 jwo() {
        return this.zwj;
    }

    public void agm(SFVector3 sFVector3) {
        this.zwj = sFVector3;
    }

    public float jwp() {
        return this.zwk;
    }

    public void apx(float f) {
        this.zwk = f;
    }

    public float jwr() {
        return this.zwz;
    }

    public void apy(float f) {
        this.zwz = f;
    }

    public float jws() {
        return this.zxa;
    }

    public void apz(float f) {
        this.zxa = f;
    }

    public boolean lgc() {
        return this.aiox;
    }

    public void axn(boolean bl) {
        this.aiox = bl;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }
}

