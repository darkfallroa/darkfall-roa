// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class mit
extends mje {
    public static final int bkyj = 1;
    public static final int bkyk = 2;
    public static final int bkyl = 4;
    public static final int bkym = 8;
    private int bkyn;
    private boolean bkyo;
    private float Scale;
    private boolean bkyp;
    private String Texture;
    private SFVector3 Position;
    private SFVector3 Rotation;

    mit() {
        this.clt(1034);
    }

    public int rep() {
        return this.bkyn;
    }

    public void dqg(int n) {
        this.bkyn = n;
    }

    public boolean req() {
        return this.bkyo;
    }

    public void bmj(boolean bl) {
        this.bkyo = bl;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public boolean rer() {
        return this.bkyp;
    }

    public void bmk(boolean bl) {
        this.bkyp = bl;
    }

    public String getTexture() {
        return this.Texture;
    }

    public void setTexture(String string) {
        this.Texture = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }
}

