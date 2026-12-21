// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class mlu
extends mlr {
    public static final int bmdc = 1;
    public static final int bmdd = 2;
    public static final int bmde = 4;
    public static final int bmdf = 8;
    public static final int bmdg = 16;
    public static final int bmdh = 32;
    public static final int bmdi = 64;
    public static final int bmdj = 128;
    public static final int bmdk = 512;
    public static final int bmdl = 1024;
    public static final int bmdm = 2048;
    public static final int bmdn = 4096;
    public static final int bmdo = 8192;
    public static final int bmdp = 32768;
    private int bmdq;
    private boolean UseScaling;
    private SFVector2 Scaling;
    private boolean UseRotation;
    private SFVector3 RotationCenter;
    private SFVector2 Translation;
    private float Rotation;
    private SFColorRGBA Color;
    private boolean bmdr;
    private int bmds;
    private int bmdt;
    private int bmdu;
    private int bmdv;
    private SFGUID bmdw;
    private int bmdx;
    private int bmdy;

    mlu() {
        this.clt(262);
    }

    public int ril() {
        return this.bmdq;
    }

    public void dse(int n) {
        this.bmdq = n;
    }

    public boolean rim() {
        return this.UseScaling;
    }

    public void setUseScaling(boolean bl) {
        this.UseScaling = bl;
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

    public boolean rin() {
        return this.UseRotation;
    }

    public void setUseRotation(boolean bl) {
        this.UseRotation = bl;
    }

    public float getRotation() {
        return this.Rotation;
    }

    public void setRotation(float f) {
        this.Rotation = f;
    }

    public SFColorRGBA getColor() {
        return this.Color;
    }

    public void setColor(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public boolean rio() {
        return this.bmdr;
    }

    public void bnd(boolean bl) {
        this.bmdr = bl;
    }

    public int rip() {
        return this.bmds;
    }

    public void dsf(int n) {
        this.bmds = n;
    }

    public int riq() {
        return this.bmdt;
    }

    public void dsg(int n) {
        this.bmdt = n;
    }

    public int rir() {
        return this.bmdu;
    }

    public void dsh(int n) {
        this.bmdu = n;
    }

    public int ris() {
        return this.bmdv;
    }

    public void dsi(int n) {
        this.bmdv = n;
    }

    public void aap(SFRectangle sFRectangle) {
        this.bmds = sFRectangle.X;
        this.bmdt = sFRectangle.X + sFRectangle.W;
        this.bmdu = sFRectangle.Y;
        this.bmdv = sFRectangle.Y + sFRectangle.H;
    }

    public SFGUID rit() {
        return this.bmdw;
    }

    public void bmi(SFGUID sFGUID) {
        this.bmdw = sFGUID;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SF2DSpriteDCRequest: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append(";");
        stringBuilder.append("SF2DSpriteDCRequestType=");
        stringBuilder.append(mlu.dsj(this.bmdq));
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
        stringBuilder.append(this.bmcp);
        stringBuilder.append(",");
        stringBuilder.append("Color=");
        stringBuilder.append(this.Color);
        stringBuilder.append(",");
        stringBuilder.append("Clipping=");
        stringBuilder.append(this.bmdr);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleLeft=");
        stringBuilder.append(this.bmds);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleRight=");
        stringBuilder.append(this.bmdt);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleTop=");
        stringBuilder.append(this.bmdu);
        stringBuilder.append(",");
        stringBuilder.append("ClippingRectangleBottom=");
        stringBuilder.append(this.bmdv);
        stringBuilder.append(",");
        stringBuilder.append("CallID=");
        stringBuilder.append(this.bmdw);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static String dsj(int n) {
        StringBuilder stringBuilder = new StringBuilder(1024);
        n = mlu.aaa(stringBuilder, n, 1, "NewSprite");
        n = mlu.aaa(stringBuilder, n, 4, "ModifyUseScaling");
        n = mlu.aaa(stringBuilder, n, 8, "ModifyScaling");
        n = mlu.aaa(stringBuilder, n, 16, "ModifyUseRotation");
        n = mlu.aaa(stringBuilder, n, 32, "ModifyRotation");
        n = mlu.aaa(stringBuilder, n, 64, "ModifySpriteCenter");
        n = mlu.aaa(stringBuilder, n, 128, "ModifyPosition");
        n = mlu.aaa(stringBuilder, n, 512, "ModifyVisible");
        n = mlu.aaa(stringBuilder, n, 1024, "ModifyClippingOnOff");
        n = mlu.aaa(stringBuilder, n, 2048, "ModifyClippingRectangle");
        n = mlu.aaa(stringBuilder, n, 4096, "ModifyColor");
        n = mlu.aaa(stringBuilder, n, 8192, "ModifyZ");
        if ((n = mlu.aaa(stringBuilder, n, 32768, "ModifyDCCallID")) != 0) {
            assert (false) : n;
            stringBuilder.append("+" + n);
        }
        return stringBuilder.toString();
    }

    public int riu() {
        return this.bmdx;
    }

    public void dsk(int n) {
        this.bmdx = n;
    }

    public int riv() {
        return this.bmdy;
    }

    public void dsl(int n) {
        this.bmdy = n;
    }
}

