// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class fci
extends lyx {
    public static int fVW = 1;
    public static int aMk = 2;
    public static int fVX = 4;
    public static int fVY = 8;
    public static int He = 16;
    public static int ModifyRotation = 32;
    public static int ModifyPosition = 64;
    public static int fVZ = 128;
    private int fWa;
    private boolean fWb;
    private float fWc;
    private SFColorRGBA fWd;
    private SFVector3 bhH;
    private String aQy;
    private jei Rotation;
    private SFVector3 Position;

    fci() {
        this.cd(1806);
    }

    public int aMS() {
        return this.fWa;
    }

    public void sx(int n2) {
        this.fWa = n2;
    }

    public float getLogicalDistance() {
        return this.fWc;
    }

    public void setLogicalDistance(float f2) {
        this.fWc = f2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public boolean isRenderAfterPlanets() {
        return this.fWb;
    }

    public void setRenderAfterPlanets(boolean bl2) {
        this.fWb = bl2;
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

    public SFColorRGBA getSkyObjectColor() {
        return this.fWd;
    }

    public void setSkyObjectColor(SFColorRGBA sFColorRGBA) {
        this.fWd = sFColorRGBA;
    }

    public String getXMLName() {
        return this.aQy;
    }

    public void setXMLName(String string) {
        this.aQy = string;
    }
}

