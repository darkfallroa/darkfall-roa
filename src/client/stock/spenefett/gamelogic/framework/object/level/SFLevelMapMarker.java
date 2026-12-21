// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.level;

import spenefett.gamelogic.framework.object.level.SFLevelMapMarker$LevelMapMarkerTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFLevelMapMarker {
    private SFVector3 Position = null;
    private String ResourceName = null;
    private SFGUID GUID = null;
    private SFLevelMapMarker$LevelMapMarkerTypes oug = SFLevelMapMarker$LevelMapMarkerTypes.UNKNOWN;

    public void setResourceName(String string) {
        this.ResourceName = string;
        this.fui();
    }

    public String getResourceName() {
        return this.ResourceName;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    private void fui() {
        this.oug = this.ResourceName.equalsIgnoreCase("r_Marker Enchantment Station") ? SFLevelMapMarker$LevelMapMarkerTypes.ENCHANTMENT_STATION : (this.ResourceName.equalsIgnoreCase("r_Marker Laboratory") ? SFLevelMapMarker$LevelMapMarkerTypes.LABORATORY : (this.ResourceName.equalsIgnoreCase("r_Marker Anvil") ? SFLevelMapMarker$LevelMapMarkerTypes.ANVIL : (this.ResourceName.equalsIgnoreCase("r_Marker Oven") ? SFLevelMapMarker$LevelMapMarkerTypes.OVEN : (this.ResourceName.equalsIgnoreCase("r_Marker Smelter") ? SFLevelMapMarker$LevelMapMarkerTypes.SMELTER : (this.ResourceName.equalsIgnoreCase("r_Marker Workbench") ? SFLevelMapMarker$LevelMapMarkerTypes.WORKBENCH : (this.ResourceName.equalsIgnoreCase("r_Marker Bank") ? SFLevelMapMarker$LevelMapMarkerTypes.BANK : SFLevelMapMarker$LevelMapMarkerTypes.UNKNOWN))))));
    }

    public int getResourceType() {
        return this.oug.getResourceType();
    }

    public String getUtteredLabel() {
        return this.oug.getUtteredLabel();
    }
}

