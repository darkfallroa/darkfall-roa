// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gyu {
    private SFGUID bT;
    private String ResourceTypeName;
    private int ResourceType;
    private SFVector3 brV;
    private jei brW;

    public final boolean bmc() {
        return hsj.bvJ().isDescendant(this.ResourceType, lft.lgO);
    }

    public final boolean bmd() {
        return hsj.bvJ().isDescendant(this.ResourceType, lft.lgP);
    }

    public final boolean bme() {
        return hsj.bvJ().isDescendant(this.ResourceType, lft.lgQ);
    }

    public final SFGUID aj() {
        return this.bT;
    }

    public final void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public final String Hn() {
        return this.ResourceTypeName;
    }

    public final void di(String string) {
        this.ResourceTypeName = string;
    }

    public final int br() {
        return this.ResourceType;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final SFVector3 Hl() {
        return this.brV;
    }

    public final void P(SFVector3 sFVector3) {
        this.brV = sFVector3;
    }

    public final jei Hm() {
        return this.brW;
    }

    public final void l(jei jei2) {
        this.brW = jei2;
    }
}

