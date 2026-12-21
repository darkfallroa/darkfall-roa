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
    private Map Children = ner.rzk();

    public void addChild(String string, int n, int n2, float f, float f2) {
        SFSkillMeditationInfo sFSkillMeditationInfo = new SFSkillMeditationInfo();
        sFSkillMeditationInfo.SkillResourceName = string;
        sFSkillMeditationInfo.SkillMeditationPoints = n;
        sFSkillMeditationInfo.TicksPerMinute = n2;
        sFSkillMeditationInfo.MaxLevel = f;
        sFSkillMeditationInfo.AdvancementRate = f2;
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

    public void setSkillMeditationPoints(int n) {
        this.SkillMeditationPoints = n;
    }

    public float getTicksPerMinute() {
        return this.TicksPerMinute;
    }

    public void setTicksPerMinute(int n) {
        this.TicksPerMinute = n;
    }

    public float getMaxLevel() {
        return this.MaxLevel;
    }

    public void setMaxLevel(float f) {
        this.MaxLevel = f;
    }

    public float getAdvancementRate() {
        return this.AdvancementRate;
    }

    public void setAdvancementRate(float f) {
        this.AdvancementRate = f;
    }
}

