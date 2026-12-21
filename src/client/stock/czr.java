// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class czr {
    private SFGUID eer;
    private String ResourceTypeName;
    private int ResourceType;
    private SFVector3 nev;
    private nir nex;

    public boolean hww() {
        assert (this.ResourceType > 0);
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vde);
    }

    public boolean hwx() {
        assert (this.ResourceType > 0);
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vdf);
    }

    public boolean hwy() {
        return SFGamelogicInfo.sby().adz(this.ResourceType, SFResourceConstants.vdg);
    }

    public int hwz() {
        String string = this.ResourceTypeName + "_Base";
        return SFGamelogicInfo.sby().arm(string);
    }

    public final SFGUID hxa() {
        return this.eer;
    }

    public final void azf(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public final int hxb() {
        return this.ResourceType;
    }

    public final void bml(int n) {
        this.ResourceType = n;
    }

    public final SFVector3 hxc() {
        return this.nev;
    }

    public final void afd(SFVector3 sFVector3) {
        this.nev = sFVector3;
    }

    public final nir hxd() {
        return this.nex;
    }

    public final void abe(nir nir2) {
        this.nex = nir2;
    }

    public final String hxe() {
        return this.ResourceTypeName;
    }

    public final void apk(String string) {
        this.ResourceTypeName = string;
    }
}

