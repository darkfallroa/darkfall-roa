// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jjx
extends eon {
    public static final int jHh = 1;
    public static final int oU = 2;
    public static final int afi = 3;
    public static final int iQJ = 4;
    private int jHi = 0;
    private float Scale = 0.0f;
    private boolean Visible = true;
    private boolean IsCollider = true;

    jjx() {
        super(1029);
    }

    public int bRR() {
        return this.jHi;
    }

    public void Fs(int n2) {
        this.jHi = n2;
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f2) {
        this.Scale = f2;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }

    public final boolean isCollider() {
        return this.IsCollider;
    }

    public final void setCollider(boolean bl2) {
        this.IsCollider = bl2;
    }
}

