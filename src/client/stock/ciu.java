// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ciu {
    private SFGUID pjv;
    private SFVector3 Position;
    private int ResourceType;
    private String DisplayName;
    private SFVector3[] dns;
    private boolean pkj;

    public ciu(SFGUID sFGUID, SFVector3 sFVector3, int n, String string, SFVector3[] sFVector3Array) {
        this.pjv = sFGUID;
        this.Position = sFVector3;
        this.ResourceType = n;
        this.DisplayName = string;
        this.dns = sFVector3Array;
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

    public SFVector3[] fzy() {
        return this.dns;
    }

    public boolean fzz() {
        return this.pkj;
    }
}

