// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class gsw
extends cld {
    public static final int hEO = 1;
    public static final int hEP = 2;
    public static final int hEQ = 4;
    public static final int hER = 8;
    public static final int hES = 16;
    public static final int ModifyRotation = 32;
    public static final int hET = 64;
    public static final int ModifyPosition = 128;
    public static final int hEU = 256;
    public static final int oU = 512;
    public static final int hEV = 1024;
    public static final int hEW = 2048;
    public static final int bst = 4096;
    public static final int bsu = 8192;
    public static final int hEX = 16384;
    public static final int fgL = 32768;
    public int hEY;
    public boolean UseScaling;
    public SFVector2 Scaling = new SFVector2(1.0f, 1.0f);
    public SFVector3 RotationCenter = new SFVector3();
    public SFVector2 bsI;
    public boolean UseRotation;
    public float Rotation;
    public SFColorRGBA Color;
    public String TextureName;
    public boolean hEZ;
    public int hFa;
    public int hFb;
    public int hFc;
    public int hFd;
    public boolean auV;

    gsw() {
        this.cd(259);
    }

    public final int bji() {
        return this.hEY;
    }

    public final void xt(int n2) {
        this.hEY = n2;
    }

    public final void setUseScaling(boolean bl2) {
        this.UseScaling = bl2;
    }

    public final void setScaling(SFVector2 sFVector2) {
        this.Scaling = sFVector2;
    }

    public final void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public final void setTextureName(String string) {
        this.TextureName = string;
    }

    public final void xu(int n2) {
        this.hEY = n2;
    }

    public final void setUseRotation(boolean bl2) {
        this.UseRotation = bl2;
    }

    public final void setRotation(float f2) {
        this.Rotation = f2;
    }

    public final void setRotationCenter(SFVector3 sFVector3) {
        this.RotationCenter = sFVector3;
    }

    public final void setPosition(SFVector2 sFVector2) {
        this.bsI = sFVector2;
    }

    public final void kL(boolean bl2) {
        this.hEZ = bl2;
    }

    public final void m(SFRectangle sFRectangle) {
        this.hFa = sFRectangle.X;
        this.hFb = sFRectangle.W;
        this.hFc = sFRectangle.Y;
        this.hFd = sFRectangle.H;
    }

    public final boolean bjj() {
        return this.auV;
    }

    public final void kM(boolean bl2) {
        this.auV = bl2;
    }

    public final void n(SFRectangle sFRectangle) {
        this.hFa = sFRectangle.X;
        this.hFb = sFRectangle.X + sFRectangle.W;
        this.hFc = sFRectangle.Y;
        this.hFd = sFRectangle.Y + sFRectangle.H;
    }

    @Override
    public String toString() {
        return null;
    }

    private static String xv(int n2) {
        return null;
    }
}

