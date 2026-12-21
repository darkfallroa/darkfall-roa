// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

@XStreamAlias(value="Markers")
public class SFQuestMarkerUtil {
    private String FileName;
    public String Caption;
    public String MarkerIconType;
    private SFVector3 Position;
    private String MarkerTargetType;
    private boolean Visible = true;

    public boolean equals(SFQuestMarkerUtil sFQuestMarkerUtil) {
        if (sFQuestMarkerUtil == null) {
            return false;
        }
        if (sFQuestMarkerUtil.MarkerTargetType == SFMinimapMarker$MarkerTypes.FREE.name()) {
            return sFQuestMarkerUtil.Position == this.Position;
        }
        return sFQuestMarkerUtil.FileName == this.FileName;
    }

    public SFVector3 getPosition() {
        if (this.MarkerTargetType.equals(SFMinimapMarker$MarkerTypes.FREE.name())) {
            return this.Position;
        }
        return null;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public String getMarkerTargetType() {
        return this.MarkerTargetType;
    }

    public void setMarkerTargetType(String string) {
        this.MarkerTargetType = string;
    }

    public String getFileName() {
        if (!this.MarkerTargetType.equals(SFMinimapMarker$MarkerTypes.FREE.name())) {
            return this.FileName;
        }
        return null;
    }

    public void setFileName(String string) {
        this.FileName = string;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl2) {
        this.Visible = bl2;
    }
}

