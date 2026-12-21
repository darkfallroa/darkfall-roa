// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.territory;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;

@XStreamAlias(value="Holding")
public class SFTerritoryHoldingDef {
    public static final String KIND_CITY = "city";
    public static final String KIND_HAMLET = "hamlet";
    public static final String KIND_LAND_TOWER = "landtower";
    @XStreamAsAttribute
    @XStreamAlias(value="Name")
    public String Name;
    @XStreamAsAttribute
    @XStreamAlias(value="Kind")
    public String Kind;
    @XStreamAsAttribute
    @XStreamAlias(value="Tile")
    public String Tile;
    @XStreamAsAttribute
    @XStreamAlias(value="Gateway")
    public String Gateway;
    @XStreamAsAttribute
    @XStreamAlias(value="Lawful")
    public boolean czj;

    public boolean isCity() {
        return KIND_CITY.equalsIgnoreCase(this.Kind);
    }

    public boolean isLandTower() {
        return KIND_LAND_TOWER.equalsIgnoreCase(this.Kind);
    }

    public String getKindOrDefault() {
        if (this.isCity()) {
            return KIND_CITY;
        }
        if (this.isLandTower()) {
            return KIND_LAND_TOWER;
        }
        return KIND_HAMLET;
    }
}

