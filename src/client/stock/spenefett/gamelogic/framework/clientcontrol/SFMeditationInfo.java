// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamOmitField;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="Meditation")
public class SFMeditationInfo {
    private int MeditationType;
    private String ResourceName;
    private float MeditationPoints;
    private float TicksPerMinute;
    private float MaxLevel;
    private float AdvancementRate;
    @XStreamOmitField
    private int ResourceType;
    @XStreamAlias(value="Children")
    private Map Children = ner.rzk();

    public void copyTo(Map map2) {
        for (SFMeditationInfo sFMeditationInfo : this.Children.values()) {
            sFMeditationInfo.ResourceType = this.getMeditationResourceType(sFMeditationInfo.getMeditationType(), sFMeditationInfo.getResourceName());
        }
        map2.putAll(this.Children);
    }

    public String getResourceName() {
        return this.ResourceName;
    }

    private int getMeditationResourceType(int n, String string) {
        switch (n) {
            case 0: {
                return SFGamelogicInfo.sbz().arm(string);
            }
            case 1: {
                return SFAttributeTypes.ace(string);
            }
        }
        return -1;
    }

    public float getMeditationPoints() {
        return this.MeditationPoints;
    }

    public float getTicksPerMinute() {
        return this.TicksPerMinute;
    }

    public float getMaxLevel() {
        return this.MaxLevel;
    }

    public float getAdvancementRate() {
        return this.AdvancementRate;
    }

    public final int getMeditationType() {
        return this.MeditationType;
    }

    public final int getResourceType() {
        return this.ResourceType;
    }
}

