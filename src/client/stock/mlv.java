// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class mlv
extends mlr {
    public static final int bmea = 1;
    public static final int bmeb = 2;
    public static final int bmec = 4;
    public static final int bmed = 8;
    public static final int bmee = 16;
    public static final int bmef = 32;
    public static final int bmeg = 64;
    public static final int bmeh = 128;
    public static final int bmei = 256;
    public static final int bmej = 512;
    public static final int bmek = 1024;
    public static final int bmel = 2048;
    public static final int bmem = 4096;
    public static final int bmen = 8192;
    public static final int bmeo = 16384;
    public static final int bmep = 32768;
    public int bmeq;
    public boolean UseScaling;
    public SFVector2 Scaling = new SFVector2(1.0f, 1.0f);
    public SFVector3 RotationCenter = new SFVector3();
    public SFVector2 vty;
    public boolean UseRotation;
    public float Rotation;
    public SFColorRGBA Color;
    public String TextureName;
    public boolean bmer;
    public int bmds;
    public int bmdt;
    public int bmdu;
    public int bmdv;
    public boolean bbzu;

    mlv() {
        this.clt(259);
    }

    public final int riw() {
        return this.bmeq;
    }

    public final void dsm(int n) {
        this.bmeq = n;
    }

    public final void bne(boolean bl) {
        this.UseScaling = bl;
    }

    public final void aan(SFVector2 sFVector2) {
        this.Scaling = sFVector2;
    }

    public final void acn(SFColorRGBA sFColorRGBA) {
        this.Color = sFColorRGBA;
    }

    public final void bly(String string) {
        this.TextureName = string;
    }

    public final void dsn(int n) {
        this.bmeq = n;
    }

    public final void bnf(boolean bl) {
        this.UseRotation = bl;
    }

    public final void axa(float f) {
        this.Rotation = f;
    }

    public final void ain(SFVector3 sFVector3) {
        this.RotationCenter = sFVector3;
    }

    public final void aao(SFVector2 sFVector2) {
        this.vty = sFVector2;
    }

    public final void bng(boolean bl) {
        this.bmer = bl;
    }

    public final void aaq(SFRectangle sFRectangle) {
        this.bmds = sFRectangle.X;
        this.bmdt = sFRectangle.W;
        this.bmdu = sFRectangle.Y;
        this.bmdv = sFRectangle.H;
    }

    public final boolean rix() {
        return this.bbzu;
    }

    public final void bnh(boolean bl) {
        this.bbzu = bl;
    }

    public final void aar(SFRectangle sFRectangle) {
        this.bmds = sFRectangle.X;
        this.bmdt = sFRectangle.X + sFRectangle.W;
        this.bmdu = sFRectangle.Y;
        this.bmdv = sFRectangle.Y + sFRectangle.H;
    }

    @Override
    public String toString() {
        return null;
    }

    private static String dso(int n) {
        return null;
    }
}

