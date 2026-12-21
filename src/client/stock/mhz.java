// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mhz
extends mid {
    public static final int bkub = 1;
    public static final int bkuc = 2;
    public static final int bkud = 4;
    public static final int bkue = 8;
    public static final int bkuf = 16;
    private int bkug = 0;
    private SFVector3 bha;
    private SFVector3 Rotation;
    private float Scale;
    private String[] zqq;

    mhz() {
        this.clt(1799);
        this.bha = new SFVector3();
        this.Rotation = new SFVector3();
        this.zqq = new String[]{"."};
    }

    public int rdx() {
        return this.bkug;
    }

    public void dpv(int n) {
        this.bkug = n;
    }

    public SFVector3 amy() {
        return this.bha;
    }

    public void aas(SFVector3 sFVector3) {
        this.bha = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public String[] jua() {
        return this.zqq;
    }

    public void aat(String[] stringArray) {
        this.zqq = stringArray;
    }
}

