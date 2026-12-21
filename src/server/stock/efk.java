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

public class efk
implements FileFilter {
    private static final jtz fir = new jtz(hip.igT + "xml-files/server/quests/simple/");
    private static final jtz fis = new jtz(hip.igT + "xml-files/server/quests/");
    private static final String fit = "quest_report.txt";
    private List fiu = kvs.cgy();
    private List fiv = kvs.cgy();
    private final List fiw = kvs.cgy();
    private final List fix = kvs.cgy();
    private final List fiy = kvs.cgy();
    private final ldv dMi;
    private List fiz = kvs.cgy();

    public String aBK() {
        return fis + File.separator + fit;
    }

    public efk() {
        this.dMi = new ldv();
        boolean bl2 = this.dMi.cjN();
        if (!bl2) {
            assert (false) : "Connection to db failed.";
            return;
        }
        this.fiu = this.dMi.ckB();
        this.fiv = this.dMi.ckC();
        this.aBL();
        this.aBM();
    }

    private void aBL() {
        for (int i2 = 0; i2 < this.fiu.size(); ++i2) {
            Object object;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.fiu.get(i2);
            int n2 = sFComplexQuestDefinitionNew.Type.ordinal();
            assert (n2 == SFQuestDefinition$QuestTypes.COMPLEX_QUEST.ordinal()) : "Wrong Quest Type [" + sFComplexQuestDefinitionNew.Type.name() + "]";
            String string = sFComplexQuestDefinitionNew.Name;
            String string2 = sFComplexQuestDefinitionNew.FactionAvatar;
            int n3 = sFComplexQuestDefinitionNew.ID;
            String string3 = sFComplexQuestDefinitionNew.QuestEndText;
            String string4 = sFComplexQuestDefinitionNew.QuestStartText;
            String string5 = sFComplexQuestDefinitionNew.ShortDescription;
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            String string6 = sFComplexQuestDefinitionNew.TileLocation;
            String string7 = sFComplexQuestDefinitionNew.Filename;
            adx adx2 = new adx(this, SFQuestDefinition$QuestTypes.COMPLEX_QUEST, n3);
            if (string7 == null || string7.trim().equals("")) {
                adx2.bG("FileName is not set");
                adx2.Filename = "FileName is Not Set";
            } else {
                adx2.Filename = string7;
            }
            if (string == null || string.trim().equals("")) {
                adx2.bG("Quest name missing");
            } else {
                adx2.Name = string;
            }
            if (string2 == null || string2.trim().equals("")) {
                adx2.bG("Faction avatar missing");
            }
            if (string5 == null || string5.trim().equals("")) {
                adx2.bH("Quest short description missing");
            }
            if (string4 == null || string4.trim().equals("")) {
                adx2.bH("Quest start text missing");
            }
            if (string3 == null || string3.trim().equals("")) {
                adx2.bH("Quest end text missing");
            }
            if (string6 == null || string6.trim().equals("")) {
                adx2.bG("Source tile missing");
            } else if (!hsj.bwC().containsKey(string6.toLowerCase())) {
                adx2.bG("Tile [" + string6 + "] doesn't exist in tile info map under SFGamelogicInfo");
            }
            if (sFComplexQuestDefinitionNew.HighScoreRecording) {
                if (sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().size() != 1) {
                    adx2.bG("A highscore quest must contains a subquest only.");
                }
                if ((object = (Object)((SFSimpleQuestDefinitionNew)sFComplexQuestDefinitionNew.getSimpleQuestDefinitions().get(0))) != null) {
                    int[] nArray2;
                    if (((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
                        adx2.bG("A highscore quest must contains a subquest which is a kill quest only. SubQuest :" + ((SFSimpleQuestDefinitionNew)object).Name + " is a " + ((SFSimpleQuestDefinitionNew)object).Type.toString() + " quest.");
                    }
                    if ((nArray2 = ((SFSimpleQuestDefinitionNew)object).getTargetedTypes()) == null || nArray2.length != 1) {
                        adx2.bG("Kill SubQuest :" + ((SFSimpleQuestDefinitionNew)object).Name + " does not have any targets.");
                    }
                    if (((SFSimpleQuestDefinitionNew)object).getTimeLimit() == null || ((SFSimpleQuestDefinitionNew)object).getTimeLimit().trim().equals("")) {
                        adx2.bG("Kill SubQuest :" + ((SFSimpleQuestDefinitionNew)object).Name + " must have a time limit.");
                    }
                } else {
                    adx2.bG("Complex Quest :" + sFComplexQuestDefinitionNew.Name + " does not have any subquests.");
                }
            }
            if (nArray == null || nArray.length == 0) {
                adx2.bG("Complex quest doesn't contain any subQuests");
            } else {
                object = nArray;
                int n4 = ((int[])object).length;
                for (int i3 = 0; i3 < n4; ++i3) {
                    String string8;
                    int n5 = object[i3];
                    if (!this.qg(n5)) {
                        string8 = hsj.bwE().qp(n5);
                        adx2.bG("Quest Contains A Sub Quest [" + string8 + "]  With ID [" + n5 + "] Which Doesn't Exist In Database");
                        continue;
                    }
                    if (!this.fiw.contains(n5)) {
                        this.fiw.add(n5);
                        continue;
                    }
                    string8 = hsj.bwE().qp(n5);
                    adx2.bG("Sub Quest [" + string8 + "] With ID [" + n5 + "] Already Used In A Complex Quest.");
                }
            }
            if (adx2.uk()) continue;
            this.fix.add(adx2);
        }
    }

    private void aBM() {
        Object object;
        int n2;
        for (n2 = 0; n2 < this.fiv.size(); ++n2) {
            object = (SFSimpleQuestDefinitionNew)this.fiv.get(n2);
            SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = ((SFSimpleQuestDefinitionNew)object).Type;
            adx adx2 = new adx(this, sFQuestDefinition$QuestTypes, ((SFSimpleQuestDefinitionNew)object).ID);
            ((SFSimpleQuestDefinitionNew)object).loadMarkers();
            this.a((SFSimpleQuestDefinitionNew)object, adx2);
            this.b((SFSimpleQuestDefinitionNew)object, adx2);
            this.c((SFSimpleQuestDefinitionNew)object, adx2);
            this.d((SFSimpleQuestDefinitionNew)object, adx2);
            if (((SFSimpleQuestDefinitionNew)object).isChainQuest() && ((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST && ((SFSimpleQuestDefinitionNew)object).Type != SFQuestDefinition$QuestTypes.KILL_QUEST) {
                adx2.bG("Quest [" + ((SFSimpleQuestDefinitionNew)object).Name + "] tagged as chain quest but isn't a kill or a use skill quest");
            }
            this.j((SFSimpleQuestDefinitionNew)object, adx2);
            switch (sFQuestDefinition$QuestTypes) {
                case DELIVERY_QUEST: {
                    this.a(((SFSimpleQuestDefinitionNew)object).getTargetedTypes(), adx2);
                    break;
                }
                case TALK_QUEST: {
                    break;
                }
                case CREATE_OBJECT_QUEST: {
                    this.e((SFSimpleQuestDefinitionNew)object, adx2);
                    break;
                }
                case KILL_QUEST: {
                    this.f((SFSimpleQuestDefinitionNew)object, adx2);
                    break;
                }
                case GATHER_QUEST: {
                    this.g((SFSimpleQuestDefinitionNew)object, adx2);
                    break;
                }
                case USE_SKILL_ON_OBJECT_QUEST: {
                    this.h((SFSimpleQuestDefinitionNew)object, adx2);
                    this.i((SFSimpleQuestDefinitionNew)object, adx2);
                    break;
                }
                default: {
                    assert (false) : "Quest Name :" + ((SFSimpleQuestDefinitionNew)object).Name;
                    break;
                }
            }
            if (adx2.uk()) continue;
            this.fiy.add(adx2);
        }
        for (n2 = 0; n2 < fir.bUB().length; ++n2) {
            object = fir.bUB()[n2].getName();
            boolean bl2 = false;
            if (!((String)object).endsWith(".xml")) continue;
            for (int i2 = 0; i2 < this.fiv.size(); ++i2) {
                if (!((String)object).equals(((SFSimpleQuestDefinitionNew)this.fiv.get((int)i2)).Filename)) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            dkh.c(5, this.getClass().getName(), "checkSimpleQuests Simple Quest :" + (String)object + " Doesn't Exist In Database Although Exist Under The Local File System");
            this.fiz.add(object);
        }
    }

    private void a(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        int n2 = sFSimpleQuestDefinitionNew.ID;
        String string = sFSimpleQuestDefinitionNew.Filename;
        String string2 = sFSimpleQuestDefinitionNew.Name;
        String string3 = sFSimpleQuestDefinitionNew.ShortDescription;
        String string4 = sFSimpleQuestDefinitionNew.QuestStartText;
        String string5 = sFSimpleQuestDefinitionNew.QuestFinishedText;
        String string6 = sFSimpleQuestDefinitionNew.QuestDiaryText;
        String string7 = sFSimpleQuestDefinitionNew.QuestEndText;
        if (string == null || string.trim().equals("")) {
            adx2.bG("Filename missing");
            adx2.Filename = "FileName missing";
        } else {
            adx2.Filename = string;
        }
        if (string2 == null || string2.trim().equals("")) {
            adx2.bG("Complex Quest name missing");
        } else {
            adx2.Name = string2;
        }
        if (string3 == null || string3.trim().equals("")) {
            adx2.bH("Short Description missing");
        }
        if (string4 == null || string4.trim().equals("")) {
            adx2.bH("Quest Start Text missing");
        }
        if (string5 == null || string5.trim().equals("")) {
            adx2.bH("Quest Finished Text missing");
        }
        if (string6 == null || string6.trim().equals("")) {
            adx2.bG("Quest Diary Text missing");
        }
        if (string7 == null || string7.trim().equals("")) {
            adx2.bH("Quest End Text missing");
        }
        if (!this.qh(n2)) {
            adx2.bG("Quest is not a child in any complex quest");
        }
    }

    private void b(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        if (sFQuestDefinition$SFRewardsArray == null || sFQuestDefinition$SFRewardsArray.length == 0) {
            adx2.bH("Rewards missing");
            return;
        }
        if (sFQuestDefinition$SFRewardsArray != null) {
            for (SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards : sFQuestDefinition$SFRewardsArray) {
                String string = sFQuestDefinition$SFRewards.ResourceName;
                float f2 = sFQuestDefinition$SFRewards.Amount;
                float f3 = sFQuestDefinition$SFRewards.Probability;
                if (hsj.bvJ().getType(string) == -1) {
                    adx2.bG("Resource [" + string + "] is invalid");
                    continue;
                }
                if (f2 > 0.0f && !(f3 < 0.0f) && !(f3 > 1.0f)) continue;
                adx2.bG("Resource [" + string + "] quantity [" + f2 + "] is invalid");
            }
        }
    }

    private void c(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        String string = sFSimpleQuestDefinitionNew.TileLocation;
        if (string == null || string.trim().equals("")) {
            adx2.bG("Source Tile missing");
            return;
        }
        if (!hsj.bwC().containsKey(string.toLowerCase())) {
            adx2.bG("Source Tile [" + string + "] Doesn't Exist In Tile Info Map Under SFGamelogicInfo");
        }
    }

    private void d(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        String string = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        if (sFSimpleQuestDefinitionNew.isChainQuest() && (sFSimpleQuestDefinitionNew.Type.ordinal() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal() || sFSimpleQuestDefinitionNew.Type.ordinal() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal())) {
            if (string != null && !string.trim().equals("")) {
                adx2.bG("Can not have target vendor when a quest is set as a chain quest.");
            }
            return;
        }
        if (string == null || string.trim().equals("")) {
            adx2.bG("Quest needs an end target npc.");
            return;
        }
        TreeMap treeMap = hsj.bwR().getChildren();
        if (sFSimpleQuestDefinitionNew.NonAliveTarget) {
            if (!treeMap.containsKey(string)) {
                adx2.bG("Quest Item  [" + string + "] has not been set in world of Agon So We Can Not Use It As A Target Item.");
            }
        } else {
            SFVector3 sFVector3 = mc.V(string);
            if (sFVector3 == null) {
                adx2.bG("NPC  [" + string + "] has not been set in world of Agon So We Can Not Use It As A Target Vendor.");
            }
        }
    }

    private void a(int[] nArray, adx adx2) {
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (hsj.bvJ().isDescendant(nArray[i2], lft.laD)) continue;
            adx2.bG("Resource [" + nArray[i2] + "] is not a quest item");
        }
    }

    private void e(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            if (hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName) == -1) {
                adx2.bG("Object [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                continue;
            }
            if (sFQuestDefinition$SFResourceAndQuantity.Amount > 0) continue;
            adx2.bG("Object [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] Amount is not valid");
        }
    }

    private void f(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        List list = sFSimpleQuestDefinitionNew.getSpawnPointMarkers();
        if (list == null || list.isEmpty()) {
            adx2.bH("Does not have any markers.");
            return;
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            int n2 = hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n2 == -1) {
                adx2.bG("Object [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                continue;
            }
            if (hsj.bvJ().isDescendant(n2, lft.kYg)) continue;
            boolean bl2 = false;
            if (sFQuestMarkerUtilArray == null) continue;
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
            adx2.bG("Monster [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] does not spawn in any of the spawnpoints where markers are binded.");
        }
    }

    private void g(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        List list = sFSimpleQuestDefinitionNew.getNonTargetVendorMarkers();
        if (list == null || list.isEmpty()) {
            adx2.bH("Does not have any markers.");
            return;
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            int n2 = hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
            if (n2 == -1) {
                adx2.bG("Items [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                continue;
            }
            boolean bl2 = false;
            if (sFQuestMarkerUtilArray == null) continue;
            for (SFQuestMarkerUtil sFQuestMarkerUtil : sFQuestMarkerUtilArray) {
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) == SFMinimapMarker$MarkerTypes.SPAWN_POINT) {
                    String string = sFQuestMarkerUtil.getFileName();
                    assert (string != null);
                    auy auy2 = new auy();
                    eal eal2 = auy2.cN(string);
                    if (eal2 == null) continue;
                    Map map2 = eal2.ayG();
                    block2: for (Map.Entry entry : map2.entrySet()) {
                        Object object;
                        int n3;
                        Object object2;
                        Object e2;
                        int n4;
                        String string2 = (String)entry.getKey();
                        int n5 = hsj.bvJ().getType(string2);
                        csg csg2 = (csg)hsj.bwv().get(n5);
                        assert (csg2 != null);
                        List list2 = csg2.dYz;
                        block3: for (n4 = 0; n4 < list2.size(); ++n4) {
                            e2 = list2.get(n4);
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
                        list2 = csg2.dYA;
                        block7: for (n4 = 0; n4 < list2.size(); ++n4) {
                            e2 = list2.get(n4);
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
                    if (!bl2) continue;
                    break;
                }
                if (SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.FREE && SFMinimapMarker$MarkerTypes.getValueByName(sFQuestMarkerUtil.getMarkerTargetType()) != SFMinimapMarker$MarkerTypes.PORTALS) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            adx2.bG("Item [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] does not exist in any of the associated with quest spawnpoints.");
        }
    }

    private void h(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        String string = sFSimpleQuestDefinitionNew.SkillName;
        if (string == null || string.trim().equals("")) {
            adx2.bG("Skill is not setted");
            return;
        }
        if (hsj.bvK().getType(string) == -1) {
            adx2.bG("Skill [" + string + "] Doesn't Exist In Skill Tree");
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void i(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        List list = sFSimpleQuestDefinitionNew.getNonTargetVendorMarkers();
        if (list == null || list.isEmpty()) {
            adx2.bH("Does not have any markers.");
            return;
        }
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
        int n2 = 0;
        while (true) {
            block21: {
                int n3;
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity;
                block20: {
                    if (n2 >= sFQuestDefinition$SFResourceAndQuantityArray.length) {
                        return;
                    }
                    sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[n2];
                    n3 = hsj.bvJ().getType(sFQuestDefinition$SFResourceAndQuantity.ResourceName);
                    if (n3 != -1) break block20;
                    adx2.bG("Items [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] is not a valid resource");
                    break block21;
                }
                boolean bl2 = false;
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
                                    if (!hsj.bvJ().isDescendant(n3, lft.lfv)) break block23;
                                    object3 = mc.U((String)object4);
                                    if (object3 == null) break block24;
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
                                        adx2.bG("There is no quest item with name :" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + " in quest targets.");
                                        bl2 = true;
                                        break;
                                    }
                                }
                                adx2.bG("Item [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] there is no quest item with name :" + sFQuestDefinition$SFResourceAndQuantity.ResourceName);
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
                    adx2.bG("Item [" + sFQuestDefinition$SFResourceAndQuantity.ResourceName + "] does not exist in any of the associated with quest spawnpoints or quest items.");
                }
            }
            ++n2;
        }
    }

    private void j(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, adx adx2) {
        SFQuestMarkerUtil[] sFQuestMarkerUtilArray = sFSimpleQuestDefinitionNew.Markers;
        if (sFQuestMarkerUtilArray == null) {
            adx2.bH("Does not have any markers.");
            return;
        }
        List list = sFSimpleQuestDefinitionNew.getAllMarkers();
        for (fbw fbw2 : list) {
            SFMinimapMarker$MarkerTypes sFMinimapMarker$MarkerTypes;
            QuestMarkerTypes questMarkerTypes;
            String string = fbw2.Caption;
            int n2 = fbw2.fUy;
            int n3 = fbw2.Type;
            SFVector3 sFVector3 = fbw2.Position;
            float f2 = fbw2.Radius;
            if (string == null || string.trim().equals("")) {
                adx2.bG("Invalid marker.Caption not specified.");
            }
            if ((questMarkerTypes = QuestMarkerTypes.getValueByOrdinal(n3)) == null) {
                adx2.bG("Invalid marker.Quest marker type not specified.");
            }
            if ((sFMinimapMarker$MarkerTypes = SFMinimapMarker$MarkerTypes.getValueByOrdinal(n2)) == null) {
                adx2.bG("Invalid marker.Target type not specified.");
                return;
            }
            switch (sFMinimapMarker$MarkerTypes) {
                case SPAWN_POINT: {
                    if (sFVector3 == null) {
                        adx2.bG("Invalid marker.Position for " + string + " spawnpoint marker position is null.");
                    }
                    if (!(f2 <= 0.0f)) break;
                    adx2.bG("Invalid marker.Radius for " + string + " spawnpoint marker radius is " + f2);
                    break;
                }
                case QUEST_ITEMS: {
                    if (sFVector3 != null) break;
                    adx2.bG("Invalid marker.Position for " + string + " questtarget marker position is null.");
                    break;
                }
                case PORTALS: {
                    if (sFVector3 != null) break;
                    adx2.bG("Invalid marker.Position for " + string + " portal marker position is null.");
                    break;
                }
                case FREE: {
                    if (sFVector3 != null) break;
                    adx2.bG("Invalid marker.Position for " + string + " free marker position is null.");
                    break;
                }
                case VENDOR: {
                    if (sFVector3 != null) break;
                    adx2.bG("Invalid marker.Position for target marker type " + n2 + " for target vendor " + string + " is invalid.");
                }
            }
        }
    }

    public boolean aBN() {
        jtz jtz2 = new jtz(hip.igT + "xml-files/server/quests/complex/");
        for (int i2 = 0; i2 < jtz2.bUB().length; ++i2) {
            String string = jtz2.a(this)[i2].getName();
            for (int i3 = 0; i3 < this.fiu.size(); ++i3) {
                if (!string.equals(((SFComplexQuestDefinitionNew)this.fiu.get((int)i3)).Filename)) continue;
                return true;
            }
        }
        return false;
    }

    private boolean qg(int n2) {
        for (int i2 = 0; i2 < this.fiv.size(); ++i2) {
            if (((SFSimpleQuestDefinitionNew)this.fiv.get((int)i2)).ID != n2) continue;
            return true;
        }
        return false;
    }

    private boolean qh(int n2) {
        for (int i2 = 0; i2 < this.fiu.size(); ++i2) {
            int[] nArray;
            for (int n3 : nArray = ((SFComplexQuestDefinitionNew)this.fiu.get((int)i2)).SubQuestIDs) {
                if (n3 != n2) continue;
                return true;
            }
        }
        return false;
    }

    public void aBO() {
        boolean bl2;
        jtz jtz2;
        block4: {
            jtz2 = new jtz(fis + "\\" + fit);
            bl2 = true;
            if (!jtz2.exists()) {
                try {
                    bl2 = jtz2.createNewFile();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                    if (s) break block4;
                    throw new AssertionError();
                }
            }
        }
        if (bl2) {
            this.L(jtz2);
        }
    }

    private void L(jtz jtz2) {
        block8: {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(jtz2);
                DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
                dataOutputStream.writeChars("************************************************\n");
                dataOutputStream.writeChars("*****           Complex Quests            ******\n");
                dataOutputStream.writeChars("************************************************\n\n\n\n");
                for (adx adx2 : this.fix) {
                    dataOutputStream.writeChars("************************************************\n");
                    dataOutputStream.writeChars("Name [" + adx2.Name + "]\n");
                    dataOutputStream.writeChars("Errors\n");
                    for (String string : adx.a(adx2)) {
                        dataOutputStream.writeChars("- [" + string + "]\n");
                    }
                    dataOutputStream.writeChars("Warnings\n");
                    for (String string : adx.b(adx2)) {
                        dataOutputStream.writeChars("- [" + string + "]\n");
                    }
                    dataOutputStream.writeChars("************************************************\n");
                }
                dataOutputStream.writeChars("************************************************\n");
                dataOutputStream.writeChars("*****            Simple Quests            ******\n");
                dataOutputStream.writeChars("************************************************\n\n\n\n");
                for (adx adx2 : this.fiy) {
                    dataOutputStream.writeChars("************************************************\n");
                    dataOutputStream.writeChars("Name [" + adx2.Name + "]\n");
                    dataOutputStream.writeChars("Errors\n");
                    for (String string : adx.a(adx2)) {
                        dataOutputStream.writeChars("- [" + string + "]\n");
                    }
                    dataOutputStream.writeChars("Warnings\n");
                    for (String string : adx.b(adx2)) {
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
                if (s) break block8;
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

    public List aBP() {
        return this.fix;
    }

    public List aBQ() {
        return this.fiy;
    }

    public adx hT(String string) {
        for (adx adx2 : this.fix) {
            if (!adx2.Name.equalsIgnoreCase(string)) continue;
            return adx2;
        }
        for (adx adx2 : this.fiy) {
            if (!adx2.Name.equalsIgnoreCase(string)) continue;
            return adx2;
        }
        return null;
    }
}

