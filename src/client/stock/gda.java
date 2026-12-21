// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class gda
extends gcy {
    public static final int aitv = 1;
    public static final int aitw = 2;
    public static final int aitx = 4;
    public static final int aity = 1;
    public static final int aitz = 2;
    public static final int aiua = 3;
    protected int bfa = 0;
    protected int aiub = 0;
    public static final int aiuc = 1;
    public static final int aiud = 2;
    public static final int aiue = 4;
    public static final int aiuf = 8;
    public static final int aiug = 16;
    public static final int aiuh = 32;
    public static final int aiui = 64;
    public static final int aiuj = 128;
    public static final int aiuk = 32;
    public static final int aiul = 33;
    protected int ahnd = 0;
    protected SFVector3 Position;
    protected nir Rotation;
    private boolean aium = false;

    gda() {
        super(1025);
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

    public int lho() {
        return this.ahnd;
    }

    public void cqj(int n) {
        this.ahnd = n;
    }

    public int lhp() {
        return this.bfa;
    }

    public void cqk(int n) {
        this.bfa = n;
    }

    public int lhq() {
        return this.aiub;
    }

    public void cql(int n) {
        this.aiub = n;
    }

    public boolean lhr() {
        return this.aium;
    }

    public void axs(boolean bl) {
        this.aium = bl;
    }
}

