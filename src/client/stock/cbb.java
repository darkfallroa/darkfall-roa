// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cbb
extends cgf {
    public static boolean nzy = true;
    private Map nxy = null;
    private final Map nzz = ner.rzk();
    private final nea oaa = ner.rzp();
    private final Map oab = ner.rzk();
    private final Map oac = ner.rzk();
    private final cbv oad;

    public nlc aaa(SFGUID sFGUID, cbe cbe2, SFGUID sFGUID2, boolean bl) {
        Object object;
        List list;
        Object object2;
        int n;
        int n2;
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.nxy.get(sFGUID2);
        if (sFComplexQuestDefinitionNew == null) {
            nhv.aav(5, "SFQuestVerifier", "verifyQuest() There is no Quest in quest definition map for GUID " + String.valueOf(sFGUID2));
            assert (false);
            return null;
        }
        nlc nlc2 = new nlc(null, null, null);
        if (cbe2.oap.contains(sFComplexQuestDefinitionNew.ID)) {
            nlc2.bszw = SFQuestAcceptVerifyResults.QUEST_ALREADY_ACTIVE.ordinal();
            return nlc2;
        }
        if (sFComplexQuestDefinitionNew.HighScoreRecording) {
            for (n2 = 0; n2 < cbe2.oap.size(); ++n2) {
                n = (Integer)cbe2.oap.get(n2);
                object2 = SFGamelogicInfo.sec().cgc(n);
                if (!((SFComplexQuestDefinitionNew)object2).HighScoreRecording) continue;
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal();
                return nlc2;
            }
        }
        for (n2 = 0; n2 < cbe2.oap.size(); ++n2) {
            n = (Integer)cbe2.oap.get(n2);
            object2 = SFGamelogicInfo.sec().cgc(n);
            list = ((SFComplexQuestDefinitionNew)object2).getSimpleQuestDefinitions();
            boolean bl2 = false;
            for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : list) {
                if (sFSimpleQuestDefinitionNew == null || !sFSimpleQuestDefinitionNew.isATimeLimitQuest()) continue;
                bl2 = true;
                break;
            }
            object = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
            for (int i = 0; i < object.size(); ++i) {
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)object.get(i);
                if (sFSimpleQuestDefinitionNew == null || !sFSimpleQuestDefinitionNew.isATimeLimitQuest() || !bl2) continue;
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
                return nlc2;
            }
        }
        if (cbe2.oao.contains(sFComplexQuestDefinitionNew.ID)) {
            nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
            return nlc2;
        }
        if (!bl && cbe2.oaw >= 15) {
            nlc2.bszw = SFQuestAcceptVerifyResults.MAX_ACTIVE_QUESTS_REACHED.ordinal();
            return nlc2;
        }
        if (cbe2.oab != null && cbe2.oab.size() > 0) {
            nhz nhz2 = new nhz(sFGUID, cbe2.oab);
            this.oab.put(sFGUID, nhz2);
        }
        if (cbe2.oac != null && cbe2.oac.size() > 0) {
            nhz nhz3 = new nhz(sFGUID, cbe2.oac);
            this.oac.put(sFGUID, nhz3);
        }
        if (nzy) {
            List list2 = cbe2.fyq;
            if (list2.contains(sFComplexQuestDefinitionNew.ID)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.QUEST_ALREADY_SOLVED.ordinal();
                return nlc2;
            }
            Map map2 = cbe2.oav;
            if (map2.containsKey(sFComplexQuestDefinitionNew.ID)) {
                nlc2.bszv = sFComplexQuestDefinitionNew;
                nlc2.bszw = SFQuestAcceptVerifyResults.QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal();
                nlc2.bszx = cbe2.oav.get(sFComplexQuestDefinitionNew.ID);
                return nlc2;
            }
            object2 = cbe2.oar;
            if (object2.contains(sFComplexQuestDefinitionNew.ID)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_QUESTS.ordinal();
                return nlc2;
            }
            list = cbe2.oas;
            if (list.contains(sFComplexQuestDefinitionNew.ID)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS.ordinal();
                return nlc2;
            }
            List list3 = cbe2.oax;
            if (list3.contains(sFComplexQuestDefinitionNew.ID)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS.ordinal();
                return nlc2;
            }
            object = cbe2.oat;
            if (object.contains(sFComplexQuestDefinitionNew.ID)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal();
                return nlc2;
            }
            List list4 = cbe2.oau;
            if (list4.contains(sFComplexQuestDefinitionNew.ID)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal();
                return nlc2;
            }
            if (!this.aaa(cbe2.drm, sFComplexQuestDefinitionNew)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS.ordinal();
                return nlc2;
            }
            if (!this.aab(sFComplexQuestDefinitionNew, cbe2.dak)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT.ordinal();
                return nlc2;
            }
            if (!this.aaa(sFComplexQuestDefinitionNew, cbe2.drn)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE.ordinal();
                return nlc2;
            }
            if (!this.aaa(sFComplexQuestDefinitionNew, cbe2.oaz)) {
                nlc2.bszw = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS.ordinal();
                return nlc2;
            }
        }
        nlc2.bszv = sFComplexQuestDefinitionNew;
        nlc2.bszw = SFQuestAcceptVerifyResults.SUCCESSFULL.ordinal();
        return nlc2;
    }

    public Map aaa(SFGUID sFGUID, cbe cbe2, boolean bl) {
        Map map2 = ner.rzk();
        if (this.nxy == null) {
            assert (false) : "QuestDefinitionMap is empty";
            return map2;
        }
        int n = 0;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.nxy.values()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = SFGamelogicInfo.sec().cgc(sFComplexQuestDefinitionNew.ID);
            cbi cbi2 = new cbi();
            if (sFComplexQuestDefinitionNew2 == null) {
                assert (false) : "Definition For Quest :" + sFComplexQuestDefinitionNew.ID + " Is NULL.Quest Index File Is Not Commited";
                continue;
            }
            nlc nlc2 = this.aaa(sFGUID, cbe2, sFComplexQuestDefinitionNew2.getQuestDefinitionGuid(), bl);
            if (nlc2.bszv != null) {
                nlg nlg2 = sFComplexQuestDefinitionNew2.getShortDescriptionUtterance();
                int n2 = SFGamelogicInfo.sby().arm(sFComplexQuestDefinitionNew2.FactionAvatar);
                cbi2.setGUID(sFComplexQuestDefinitionNew2.getQuestDefinitionGuid());
                cbi2.aac(new cbk(nlg2));
                cbi2.bar(n2);
                if (((Integer)nlc2.bszw).intValue() == SFQuestAcceptVerifyResults.QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal()) {
                    cbi2.all(String.valueOf((Long)nlc2.bszx));
                }
                ArrayList arrayList = ner.rzj();
                int[] nArray = sFComplexQuestDefinitionNew2.SubQuestIDs;
                boolean bl2 = false;
                for (int n3 : nArray) {
                    Comparable comparable = SFGamelogicInfo.sec().cgd(n3);
                    if (comparable == null) {
                        assert (false) : "QuestIndex File Out Of Sync Quest :" + sFComplexQuestDefinitionNew2.Name + " SubID :" + n3;
                        continue;
                    }
                    SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = comparable.Rewards;
                    if (sFQuestDefinition$SFRewardsArray == null && !comparable.isChainQuest()) {
                        assert (false) : "Its not a step quest.Specify rewards for it";
                        continue;
                    }
                    if (sFQuestDefinition$SFRewardsArray != null) {
                        for (SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards : sFQuestDefinition$SFRewardsArray) {
                            int n4 = SFGamelogicInfo.sby().arm(sFQuestDefinition$SFRewards.ResourceName);
                            boolean bl3 = SFGamelogicInfo.sby().adz(n4, SFResourceConstants.ull);
                            if (bl3) continue;
                            if ((double)sFQuestDefinition$SFRewards.Probability == 1.0) {
                                arrayList.add(new nhz(n4, sFQuestDefinition$SFRewards.Amount));
                                continue;
                            }
                            bl2 = true;
                        }
                    }
                    cbi2.bas(comparable.MeditationPoints);
                }
                if (bl2) {
                    arrayList.add(new nhz(SFResourceConstants.ulm, 1));
                }
                int n5 = 0;
                int[] nArray2 = new int[arrayList.size()];
                int[] nArray3 = new int[arrayList.size()];
                for (Comparable comparable : arrayList) {
                    nArray2[n5] = (Integer)((nhz)comparable).bszv;
                    nArray3[n5] = (Integer)((nhz)comparable).bszw;
                    ++n5;
                }
                cbi2.aay(nArray2);
                cbi2.aaz(nArray3);
                cbk cbk2 = this.oad.fjv().aaa(sFComplexQuestDefinitionNew, new car(cbe2));
                cbi2.aad(cbk2);
                cbi2.aab(new cbk(sFComplexQuestDefinitionNew2.getNameUtterance()));
                cbi2.baq(n);
                ++n;
                cbi2.setType(1);
                map2.put(sFComplexQuestDefinitionNew2.ID, new nhz(cbi2, SFQuestAcceptVerifyResults.SUCCESSFULL.ordinal()));
                continue;
            }
            map2.put(sFComplexQuestDefinitionNew2.ID, new nhz(null, (Integer)nlc2.bszw));
        }
        return map2;
    }

    private boolean aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n) {
        String[] stringArray = sFComplexQuestDefinitionNew.RaceRequirement;
        if (stringArray == null || stringArray.length == 0) {
            return true;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromRaceType(n);
        for (String string : stringArray) {
            if (string == null) continue;
            int n2 = SFDarkfallConstants.aaq(string.trim());
            if (n2 == n) {
                return true;
            }
            if (!sFRaceAlliance.isAlliedToRaceAlliance(SFRaceAlliance.getRaceAllianceFromRaceType(n2))) continue;
            return true;
        }
        return false;
    }

    private boolean aaa(int n, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        return (float)n >= sFComplexQuestDefinitionNew.MinGloryRequirement;
    }

    private boolean aab(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n) {
        float f = sFComplexQuestDefinitionNew.MinAlignmentRequirement;
        float f2 = sFComplexQuestDefinitionNew.MaxAlignmentRequirement;
        if (f == 0.0f && f2 == 0.0f) {
            return true;
        }
        return (float)n >= f && (float)n <= f2;
    }

    private boolean aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, dnh[] dnhArray) {
        if (dnhArray == null || dnhArray.length == 0) {
            return true;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        Map map2 = ner.rzk();
        Object[] objectArray = dnhArray;
        int n = objectArray.length;
        for (int i = 0; i < n; ++i) {
            dnh dnh2 = objectArray[i];
            int n2 = dnh2.xrf;
            float f = dnh2.xrg;
            String string = sFListItemTree.dww(n2);
            map2.put(string, new Float(f));
        }
        for (Object object : objectArray = sFComplexQuestDefinitionNew.SkillRequirement) {
            String string = ((SFComplexQuestDefinitionNew$SFSkillRequirement)object).SkillName;
            float f = ((SFComplexQuestDefinitionNew$SFSkillRequirement)object).MinLevel;
            if (!map2.containsKey(string)) {
                return false;
            }
            float f2 = ((Float)map2.get(string)).floatValue();
            if (!(f2 > f)) continue;
            return false;
        }
        return true;
    }

    public void aaa(SFGUID sFGUID, fuh fuh2) {
        this.nzz.put(sFGUID, fuh2);
    }

    public Map fih() {
        return this.nzz;
    }

    public void aaa(SFGUID sFGUID, fuj fuj2) {
        this.oaa.put(sFGUID, fuj2);
    }

    public nea fii() {
        return this.oaa;
    }

    public void aam(Map map2) {
        this.nxy = map2;
    }

    public Map fij() {
        return this.oab;
    }

    public Map fik() {
        return this.oac;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public cbb(cbv cbv2) {
        this.oad = cbv2;
    }
}

