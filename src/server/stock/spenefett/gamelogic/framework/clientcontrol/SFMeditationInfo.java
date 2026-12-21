// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamOmitField;
import java.util.Map;

@XStreamAlias(value="Meditation")
public class SFMeditationInfo {
    private int MeditationType;
    private String ResourceName;
    private float lFQ;
    private float TicksPerMinute;
    private float MaxLevel;
    private float AdvancementRate;
    @XStreamOmitField
    private int ResourceType;
    @XStreamAlias(value="Children")
    private Map Children = kvs.cgz();

    public void copyTo(Map map2) {
        for (SFMeditationInfo sFMeditationInfo : this.Children.values()) {
            sFMeditationInfo.ResourceType = this.getMeditationResourceType(sFMeditationInfo.getMeditationType(), sFMeditationInfo.getResourceName());
        }
        map2.putAll(this.Children);
    }

    public String getResourceName() {
        return this.ResourceName;
    }

    private int getMeditationResourceType(int n2, String string) {
        switch (n2) {
            case 0: {
                return hsj.bvK().getType(string);
            }
            case 1: {
                return nc.ai(string);
            }
        }
        return -1;
    }

    public float cvQ() {
        return this.lFQ;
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

    public final int br() {
        return this.ResourceType;
    }
}

