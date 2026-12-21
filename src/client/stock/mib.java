// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class mib
extends mid {
    public static int bkuw = 1;
    public static int aiuy = 2;
    public static int bkux = 4;
    public static int bkuy = 8;
    public static int ahpq = 16;
    public static int ModifyRotation = 32;
    public static int ModifyPosition = 64;
    public static int bkuz = 128;
    private int bkva;
    private boolean bkvb;
    private float bkvc;
    private SFColorRGBA bkvd;
    private SFVector3 zrn;
    private String zri;
    private nir Rotation;
    private SFVector3 Position;

    mib() {
        this.clt(1806);
    }

    public int rea() {
        return this.bkva;
    }

    public void dpw(int n) {
        this.bkva = n;
    }

    public float getLogicalDistance() {
        return this.bkvc;
    }

    public void setLogicalDistance(float f) {
        this.bkvc = f;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public boolean isRenderAfterPlanets() {
        return this.bkvb;
    }

    public void setRenderAfterPlanets(boolean bl) {
        this.bkvb = bl;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public SFVector3 getScale() {
        return this.zrn;
    }

    public void setScale(SFVector3 sFVector3) {
        this.zrn = sFVector3;
    }

    public SFColorRGBA getSkyObjectColor() {
        return this.bkvd;
    }

    public void setSkyObjectColor(SFColorRGBA sFColorRGBA) {
        this.bkvd = sFColorRGBA;
    }

    public String getXMLName() {
        return this.zri;
    }

    public void setXMLName(String string) {
        this.zri = string;
    }
}

