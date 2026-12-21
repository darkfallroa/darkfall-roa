// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class bnz {
    private SFGUID lkt;
    private int lku = -1;
    private String Name;
    private SFVector3 Position;

    public bnz() {
    }

    public bnz(SFGUID sFGUID, SFTerritoryResourceType sFTerritoryResourceType, String string, SFVector3 sFVector3) {
        this.lkt = sFGUID;
        this.lku = sFTerritoryResourceType == null ? -1 : sFTerritoryResourceType.ordinal();
        this.Name = string;
        this.Position = sFVector3;
    }

    public SFGUID ehf() {
        return this.lkt;
    }

    public SFTerritoryResourceType ehg() {
        if (this.lku < 0) {
            return null;
        }
        SFTerritoryResourceType[] sFTerritoryResourceTypeArray = SFTerritoryResourceType.values();
        if (this.lku >= sFTerritoryResourceTypeArray.length) {
            return null;
        }
        return sFTerritoryResourceTypeArray[this.lku];
    }

    public String getName() {
        return this.Name;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof bnz)) {
            return false;
        }
        bnz bnz2 = (bnz)object;
        if (this.lku != bnz2.lku) {
            return false;
        }
        if (this.lkt == null) {
            return bnz2.lkt == null;
        }
        return this.lkt.equals(bnz2.lkt);
    }

    public int hashCode() {
        int n = this.lkt != null ? this.lkt.hashCode() : 0;
        n = 31 * n + this.lku;
        return n;
    }

    public String toString() {
        return "SFTerritoryResource{" + String.valueOf((Object)this.ehg()) + " " + String.valueOf(this.lkt) + " name='" + this.Name + "' pos=" + String.valueOf(this.Position) + "}";
    }
}

