// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class hrt
extends cld {
    public static final int hEO = 1;
    public static final int hEP = 2;
    public static final int hEQ = 4;
    public static final int hER = 8;
    public static final int hES = 16;
    public static final int ModifyRotation = 32;
    public static final int hET = 64;
    public static final int ModifyPosition = 128;
    public static final int oU = 512;
    public static final int hEV = 1024;
    public static final int hEW = 2048;
    public static final int bst = 4096;
    public static final int bsu = 8192;
    public static final int ivE = 32768;
    private int ivF;
    private boolean UseScaling;
    private SFVector2 Scaling;
    private boolean UseRotation;
    private SFVector3 RotationCenter;
    private SFVector2 Translation;
    private float Rotation;
    private SFColorRGBA Color;
    private boolean ivG;
    private int hFa;
    private int hFb;
    private int hFc;
    private int hFd;
    private SFGUID ivH;
    private int dpS;
    private int dpR;

    hrt() {
        this.cd(262);
    }

    public int bum() {
        return this.ivF;
    }

    public void An(int n2) {
        this.ivF = n2;
    }

    public boolean bun() {
        return this.UseScaling;
    }

    public void setUseScaling(boolean bl2) {
        this.UseScaling = bl2;
    }

    public SFVector2 getScaling() {
        return this.Scaling;
    }

    public void setScaling(SFVector2 sFVector2) {
        this.Scaling = sFVector2;
    }

    public SFVector3 getRotationCenter() {
        return this.RotationCenter;
    }

    public void setRotationCenter(SFVector3 sFVector3) {
        this.RotationCenter = sFVector3;
    }

    public SFVector2 getTranslation() {
        return this.Translation;
    }

    public void setTranslation(SFVector2 sFVector2) {
        this.Translation = sFVector2;
    }

    public boolean buo() {
        return this.UseRotation;
    }

    public void setUseRotation(boolean bl2) {
        this.UseRotation = bl2;
    }

    public float getRotation() {
        return this.Rotation;
    }

    public void setRotation(float f2) {
        this.Rotation = f2;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public boolean bup() {
        return this.ivG;
    }

    public void lx(boolean bl2) {
        this.ivG = bl2;
    }

    public int buq() {
        return this.hFa;
    }

    public void Ao(int n2) {
        this.hFa = n2;
    }

    public int bur() {
        return this.hFb;
    }

    public void Ap(int n2) {
        this.hFb = n2;
    }

    public int bus() {
        return this.hFc;
    }

    public void Aq(int n2) {
        this.hFc = n2;
    }

    public int but() {
        return this.hFd;
    }

    public void Ar(int n2) {
        this.hFd = n2;
    }

    public void n(SFRectangle sFRectangle) {
        this.hFa = sFRectangle.X;
        this.hFb = sFRectangle.X + sFRectangle.W;
        this.hFc = sFRectangle.Y;
        this.hFd = sFRectangle.Y + sFRectangle.H;
    }

    public SFGUID buu() {
        return this.ivH;
    }

    public void ji(SFGUID sFGUID) {
        this.ivH = sFGUID;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SF2DSpriteDCRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("SF2DSpriteDCRequestType=");
        stringBuilder.append(hrt.As(this.ivF));
        stringBuilder.append(",");
        stringBuilder.append("Scaling=");
        stringBuilder.append(this.Scaling);
        stringBuilder.append(",");
        stringBuilder.append("RotationCenter=");
        stringBuilder.append(this.RotationCenter);
        stringBuilder.append(",");
        stringBuilder.append("Translation=");
        stringBuilder.append(this.Translation);
        stringBuilder.append(",");
        stringBuilder.append("Rotation=");
        stringBuilder.append(this.Rotation);
        stringBuilder.append(",");
        stringBuilder.append("ZPos=");
        stringBuilder.append(this.dIP);
        stringBuilder.append(",");
        stringBuilder.append("Color=");
        stringBuilder.append(this.Color);
        stringBuilder.append(",");
        stringBuilder.append("Clipping=");
        stringBuilder.append(this.ivG);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleLeft=");
        stringBuilder.append(this.hFa);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleRight=");
        stringBuilder.append(this.hFb);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleTop=");
        stringBuilder.append(this.hFc);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleBottom=");
        stringBuilder.append(this.hFd);
        stringBuilder.append(",");
        stringBuilder.append("CallID=");
        stringBuilder.append(this.ivH);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String As(int n2) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n2 = hrt.a(stringBuilder, n2, 1, "NewSprite");
        n2 = hrt.a(stringBuilder, n2, 4, "ModifyUseScaling");
        n2 = hrt.a(stringBuilder, n2, 8, "ModifyScaling");
        n2 = hrt.a(stringBuilder, n2, 16, "ModifyUseRotation");
        n2 = hrt.a(stringBuilder, n2, 32, "ModifyRotation");
        n2 = hrt.a(stringBuilder, n2, 64, "ModifySpriteCenter");
        n2 = hrt.a(stringBuilder, n2, 128, "ModifyPosition");
        n2 = hrt.a(stringBuilder, n2, 512, "ModifyVisible");
        n2 = hrt.a(stringBuilder, n2, 1024, "ModifyClippingOnOff");
        n2 = hrt.a(stringBuilder, n2, 2048, "ModifyClippingRectangle");
        n2 = hrt.a(stringBuilder, n2, 4096, "ModifyColor");
        n2 = hrt.a(stringBuilder, n2, 8192, "ModifyZ");
        if ((n2 = hrt.a(stringBuilder, n2, 32768, "ModifyDCCallID")) != 0) {
            assert (false) : n2;
            stringBuilder.append("+" + n2);
        }
        return stringBuilder.toString();
    }

    public int bri() {
        return this.dpS;
    }

    public void zy(int n2) {
        this.dpS = n2;
    }

    public int brl() {
        return this.dpR;
    }

    public void zB(int n2) {
        this.dpR = n2;
    }
}

