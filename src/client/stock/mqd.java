// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.util.SFGUID;

public class mqd
extends SFResourceResponseBase {
    private int agn;
    private String ajso;
    private int ResourceType;
    private SFGUID eer = null;

    mqd() {
        this.bmya = 1;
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
}

