// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class hnc
extends cxd {
    public static final int ipY = 1;
    public static final int ipZ = 2;
    public static final int dBj = 4;
    public static final int iqa = 8;
    public static final int iqb = 16;
    public static final int oT = 32;
    public static final int ModifyPosition = 64;
    public static final int ModifyRotation = 128;
    public static final int iqc = 256;
    private boolean V = false;
    private int iqd = 0;
    private float LineWidth = 0.0f;
    private boolean ConstantSize = false;
    private SFVector3[] iqe = null;
    private SFColorRGBA GlobalColor = SFColorRGBA.BLACK;
    private String TextureName = null;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private boolean TransformPoints = false;
    private boolean HasTexture = false;
    private String Hj = "";
    private lkp iqf = new lkp(0.0f, 0.0f, 0.0f, 0.0f);
    private SFVector2 iqg = new SFVector2(1.0f, 1.0f);

    hnc() {
        this.cd(1031);
    }

    public void a(hnc hnc2) {
        this.V = hnc2.V;
        this.iqd = hnc2.iqd;
        this.LineWidth = hnc2.LineWidth;
        this.ConstantSize = hnc2.ConstantSize;
        this.iqe = hnc2.iqe;
        this.GlobalColor = hnc2.GlobalColor;
        this.TextureName = hnc2.TextureName;
        this.Position = hnc2.Position;
        this.Rotation = hnc2.Rotation;
        this.TransformPoints = hnc2.TransformPoints;
        this.HasTexture = hnc2.HasTexture;
        this.iqg = hnc2.iqg;
        this.Hj = hnc2.Hj;
        this.iqf = hnc2.iqf.cmV();
        super.a(hnc2);
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public int bsE() {
        return this.iqd;
    }

    public void zQ(int n2) {
        this.iqd = n2;
    }

    public float getLineWidth() {
        return this.LineWidth;
    }

    public void setLineWidth(float f2) {
        this.LineWidth = f2;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl2) {
        this.ConstantSize = bl2;
    }

    public SFColorRGBA getGlobalColor() {
        return this.GlobalColor;
    }

    public void setGlobalColor(SFColorRGBA sFColorRGBA) {
        this.GlobalColor = sFColorRGBA;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public boolean isHasTexture() {
        return this.HasTexture;
    }

    public void setHasTexture(boolean bl2) {
        this.HasTexture = bl2;
    }

    public boolean isTransformPoints() {
        return this.TransformPoints;
    }

    public void setTransformPoints(boolean bl2) {
        this.TransformPoints = bl2;
    }

    public SFVector3[] bsF() {
        return this.iqe;
    }

    public void g(SFVector3[] sFVector3Array) {
        this.iqe = sFVector3Array;
    }

    public String kG() {
        return this.Hj;
    }

    public void setShaderName(String string) {
        this.Hj = string;
    }

    public SFVector2 bsG() {
        return this.iqg;
    }

    public void setUVScale(SFVector2 sFVector2) {
        this.iqg = sFVector2;
    }

    public lkp bsH() {
        return this.iqf;
    }

    public void setAmbientColor(lkp lkp2) {
        this.iqf = lkp2;
    }
}

