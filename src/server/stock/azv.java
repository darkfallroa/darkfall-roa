// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class azv {
    private SFGUID bT;
    private String ResourceTypeName;
    private int ResourceType;
    private SFVector3 brV;
    private jei brW;

    public boolean Hj() {
        assert (this.ResourceType > 0);
        return hsj.bvJ().isDescendant(this.ResourceType, lft.lfB);
    }

    public boolean Hk() {
        return hsj.bvJ().isDescendant(this.ResourceType, lft.lfC);
    }

    public int getBase() {
        String string = this.ResourceTypeName + "_Base";
        return hsj.bvJ().getType(string);
    }

    public final SFGUID aj() {
        return this.bT;
    }

    public final void c(SFGUID sFGUID) {
        this.bT = sFGUID;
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

    public final String Hn() {
        return this.ResourceTypeName;
    }

    public final void di(String string) {
        this.ResourceTypeName = string;
    }
}

