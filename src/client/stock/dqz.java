// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dqz {
    private SFGUID eer;
    private String ResourceTypeName;
    private int ResourceType;
    private SFVector3 nev;
    private nir nex;

    public boolean jkz() {
        return this.ResourceTypeName.toLowerCase().endsWith("start");
    }

    public boolean jla() {
        return this.ResourceTypeName.toLowerCase().endsWith("middle");
    }

    public boolean jlb() {
        return this.ResourceTypeName.toLowerCase().endsWith("end");
    }

    public final SFGUID jlc() {
        return this.eer;
    }

    public final void bcr(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public final String jld() {
        return this.ResourceTypeName;
    }

    public final void arq(String string) {
        this.ResourceTypeName = string;
    }

    public final int jle() {
        return this.ResourceType;
    }

    public final void cdi(int n) {
        this.ResourceType = n;
    }

    public final SFVector3 jlf() {
        return this.nev;
    }

    public final void afy(SFVector3 sFVector3) {
        this.nev = sFVector3;
    }

    public final nir jlg() {
        return this.nex;
    }

    public final void abo(nir nir2) {
        this.nex = nir2;
    }
}

