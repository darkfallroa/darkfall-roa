// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mjb
extends mje {
    public static final int blak = 1;
    public static final int blal = 2;
    public static final int blam = 4;
    private int aiuw = -1;
    private float Scale = 0.0f;
    private boolean Visible = true;
    private int blan = 0;

    mjb() {
        this.clt(1028);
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

    public int rfb() {
        return this.blan;
    }

    public void dqm(int n) {
        this.blan = n;
    }
}

