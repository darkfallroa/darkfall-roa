// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.interaction.quest.utils;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;
import java.util.Map;

@XStreamAlias(value="Achievement")
public class SFAchievementInfo {
    private String ResourceName;
    private String DisplayName;
    private List ReqAchievements;
    @XStreamAlias(value="Attributes")
    private List AttributesList;
    @XStreamAlias(value="Children")
    private Map Children = ner.rzk();

    public void addChild(String string, String string2, List list, List list2) {
        SFAchievementInfo sFAchievementInfo = new SFAchievementInfo();
        sFAchievementInfo.ResourceName = string;
        sFAchievementInfo.DisplayName = string2;
        sFAchievementInfo.AttributesList = list2;
        sFAchievementInfo.ReqAchievements = list;
        this.Children.put(sFAchievementInfo.ResourceName, sFAchievementInfo);
    }

    public void copyTo(Map map2) {
        map2.putAll(this.Children);
    }

    public List getAttributesList() {
        return this.AttributesList;
    }

    public void setAttributesList(List list) {
        this.AttributesList = list;
    }

    public String getResourceName() {
        return this.ResourceName;
    }

    public void setResourceName(String string) {
        this.ResourceName = string;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
    }

    public List getReqAchievements() {
        return this.ReqAchievements;
    }

    public void setReqAchievements(List list) {
        this.ReqAchievements = list;
    }
}

