// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class iob
extends emy {
    public static int iZV = 1;
    public static int iZW = 2;
    public static int buX = 4;
    public static int ModifyPosition = 8;
    public static int ModifyRotation = 16;
    public static int bst = 32;
    public static int iZX = 64;
    public static int He = 128;
    public static int iZY = 256;
    public static int iZZ = 512;
    private int jaa = 0;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private int jab = 0;
    private float Radius = 1.0f;
    private SFVector3 bhH = null;
    private String afr = null;
    private boolean V = false;
    private boolean Sk = true;
    private boolean ivg = true;
    private SFColorRGBA jac = null;

    iob() {
        this.cd(1541);
    }

    public void a(iob iob2) {
        this.jaa = iob2.jaa;
        this.Position = iob2.Position;
        this.Rotation = iob2.Rotation;
        this.jab = iob2.jab;
        this.Radius = iob2.Radius;
        this.bhH = iob2.bhH;
        this.afr = iob2.afr;
        this.V = iob2.V;
        this.Sk = iob2.Sk;
        this.ivg = iob2.ivg;
        this.jac = iob2.jac;
        super.a(iob2);
    }

    public boolean j() {
        return this.V;
    }

    public void b(boolean bl2) {
        this.V = bl2;
    }

    public int getColorNumber() {
        return this.jab;
    }

    public void setColorNumber(int n2) {
        this.jab = n2;
    }

    public String getMeshName() {
        return this.afr;
    }

    public void setMeshName(String string) {
        this.afr = string;
    }

    public boolean isOn() {
        return this.Sk;
    }

    public void setOn(boolean bl2) {
        this.Sk = bl2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public float getRadius() {
        return this.Radius;
    }

    public void setRadius(float f2) {
        this.Radius = f2;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public SFVector3 getScale() {
        return this.bhH;
    }

    public void setScale(SFVector3 sFVector3) {
        this.bhH = sFVector3;
    }

    public int bHP() {
        return this.jaa;
    }

    public void DE(int n2) {
        this.jaa = n2;
    }

    public SFColorRGBA bHQ() {
        return this.jac;
    }

    public void V(SFColorRGBA sFColorRGBA) {
        this.jac = sFColorRGBA;
    }

    public boolean bHR() {
        return this.ivg;
    }

    public void mn(boolean bl2) {
        this.ivg = bl2;
    }
}

