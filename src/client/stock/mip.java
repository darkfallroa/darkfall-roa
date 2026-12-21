// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class mip
extends min {
    public static int bkxq = 1;
    public static int bkxr = 2;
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
    private int bkxs = 0;
    private boolean OuterOn = false;
    private boolean InnerOn = false;
    private String TextureName = null;
    private int OuterColorNumber = 0;
    private SFVector3 Position = null;
    private float InnerRadius = 0.0f;
    private float OuterRadius = 0.0f;
    private SFColorRGBA InnerColor = null;
    private float InnerIntensity = 0.0f;
    private boolean njs;
    private boolean zwd;

    mip() {
        this.clt(1539);
    }

    public void aaa(mip mip2) {
        this.bkxs = mip2.bkxs;
        this.OuterOn = mip2.OuterOn;
        this.InnerOn = mip2.InnerOn;
        this.TextureName = mip2.TextureName;
        this.OuterColorNumber = mip2.OuterColorNumber;
        this.Position = mip2.Position;
        this.InnerRadius = mip2.InnerRadius;
        this.OuterRadius = mip2.OuterRadius;
        this.InnerColor = mip2.InnerColor;
        this.InnerIntensity = mip2.InnerIntensity;
        this.njs = mip2.njs;
        this.zwd = mip2.zwd;
        super.aaa(mip2);
    }

    public boolean lli() {
        return this.njs;
    }

    public void ayg(boolean bl) {
        this.njs = bl;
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

    public int rel() {
        return this.bkxs;
    }

    public void dqe(int n) {
        this.bkxs = n;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
    }
}

