// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class miw
extends mje {
    public static final int bkyt = 1;
    public static final int bkyu = 2;
    public static final int bkyv = 4;
    public static final int bkyw = 8;
    public static final int bkyx = 16;
    public static final int bkyy = 32;
    public static final int bkyz = 64;
    public static final int bkza = 128;
    public static final int bkzb = 256;
    private boolean njs = false;
    private int bkzc = 0;
    private float LineWidth = 0.0f;
    private boolean ConstantSize = false;
    private SFVector3[] bkzd = null;
    private SFColorRGBA GlobalColor = SFColorRGBA.BLACK;
    private String TextureName = null;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private boolean TransformPoints = false;
    private boolean HasTexture = false;
    private String oia = "";
    private nmh bkze = new nmh(0.0f, 0.0f, 0.0f, 0.0f);
    private SFVector2 bkzf = new SFVector2(1.0f, 1.0f);

    miw() {
        this.clt(1031);
    }

    public void aaa(miw miw2) {
        this.njs = miw2.njs;
        this.bkzc = miw2.bkzc;
        this.LineWidth = miw2.LineWidth;
        this.ConstantSize = miw2.ConstantSize;
        this.bkzd = miw2.bkzd;
        this.GlobalColor = miw2.GlobalColor;
        this.TextureName = miw2.TextureName;
        this.Position = miw2.Position;
        this.Rotation = miw2.Rotation;
        this.TransformPoints = miw2.TransformPoints;
        this.HasTexture = miw2.HasTexture;
        this.bkzf = miw2.bkzf;
        this.oia = miw2.oia;
        this.bkze = miw2.bkze.slz();
        super.aaa(miw2);
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
    }

    public int reu() {
        return this.bkzc;
    }

    public void dqi(int n) {
        this.bkzc = n;
    }

    public float getLineWidth() {
        return this.LineWidth;
    }

    public void setLineWidth(float f) {
        this.LineWidth = f;
    }

    public boolean isConstantSize() {
        return this.ConstantSize;
    }

    public void setConstantSize(boolean bl) {
        this.ConstantSize = bl;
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

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public boolean isHasTexture() {
        return this.HasTexture;
    }

    public void setHasTexture(boolean bl) {
        this.HasTexture = bl;
    }

    public boolean isTransformPoints() {
        return this.TransformPoints;
    }

    public void setTransformPoints(boolean bl) {
        this.TransformPoints = bl;
    }

    public SFVector3[] rev() {
        return this.bkzd;
    }

    public void aak(SFVector3[] sFVector3Array) {
        this.bkzd = sFVector3Array;
    }

    public String gtz() {
        return this.oia;
    }

    public void setShaderName(String string) {
        this.oia = string;
    }

    public SFVector2 rew() {
        return this.bkzf;
    }

    public void setUVScale(SFVector2 sFVector2) {
        this.bkzf = sFVector2;
    }

    public nmh rex() {
        return this.bkze;
    }

    public void setAmbientColor(nmh nmh2) {
        this.bkze = nmh2;
    }
}

