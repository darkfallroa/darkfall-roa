// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.quest.definition;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamOmitField;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;

@XStreamAlias(value="SFSimpleQuest")
public class SFSimpleQuestDefinitionNew
extends SFQuestDefinition {
    public String QuestEndNpcName = null;
    public String QuestEndTargetMarkerCaption = null;
    public boolean ShowMarkerOnTarget = false;
    public boolean NonAliveTarget = false;
    private String TimeLimit = null;
    @XStreamOmitField
    public int[] IntArrayTimeLimit = null;
    public boolean SurvivalMode = false;
    private boolean ChainQuest = false;
    public String QuestFinishedText = null;
    public String QuestDiaryText = null;
    public String UseSkillMessage = "";
    public boolean OverrideTextProgression = false;
    public SFQuestDefinition$SFResourceAndQuantity[] TargetedResources = new SFQuestDefinition$SFResourceAndQuantity[0];
    public SFQuestDefinition$SFRewards[] Rewards = new SFQuestDefinition$SFRewards[0];
    public String SkillName = "";
    @XStreamAlias(value="Marker")
    public SFQuestMarkerUtil[] Markers = null;
    public boolean LinkedSpawnpoints = false;
    @XStreamOmitField
    private List MarkerList;
    @XStreamOmitField
    private boolean MarkersLoaded = false;
    @XStreamOmitField
    private boolean ReLoadMarkers = false;

    public String getTimeLimit() {
        return this.TimeLimit;
    }

    public int[] getIntArrayTimeLimit() {
        if (this.IntArrayTimeLimit == null && this.TimeLimit != null && !this.TimeLimit.equals("")) {
            this.extractValues();
        }
        if (this.IntArrayTimeLimit != null) {
            return (int[])this.IntArrayTimeLimit.clone();
        }
        return new int[]{0, 0, 0};
    }

    public void setTimeLimit(String string) {
        this.TimeLimit = string;
        if (this.TimeLimit != null && !this.TimeLimit.trim().equals("")) {
            this.extractValues();
        }
    }

    private void extractValues() {
        block2: {
            try {
                StringTokenizer stringTokenizer = new StringTokenizer(this.TimeLimit, ":");
                String string = stringTokenizer.nextToken();
                String string2 = stringTokenizer.nextToken();
                String string3 = stringTokenizer.nextToken();
                this.IntArrayTimeLimit = new int[3];
                this.IntArrayTimeLimit[0] = Integer.parseInt(string);
                this.IntArrayTimeLimit[1] = Integer.parseInt(string2);
                this.IntArrayTimeLimit[2] = Integer.parseInt(string3);
            }
            catch (Exception exception) {
                if (s) break block2;
                throw new AssertionError((Object)("Time Limit Format : " + this.TimeLimit));
            }
        }
    }

    public boolean isATimeLimitQuest() {
        return this.TimeLimit != null && !this.TimeLimit.trim().equals("");
    }

    public int getResourceTypeLeastRequiredQuantity() {
        return this.TargetedResources[0].LeastTargets;
    }

    public int getTargetResourceType() {
        return hsj.bvJ().getType(this.TargetedResources[0].ResourceName);
    }

    public int getResourceTypeRequiredQuantity(int n2) {
        String string = hsj.bvJ().getName(n2);
        if (string == null) {
            assert (false);
            return 0;
        }
        for (int i2 = 0; i2 < this.TargetedResources.length; ++i2) {
            String string2 = this.TargetedResources[i2].ResourceName;
            int n3 = hsj.bvJ().getType(string2);
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            return this.TargetedResources[i2].Amount;
        }
        dkh.c(5, "SFSimpleQuestDefinition", "getResourceTypeRequiredQuantity Resource [" + n2 + "] is not a targeted item");
        return 0;
    }

    public int getParentResourceType(int n2) {
        String string = hsj.bvJ().getName(n2);
        if (string == null) {
            return 0;
        }
        int n3 = hsj.bvJ().getType(string);
        for (int i2 = 0; i2 < this.TargetedResources.length; ++i2) {
            String string2 = this.TargetedResources[i2].ResourceName;
            int n4 = hsj.bvJ().getType(string2);
            if (!hsj.bvJ().isDescendant(n3, n4)) continue;
            return n4;
        }
        return 0;
    }

    public int[] getTargetedTypes() {
        int[] nArray = new int[this.TargetedResources.length];
        for (int i2 = 0; i2 < this.TargetedResources.length; ++i2) {
            nArray[i2] = hsj.bvJ().getType(this.TargetedResources[i2].ResourceName);
        }
        return nArray;
    }

    public int getSkillTarget() {
        return hsj.bvJ().getType(this.TargetedResources[0].ResourceName);
    }

    public hir getRewards() {
        hir hir2 = new hir(new int[this.Rewards.length], new int[this.Rewards.length], new float[this.Rewards.length]);
        for (int i2 = 0; i2 < this.Rewards.length; ++i2) {
            ((int[])hir2.fGI)[i2] = hsj.bvJ().getType(this.Rewards[i2].ResourceName);
            ((int[])hir2.fGJ)[i2] = this.Rewards[i2].Amount;
            ((float[])hir2.fGK)[i2] = this.Rewards[i2].Probability;
        }
        return hir2;
    }

    public int getSkillResourceType() {
        return hsj.bvK().getType(this.SkillName);
    }

    public boolean isChainQuest() {
        return this.ChainQuest;
    }

    public void setChainQuest(boolean bl2) {
        if (this.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST && this.Type != SFQuestDefinition$QuestTypes.KILL_QUEST && bl2) {
            dkh.c(5, "SFSimpleQuestDefinition", "setChainQuest() Only A Use Skill On Object Quest Or A Kill Quest Can Be A Chain Quest.Quest Name [" + this.Name + "] QuestID [" + this.ID + "]");
            assert (false);
            this.ChainQuest = false;
            return;
        }
        this.ChainQuest = bl2;
    }

    private void createMarkers() {
        if (this.Markers != null) {
            block6: for (SFQuestMarkerUtil sFQuestMarkerUtil : this.Markers) {
                fbw fbw2 = new fbw();
                fbw2.Caption = sFQuestMarkerUtil.Caption;
                fbw2.Type = QuestMarkerTypes.getOrdinalByName(sFQuestMarkerUtil.MarkerIconType);
                fbw2.fUy = SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()).ordinal();
                fbw2.Visible = sFQuestMarkerUtil.isVisible();
                SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes = SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType());
                switch (sFMinimapMarker$MarkerTypes) {
                    case SPAWN_POINT: {
                        gms gms2 = mc.U(sFQuestMarkerUtil.getFileName());
                        if (gms2 == null) break;
                        fbw2.Position = (SFVector3)gms2.fGI;
                        fbw2.Radius = ((Float)gms2.fGJ).floatValue();
                        assert (fbw2.Position != null) : "Position for Spawnpoint : " + sFQuestMarkerUtil.getFileName() + " and for quest : " + this.Name + " is NULL.";
                        break;
                    }
                    case QUEST_ITEMS: {
                        fbw2.Position = mc.W(sFQuestMarkerUtil.getFileName());
                        assert (fbw2.Position != null) : "Position for Quest Item : " + sFQuestMarkerUtil.getFileName() + " and for quest : " + this.Name + " is NULL.";
                        break;
                    }
                    case PORTALS: {
                        fbw2.Position = mc.aa(sFQuestMarkerUtil.getFileName());
                        assert (fbw2.Position != null) : "Position for Portal : " + sFQuestMarkerUtil.getFileName() + " and for quest : " + this.Name + " is NULL.";
                        break;
                    }
                    case FREE: {
                        fbw2.Position = sFQuestMarkerUtil.getPosition();
                        assert (fbw2.Position != null) : "Position for Free Marker : " + sFQuestMarkerUtil.Caption + " and for quest : " + this.Name + " is NULL.";
                        break;
                    }
                    default: {
                        assert (false) : "Unknown Quest Market Type [" + sFQuestMarkerUtil.getMarkerTargetType() + "]";
                        dkh.c(5, "SFSimpleQuestDefinition", "createMarkers() Unknown Quest Market Type [" + sFQuestMarkerUtil.getMarkerTargetType() + "]");
                        continue block6;
                    }
                }
                this.MarkerList.add(fbw2);
            }
        }
        this.createTargetVendorMarker();
    }

    private void createTargetVendorMarker() {
        if (this.QuestEndNpcName == null || this.QuestEndNpcName.trim().equals("")) {
            return;
        }
        if (this.ChainQuest) {
            return;
        }
        if (!this.ShowMarkerOnTarget) {
            return;
        }
        assert (this.QuestEndTargetMarkerCaption != null && !this.QuestEndTargetMarkerCaption.trim().equals(""));
        fbw fbw2 = new fbw();
        SFVector3 sFVector3 = null;
        int n2 = -1;
        int n3 = -1;
        if (!this.NonAliveTarget) {
            sFVector3 = mc.V(this.QuestEndNpcName);
            n2 = SFMinimapMarker$MarkerTypes.VENDOR.ordinal();
        } else {
            sFVector3 = mc.X(this.QuestEndNpcName);
            n2 = SFMinimapMarker$MarkerTypes.VENDOR.ordinal();
        }
        switch (this.Type) {
            case DELIVERY_QUEST: {
                n3 = QuestMarkerTypes.QuestDeliveryMarkerType.ordinal();
                break;
            }
            case TALK_QUEST: {
                n3 = QuestMarkerTypes.QuestTalkMarkerType.ordinal();
                break;
            }
            case CREATE_OBJECT_QUEST: 
            case GATHER_QUEST: 
            case KILL_QUEST: 
            case USE_SKILL_ON_OBJECT_QUEST: {
                n3 = QuestMarkerTypes.RewardMarkerType.ordinal();
            }
        }
        if (sFVector3 == null) assert (false) : " Quest :" + this.Name + " Position is null for Marker : " + this.QuestEndTargetMarkerCaption;
        if (sFVector3 != null) {
            fbw2.Caption = this.QuestEndTargetMarkerCaption;
            fbw2.Type = n3;
            fbw2.fUy = n2;
            fbw2.Position = sFVector3;
            fbw2.Visible = true;
        }
        this.MarkerList.add(fbw2);
    }

    public void loadMarkers() {
        if (this.MarkerList == null && !this.MarkersLoaded || this.ReLoadMarkers) {
            this.MarkerList = kvs.cgy();
            this.createMarkers();
            this.MarkersLoaded = true;
            this.ReLoadMarkers = false;
        }
    }

    public List getMarkers(int n2) {
        if (this.MarkerList == null || this.MarkerList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < this.MarkerList.size(); ++i2) {
            if (((fbw)this.MarkerList.get((int)i2)).Type != n2) continue;
            arrayList.add(this.MarkerList.get(i2));
        }
        return arrayList;
    }

    public List getNonTargetVendorMarkers() {
        if (this.MarkerList == null || this.MarkerList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (fbw fbw2 : this.MarkerList) {
            boolean bl2;
            boolean bl3 = fbw2.Type == QuestMarkerTypes.QuestDeliveryMarkerType.ordinal();
            boolean bl4 = fbw2.Type == QuestMarkerTypes.QuestTalkMarkerType.ordinal();
            boolean bl5 = bl2 = fbw2.Type == QuestMarkerTypes.RewardMarkerType.ordinal();
            if (bl3 || bl4 || bl2) continue;
            arrayList.add(fbw2);
        }
        return arrayList;
    }

    public List getSpawnPointMarkers() {
        if (this.MarkerList == null || this.MarkerList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (fbw fbw2 : this.MarkerList) {
            if (fbw2.fUy != SFMinimapMarker$MarkerTypes.SPAWN_POINT.ordinal()) continue;
            arrayList.add(fbw2);
        }
        return arrayList;
    }

    public List getAllMarkers() {
        return this.MarkerList;
    }

    public void setReLoadMarkers(boolean bl2) {
        this.ReLoadMarkers = bl2;
    }
}

