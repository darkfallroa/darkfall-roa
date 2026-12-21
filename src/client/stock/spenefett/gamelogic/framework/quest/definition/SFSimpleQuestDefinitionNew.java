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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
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
    private nlg QuestFinishedTextUtterance = null;
    public String QuestDiaryText = null;
    private nlg QuestDiaryTextUtterance = null;
    public String UseSkillMessage = "";
    public String RequiredWeaponName = "";
    public boolean OverrideTextProgression = false;
    public SFQuestDefinition$SFResourceAndQuantity[] TargetedResources = new SFQuestDefinition$SFResourceAndQuantity[0];
    public SFQuestDefinition$SFRewards[] Rewards = new SFQuestDefinition$SFRewards[0];
    public int MeditationPoints = 0;
    public String SkillName = "";
    public boolean CreditIfUpgradeOwned = false;
    public boolean CreditIfCarried = false;
    public boolean AcceptShortOrder = false;
    public String ShortOrderText = null;
    public String ShortOrderMaterial = null;
    public boolean KeepItemsOnHandIn = false;
    public String RequiredEnchantment = null;
    public boolean CraftingQuest = false;
    public String HotbarResourceName = null;
    public int HotbarSlot = 0;
    public boolean CreditOnInterrupt = false;
    public boolean ResetSkillCooldown = false;
    public boolean HideTurnInIcon = false;
    @XStreamAlias(value="Marker")
    public SFQuestMarkerUtil[] Markers = null;
    public boolean LinkedSpawnpoints = false;
    public int PartyKillSharers = 0;
    @XStreamOmitField
    private List MarkerList;
    @XStreamOmitField
    private boolean MarkersLoaded = false;
    @XStreamOmitField
    private boolean ReLoadMarkers = false;

    public static boolean hasAuthoredLine(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.trim();
        return string2.length() != 0 && !string2.equalsIgnoreCase("null");
    }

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

    public nlg getQuestFinishedTextUtterance() {
        if (this.QuestFinishedTextUtterance == null) {
            this.QuestFinishedTextUtterance = new nmc(this.QuestFinishedText);
        }
        return this.QuestFinishedTextUtterance;
    }

    public nlg getQuestDiaryTextUtterance() {
        if (this.QuestDiaryTextUtterance == null) {
            this.QuestDiaryTextUtterance = new nmc(this.QuestDiaryText);
        }
        return this.QuestDiaryTextUtterance;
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
                if (aanu) break block2;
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
        return SFGamelogicInfo.sby().arm(this.TargetedResources[0].ResourceName);
    }

    public int getResourceTypeRequiredQuantity(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            assert (false);
            return 0;
        }
        for (int i = 0; i < this.TargetedResources.length; ++i) {
            String string2 = this.TargetedResources[i].ResourceName;
            int n2 = SFGamelogicInfo.sby().arm(string2);
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            return this.TargetedResources[i].Amount;
        }
        nhv.aav(5, "SFSimpleQuestDefinition", "getResourceTypeRequiredQuantity Resource [" + n + "] is not a targeted item");
        return 0;
    }

    public int getResourceTypeConsumedQuantity(int n) {
        int n2 = this.getResourceTypeRequiredQuantity(n);
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return n2;
        }
        for (int i = 0; i < this.TargetedResources.length; ++i) {
            String string2 = this.TargetedResources[i].ResourceName;
            int n3 = SFGamelogicInfo.sby().arm(string2);
            if (!SFGamelogicInfo.sby().adz(n, n3)) continue;
            int n4 = this.TargetedResources[i].ConsumedAmount;
            return n4 > 0 && n4 < n2 ? n4 : n2;
        }
        return n2;
    }

    public int getParentResourceType(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return 0;
        }
        int n2 = SFGamelogicInfo.sby().arm(string);
        for (int i = 0; i < this.TargetedResources.length; ++i) {
            String string2 = this.TargetedResources[i].ResourceName;
            int n3 = SFGamelogicInfo.sby().arm(string2);
            if (!SFGamelogicInfo.sby().adz(n2, n3)) continue;
            return n3;
        }
        return 0;
    }

    public int[] getTargetedTypes() {
        int[] nArray = new int[this.TargetedResources.length];
        for (int i = 0; i < this.TargetedResources.length; ++i) {
            nArray[i] = SFGamelogicInfo.sby().arm(this.TargetedResources[i].ResourceName);
        }
        return nArray;
    }

    public int getSkillTarget() {
        return SFGamelogicInfo.sby().arm(this.TargetedResources[0].ResourceName);
    }

    public nlc getRewards() {
        nlc nlc2 = new nlc(new int[this.Rewards.length], new int[this.Rewards.length], new float[this.Rewards.length]);
        for (int i = 0; i < this.Rewards.length; ++i) {
            ((int[])nlc2.bszv)[i] = SFGamelogicInfo.sby().arm(this.Rewards[i].ResourceName);
            ((int[])nlc2.bszw)[i] = this.Rewards[i].Amount;
            ((float[])nlc2.bszx)[i] = this.Rewards[i].Probability;
        }
        return nlc2;
    }

    public int getSkillResourceType() {
        return SFGamelogicInfo.sbz().arm(this.SkillName);
    }

    public boolean isChainQuest() {
        return this.ChainQuest;
    }

    public void setChainQuest(boolean bl) {
        if (this.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST && this.Type != SFQuestDefinition$QuestTypes.KILL_QUEST && bl) {
            nhv.aav(5, "SFSimpleQuestDefinition", "setChainQuest() Only A Use Skill On Object Quest Or A Kill Quest Can Be A Chain Quest.Quest Name [" + this.Name + "] QuestID [" + this.ID + "]");
            assert (false);
            this.ChainQuest = false;
            return;
        }
        this.ChainQuest = bl;
    }

    private void reportSuspectFreeMarker(String string, SFVector3 sFVector3) {
        if (sFVector3 == null || this.TileLocation == null || this.TileLocation.trim().length() == 0) {
            return;
        }
        String string2 = SFDarkfallConfig.ajh(sFVector3);
        if (string2 == null) {
            nhv.aav(5, "SFSimpleQuestDefinition", "createMarkers() SUSPECT MARKER on quest '" + this.Name + "' (ID " + this.ID + "): marker '" + string + "' is at " + String.valueOf(sFVector3) + ", which is not on the world tile grid at all. A FREE marker's position must be WORLD coordinates. Expected tile: " + this.TileLocation);
            return;
        }
        SFVector3 sFVector32 = SFDarkfallConfig.bqr(this.TileLocation.trim());
        if (sFVector32 == null) {
            return;
        }
        float f = sFVector32.distanceLength(sFVector3);
        if (f > 4096.0f) {
            nhv.aav(5, "SFSimpleQuestDefinition", "createMarkers() SUSPECT MARKER on quest '" + this.Name + "' (ID " + this.ID + "): marker '" + string + "' is at " + String.valueOf(sFVector3) + " (tile " + string2 + "), which is " + (int)f + "m from " + this.TileLocation + " where the quest says it happens. A FREE marker's position must be WORLD coordinates, not tile-local.");
        }
    }

    private void createMarkers() {
        if (this.Markers != null) {
            block6: for (SFQuestMarkerUtil sFQuestMarkerUtil : this.Markers) {
                dyj dyj2 = new dyj();
                dyj2.Caption = sFQuestMarkerUtil.Caption;
                dyj2.Type = QuestMarkerTypes.getOrdinalByName(sFQuestMarkerUtil.MarkerIconType);
                dyj2.aant = SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()).ordinal();
                dyj2.Visible = sFQuestMarkerUtil.isVisible();
                SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes = SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType());
                switch (sFMinimapMarker$MarkerTypes) {
                    case SPAWN_POINT: {
                        nhz nhz2 = pup.bxw(sFQuestMarkerUtil.getFileName());
                        if (nhz2 == null) break;
                        dyj2.Position = (SFVector3)nhz2.bszv;
                        dyj2.Radius = ((Float)nhz2.bszw).floatValue();
                        assert (dyj2.Position != null) : "Position for Spawnpoint : " + sFQuestMarkerUtil.getFileName() + " and for quest : " + this.Name + " is NULL.";
                        break;
                    }
                    case QUEST_ITEMS: {
                        dyj2.Position = pup.bxy(sFQuestMarkerUtil.getFileName());
                        assert (dyj2.Position != null) : "Position for Quest Item : " + sFQuestMarkerUtil.getFileName() + " and for quest : " + this.Name + " is NULL.";
                        break;
                    }
                    case PORTALS: {
                        dyj2.Position = pup.byc(sFQuestMarkerUtil.getFileName());
                        assert (dyj2.Position != null) : "Position for Portal : " + sFQuestMarkerUtil.getFileName() + " and for quest : " + this.Name + " is NULL.";
                        break;
                    }
                    case FREE: {
                        dyj2.Position = sFQuestMarkerUtil.getPosition();
                        assert (dyj2.Position != null) : "Position for Free Marker : " + sFQuestMarkerUtil.Caption + " and for quest : " + this.Name + " is NULL.";
                        this.reportSuspectFreeMarker(sFQuestMarkerUtil.Caption, dyj2.Position);
                        break;
                    }
                    default: {
                        assert (false) : "Unknown Quest Market Type [" + sFQuestMarkerUtil.getMarkerTargetType() + "]";
                        nhv.aav(5, "SFSimpleQuestDefinition", "createMarkers() Unknown Quest Market Type [" + sFQuestMarkerUtil.getMarkerTargetType() + "]");
                        continue block6;
                    }
                }
                this.MarkerList.add(dyj2);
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
        dyj dyj2 = new dyj();
        SFVector3 sFVector3 = null;
        int n = -1;
        int n2 = -1;
        if (!this.NonAliveTarget) {
            sFVector3 = pup.bxx(this.QuestEndNpcName);
            n = SFMinimapMarker$MarkerTypes.VENDOR.ordinal();
        } else {
            sFVector3 = pup.bxz(this.QuestEndNpcName);
            n = SFMinimapMarker$MarkerTypes.VENDOR.ordinal();
        }
        switch (this.Type) {
            case DELIVERY_QUEST: {
                n2 = QuestMarkerTypes.QuestDeliveryMarkerType.ordinal();
                break;
            }
            case TALK_QUEST: {
                n2 = QuestMarkerTypes.QuestTalkMarkerType.ordinal();
                break;
            }
            case CREATE_OBJECT_QUEST: 
            case GATHER_QUEST: 
            case KILL_QUEST: 
            case USE_SKILL_ON_OBJECT_QUEST: {
                n2 = QuestMarkerTypes.RewardMarkerType.ordinal();
            }
        }
        if (sFVector3 == null) {
            nhv.aav(5, "SFSimpleQuestDefinition", "createTargetVendorMarker() NO TURN-IN MARKER for quest '" + this.Name + "' (ID " + this.ID + "): could not resolve the position of '" + this.QuestEndNpcName + "'. That NPC is not in this node's vendor map, so no \"?\" will show over it. Tile expected: " + (this.TileLocation == null || this.TileLocation.length() == 0 ? "<unset>" : this.TileLocation));
            assert (false) : " Quest :" + this.Name + " Position is null for Marker : " + this.QuestEndTargetMarkerCaption;
        }
        if (sFVector3 != null) {
            dyj2.Caption = this.QuestEndTargetMarkerCaption;
            dyj2.Type = n2;
            dyj2.aant = n;
            dyj2.Position = sFVector3;
            dyj2.Visible = true;
        }
        this.MarkerList.add(dyj2);
    }

    public void loadMarkers() {
        if (this.MarkerList == null && !this.MarkersLoaded || this.ReLoadMarkers) {
            this.MarkerList = ner.rzj();
            this.createMarkers();
            this.MarkersLoaded = true;
            this.ReLoadMarkers = false;
        }
    }

    public List getMarkers(int n) {
        if (this.MarkerList == null || this.MarkerList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < this.MarkerList.size(); ++i) {
            if (((dyj)this.MarkerList.get((int)i)).Type != n) continue;
            arrayList.add((dyj)this.MarkerList.get(i));
        }
        return arrayList;
    }

    public List getNonTargetVendorMarkers() {
        if (this.MarkerList == null || this.MarkerList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (dyj dyj2 : this.MarkerList) {
            boolean bl;
            boolean bl2 = dyj2.Type == QuestMarkerTypes.QuestDeliveryMarkerType.ordinal();
            boolean bl3 = dyj2.Type == QuestMarkerTypes.QuestTalkMarkerType.ordinal();
            boolean bl4 = bl = dyj2.Type == QuestMarkerTypes.RewardMarkerType.ordinal();
            if (bl2 || bl3 || bl) continue;
            arrayList.add(dyj2);
        }
        return arrayList;
    }

    public List getSpawnPointMarkers() {
        if (this.MarkerList == null || this.MarkerList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (dyj dyj2 : this.MarkerList) {
            if (dyj2.aant != SFMinimapMarker$MarkerTypes.SPAWN_POINT.ordinal()) continue;
            arrayList.add(dyj2);
        }
        return arrayList;
    }

    public List getAllMarkers() {
        return this.MarkerList;
    }

    public void setReLoadMarkers(boolean bl) {
        this.ReLoadMarkers = bl;
    }
}

