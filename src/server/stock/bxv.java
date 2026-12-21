// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class bxv {
    public final dpi deI;
    SFGUID GUID;
    boolean deJ;
    private int deK;
    private boolean Visible;
    private boolean UseClipping;
    private int deL;
    private int deM;
    private int deN;
    private int deO;
    private int X;
    private int Y;
    private float R;
    private float G;
    private float B;
    private float deP;
    private int deQ;
    protected final int deR = 1;
    protected final int deS = 2;
    protected final int deT = 4;
    protected final int deU = 8;
    protected final int deV = 16;
    protected final int deW = 32;

    protected bxv() {
        this.deI = gzu.bmC().LO.deI;
        this.GUID = null;
        this.deQ = 0;
        this.deK = 0;
        this.Visible = false;
        this.UseClipping = false;
        this.deL = 0;
        this.deM = 0;
        this.deN = 0;
        this.deO = 0;
        this.X = 0;
        this.Y = 0;
        this.R = 1.0f;
        this.G = 1.0f;
        this.B = 1.0f;
        this.deP = 1.0f;
    }

    public void create() {
        this.GUID = this.deI.a(this);
        this.deQ = 0;
        this.ki(-1);
    }

    public void remove() {
        this.deI.b(this);
        this.GUID = null;
        this.deQ = 0;
    }

    public boolean isCreated() {
        return this.GUID != null;
    }

    public final SFGUID getGUID() {
        return this.GUID;
    }

    protected final void ki(int n2) {
        if ((this.deQ & n2) != 0) {
            return;
        }
        boolean bl2 = this.deQ == 0;
        this.deQ |= n2;
        if (bl2 && this.isCreated()) {
            this.deI.c(this);
        }
    }

    protected final boolean kj(int n2) {
        return (this.deQ & n2) != 0;
    }

    protected final void YW() {
        this.deQ = 0;
    }

    public final void kk(int n2) {
        if (this.deK == n2) {
            return;
        }
        this.deK = n2;
        this.ki(1);
    }

    public final int YX() {
        return this.deK;
    }

    public final boolean isVisible() {
        return this.Visible;
    }

    public final void setVisible(boolean bl2) {
        if (this.Visible == bl2) {
            return;
        }
        this.Visible = bl2;
        this.ki(2);
    }

    public final void setUseClipping(boolean bl2) {
        if (bl2 == this.UseClipping) {
            return;
        }
        this.UseClipping = bl2;
        this.ki(8);
    }

    public final boolean isUseClipping() {
        return this.UseClipping;
    }

    public final int getClipX() {
        return this.deL;
    }

    public final int getClipY() {
        return this.deM;
    }

    public final int YY() {
        return this.deN;
    }

    public final int YZ() {
        return this.deO;
    }

    public final void d(int n2, int n3, int n4, int n5) {
        if (this.deL == n2 && this.deM == n3 && this.deN == n4 && this.deO == n5) {
            return;
        }
        this.deL = n2;
        this.deM = n3;
        this.deN = n4;
        this.deO = n5;
        this.ki(4);
    }

    public final void e(int n2, int n3, int n4, int n5) {
        if (this.X == n2 && this.Y == n3) {
            return;
        }
        this.X = n2;
        this.Y = n3;
        this.ki(16);
    }

    public final int getX() {
        return this.X;
    }

    public final int getY() {
        return this.Y;
    }

    public final void b(float f2, float f3, float f4, float f5) {
        f2 = Math.max(0.0f, Math.min(f2, 1.0f));
        f3 = Math.max(0.0f, Math.min(f3, 1.0f));
        f4 = Math.max(0.0f, Math.min(f4, 1.0f));
        f5 = Math.max(0.0f, Math.min(f5, 1.0f));
        if (koz.C(f2, this.R, 0.002f) && koz.C(f3, this.G, 0.002f) && koz.C(f4, this.B, 0.002f) && koz.C(f5, this.deP, 0.002f)) {
            return;
        }
        this.R = f2;
        this.G = f3;
        this.B = f4;
        this.deP = f5;
        this.ki(32);
    }

    public final float getR() {
        return this.R;
    }

    public final float getG() {
        return this.G;
    }

    public final float getB() {
        return this.B;
    }

    public final float Hx() {
        return this.deP;
    }

    abstract boolean Za();
}

