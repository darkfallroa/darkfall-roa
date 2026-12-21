// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class afg {
    private String Name;
    private SFVector3 Position;
    private SFGUID GUID;

    public afg() {
    }

    public afg(String string, SFVector3 sFVector3, SFGUID sFGUID) {
        this.Name = string;
        this.Position = sFVector3;
        this.GUID = sFGUID;
    }

    public String getName() {
        return this.Name;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public String toString() {
        return "SFAdminCityInfoUtil{Name='" + this.Name + "', Position=" + String.valueOf(this.Position) + ", GUID=" + String.valueOf(this.GUID) + "}";
    }
}

