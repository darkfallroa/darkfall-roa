// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileOutputStream;
import java.io.IOException;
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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.SFMinimapMarker$MarkerTypes;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class pro
implements FileFilter {
    private static final lqo cbdw = new lqo(SFDarkfallConfig.bprh + "xml-files/server/quests/simple/");
    private static final lqo cbdx = new lqo(SFDarkfallConfig.bprh + "xml-files/server/quests/");
    private static final String cbdy = "quest_report.txt";
    private List cbdz = ner.rzj();
    private List cbea = ner.rzj();
    private final List cbeb = ner.rzj();
    private final List cbec = ner.rzj();
    private final List cbed = ner.rzj();
    private final psa cbee;
    private List cbef = ner.rzj();

    public String uci() {
        return String.valueOf(cbdx) + File.separator + cbdy;
    }

    public pro() {
        this.cbee = new psa();
        boolean bl = this.cbee.ruf();
        if (!bl) {
            assert (false) : "Connection to db failed.";
            return;
        }
        this.cbdz = this.cbee.ucv();
        this.cbea = this.cbee.ucw();
        this.ucj();
        this.uck();
    }

    private void ucj() {
        for (int i = 0; i < this.cbdz.size(); ++i) {
            Object object;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.cbdz.get(i);
            int n = sFComplexQuestDefinitionNew.Type.ordinal();
            assert (n == SFQuestDefinition$QuestTypes.COMPLEX_QUEST.ordinal()) : "Wrong Quest Type [" + sFComplexQuestDefinitionNew.Type.name() + "]";
            String string = sFComplexQuestDefinitionNew.Name;
            String string2 = sFComplexQuestDefinitionNew.FactionAvatar;
            int n2 = sFComplexQuestDefinitionNew.ID;
            String string3 = sFComplexQuestDefinitionNew.QuestEndText;
            String string4 = sFComplexQuestDefinitionNew.QuestStartText;
            String string5 = sFComplexQuestDefinitionNew.ShortDescription;
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            String string6 = sFComplexQuestDefinitionNew.TileLocation;
            String string7 = sFComplexQuestDefinitionNew.Filename;
            prq prq2 = new prq(this, SFQuestDefinition$QuestTypes.COMPLEX_QUEST, n2);
            if (string7 == null || string7.trim().equals("")) {
                prq2.bxp("FileName is not set");
                prq2.Filename = "FileName is Not Set";
            } else {
                prq2.Filename = string7;
            }
            if (string == null || string.trim().equals("")) {
                prq2.bxp("Quest name missing");
            } else {
                prq2.Name = string;
            }
            if (string2 == null || string2.trim().equals("")) {
                prq2.bxp("Faction avatar missing");
            }
            if (string5 == null || string5.trim().equals("")) {
                prq2.bxq("Quest short description missing");
            }
            if (string4 == null || string4.trim().equals("")) {
                prq2.bxq("Quest start text missing");
            }
            if (string3 == null || string3.trim().equals("")) {
                prq2.bxq("Quest end text missing");
            }
            if (string6 == null || string6.trim().equals("")) {
                prq2.bxp("Source tile missing");
            } else if (!SFGamelogicInfo.sdw().containsKey(string6.toLowerCase())) {
                prq2.bxp("Tile [" + string6 + "] doesn't exist in tile info map under SFGamelogicInfo");
            }
            if (sFComplexQuestDefinitionNew.HighScoreRecording) {
                if (sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().size() != 1) {
                    prq2.bxp("A highscore quest must contains a subquest only.");
                }
                if ((object = (Object)((SFSimpleQuestDefinitionNew)sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().get(0))) != null) {
                    int[] nArray2;
                    if (((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
                        prq2.bxp("A highscore quest must contains a subquest which is a kill quest only. SubQuest :" + ((SFSimpleQuestDefinitionNew)object).Name + " is a " + ((SFSimpleQuestDefinitionNew)object).Type.toString() + " quest.");
                    }
                    if ((nArray2 = ((SFSimpleQuestDefinitionNew)object).getTargetedTypes()) == null || nArray2.length != 1) {
                        prq2.bxp("Kill SubQuest :" + ((SFSimpleQuestDefinitionNew)object).Name + " does not have any targets.");
                    }
                    if (((SFSimpleQuestDefinitionNew)object).getTimeLimit() == null || ((SFSimpleQuestDefinitionNew)object).getTimeLimit().trim().equals("")) {
                        prq2.bxp("Kill SubQuest :" + ((SFSimpleQuestDefinitionNew)object).Name + " must have a time limit.");
                    }
                } else {
                    prq2.bxp("Complex Quest :" + sFComplexQuestDefinitionNew.Name + " does not have any subquests.");
                }
            }
            if (nArray == null || nArray.length == 0) {
                prq2.bxp("Complex quest doesn't contain any subQuests");
            } else {
                object = nArray;
                int n3 = ((int[])object).length;
                for (int j = 0; j < n3; ++j) {
                    String string8;
                    int n4 = object[j];
                    if (!this.edw(n4)) {
                        string8 = SFGamelogicInfo.sec().cgg(n4);
                        prq2.bxp("Quest Contains A Sub Quest [" + string8 + "]  With ID [" + n4 + "] Which Doesn't Exist In Database");
                        continue;
                    }
                    if (!this.cbeb.contains(n4)) {
                        this.cbeb.add(n4);
                        continue;
                    }
                    string8 = SFGamelogicInfo.sec().cgg(n4);
                    prq2.bxp("Sub Quest [" + string8 + "] With ID [" + n4 + "] Already Used In A Complex Quest.");
                }
            }
            if (prq2.ucp()) continue;
            this.cbec.add(prq2);
        }
    }

    private void uck() {
        Object object;
        int n;
        for (n = 0; n < this.cbea.size(); ++n) {
            object = (SFSimpleQuestDefinitionNew)this.cbea.get(n);
            SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = ((SFSimpleQuestDefinitionNew)object).Type;
            prq prq2 = new prq(this, sFQuestDefinition$QuestTypes, ((SFSimpleQuestDefinitionNew)object).ID);
            ((SFSimpleQuestDefinitionNew)object).loadMarkers();
            this.aaa((SFSimpleQuestDefinitionNew)object, prq2);
            this.aab((SFSimpleQuestDefinitionNew)object, prq2);
            this.aac((SFSimpleQuestDefinitionNew)object, prq2);
            this.aad((SFSimpleQuestDefinitionNew)object, prq2);
            if (((SFSimpleQuestDefinitionNew)object).isChainQuest() && ((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST && ((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
                prq2.bxp("Quest [" + ((SFSimpleQuestDefinitionNew)object).Name + "] tagged as chain quest but isn't a kill or a use skill quest");
            }
            this.aaj((SFSimpleQuestDefinitionNew)object, prq2);
            switch (sFQuestDefinition$QuestTypes) {
                case DELIVERY_QUEST: {
                    this.aaa(((SFSimpleQuestDefinitionNew)object).getTargetedTypes(), prq2);
                    break;
                }
                case TALK_QUEST: {
                    break;
                }
                case CREATE_OBJECT_QUEST: {
                    this.aae((SFSimpleQuestDefinitionNew)object, prq2);
                    break;
                }
                case KILL_QUEST: {
                    this.aaf((SFSimpleQuestDefinitionNew)object, prq2);
                    break;
                }
                case GATHER_QUEST: {
                    this.aag((SFSimpleQuestDefinitionNew)object, prq2);
                    break;
                }
                case USE_SKILL_ON_OBJECT_QUEST: {
                    this.aah((SFSimpleQuestDefinitionNew)object, prq2);
                    this.aai((SFSimpleQuestDefinitionNew)object, prq2);
                    break;
                }
                default: {
                    assert (false) : "Quest Name :" + ((SFSimpleQuestDefinitionNew)object).Name;
                    break;
                }
            }
            if (prq2.ucp()) continue;
            this.cbed.add(prq2);
        }
        for (n = 0; n < cbdw.qlt().length; ++n) {
            object = cbdw.qlt()[n].getName();
            boolean bl = false;
            if (!((String)object).endsWith(".xml")) continue;
            for (int i = 0; i < this.cbea.size(); ++i) {
                if (!((String)object).equals(((SFSimpleQuestDefinitionNew)this.cbea.get((int)i)).Filename)) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            nhv.aav(5, this.getClass().getName(), "checkSimpleQuests Simple Quest :" + (String)object + " Doesn't Exist In Database Although Exist Under The Local File System");
            this.cbef.add(object);
        }
    }

    private void aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        int n = sFSimpleQuestDefinitionNew.ID;
        String string = sFSimpleQuestDefinitionNew.Filename;
        String string2 = sFSimpleQuestDefinitionNew.Name;
        String string3 = sFSimpleQuestDefinitionNew.ShortDescription;
        String string4 = sFSimpleQuestDefinitionNew.QuestStartText;
        String string5 = sFSimpleQuestDefinitionNew.QuestFinishedText;
        String string6 = sFSimpleQuestDefinitionNew.QuestDiaryText;
        String string7 = sFSimpleQuestDefinitionNew.QuestEndText;
        if (string == null || string.trim().equals("")) {
            prq2.bxp("Filename missing");
            prq2.Filename = "FileName missing";
        } else {
            prq2.Filename = string;
        }
        if (string2 == null || string2.trim().equals("")) {
            prq2.bxp("Complex Quest name missing");
        } else {
            prq2.Name = string2;
        }
        if (string3 == null || string3.trim().equals("")) {
            prq2.bxq("Short Description missing");
        }
        if (string4 == null || string4.trim().equals("")) {
            prq2.bxq("Quest Start Text missing");
        }
        if (string5 == null || string5.trim().equals("")) {
            prq2.bxq("Quest Finished Text missing");
        }
        if (string6 == null || string6.trim().equals("")) {
            prq2.bxp("Quest Diary Text missing");
        }
        if (string7 == null || string7.trim().equals("")) {
            prq2.bxq("Quest End Text missing");
        }
        if (!this.edx(n)) {
            prq2.bxp("Quest is not a child in any complex quest");
        }
    }

    private void aab(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        if (sFQuestDefinition$SFRewardsArray == null || sFQuestDefinition$SFRewardsArray.length == 0) {
            prq2.bxq("Rewards missing");
            return;
        }
        if (sFQuestDefinition$SFRewardsArray != null) {
            for (SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards : sFQuestDefinition$SFRewardsArray) {
                String string = sFQuestDefinition$SFRewards.ResourceName;
                float f = sFQuestDefinition$SFRewards.Amount;
                float f2 = sFQuestDefinition$SFRewards.Probability;
                if (SFGamelogicInfo.sby().arm(string) == -1) {
                    prq2.bxp("Resource [" + string + "] is invalid");
                    continue;
                }
                if (f > 0.0f && !(f2 < 0.0f) && !(f2 > 1.0f)) continue;
                prq2.bxp("Resource [" + string + "] quantity [" + f + "] is invalid");
            }
        }
    }

    private void aac(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        String string = sFSimpleQuestDefinitionNew.TileLocation;
        if (string == null || string.trim().equals("")) {
            prq2.bxp("Source Tile missing");
            return;
        }
        if (!SFGamelogicInfo.sdw().containsKey(string.toLowerCase())) {
            prq2.bxp("Source Tile [" + string + "] Doesn't Exist In Tile Info Map Under SFGamelogicInfo");
        }
    }

    private void aad(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        String string = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        if (sFSimpleQuestDefinitionNew.isChainQuest() && (sFSimpleQuestDefinitionNew.Type.ordinal() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal() || sFSimpleQuestDefinitionNew.Type.ordinal() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal())) {
            if (string != null && !string.trim().equals("")) {
                prq2.bxp("Can not have target vendor when a quest is set as a chain quest.");
            }
            return;
        }
        if (string == null || string.trim().equals("")) {
            prq2.bxp("Quest needs an end target npc.");
            return;
        }
        TreeMap treeMap = SFGamelogicInfo.set().getChildren();
        if (sFSimpleQuestDefinitionNew.NonAliveTarget) {
            if (!treeMap.containsKey(string)) {
                prq2.bxp("Quest Item  [" + string + "] has not been set in world of Agon So We Can Not Use It As A Target Item.");
            }
        } else {
            SFVector3 sFVector3 = pup.bxx(string);
            if (sFVector3 == null) {
                prq2.bxp("NPC  [" + string + "] has not been set in world of Agon So We Can Not Use It As A Target Vendor.");
            }
        }
    }

    private void aaa(int[] nArray, prq prq2) {
        for (int i = 0; i < nArray.length; ++i) {
            if (SFGamelogicInfo.sby().adz(nArray[i], SFResourceConstants.ull)) continue;
            prq2.bxp("Resource [" + nArray[i] + "] is not a quest item");
        }
    }

    private void aae(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            if (SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName) == -1) {
                prq2.bxp("Object [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                continue;
            }
            if (sFQuestDefinition$SFResourceAndQuantity.Amount > 0) continue;
            prq2.bxp("Object [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] Amount is not valid");
        }
    }

    private void aaf(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        List list = sFSimpleQuestDefinitionNew.getSpawnPointMarkers();
        if (list == null || list.isEmpty()) {
            prq2.bxq("Does not have any markers.");
            return;
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            int n = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n == -1) {
                prq2.bxp("Object [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                continue;
            }
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs)) continue;
            boolean bl = false;
            if (sFQuestMarkerUtilArray == null) continue;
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
            prq2.bxp("Monster [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] does not spawn in any of the spawnpoints where markers are binded.");
        }
    }

    private void aag(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        List list = sFSimpleQuestDefinitionNew.getNonTargetVendorMarkers();
        if (list == null || list.isEmpty()) {
            prq2.bxq("Does not have any markers.");
            return;
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            int n = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n == -1) {
                prq2.bxp("Items [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                continue;
            }
            boolean bl = false;
            if (sFQuestMarkerUtilArray == null) continue;
            for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    String string = sFQuestMarkerUtil.getFileName();
                    assert (string != null);
                    luy luy2 = new luy();
                    SFAISpawnpoint sFAISpawnpoint = luy2.bis(string);
                    if (sFAISpawnpoint == null) continue;
                    Map map2 = sFAISpawnpoint.dia();
                    block2: for (Map.Entry entry : map2.entrySet()) {
                        Object object;
                        int n2;
                        Object object2;
                        Object e;
                        int n3;
                        String string2 = (String)entry.getKey();
                        int n4 = SFGamelogicInfo.sby().arm(string2);
                        deb deb2 = (deb)SFGamelogicInfo.sdk().get(n4);
                        assert (deb2 != null);
                        List list2 = deb2.uat;
                        block3: for (n3 = 0; n3 < list2.size(); ++n3) {
                            e = list2.get(n3);
                            if (e instanceof dea) {
                                object2 = (dea)e;
                                n2 = ((dea)object2).ResourceType;
                                if (n == n2) {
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
                        if (bl) break;
                        list2 = deb2.uau;
                        block7: for (n3 = 0; n3 < list2.size(); ++n3) {
                            e = list2.get(n3);
                            if (e instanceof dea) {
                                object2 = (dea)e;
                                n2 = ((dea)object2).ResourceType;
                                if (n != n2) continue;
                                bl = true;
                                continue block2;
                            }
                            if (e instanceof ArrayList) {
                                object2 = (ArrayList)e;
                                Iterator iterator = ((ArrayList)object2).iterator();
                                while (iterator.hasNext()) {
                                    object = (dea)iterator.next();
                                    if (n != object.ResourceType) continue;
                                    bl = true;
                                    continue block7;
                                }
                                continue;
                            }
                            assert (false) : "Class : " + e.getClass().getCanonicalName();
                        }
                    }
                    if (!bl) continue;
                    break;
                }
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            prq2.bxp("Item [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] does not exist in any of the associated with quest spawnpoints.");
        }
    }

    private void aah(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        String string = sFSimpleQuestDefinitionNew.SkillName;
        if (string == null || string.trim().equals("")) {
            prq2.bxp("Skill is not setted");
            return;
        }
        if (SFGamelogicInfo.sbz().arm(string) == -1) {
            prq2.bxp("Skill [" + string + "] Doesn't Exist In Skill Tree");
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void aai(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        List list = sFSimpleQuestDefinitionNew.getNonTargetVendorMarkers();
        if (list == null || list.isEmpty()) {
            prq2.bxq("Does not have any markers.");
            return;
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        int n = 0;
        while (true) {
            block21: {
                int n2;
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity;
                block20: {
                    if (n >= sFQuestDefinition$SFResourceAndQuantityArray.length) {
                        return;
                    }
                    sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[n];
                    n2 = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                    if (n2 != -1) break block20;
                    prq2.bxp("Items [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                    break block21;
                }
                boolean bl = false;
                if (sFQuestMarkerUtilArray == null) break block21;
                block1: for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                    Object object;
                    Object object2;
                    Object object3;
                    Object object4;
                    block22: {
                        block19: {
                            block23: {
                                block24: {
                                    if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.SPAWN_POINT) break block22;
                                    object4 = sFQuestMarkerUtil.getFileName();
                                    assert (object4 != null);
                                    if (!SFGamelogicInfo.sby().adz(n2, SFResourceConstants.vbt)) break block23;
                                    object3 = pup.bxw((String)object4);
                                    if (object3 == null) break block24;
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
                                        prq2.bxp("There is no quest item with name :" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " in quest targets.");
                                        bl = true;
                                        break;
                                    }
                                }
                                prq2.bxp("Item [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] there is no quest item with name :" + sFQuestDefinition$SFResourceAndQuantity.ResourceName);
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
                    prq2.bxp("Item [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] does not exist in any of the associated with quest spawnpoints or quest items.");
                }
            }
            ++n;
        }
    }

    private void aaj(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, prq prq2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        if (sFQuestMarkerUtilArray == null) {
            prq2.bxq("Does not have any markers.");
            return;
        }
        List list = sFSimpleQuestDefinitionNew.getAllMarkers();
        for (dyj dyj2 : list) {
            SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes;
            QuestMarkerTypes questMarkerTypes;
            String string = dyj2.Caption;
            int n = dyj2.aant;
            int n2 = dyj2.Type;
            SFVector3 sFVector3 = dyj2.Position;
            float f = dyj2.Radius;
            if (string == null || string.trim().equals("")) {
                prq2.bxp("Invalid marker.Caption not specified.");
            }
            if ((questMarkerTypes = QuestMarkerTypes.getValueByOrdinal(n2)) == null) {
                prq2.bxp("Invalid marker.Quest marker type not specified.");
            }
            if ((sFMinimapMarker$MarkerTypes = SFMinimapMarker$MarkerTypes.getValueByOrdinal(n)) == null) {
                prq2.bxp("Invalid marker.Target type not specified.");
                return;
            }
            switch (sFMinimapMarker$MarkerTypes) {
                case SPAWN_POINT: {
                    if (sFVector3 == null) {
                        prq2.bxp("Invalid marker.Position for " + string + " spawnpoint marker position is null.");
                    }
                    if (!(f <= 0.0f)) break;
                    prq2.bxp("Invalid marker.Radius for " + string + " spawnpoint marker radius is " + f);
                    break;
                }
                case QUEST_ITEMS: {
                    if (sFVector3 != null) break;
                    prq2.bxp("Invalid marker.Position for " + string + " questtarget marker position is null.");
                    break;
                }
                case PORTALS: {
                    if (sFVector3 != null) break;
                    prq2.bxp("Invalid marker.Position for " + string + " portal marker position is null.");
                    break;
                }
                case FREE: {
                    if (sFVector3 != null) break;
                    prq2.bxp("Invalid marker.Position for " + string + " free marker position is null.");
                    break;
                }
                case VENDOR: {
                    if (sFVector3 != null) break;
                    prq2.bxp("Invalid marker.Position for target marker type " + n + " for target vendor " + string + " is invalid.");
                }
            }
        }
    }

    public boolean ucl() {
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/quests/complex/");
        for (int i = 0; i < lqo2.qlt().length; ++i) {
            String string = lqo2.aaa(this)[i].getName();
            for (int j = 0; j < this.cbdz.size(); ++j) {
                if (!string.equals(((SFComplexQuestDefinitionNew)this.cbdz.get((int)j)).Filename)) continue;
                return true;
            }
        }
        return false;
    }

    private boolean edw(int n) {
        for (int i = 0; i < this.cbea.size(); ++i) {
            if (((SFSimpleQuestDefinitionNew)this.cbea.get((int)i)).ID != n) continue;
            return true;
        }
        return false;
    }

    private boolean edx(int n) {
        for (int i = 0; i < this.cbdz.size(); ++i) {
            int[] nArray;
            for (int n2 : nArray = ((SFComplexQuestDefinitionNew)this.cbdz.get((int)i)).SubQuestIDs) {
                if (n2 != n) continue;
                return true;
            }
        }
        return false;
    }

    public void ucm() {
        boolean bl;
        lqo lqo2;
        block4: {
            lqo2 = new lqo(String.valueOf(cbdx) + "\\quest_report.txt");
            bl = true;
            if (!lqo2.exists()) {
                try {
                    bl = lqo2.createNewFile();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                    if (cbeg) break block4;
                    throw new AssertionError();
                }
            }
        }
        if (bl) {
            this.acd(lqo2);
        }
    }

    private void acd(lqo lqo2) {
        block8: {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(lqo2);
                DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
                dataOutputStream.writeChars("************************************************\n");
                dataOutputStream.writeChars("*****           Complex Quests            ******\n");
                dataOutputStream.writeChars("************************************************\n\n\n\n");
                for (prq prq2 : this.cbec) {
                    dataOutputStream.writeChars("************************************************\n");
                    dataOutputStream.writeChars("Name [" + prq2.Name + "]\n");
                    dataOutputStream.writeChars("Errors\n");
                    for (String string : prq2.cbej) {
                        dataOutputStream.writeChars("- [" + string + "]\n");
                    }
                    dataOutputStream.writeChars("Warnings\n");
                    for (String string : prq2.cbek) {
                        dataOutputStream.writeChars("- [" + string + "]\n");
                    }
                    dataOutputStream.writeChars("************************************************\n");
                }
                dataOutputStream.writeChars("************************************************\n");
                dataOutputStream.writeChars("*****            Simple Quests            ******\n");
                dataOutputStream.writeChars("************************************************\n\n\n\n");
                for (prq prq2 : this.cbed) {
                    dataOutputStream.writeChars("************************************************\n");
                    dataOutputStream.writeChars("Name [" + prq2.Name + "]\n");
                    dataOutputStream.writeChars("Errors\n");
                    for (String string : prq2.cbej) {
                        dataOutputStream.writeChars("- [" + string + "]\n");
                    }
                    dataOutputStream.writeChars("Warnings\n");
                    for (String string : prq2.cbek) {
                        dataOutputStream.writeChars("- [" + string + "]\n");
                    }
                    dataOutputStream.writeChars("************************************************\n");
                }
                dataOutputStream.flush();
                fileOutputStream.flush();
                dataOutputStream.close();
                fileOutputStream.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
                if (cbeg) break block8;
                throw new AssertionError();
            }
        }
    }

    @Override
    public boolean accept(File file) {
        return file.isDirectory() && !file.getName().toLowerCase().contains("svn") || file.getName().toLowerCase().endsWith(".xml") && file.getName().toLowerCase().contains("quest_targets");
    }

    public String getDescription() {
        return "Xml files.";
    }

    public List ucn() {
        return this.cbec;
    }

    public List uco() {
        return this.cbed;
    }

    public prq bxo(String string) {
        for (prq prq2 : this.cbec) {
            if (!prq2.Name.equalsIgnoreCase(string)) continue;
            return prq2;
        }
        for (prq prq2 : this.cbed) {
            if (!prq2.Name.equalsIgnoreCase(string)) continue;
            return prq2;
        }
        return null;
    }
}

