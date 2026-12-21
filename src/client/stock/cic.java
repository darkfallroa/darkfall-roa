// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cic {
    private SFGUID GUID = null;
    private String Name = null;
    private int ResourceType = -1;
    private SFVector3 Position = null;

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public cic(int n, SFVector3 sFVector3) {
        this.ResourceType = n;
        this.Position = sFVector3;
    }

    public boolean fya() {
        return this.GUID != null;
    }
}

