// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFCapitalAreaConfig;

@XStreamAlias(value="Config")
public class SFNewbieTilesConfig {
    private static final String LOG_NAME = "SFNewbieTilesConfig";
    private List newbieTiles = ner.rzj();
    private List capitalAreas = ner.rzj();
    private double invaderRevealDelaySeconds = 60.0;
    private double invaderPositionUpdateSeconds = 30.0;
    private boolean invaderMarkersEnabled = true;
    private transient Map CapitalAreaByTile = null;

    public void copy(SFNewbieTilesConfig sFNewbieTilesConfig) {
        if (sFNewbieTilesConfig.newbieTiles != null) {
            this.newbieTiles.addAll(sFNewbieTilesConfig.newbieTiles);
        }
        if (sFNewbieTilesConfig.capitalAreas != null) {
            this.capitalAreas.addAll(sFNewbieTilesConfig.capitalAreas);
        }
        if (sFNewbieTilesConfig.invaderRevealDelaySeconds > 0.0) {
            this.invaderRevealDelaySeconds = sFNewbieTilesConfig.invaderRevealDelaySeconds;
        }
        if (sFNewbieTilesConfig.invaderPositionUpdateSeconds > 0.0) {
            this.invaderPositionUpdateSeconds = sFNewbieTilesConfig.invaderPositionUpdateSeconds;
        }
        this.invaderMarkersEnabled = sFNewbieTilesConfig.invaderMarkersEnabled;
        this.CapitalAreaByTile = null;
    }

    public List getNewbieTiles() {
        return this.newbieTiles;
    }

    public double getInvaderRevealDelaySeconds() {
        return this.invaderRevealDelaySeconds;
    }

    public double getInvaderPositionUpdateSeconds() {
        return this.invaderPositionUpdateSeconds;
    }

    public boolean isInvaderMarkersEnabled() {
        return this.invaderMarkersEnabled;
    }

    public void addCapitalArea(String string, String ... stringArray) {
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < stringArray.length; ++i) {
            arrayList.add(stringArray[i]);
        }
        if (this.capitalAreas == null) {
            this.capitalAreas = ner.rzj();
        }
        this.capitalAreas.add(new SFCapitalAreaConfig(string, arrayList));
        this.CapitalAreaByTile = null;
    }

    public SFRaceAlliance getCapitalAreaAlliance(String string) {
        if (string == null) {
            return SFRaceAlliance.UNKNOWN;
        }
        SFRaceAlliance sFRaceAlliance = (SFRaceAlliance)((Object)this.getCapitalAreaByTile().get(string.toLowerCase()));
        return sFRaceAlliance != null ? sFRaceAlliance : SFRaceAlliance.UNKNOWN;
    }

    private Map getCapitalAreaByTile() {
        if (this.CapitalAreaByTile != null) {
            return this.CapitalAreaByTile;
        }
        Map map2 = ner.rzk();
        if (this.capitalAreas != null) {
            for (SFCapitalAreaConfig sFCapitalAreaConfig : this.capitalAreas) {
                if (sFCapitalAreaConfig == null || sFCapitalAreaConfig.getAlliance() == null || sFCapitalAreaConfig.ups() == null) continue;
                SFRaceAlliance sFRaceAlliance = SFRaceAlliance.UNKNOWN;
                try {
                    sFRaceAlliance = SFRaceAlliance.valueOf(sFCapitalAreaConfig.getAlliance().trim().toUpperCase());
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    nhv.aav(5, LOG_NAME, "Unknown alliance '" + sFCapitalAreaConfig.getAlliance() + "' in capitalAreas, block ignored");
                }
                if (sFRaceAlliance == SFRaceAlliance.UNKNOWN) continue;
                for (String string : sFCapitalAreaConfig.ups()) {
                    if (string == null) continue;
                    String string2 = string.trim().toLowerCase();
                    if (map2.containsKey(string2) && map2.get(string2) != sFRaceAlliance) {
                        nhv.aav(5, LOG_NAME, "Tile " + string2 + " listed under two alliances in capitalAreas, keeping " + String.valueOf(map2.get(string2)));
                        continue;
                    }
                    map2.put(string2, sFRaceAlliance);
                }
            }
        }
        this.CapitalAreaByTile = map2;
        return map2;
    }
}

