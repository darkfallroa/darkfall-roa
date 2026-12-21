// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class eke
extends cxd {
    public static final int fpX = 1;
    public static final int fpY = 2;
    public static final int oT = 4;
    public static final int fpZ = 8;
    private int fqa;
    private boolean fqb;
    private float Scale;
    private boolean fqc;
    private String Texture;
    private SFVector3 Position;
    private SFVector3 Rotation;

    eke() {
        this.cd(1034);
    }

    public int aDM() {
        return this.fqa;
    }

    public void qz(int n2) {
        this.fqa = n2;
    }

    public boolean aDN() {
        return this.fqb;
    }

    public void gX(boolean bl2) {
        this.fqb = bl2;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public boolean aDO() {
        return this.fqc;
    }

    public void gY(boolean bl2) {
        this.fqc = bl2;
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

