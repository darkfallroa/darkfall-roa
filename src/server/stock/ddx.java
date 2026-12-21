// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ddx {
    private String aQy;
    private String ob;
    private SFVector3 Position;
    private SFVector3 Rotation;
    private SFColorRGBA DiffuseColor;
    private SFGUID GUID;
    private boolean dzB;

    public String getXMLName() {
        return this.aQy;
    }

    public void setXMLName(String string) {
        this.aQy = string;
    }

    public String getVersion() {
        return this.ob;
    }

    public void setVersion(String string) {
        this.ob = string;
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

    public SFGUID Fd() {
        return this.GUID;
    }

    public void et(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public boolean aca() {
        return this.dzB;
    }

    public void el(boolean bl2) {
        this.dzB = bl2;
    }
}

