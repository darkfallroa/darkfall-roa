// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class put {
    public boolean aab(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        int n = sFComplexQuestDefinitionNew.Type.ordinal();
        assert (n == SFQuestDefinition$QuestTypes.COMPLEX_QUEST.ordinal()) : "Wrong Quest Type [" + sFComplexQuestDefinitionNew.Type.name() + "]";
        String string = sFComplexQuestDefinitionNew.Name;
        String string2 = sFComplexQuestDefinitionNew.FactionAvatar;
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        String string3 = sFComplexQuestDefinitionNew.TileLocation;
        String string4 = sFComplexQuestDefinitionNew.Filename;
        if (string4 == null || string4.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Filename for quest " + string + " not set.");
            return false;
        }
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Name for quest " + string4 + " not set.");
            return false;
        }
        if (string2 == null || string2.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Faction avatar for quest " + string + " not set.");
            return false;
        }
        if (string3 == null || string3.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Tile location for quest " + string + " not set.");
            return false;
        }
        if (!SFGamelogicInfo.sdw().containsKey(string3.toLowerCase())) {
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Tile location for quest " + string + " not valid.");
            return false;
        }
        if (sFComplexQuestDefinitionNew.HighScoreRecording) {
            if (sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().size() != 1) {
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] contains more than one subquest");
                return false;
            }
            Object object = (SFSimpleQuestDefinitionNew)sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().get(0);
            if (((SFSimpleQuestDefinitionNew)object).Type == null || ((SFSimpleQuestDefinitionNew)object).Type == null || ((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] with subquest different than a kill quest");
                return false;
            }
            int[] nArray2 = ((SFSimpleQuestDefinitionNew)object).getTargetedTypes();
            if (nArray2 == null || nArray2.length != 1) {
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] contains a kill quest with no targetsor more than one targets");
                return false;
            }
            if (((SFSimpleQuestDefinitionNew)object).getTimeLimit() == null || ((SFSimpleQuestDefinitionNew)object).getTimeLimit().trim().equals("")) {
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] contains a kill quest with no time limit");
                return false;
            }
        }
        if (sFComplexQuestDefinitionNew.RaceRequirement == null) {
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Parsing Error.An Important node is missing.Check Race Requirements for quest " + string + ".");
            return false;
        }
        if (nArray == null || nArray.length == 0) {
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() No subquests for quest " + string + ".");
            return false;
        }
        for (int n2 : nArray) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = SFGamelogicInfo.sec().cgd(n2);
            if (sFSimpleQuestDefinitionNew != null && this.aac(sFSimpleQuestDefinitionNew)) continue;
            String string5 = sFSimpleQuestDefinitionNew != null ? sFSimpleQuestDefinitionNew.Name : String.valueOf(n2);
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isComplexQuestValid() Sub quest " + string5 + " not valid for complex quest " + string + ".");
            return false;
        }
        return true;
    }

    public boolean aac(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = sFSimpleQuestDefinitionNew.Type;
        if (!this.aad(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (!this.aae(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (!this.aaf(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (!this.aag(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (sFSimpleQuestDefinitionNew.isChainQuest() && !put.aab(sFSimpleQuestDefinitionNew.Type)) {
            nhv.aav(5, "SFQuestValidationSystem", "isSimpleQuestValid() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "isSimpleQuestValid() Chain quest " + sFSimpleQuestDefinitionNew.Name + " is not a kill or a use skill on object quest.");
            return false;
        }
        sFSimpleQuestDefinitionNew.loadMarkers();
        if (!this.aam(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        switch (sFQuestDefinition$QuestTypes) {
            case DELIVERY_QUEST: {
                if (this.aaa(sFSimpleQuestDefinitionNew.getTargetedTypes(), sFSimpleQuestDefinitionNew.Name)) break;
                return false;
            }
            case TALK_QUEST: {
                break;
            }
            case CREATE_OBJECT_QUEST: {
                if (this.aah(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            case KILL_QUEST: {
                if (this.aai(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            case GATHER_QUEST: {
                if (this.aaj(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                if (!this.aak(sFSimpleQuestDefinitionNew)) {
                    return false;
                }
                if (this.aal(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            default: {
                return false;
            }
        }
        return true;
    }

    private boolean aad(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        int n = sFSimpleQuestDefinitionNew.ID;
        String string = sFSimpleQuestDefinitionNew.Filename;
        String string2 = sFSimpleQuestDefinitionNew.Name;
        String string3 = sFSimpleQuestDefinitionNew.QuestDiaryText;
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Filename for quest " + string2 + " not set.");
            return false;
        }
        if (string2 == null || string2.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Name for quest " + string + " not set.");
            return false;
        }
        if (string3 == null || string3.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Quest Diary for quest " + string2 + " not set.");
            return false;
        }
        if (!this.acf(n, string2)) {
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Sub quest is a child to another complex quest also for quest " + string2 + ".");
            return false;
        }
        return true;
    }

    private boolean aae(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        if (sFQuestDefinition$SFRewardsArray == null || sFQuestDefinition$SFRewardsArray.length == 0) {
            return true;
        }
        for (SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards : sFQuestDefinition$SFRewardsArray) {
            String string = sFQuestDefinition$SFRewards.ResourceName;
            float f = sFQuestDefinition$SFRewards.Amount;
            float f2 = sFQuestDefinition$SFRewards.Probability;
            if (SFGamelogicInfo.sby().arm(string) == -1) {
                nhv.aav(5, "SFQuestValidationSystem", "checkRewards() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkRewards() Reward for quest " + sFSimpleQuestDefinitionNew.Name + " not valid.");
                return false;
            }
            if (f > 0.0f && !(f2 < 0.0f) && !(f2 > 1.0f)) continue;
            nhv.aav(5, "SFQuestValidationSystem", "checkRewards() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkRewards() Reward  for quest " + sFSimpleQuestDefinitionNew.Name + " not valid.");
            return false;
        }
        return true;
    }

    private boolean aaf(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        String string = sFSimpleQuestDefinitionNew.TileLocation;
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "checkQuestTileLocation() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkQuestTileLocation() Tile location " + sFSimpleQuestDefinitionNew.Name + " not set.");
            return false;
        }
        if (!SFGamelogicInfo.sdw().containsKey(string.toLowerCase())) {
            nhv.aav(5, "SFQuestValidationSystem", "checkQuestTileLocation() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkQuestTileLocation() Tile location " + string.toLowerCase() + " For Quest " + sFSimpleQuestDefinitionNew.Name + " not valid.");
            return false;
        }
        return true;
    }

    private static boolean aab(SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes) {
        return sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.KILL_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.GATHER_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST;
    }

    private boolean aag(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        String string = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        if (sFSimpleQuestDefinitionNew.isChainQuest() && put.aab(sFSimpleQuestDefinitionNew.Type)) {
            if (string != null && !string.trim().equals("")) {
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() Chain Kill/Use skill quest with target vendor " + string + " for " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            return true;
        }
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() Target vendor " + sFSimpleQuestDefinitionNew.Name + " not set.");
            return false;
        }
        if (sFSimpleQuestDefinitionNew.NonAliveTarget) {
            TreeMap treeMap = SFGamelogicInfo.set().getChildren();
            if (!treeMap.containsKey(string)) {
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() World quest object " + string + " for quest " + sFSimpleQuestDefinitionNew.Name + " not set in Darkfall.");
                return false;
            }
            SFVector3 sFVector3 = pup.bxz(string);
            if (sFVector3 == null) {
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() World quest object " + string + " position null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
        } else {
            SFVector3 sFVector3 = pup.bxx(string);
            if (sFVector3 == null) {
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkTargetVendor() Target vendor " + string + " position null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
        }
        return true;
    }

    private boolean aaa(int[] nArray, String string) {
        for (int i = 0; i < nArray.length; ++i) {
            if (SFGamelogicInfo.sby().adz(nArray[i], SFResourceConstants.ull)) continue;
            nhv.aav(5, "SFQuestValidationSystem", "checkQuestItem() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkQuestItem() Delivery quest item invalid " + string + ".");
            return false;
        }
        return true;
    }

    private boolean aah(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            if (SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName) == -1) {
                nhv.aav(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() Invalid item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            if (sFQuestDefinition$SFResourceAndQuantity.Amount > 0) continue;
            nhv.aav(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() Invalid quantity " + sFQuestDefinition$SFResourceAndQuantity.Amount + " for item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    private boolean aai(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            int n = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n == -1) {
                nhv.aav(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() Invalid kill target " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs) || n == SFResourceConstants.conx) continue;
            SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
            boolean bl = false;
            if (sFQuestMarkerUtilArray == null || sFQuestMarkerUtilArray.length <= 0) continue;
            for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    String string = sFQuestMarkerUtil.getFileName();
                    assert (string != null);
                    luy luy2 = new luy();
                    SFAISpawnpoint sFAISpawnpoint = luy2.bis(string);
                    if (sFAISpawnpoint == null) continue;
                    Map map2 = sFAISpawnpoint.dia();
                    for (Map.Entry entry : map2.entrySet()) {
                        String string2 = (String)entry.getKey();
                        int n2 = SFGamelogicInfo.sby().arm(string2);
                        if (!SFGamelogicInfo.sby().adz(n2, n)) continue;
                        bl = true;
                        break;
                    }
                    if (!bl) continue;
                    break;
                }
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            nhv.aav(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() Kill target " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " not found in any of the marked spawnpoints for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    private boolean aaj(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            int n = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n == -1) {
                nhv.aav(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() Invalid item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            boolean bl = false;
            if (sFQuestMarkerUtilArray == null || sFQuestMarkerUtilArray.length <= 0) continue;
            for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    String string = sFQuestMarkerUtil.getFileName();
                    assert (string != null);
                    luy luy2 = new luy();
                    SFAISpawnpoint sFAISpawnpoint = luy2.bis(string);
                    if (sFAISpawnpoint != null) {
                        Map map2 = sFAISpawnpoint.dia();
                        for (Map.Entry entry : map2.entrySet()) {
                            String string2 = (String)entry.getKey();
                            int n2 = SFGamelogicInfo.sby().arm(string2);
                            if (SFGamelogicInfo.sdk().isEmpty()) {
                                bl = true;
                                break;
                            }
                            deb deb2 = (deb)SFGamelogicInfo.sdk().get(n2);
                            if (deb2 == null) {
                                nhv.aav(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() *********************************************************************.");
                                nhv.aav(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() Loot inventory null " + sFSimpleQuestDefinitionNew.Name + " for monster :" + string2 + ":" + n2 + " and spawnpoint :" + sFAISpawnpoint.getName());
                                assert (false);
                                return false;
                            }
                            List list = deb2.uat;
                            block3: for (int j = 0; j < list.size(); ++j) {
                                Object object;
                                Object object2;
                                Object e = list.get(j);
                                if (e instanceof dea) {
                                    object2 = (dea)e;
                                    int n3 = ((dea)object2).ResourceType;
                                    if (n == n3) {
                                        bl = true;
                                        break;
                                    }
                                    object = ((dea)object2).uaq;
                                    if (object == null || ((dea[])object).length <= 0) continue;
                                    for (dea dea2 : object) {
                                        if (n != dea2.ResourceType) continue;
                                        bl = true;
                                        continue block3;
                                    }
                                    continue;
                                }
                                if (e instanceof ArrayList) {
                                    object2 = (ArrayList)e;
                                    Iterator iterator = ((ArrayList)object2).iterator();
                                    block5: while (iterator.hasNext()) {
                                        object = (dea)iterator.next();
                                        if (n == object.ResourceType) {
                                            bl = true;
                                            continue block3;
                                        }
                                        dea[] deaArray = object.uaq;
                                        if (deaArray == null || deaArray.length <= 0) continue;
                                        for (dea dea3 : deaArray) {
                                            if (n != dea3.ResourceType) continue;
                                            bl = true;
                                            continue block5;
                                        }
                                    }
                                    continue;
                                }
                                assert (false) : "Class : " + e.getClass().getCanonicalName();
                            }
                            if (!bl) continue;
                            break;
                        }
                        if (bl) break;
                    }
                }
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            nhv.aav(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() Item not found " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    private boolean aak(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        String string = sFSimpleQuestDefinitionNew.SkillName;
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFQuestValidationSystem", "checkSkill() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkSkill() Skill not set " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        if (SFGamelogicInfo.sbz().arm(string) == -1) {
            nhv.aav(5, "SFQuestValidationSystem", "checkSkill() *********************************************************************.");
            nhv.aav(5, "SFQuestValidationSystem", "checkSkill() Skill " + string + " invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean aal(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        int n = 0;
        while (true) {
            block20: {
                if (n >= sFQuestDefinition$SFResourceAndQuantityArray.length) {
                    return true;
                }
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[n];
                int n2 = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                if (n2 == -1) {
                    nhv.aav(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() *********************************************************************.");
                    nhv.aav(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() Invalid item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                boolean bl = false;
                if (sFQuestMarkerUtilArray == null || sFQuestMarkerUtilArray.length <= 0) break block20;
                block1: for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                    Object object;
                    Object object2;
                    Object object3;
                    Object object4;
                    block21: {
                        block19: {
                            block22: {
                                block23: {
                                    if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.SPAWN_POINT) break block21;
                                    object4 = sFQuestMarkerUtil.getFileName();
                                    assert (object4 != null);
                                    if (!SFGamelogicInfo.sby().adz(n2, SFResourceConstants.vbt)) break block22;
                                    object3 = pup.bxw((String)object4);
                                    if (object3 == null) break block23;
                                    object2 = (SFQuestTarget)SFGamelogicInfo.set().getChildren().get(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                                    if (object2 == null) {
                                        object2 = (SFQuestTarget)SFGamelogicInfo.set().getChildren().get(sFQuestDefinition$SFResourceAndQuantity.ResourceName.toLowerCase());
                                    }
                                    if (object2 != null) {
                                        object = ((SFQuestTarget)object2).Position;
                                        if (((nhz)object3).bszv == null) {
                                            assert (false) : "Position for spawnpoint : " + (String)object4 + " is : " + String.valueOf(((nhz)object3).bszv);
                                            break block19;
                                        } else if (SFVector3.isWithinAreaOfInterest((SFVector3)((nhz)object3).bszv, ((Float)((nhz)object3).bszw).floatValue(), (SFVector3)object)) {
                                            bl = true;
                                            break;
                                        }
                                        break block19;
                                    } else {
                                        bl = true;
                                        break;
                                    }
                                }
                                bl = true;
                                break;
                            }
                            object3 = new luy();
                            object2 = ((luy)object3).bis((String)object4);
                            if (object2 != null) {
                                object = ((SFAISpawnpoint)object2).dia();
                                for (Map.Entry entry : object.entrySet()) {
                                    String string = (String)entry.getKey();
                                    int n3 = SFGamelogicInfo.sby().arm(string);
                                    if (!SFGamelogicInfo.sby().adz(n3, n2)) continue;
                                    bl = true;
                                    break;
                                }
                            }
                        }
                        if (!bl) continue;
                        break;
                    }
                    if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.QUEST_ITEMS) {
                        object4 = SFGamelogicInfo.set();
                        object3 = ((SFQuestTarget)object4).getChildren();
                        object2 = ((TreeMap)object3).keySet().iterator();
                    } else {
                        if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS) continue;
                        bl = true;
                        break;
                    }
                    while (object2.hasNext()) {
                        object = (String)object2.next();
                        if (((String)object).equalsIgnoreCase(sFQuestDefinition$SFResourceAndQuantity.ResourceName)) {
                            bl = true;
                            continue block1;
                        }
                        if (!((String)object).equalsIgnoreCase(sFQuestDefinition$SFResourceAndQuantity.ResourceName + "_" + sFSimpleQuestDefinitionNew.TileLocation)) continue;
                        bl = true;
                        continue block1;
                    }
                }
                if (!bl) {
                    nhv.aav(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() *********************************************************************.");
                    nhv.aav(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() Item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " not found for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
            }
            ++n;
        }
    }

    private boolean aam(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        if (sFQuestMarkerUtilArray == null) {
            return true;
        }
        List list = sFSimpleQuestDefinitionNew.getAllMarkers();
        for (dyj dyj2 : list) {
            QuestMarkerTypes questMarkerTypes;
            String string = dyj2.Caption;
            int n = dyj2.aant;
            int n2 = dyj2.Type;
            SFVector3 sFVector3 = dyj2.Position;
            float f = dyj2.Radius;
            if (string == null || string.trim().equals("")) {
                nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Marker caption not set for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            }
            if ((questMarkerTypes = QuestMarkerTypes.getValueByOrdinal(n2)) == null) {
                nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Marker type invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes = SFMinimapMarker$MarkerTypes.getValueByOrdinal(n);
            if (sFMinimapMarker$MarkerTypes == null) {
                nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Marker target type invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            switch (sFMinimapMarker$MarkerTypes) {
                case SPAWN_POINT: {
                    if (sFVector3 == null) {
                        nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                        nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Spawnpoint position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                        return false;
                    }
                    if (!(f <= 0.0f)) break;
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Spawnpoint radius is invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case QUEST_ITEMS: {
                    if (sFVector3 != null) break;
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() World quest object position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case PORTALS: {
                    if (sFVector3 != null) break;
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Portal position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case FREE: {
                    if (sFVector3 != null) break;
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Free marker position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case VENDOR: {
                    if (sFVector3 != null) break;
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    nhv.aav(5, "SFQuestValidationSystem", "checkMarkers() Vendor position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
            }
        }
        return true;
    }

    private boolean acf(int n, String string) {
        Map map2 = SFGamelogicInfo.sec().kei();
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : map2.values()) {
            int[] nArray;
            for (int n2 : nArray = sFComplexQuestDefinitionNew.SubQuestIDs) {
                if (n2 != n) continue;
                return true;
            }
        }
        nhv.aav(5, "SFQuestValidationSystem", "isSubQuestAChildInCompexQuest() *********************************************************************.");
        nhv.aav(5, "SFQuestValidationSystem", "isSubQuestAChildInCompexQuest() Simple quest with id :" + n + " is already a child in another complex quest. Quest name is :" + string + ".");
        return false;
    }
}

