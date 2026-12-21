// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.Map;

@XStreamAlias(value="SkillMediation")
public class SFSkillMeditationInfo {
    private String SkillResourceName;
    private float SkillMeditationPoints;
    private float TicksPerMinute;
    private float MaxLevel;
    private float AdvancementRate;
    @XStreamAlias(value="Children")
    private Map Children = kvs.cgz();

    public void addChild(String string, int n2, int n3, float f2, float f3) {
        SFSkillMeditationInfo sFSkillMeditationInfo = new SFSkillMeditationInfo();
        sFSkillMeditationInfo.SkillResourceName = string;
        sFSkillMeditationInfo.SkillMeditationPoints = n2;
        sFSkillMeditationInfo.TicksPerMinute = n3;
        sFSkillMeditationInfo.MaxLevel = f2;
        sFSkillMeditationInfo.AdvancementRate = f3;
        this.Children.put(sFSkillMeditationInfo.SkillResourceName, sFSkillMeditationInfo);
    }

    public void copyTo(Map map2) {
        map2.putAll(this.Children);
    }

    public String getSkillResourceName() {
        return this.SkillResourceName;
    }

    public void setSkillResourceName(String string) {
        this.SkillResourceName = string;
    }

    public float getSkillMeditationPoints() {
        return this.SkillMeditationPoints;
    }

    public void setSkillMeditationPoints(int n2) {
        this.SkillMeditationPoints = n2;
    }

    public float getTicksPerMinute() {
        return this.TicksPerMinute;
    }

    public void setTicksPerMinute(int n2) {
        this.TicksPerMinute = n2;
    }

    public float getMaxLevel() {
        return this.MaxLevel;
    }

    public void setMaxLevel(float f2) {
        this.MaxLevel = f2;
    }

    public float getAdvancementRate() {
        return this.AdvancementRate;
    }

    public void setAdvancementRate(float f2) {
        this.AdvancementRate = f2;
    }
}

