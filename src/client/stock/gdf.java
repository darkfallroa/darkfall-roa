// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gdf
extends gcy {
    public static final int aius = 1;
    public static final int aiut = 2;
    public static final int aiuu = 3;
    public static final int aiuv = 4;
    private int aiuw = 0;
    private float Scale = 0.0f;
    private boolean Visible = true;
    private boolean IsCollider = true;

    gdf() {
        super(1029);
    }

    public int lhs() {
        return this.aiuw;
    }

    public void cqm(int n) {
        this.aiuw = n;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        this.Scale = f;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
    }

    public final boolean lht() {
        return this.IsCollider;
    }

    public final void axt(boolean bl) {
        this.IsCollider = bl;
    }
}

