// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gcv
extends gcy {
    public static final int aitj = 1;
    public static final int aitk = 2;
    public static final int aitl = 4;
    public static final int aitm = 8;
    public static final int aitn = 16;
    public static final int aito = 32;
    private int aitp;
    private SFVector3 Position;
    private nir Rotation;
    private SFGUID aitq;
    private boolean aitr;
    private boolean aits;
    private float Speed;
    private float aaao;

    public gcv() {
        super(1036);
    }

    public int lhi() {
        return this.aitp;
    }

    public void cqh(int n) {
        this.aitp = n;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public SFGUID lhj() {
        return this.aitq;
    }

    public void bib(SFGUID sFGUID) {
        this.aitq = sFGUID;
    }

    public boolean lhk() {
        return this.aitr;
    }

    public void axq(boolean bl) {
        this.aitr = bl;
    }

    public boolean lhl() {
        return this.aits;
    }

    public void axr(boolean bl) {
        this.aits = bl;
    }

    public float getSpeed() {
        return this.Speed;
    }

    public void setSpeed(float f) {
        this.Speed = f;
    }

    public float lhm() {
        return this.aaao;
    }

    public void arx(float f) {
        this.aaao = f;
    }
}

