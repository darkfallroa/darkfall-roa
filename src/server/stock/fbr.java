// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.interaction.quest.utils.QuestMarkerTypes;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFQuestMarkerUtil;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class fbr {
    public boolean a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        int n2 = sFComplexQuestDefinitionNew.Type.ordinal();
        assert (n2 == SFQuestDefinition$QuestTypes.COMPLEX_QUEST.ordinal()) : "Wrong Quest Type [" + sFComplexQuestDefinitionNew.Type.name() + "]";
        String string = sFComplexQuestDefinitionNew.Name;
        String string2 = sFComplexQuestDefinitionNew.FactionAvatar;
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        String string3 = sFComplexQuestDefinitionNew.TileLocation;
        String string4 = sFComplexQuestDefinitionNew.Filename;
        if (string4 == null || string4.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Filename for quest " + string + " not set.");
            return false;
        }
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Name for quest " + string4 + " not set.");
            return false;
        }
        if (string2 == null || string2.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Faction avatar for quest " + string + " not set.");
            return false;
        }
        if (string3 == null || string3.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Tile location for quest " + string + " not set.");
            return false;
        }
        if (!hsj.bwC().containsKey(string3.toLowerCase())) {
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Tile location for quest " + string + " not valid.");
            return false;
        }
        if (sFComplexQuestDefinitionNew.HighScoreRecording) {
            if (sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().size() != 1) {
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] contains more than one subquest");
                return false;
            }
            Object object = (SFSimpleQuestDefinitionNew)sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().get(0);
            if (((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] with subquest different than a kill quest");
                return false;
            }
            int[] nArray2 = ((SFSimpleQuestDefinitionNew)object).getTargetedTypes();
            if (nArray2 == null || nArray2.length != 1) {
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] contains a kill quest with no targets" + "or more than one targets");
                return false;
            }
            if (((SFSimpleQuestDefinitionNew)object).getTimeLimit() == null || ((SFSimpleQuestDefinitionNew)object).getTimeLimit().trim().equals("")) {
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Highscore enabled quest [" + sFComplexQuestDefinitionNew.Name + "] contains a kill quest with no time limit");
                return false;
            }
        }
        if (sFComplexQuestDefinitionNew.RaceRequirement == null) {
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Parsing Error.An Important node is missing.Check Race Requirements for quest " + string + ".");
            return false;
        }
        if (nArray == null || nArray.length == 0) {
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() No subquests for quest " + string + ".");
            return false;
        }
        for (int n3 : nArray) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = hsj.bwE().qm(n3);
            if (sFSimpleQuestDefinitionNew != null && this.a(sFSimpleQuestDefinitionNew)) continue;
            String string5 = sFSimpleQuestDefinitionNew != null ? sFSimpleQuestDefinitionNew.Name : String.valueOf(n3);
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isComplexQuestValid() Sub quest " + string5 + " not valid for complex quest " + string + ".");
            return false;
        }
        return true;
    }

    public boolean a(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = sFSimpleQuestDefinitionNew.Type;
        if (!this.b(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (!this.c(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (!this.d(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (!this.e(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (sFSimpleQuestDefinitionNew.isChainQuest() && sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST && sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
            dkh.c(5, "SFQuestValidationSystem", "isSimpleQuestValid() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "isSimpleQuestValid() Chain quest " + sFSimpleQuestDefinitionNew.Name + " is not a kill or a use skill on object quest.");
            return false;
        }
        sFSimpleQuestDefinitionNew.loadMarkers();
        if (!this.k(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        switch (sFQuestDefinition$QuestTypes) {
            case DELIVERY_QUEST: {
                if (this.a(sFSimpleQuestDefinitionNew.getTargetedTypes(), sFSimpleQuestDefinitionNew.Name)) break;
                return false;
            }
            case TALK_QUEST: {
                break;
            }
            case CREATE_OBJECT_QUEST: {
                if (this.f(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            case KILL_QUEST: {
                if (this.g(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            case GATHER_QUEST: {
                if (this.h(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                if (!this.i(sFSimpleQuestDefinitionNew)) {
                    return false;
                }
                if (this.j(sFSimpleQuestDefinitionNew)) break;
                return false;
            }
            default: {
                return false;
            }
        }
        return true;
    }

    private boolean b(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        int n2 = sFSimpleQuestDefinitionNew.ID;
        String string = sFSimpleQuestDefinitionNew.Filename;
        String string2 = sFSimpleQuestDefinitionNew.Name;
        String string3 = sFSimpleQuestDefinitionNew.QuestDiaryText;
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Filename for quest " + string2 + " not set.");
            return false;
        }
        if (string2 == null || string2.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Name for quest " + string + " not set.");
            return false;
        }
        if (string3 == null || string3.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Quest Diary for quest " + string2 + " not set.");
            return false;
        }
        if (!this.v(n2, string2)) {
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkSimpleQuestBasicStructure() Sub quest is a child to another complex quest also for quest " + string2 + ".");
            return false;
        }
        return true;
    }

    private boolean c(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        if (sFQuestDefinition$SFRewardsArray == null || sFQuestDefinition$SFRewardsArray.length == 0) {
            return true;
        }
        for (SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards : sFQuestDefinition$SFRewardsArray) {
            String string = sFQuestDefinition$SFRewards.ResourceName;
            float f2 = sFQuestDefinition$SFRewards.Amount;
            float f3 = sFQuestDefinition$SFRewards.Probability;
            if (hsj.bvJ().getType(string) == -1) {
                dkh.c(5, "SFQuestValidationSystem", "checkRewards() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkRewards() Reward for quest " + sFSimpleQuestDefinitionNew.Name + " not valid.");
                return false;
            }
            if (f2 > 0.0f && !(f3 < 0.0f) && !(f3 > 1.0f)) continue;
            dkh.c(5, "SFQuestValidationSystem", "checkRewards() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkRewards() Reward  for quest " + sFSimpleQuestDefinitionNew.Name + " not valid.");
            return false;
        }
        return true;
    }

    private boolean d(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        String string = sFSimpleQuestDefinitionNew.TileLocation;
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "checkQuestTileLocation() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkQuestTileLocation() Tile location " + sFSimpleQuestDefinitionNew.Name + " not set.");
            return false;
        }
        if (!hsj.bwC().containsKey(string.toLowerCase())) {
            dkh.c(5, "SFQuestValidationSystem", "checkQuestTileLocation() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkQuestTileLocation() Tile location " + string.toLowerCase() + " For Quest " + sFSimpleQuestDefinitionNew.Name + " not valid.");
            return false;
        }
        return true;
    }

    private boolean e(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        String string = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        if (sFSimpleQuestDefinitionNew.isChainQuest() && (sFSimpleQuestDefinitionNew.Type.ordinal() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal() || sFSimpleQuestDefinitionNew.Type.ordinal() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal())) {
            if (string != null && !string.trim().equals("")) {
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() Chain Kill/Use skill quest with target vendor " + string + " for " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            return true;
        }
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() Target vendor " + sFSimpleQuestDefinitionNew.Name + " not set.");
            return false;
        }
        if (sFSimpleQuestDefinitionNew.NonAliveTarget) {
            TreeMap treeMap = hsj.bwR().getChildren();
            if (!treeMap.containsKey(string)) {
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() World quest object " + string + " for quest " + sFSimpleQuestDefinitionNew.Name + " not set in Darkfall.");
                return false;
            }
            SFVector3 sFVector3 = mc.X(string);
            if (sFVector3 == null) {
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() World quest object " + string + " position null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
        } else {
            SFVector3 sFVector3 = mc.V(string);
            if (sFVector3 == null) {
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkTargetVendor() Target vendor " + string + " position null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
        }
        return true;
    }

    private boolean a(int[] nArray, String string) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (hsj.bvJ().isDescendant(nArray[i2], lft.laD)) continue;
            dkh.c(5, "SFQuestValidationSystem", "checkQuestItem() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkQuestItem() Delivery quest item invalid " + string + ".");
            return false;
        }
        return true;
    }

    private boolean f(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            if (hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName) == -1) {
                dkh.c(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() Invalid item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            if (sFQuestDefinition$SFResourceAndQuantity.Amount > 0) continue;
            dkh.c(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkIfItemsForCreationAreValidResources() Invalid quantity " + sFQuestDefinition$SFResourceAndQuantity.Amount + " for item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    private boolean g(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            int n2 = hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n2 == -1) {
                dkh.c(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() Invalid kill target " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            if (hsj.bvJ().isDescendant(n2, lft.kYg)) continue;
            SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
            boolean bl2 = false;
            if (sFQuestMarkerUtilArray == null || sFQuestMarkerUtilArray.length <= 0) continue;
            for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    String string = sFQuestMarkerUtil.getFileName();
                    assert (string != null);
                    auy auy2 = new auy();
                    eal eal2 = auy2.cN(string);
                    if (eal2 == null) continue;
                    Map map2 = eal2.ayG();
                    for (Map.Entry entry : map2.entrySet()) {
                        String string2 = (String)entry.getKey();
                        int n3 = hsj.bvJ().getType(string2);
                        if (!hsj.bvJ().isDescendant(n3, n2)) continue;
                        bl2 = true;
                        break;
                    }
                    if (!bl2) continue;
                    break;
                }
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            dkh.c(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() Kill target " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " not found in any of the marked spawnpoints for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    private boolean h(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            int n2 = hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n2 == -1) {
                dkh.c(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() Invalid item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            boolean bl2 = false;
            if (sFQuestMarkerUtilArray == null || sFQuestMarkerUtilArray.length <= 0) continue;
            for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    String string = sFQuestMarkerUtil.getFileName();
                    assert (string != null);
                    auy auy2 = new auy();
                    eal eal2 = auy2.cN(string);
                    if (eal2 != null) {
                        Map map2 = eal2.ayG();
                        block2: for (Map.Entry entry : map2.entrySet()) {
                            Object object;
                            int n3;
                            Object object2;
                            Object e2;
                            int n4;
                            String string2 = (String)entry.getKey();
                            int n5 = hsj.bvJ().getType(string2);
                            if (hsj.bwv().isEmpty()) {
                                bl2 = true;
                                break;
                            }
                            csg csg2 = (csg)hsj.bwv().get(n5);
                            if (csg2 == null) {
                                dkh.c(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() *********************************************************************.");
                                dkh.c(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() Loot inventory null " + sFSimpleQuestDefinitionNew.Name + " for monster :" + string2 + ":" + n5 + " and spawnpoint :" + eal2.getName());
                                assert (false);
                                return false;
                            }
                            List list = csg2.dYz;
                            block3: for (n4 = 0; n4 < list.size(); ++n4) {
                                e2 = list.get(n4);
                                if (e2 instanceof imr) {
                                    object2 = (imr)e2;
                                    n3 = ((imr)object2).ResourceType;
                                    if (n2 == n3) {
                                        bl2 = true;
                                        break;
                                    }
                                    object = ((imr)object2).iXA;
                                    if (object == null || ((imr[])object).length <= 0) continue;
                                    for (imr imr2 : object) {
                                        if (n2 != imr2.ResourceType) continue;
                                        bl2 = true;
                                        continue block3;
                                    }
                                    continue;
                                }
                                if (e2 instanceof ArrayList) {
                                    object2 = (ArrayList)e2;
                                    Iterator iterator = ((ArrayList)object2).iterator();
                                    block5: while (iterator.hasNext()) {
                                        object = (imr)iterator.next();
                                        if (n2 == object.ResourceType) {
                                            bl2 = true;
                                            continue block3;
                                        }
                                        imr[] imrArray = object.iXA;
                                        if (imrArray == null || imrArray.length <= 0) continue;
                                        for (imr imr3 : imrArray) {
                                            if (n2 != imr3.ResourceType) continue;
                                            bl2 = true;
                                            continue block5;
                                        }
                                    }
                                    continue;
                                }
                                assert (false) : "Class : " + e2.getClass().getCanonicalName();
                            }
                            if (bl2) break;
                            list = csg2.dYA;
                            block7: for (n4 = 0; n4 < list.size(); ++n4) {
                                e2 = list.get(n4);
                                if (e2 instanceof imr) {
                                    object2 = (imr)e2;
                                    n3 = ((imr)object2).ResourceType;
                                    if (n2 != n3) continue;
                                    bl2 = true;
                                    continue block2;
                                }
                                if (e2 instanceof ArrayList) {
                                    object2 = (ArrayList)e2;
                                    Iterator iterator = ((ArrayList)object2).iterator();
                                    while (iterator.hasNext()) {
                                        object = (imr)iterator.next();
                                        if (n2 != object.ResourceType) continue;
                                        bl2 = true;
                                        continue block7;
                                    }
                                    continue;
                                }
                                assert (false) : "Class : " + e2.getClass().getCanonicalName();
                            }
                        }
                        if (bl2) break;
                    }
                }
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            dkh.c(5, "SFQuestValidationSystem", "checkIfGatherItemsAreValidResources() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkIfKillTargetsAreValidResources() Item not found " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    private boolean i(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        String string = sFSimpleQuestDefinitionNew.SkillName;
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "SFQuestValidationSystem", "checkSkill() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkSkill() Skill not set " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        if (hsj.bvK().getType(string) == -1) {
            dkh.c(5, "SFQuestValidationSystem", "checkSkill() *********************************************************************.");
            dkh.c(5, "SFQuestValidationSystem", "checkSkill() Skill " + string + " invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            return false;
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean j(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        int n2 = 0;
        while (true) {
            block20: {
                if (n2 >= sFQuestDefinition$SFResourceAndQuantityArray.length) {
                    return true;
                }
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[n2];
                int n3 = hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                if (n3 == -1) {
                    dkh.c(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() *********************************************************************.");
                    dkh.c(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() Invalid item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                boolean bl2 = false;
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
                                    if (!hsj.bvJ().isDescendant(n3, lft.lfv)) break block22;
                                    object3 = mc.U((String)object4);
                                    if (object3 == null) break block23;
                                    object2 = (SFQuestTarget)hsj.bwR().getChildren().get(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                                    if (object2 == null) {
                                        object2 = (SFQuestTarget)hsj.bwR().getChildren().get(sFQuestDefinition$SFResourceAndQuantity.ResourceName.toLowerCase());
                                    }
                                    if (object2 != null) {
                                        object = ((SFQuestTarget)object2).Position;
                                        if (((gms)object3).fGI == null) {
                                            assert (false) : "Position for spawnpoint : " + (String)object4 + " is : " + ((gms)object3).fGI;
                                            break block19;
                                        } else if (SFVector3.isWithinAreaOfInterest((SFVector3)((gms)object3).fGI, ((Float)((gms)object3).fGJ).floatValue(), (SFVector3)object)) {
                                            bl2 = true;
                                            break;
                                        }
                                        break block19;
                                    } else {
                                        bl2 = true;
                                        break;
                                    }
                                }
                                bl2 = true;
                                break;
                            }
                            object3 = new auy();
                            object2 = ((auy)object3).cN((String)object4);
                            if (object2 != null) {
                                object = ((eal)object2).ayG();
                                for (Map.Entry entry : object.entrySet()) {
                                    String string = (String)entry.getKey();
                                    int n4 = hsj.bvJ().getType(string);
                                    if (!hsj.bvJ().isDescendant(n4, n3)) continue;
                                    bl2 = true;
                                    break;
                                }
                            }
                        }
                        if (!bl2) continue;
                        break;
                    }
                    if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.QUEST_ITEMS) {
                        object4 = hsj.bwR();
                        object3 = ((SFQuestTarget)object4).getChildren();
                        object2 = ((TreeMap)object3).keySet().iterator();
                    } else {
                        if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS) continue;
                        bl2 = true;
                        break;
                    }
                    while (object2.hasNext()) {
                        object = (String)object2.next();
                        if (((String)object).equalsIgnoreCase(sFQuestDefinition$SFResourceAndQuantity.ResourceName)) {
                            bl2 = true;
                            continue block1;
                        }
                        if (!((String)object).equalsIgnoreCase(sFQuestDefinition$SFResourceAndQuantity.ResourceName + "_" + sFSimpleQuestDefinitionNew.TileLocation)) continue;
                        bl2 = true;
                        continue block1;
                    }
                }
                if (!bl2) {
                    dkh.c(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() *********************************************************************.");
                    dkh.c(5, "SFQuestValidationSystem", "checkIfTargetItemsAreValidResources() Item " + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " not found for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
            }
            ++n2;
        }
    }

    private boolean k(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        if (sFQuestMarkerUtilArray == null) {
            return true;
        }
        List list = sFSimpleQuestDefinitionNew.getAllMarkers();
        for (fbw fbw2 : list) {
            QuestMarkerTypes questMarkerTypes;
            String string = fbw2.Caption;
            int n2 = fbw2.fUy;
            int n3 = fbw2.Type;
            SFVector3 sFVector3 = fbw2.Position;
            float f2 = fbw2.Radius;
            if (string == null || string.trim().equals("")) {
                dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Marker caption not set for quest " + sFSimpleQuestDefinitionNew.Name + ".");
            }
            if ((questMarkerTypes = QuestMarkerTypes.getValueByOrdinal(n3)) == null) {
                dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Marker type invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes = SFMinimapMarker$MarkerTypes.getValueByOrdinal(n2);
            if (sFMinimapMarker$MarkerTypes == null) {
                dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Marker target type invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                return false;
            }
            switch (sFMinimapMarker$MarkerTypes) {
                case SPAWN_POINT: {
                    if (sFVector3 == null) {
                        dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                        dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Spawnpoint position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                        return false;
                    }
                    if (!(f2 <= 0.0f)) break;
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Spawnpoint radius is invalid for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case QUEST_ITEMS: {
                    if (sFVector3 != null) break;
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() World quest object position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case PORTALS: {
                    if (sFVector3 != null) break;
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Portal position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case FREE: {
                    if (sFVector3 != null) break;
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Free marker position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
                case VENDOR: {
                    if (sFVector3 != null) break;
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() *********************************************************************.");
                    dkh.c(5, "SFQuestValidationSystem", "checkMarkers() Vendor position is null for quest " + sFSimpleQuestDefinitionNew.Name + ".");
                    return false;
                }
            }
        }
        return true;
    }

    private boolean v(int n2, String string) {
        Map map2 = hsj.bwE().aCl();
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : map2.values()) {
            int[] nArray;
            for (int n3 : nArray = sFComplexQuestDefinitionNew.SubQuestIDs) {
                if (n3 != n2) continue;
                return true;
            }
        }
        dkh.c(5, "SFQuestValidationSystem", "isSubQuestAChildInCompexQuest() *********************************************************************.");
        dkh.c(5, "SFQuestValidationSystem", "isSubQuestAChildInCompexQuest() Simple quest with id :" + n2 + " is already a child in another complex quest. Quest name is :" + string + ".");
        return false;
    }
}

