// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class fyz
extends fyw {
    public static int aiow = 4;
    public static int ModifyPosition = 8;
    public static int aioy = 16;
    public static int aioz = 32;
    public static int aipa = 64;
    public static int aipb = 128;
    public static int aipc = 256;
    public static int aipd = 512;
    public static int aipe = 1024;
    public static int aipf = 2048;
    private int aipg;
    private boolean OuterOn;
    private boolean InnerOn;
    private String TextureName;
    private int OuterColorNumber;
    private SFVector3 Position;
    private float InnerRadius;
    private float OuterRadius;
    private SFColorRGBA InnerColor;
    private float InnerIntensity;
    private boolean zwd;

    public fyz() {
        super(1538);
    }

    public SFColorRGBA getInnerColor() {
        return this.InnerColor;
    }

    public void setInnerColor(SFColorRGBA sFColorRGBA) {
        this.InnerColor = sFColorRGBA;
    }

    public float getInnerIntensity() {
        return this.InnerIntensity;
    }

    public void setInnerIntensity(float f) {
        this.InnerIntensity = f;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl) {
        this.InnerOn = bl;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f) {
        this.InnerRadius = f;
    }

    public boolean isOn() {
        return this.zwd;
    }

    public void setOn(boolean bl) {
        this.zwd = bl;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n) {
        this.OuterColorNumber = n;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl) {
        this.OuterOn = bl;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f) {
        this.OuterRadius = f;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }

    public int lgd() {
        return this.aipg;
    }

    public void cpu(int n) {
        this.aipg = n;
    }
}

