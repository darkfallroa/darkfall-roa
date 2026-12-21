// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public final class gcp
extends bxv {
    private gta hdA = null;
    private float hdB = 1.0f;
    private float ScaleY = 1.0f;
    private boolean UseScaling = false;
    private float Rotation = 0.0f;
    private float auS = 0.0f;
    private float auT = 0.0f;
    private float hdC = 0.0f;
    private boolean UseRotation = false;
    private static final int hdD = 65536;
    private static final int hdE = 131072;
    private static final int hdF = 262144;
    private static final int hdG = 524288;
    private static final int hdH = 0x100000;
    private static final int hdI = 0x200000;

    public final gta baI() {
        return this.hdA;
    }

    public final void a(gta gta2) {
        if (this.hdA == gta2) {
            return;
        }
        if (gta2 == null) {
            dkh.c(5, "SFGUIEngineObjectSprite", "setTexture(): Can't have a null Texture: " + this);
            assert (false);
            return;
        }
        this.hdA = gta2;
        this.ki(0x200000);
    }

    @Override
    public void create() {
        if (this.hdA == null) {
            dkh.c(5, "SFGUIEngineObjectSprite", "create(): Can't create sprite without a texture name: " + this);
            assert (false);
            return;
        }
        super.create();
    }

    public final boolean isUseScaling() {
        return this.UseScaling;
    }

    public final void setUseScaling(boolean bl2) {
        if (this.UseScaling == bl2) {
            return;
        }
        this.UseScaling = bl2;
        this.ki(65536);
    }

    public final float getRotation() {
        return this.Rotation;
    }

    public final void setRotation(float f2) {
        if (koz.C(f2, this.Rotation, 0.001f)) {
            return;
        }
        this.Rotation = f2;
        this.ki(524288);
    }

    public final boolean isUseRotation() {
        return this.UseRotation;
    }

    public final void setUseRotation(boolean bl2) {
        if (this.UseRotation == bl2) {
            return;
        }
        this.UseRotation = bl2;
        this.ki(262144);
    }

    public final float baJ() {
        return this.auS;
    }

    public final float baK() {
        return this.auT;
    }

    public final float baL() {
        return this.hdC;
    }

    public final void l(float f2, float f3, float f4) {
        if (koz.C(f2, this.auS, 0.001f) && koz.C(f3, this.auT, 0.001f) && koz.C(f4, this.hdC, 0.001f)) {
            return;
        }
        this.auS = f2;
        this.auT = f3;
        this.hdC = f4;
        this.ki(0x100000);
    }

    public final float baM() {
        return this.hdB;
    }

    public final float getScaleY() {
        return this.ScaleY;
    }

    public final void d(float f2, float f3) {
        if (koz.C(f2, this.hdB, 0.001f) && koz.C(f3, this.ScaleY, 0.001f)) {
            return;
        }
        this.hdB = f2;
        this.ScaleY = f3;
        this.ki(131072);
    }

    @Override
    boolean Za() {
        if (this.hdA == null) {
            return false;
        }
        return this.hdA.getState() != 0;
    }

    void a(gsw gsw2) {
        gsw2.kM(true);
        gsw2.hEY |= 0x4000;
        if (this.kj(1)) {
            gsw2.setZPos((float)this.YX() / 1000.0f * 0.5f + 0.1f);
            gsw2.hEY |= 0x2000;
        }
        if (this.kj(2)) {
            gsw2.setVisible(this.isVisible());
            gsw2.hEY |= 0x200;
        }
        if (this.kj(4)) {
            gsw2.n(new SFRectangle(this.getClipX(), this.getClipY(), this.YY(), this.YZ()));
            gsw2.hEY |= 0x4800;
        }
        if (this.kj(8)) {
            gsw2.kL(this.isUseClipping());
            gsw2.hEY |= 0x400;
        }
        if (this.kj(16)) {
            gsw2.setPosition(new SFVector2(this.getX(), this.getY()));
            gsw2.hEY |= 0x80;
        }
        if (this.kj(32)) {
            gsw2.setColor(new SFColorRGBA(this.getR(), this.getG(), this.getB(), this.Hx()));
            gsw2.hEY |= 0x1000;
        }
        if (this.kj(65536)) {
            gsw2.setUseScaling(this.isUseScaling());
            gsw2.hEY |= 4;
        }
        if (this.kj(131072)) {
            gsw2.setScaling(new SFVector2(this.baM(), this.getScaleY()));
            gsw2.hEY |= 8;
        }
        if (this.kj(262144)) {
            gsw2.setUseRotation(this.isUseRotation());
            gsw2.hEY |= 0x10;
        }
        if (this.kj(524288)) {
            gsw2.setRotation(this.getRotation());
            gsw2.hEY |= 0x20;
        }
        if (this.kj(0x100000)) {
            gsw2.setRotationCenter(new SFVector3(this.baJ(), this.baK(), this.baL()));
            gsw2.hEY |= 0x40;
        }
        if (this.kj(0x200000)) {
            gsw2.setTextureName(this.hdA.Name);
            gsw2.hEY |= 0x100;
        }
    }
}

