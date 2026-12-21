// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eyu
extends SFResourceResponseBase {
    private int cW;
    private String rX;
    private int ResourceType;
    private SFGUID bT = null;
    private SFVector3 Position = null;
    private jei Rotation = null;

    public eyu() {
        this.fuk = 4;
    }

    public int getResult() {
        return this.cW;
    }

    public String getErrorString() {
        return this.rX;
    }

    public int br() {
        return this.ResourceType;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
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
}

