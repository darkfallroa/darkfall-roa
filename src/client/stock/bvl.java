// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bvl {
    private SFGUID eer;
    private String ResourceTypeName;
    private int ResourceType;
    private SFVector3 nev;
    private nir nex;

    public final boolean fag() {
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vgd);
    }

    public final boolean fah() {
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vge);
    }

    public final boolean fai() {
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vgg);
    }

    public final SFGUID faj() {
        return this.eer;
    }

    public final void apk(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public final String fak() {
        return this.ResourceTypeName;
    }

    public final void akw(String string) {
        this.ResourceTypeName = string;
    }

    public final int fal() {
        return this.ResourceType;
    }

    public final void ayk(int n) {
        this.ResourceType = n;
    }

    public final SFVector3 fam() {
        return this.nev;
    }

    public final void adb(SFVector3 sFVector3) {
        this.nev = sFVector3;
    }

    public final nir fan() {
        return this.nex;
    }

    public final void aad(nir nir2) {
        this.nex = nir2;
    }
}

