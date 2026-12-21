// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object;

import com.thoughtworks.xstream.annotations.XStreamAlias;

@XStreamAlias(value="Config")
public class SFMasteryCraftingConfig {
    private boolean NPCCityTileAllowed = false;
    private boolean CapitalCityTileAllowed = false;
    private boolean LawfulTileAllowed = false;
    private boolean RaceFactionCityAllowed = false;

    public void copy(SFMasteryCraftingConfig sFMasteryCraftingConfig) {
        this.NPCCityTileAllowed = sFMasteryCraftingConfig.isNPCCityTileAllowed();
        this.CapitalCityTileAllowed = sFMasteryCraftingConfig.isCapitalCityTileAllowed();
        this.LawfulTileAllowed = sFMasteryCraftingConfig.isLawfulTileAllowed();
        this.RaceFactionCityAllowed = sFMasteryCraftingConfig.isRaceFactionCityAllowed();
    }

    public boolean isNPCCityTileAllowed() {
        return this.NPCCityTileAllowed;
    }

    public boolean isCapitalCityTileAllowed() {
        return this.CapitalCityTileAllowed;
    }

    public boolean isLawfulTileAllowed() {
        return this.LawfulTileAllowed;
    }

    public boolean isRaceFactionCityAllowed() {
        return this.RaceFactionCityAllowed;
    }

    public String toString() {
        return "SFMasteryCraftingConfig{NPCCityTileAllowed=" + this.NPCCityTileAllowed + ", CapitalCityTileAllowed=" + this.CapitalCityTileAllowed + ", LawfulTileAllowed=" + this.LawfulTileAllowed + ", RaceFactionCityAllowed=" + this.RaceFactionCityAllowed + "}";
    }
}

