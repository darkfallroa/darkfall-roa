// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class hjw
extends ivj {
    public static int buX = 4;
    public static int ModifyPosition = 8;
    public static int imM = 16;
    public static int imN = 32;
    public static int imO = 64;
    public static int imP = 128;
    public static int oT = 256;
    public static int imQ = 512;
    public static int imR = 1024;
    public static int imS = 2048;
    private int imT;
    private boolean OuterOn;
    private boolean InnerOn;
    private String TextureName;
    private int OuterColorNumber;
    private SFVector3 Position;
    private float InnerRadius;
    private float OuterRadius;
    private SFColorRGBA InnerColor;
    private float InnerIntensity;
    private boolean Sk;

    public hjw() {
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

    public void setInnerIntensity(float f2) {
        this.InnerIntensity = f2;
    }

    public boolean isInnerOn() {
        return this.InnerOn;
    }

    public void setInnerOn(boolean bl2) {
        this.InnerOn = bl2;
    }

    public float getInnerRadius() {
        return this.InnerRadius;
    }

    public void setInnerRadius(float f2) {
        this.InnerRadius = f2;
    }

    public boolean isOn() {
        return this.Sk;
    }

    public void setOn(boolean bl2) {
        this.Sk = bl2;
    }

    public int getOuterColorNumber() {
        return this.OuterColorNumber;
    }

    public void setOuterColorNumber(int n2) {
        this.OuterColorNumber = n2;
    }

    public boolean isOuterOn() {
        return this.OuterOn;
    }

    public void setOuterOn(boolean bl2) {
        this.OuterOn = bl2;
    }

    public float getOuterRadius() {
        return this.OuterRadius;
    }

    public void setOuterRadius(float f2) {
        this.OuterRadius = f2;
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

    public int bru() {
        return this.imT;
    }

    public void zC(int n2) {
        this.imT = n2;
    }
}

