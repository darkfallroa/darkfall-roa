// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ndz {
    private String zri;
    private String aksr;
    private SFVector3 Position;
    private SFVector3 Rotation;
    private SFColorRGBA DiffuseColor;
    private SFGUID GUID;
    private boolean book;

    public String getXMLName() {
        return this.zri;
    }

    public void setXMLName(String string) {
        this.zri = string;
    }

    public String ltr() {
        return this.aksr;
    }

    public void axf(String string) {
        this.aksr = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFColorRGBA getDiffuseColor() {
        return this.DiffuseColor;
    }

    public void setDiffuseColor(SFColorRGBA sFColorRGBA) {
        this.DiffuseColor = sFColorRGBA;
    }

    public SFGUID ehf() {
        return this.GUID;
    }

    public void bkl(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public boolean ryq() {
        return this.book;
    }

    public void bot(boolean bl) {
        this.book = bl;
    }
}

