// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mqe
extends SFResourceResponseBase {
    private int agn;
    private String ajso;
    private int ResourceType;
    private SFGUID eer = null;
    private SFVector3 Position = null;
    private nir Rotation = null;

    public mqe() {
        this.bmya = 4;
    }

    public int kph() {
        return this.agn;
    }

    public String ezv() {
        return this.ajso;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }
}

