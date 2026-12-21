// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bor {
    private SFGUID GUID = null;
    private int ResourceType = -1;
    private SFVector3 Position = null;
    private String Name = null;
    private SFGUID lux = null;
    private String luy = null;

    public SFGUID getGUID() {
        return this.GUID;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public String getName() {
        return this.Name;
    }

    public SFGUID epi() {
        return this.lux;
    }

    public String epj() {
        return this.luy;
    }

    public bor(SFGUID sFGUID, int n, SFVector3 sFVector3, String string, SFGUID sFGUID2, String string2) {
        this.GUID = sFGUID;
        this.ResourceType = n;
        this.Position = sFVector3;
        this.Name = string;
        this.lux = sFGUID2;
        this.luy = string2;
    }
}

