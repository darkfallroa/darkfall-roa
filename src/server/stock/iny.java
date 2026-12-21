// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class iny
extends emy {
    public static int iZQ = 1;
    public static int iZR = 2;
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
    private int iZS = 0;
    private boolean OuterOn = false;
    private boolean InnerOn = false;
    private String TextureName = null;
    private int OuterColorNumber = 0;
    private SFVector3 Position = null;
    private float InnerRadius = 0.0f;
    private float OuterRadius = 0.0f;
    private SFColorRGBA InnerColor = null;
    private float InnerIntensity = 0.0f;
    private boolean V;
    private boolean Sk;

    iny() {
        this.cd(1539);
    }

    public void a(iny iny2) {
        this.iZS = iny2.iZS;
        this.OuterOn = iny2.OuterOn;
        this.InnerOn = iny2.InnerOn;
        this.TextureName = iny2.TextureName;
        this.OuterColorNumber = iny2.OuterColorNumber;
        this.Position = iny2.Position;
        this.InnerRadius = iny2.InnerRadius;
        this.OuterRadius = iny2.OuterRadius;
        this.InnerColor = iny2.InnerColor;
        this.InnerIntensity = iny2.InnerIntensity;
        this.V = iny2.V;
        this.Sk = iny2.Sk;
        super.a(iny2);
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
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

    public int bHO() {
        return this.iZS;
    }

    public void DD(int n2) {
        this.iZS = n2;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }
}

