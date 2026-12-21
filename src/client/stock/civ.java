// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class civ {
    private SFGUID pjv;
    private SFVector3 Position;
    private int ResourceType;
    private String DisplayName;
    private String[] dnt;
    private int[] dnu;
    private int dnv = 0;
    private dea[] pkk;
    private boolean pkj;

    public civ(SFGUID sFGUID, SFVector3 sFVector3, int n, String string, String[] stringArray, int[] nArray, int n2, dea[] deaArray) {
        this.pjv = sFGUID;
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
        this.dnt = stringArray;
        this.dnu = nArray;
        this.dnv = n2;
        this.pkk = deaArray;
    }

    public SFGUID fzv() {
        return this.pjv;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public String getDisplayName() {
        this.pkj = false;
        return this.DisplayName;
    }

    public String[] gaa() {
        return this.dnt;
    }

    public int[] gab() {
        return this.dnu;
    }

    public int gac() {
        return this.dnv;
    }

    public boolean fzz() {
        return this.pkj;
    }

    public dea[] gad() {
        return this.pkk;
    }

    public void aaa(dea[] deaArray) {
        this.pkk = deaArray;
    }
}

