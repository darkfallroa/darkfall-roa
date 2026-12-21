// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.collections.MultiMap;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;
import spenefett.util.SFGUID;

public class ckg
extends esw {
    public static boolean dHr = true;
    private Map dHs = null;
    private final Map dHt = kvs.cgz();
    private final MultiMap dHu = kvs.cgE();
    private final Map dHv = kvs.cgz();
    private final Map dHw = kvs.cgz();
    private final kqj dHx;

    public hir a(SFGUID sFGUID, eew eew2, SFGUID sFGUID2, boolean bl2) {
        Object object;
        List list;
        Object object2;
        int n2;
        int n3;
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(sFGUID2);
        if (sFComplexQuestDefinitionNew == null) {
            dkh.c(5, "SFQuestVerifier", "verifyQuest() There is no Quest in quest definition map for GUID " + sFGUID2);
            assert (false);
            return null;
        }
        hir hir2 = new hir(null, null, null);
        if (eew2.fhg.contains(sFComplexQuestDefinitionNew.ID)) {
            hir2.fGJ = SFQuestAcceptVerifyResults.QUEST_ALREADY_ACTIVE.ordinal();
            return hir2;
        }
        if (sFComplexQuestDefinitionNew.HighScoreRecording) {
            for (n3 = 0; n3 < eew2.fhg.size(); ++n3) {
                n2 = (Integer)eew2.fhg.get(n3);
                object2 = hsj.bwE().ql(n2);
                if (!((SFComplexQuestDefinitionNew)object2).HighScoreRecording) continue;
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal();
                return hir2;
            }
        }
        for (n3 = 0; n3 < eew2.fhg.size(); ++n3) {
            n2 = (Integer)eew2.fhg.get(n3);
            object2 = hsj.bwE().ql(n2);
            list = ((SFComplexQuestDefinitionNew)object2).getSimpleQuestDefinitions();
            boolean bl3 = false;
            for (SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew : list) {
                if (!sFSimpleQuestDefinitionNew.isATimeLimitQuest()) continue;
                bl3 = true;
                break;
            }
            object = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
            for (int i2 = 0; i2 < object.size(); ++i2) {
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)object.get(i2);
                if (!sFSimpleQuestDefinitionNew.isATimeLimitQuest() || !bl3) continue;
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
                return hir2;
            }
        }
        if (eew2.fhe.contains(sFComplexQuestDefinitionNew.ID)) {
            hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
            return hir2;
        }
        if (!bl2 && eew2.fhn >= 15) {
            hir2.fGJ = SFQuestAcceptVerifyResults.MAX_ACTIVE_QUESTS_REACHED.ordinal();
            return hir2;
        }
        if (eew2.dHv != null && eew2.dHv.size() > 0) {
            gms gms2 = new gms(sFGUID, eew2.dHv);
            this.dHv.put(sFGUID, gms2);
        }
        if (eew2.dHw != null && eew2.dHw.size() > 0) {
            gms gms3 = new gms(sFGUID, eew2.dHw);
            this.dHw.put(sFGUID, gms3);
        }
        if (dHr) {
            List list2 = eew2.fhf;
            if (list2.contains(sFComplexQuestDefinitionNew.ID)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.QUEST_ALREADY_SOLVED.ordinal();
                return hir2;
            }
            Map map2 = eew2.fhm;
            if (map2.containsKey(sFComplexQuestDefinitionNew.ID)) {
                hir2.fGI = sFComplexQuestDefinitionNew;
                hir2.fGJ = SFQuestAcceptVerifyResults.QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal();
                hir2.fGK = eew2.fhm.get(sFComplexQuestDefinitionNew.ID);
                return hir2;
            }
            object2 = eew2.fhi;
            if (object2.contains(sFComplexQuestDefinitionNew.ID)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_QUESTS.ordinal();
                return hir2;
            }
            list = eew2.fhj;
            if (list.contains(sFComplexQuestDefinitionNew.ID)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS.ordinal();
                return hir2;
            }
            List list3 = eew2.fho;
            if (list3.contains(sFComplexQuestDefinitionNew.ID)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_PREQUISITE_QUESTS.ordinal();
                return hir2;
            }
            object = eew2.fhk;
            if (object.contains(sFComplexQuestDefinitionNew.ID)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal();
                return hir2;
            }
            List list4 = eew2.fhl;
            if (list4.contains(sFComplexQuestDefinitionNew.ID)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal();
                return hir2;
            }
            if (!this.a(eew2.anl, sFComplexQuestDefinitionNew)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_GLORY_POINTS.ordinal();
                return hir2;
            }
            if (!this.b(sFComplexQuestDefinitionNew, eew2.kS)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_ALIGNMENT.ordinal();
                return hir2;
            }
            if (!this.a(sFComplexQuestDefinitionNew, eew2.kX)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_RACE.ordinal();
                return hir2;
            }
            if (!this.a(sFComplexQuestDefinitionNew, eew2.fhq)) {
                hir2.fGJ = SFQuestAcceptVerifyResults.PLAYER_DOES_NOT_MEET_REQUIREMENT_SKILLS.ordinal();
                return hir2;
            }
        }
        hir2.fGI = sFComplexQuestDefinitionNew;
        hir2.fGJ = SFQuestAcceptVerifyResults.SUCCESSFULL.ordinal();
        return hir2;
    }

    public Map a(SFGUID sFGUID, eew eew2, boolean bl2) {
        Map map2 = kvs.cgz();
        if (this.dHs == null) {
            assert (false) : "QuestDefinitionMap is empty";
            return map2;
        }
        int n2 = 0;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.dHs.values()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = hsj.bwE().ql(sFComplexQuestDefinitionNew.ID);
            ffu ffu2 = new ffu();
            if (sFComplexQuestDefinitionNew2 == null) {
                assert (false) : "Definition For Quest :" + sFComplexQuestDefinitionNew.ID + " Is NULL.Quest Index File Is Not Commited";
                continue;
            }
            hir hir2 = this.a(sFGUID, eew2, sFComplexQuestDefinitionNew2.getQuestDefinitionGuid(), bl2);
            if (hir2.fGI != null) {
                lns lns2 = new lns(sFComplexQuestDefinitionNew2.ShortDescription);
                int n3 = hsj.bvJ().getType(sFComplexQuestDefinitionNew2.FactionAvatar);
                ffu2.setGUID(sFComplexQuestDefinitionNew2.getQuestDefinitionGuid());
                ffu2.h(lns2);
                ffu2.ta(n3);
                if (((Integer)hir2.fGJ).intValue() == SFQuestAcceptVerifyResults.QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal()) {
                    ffu2.iQ(String.valueOf((Long)hir2.fGK));
                }
                ArrayList arrayList = kvs.cgy();
                int[] nArray = sFComplexQuestDefinitionNew2.SubQuestIDs;
                boolean bl3 = false;
                for (int n4 : nArray) {
                    Comparable comparable = hsj.bwE().qm(n4);
                    if (comparable == null) {
                        assert (false) : "QuestIndex File Out Of Sync Quest :" + sFComplexQuestDefinitionNew2.Name + " SubID :" + n4;
                        continue;
                    }
                    SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = comparable.Rewards;
                    if (sFQuestDefinition$SFRewardsArray == null && !comparable.isChainQuest()) {
                        assert (false) : "Its not a step quest.Specify rewards for it";
                        continue;
                    }
                    if (sFQuestDefinition$SFRewardsArray == null) continue;
                    for (SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards : sFQuestDefinition$SFRewardsArray) {
                        int n5 = hsj.bvJ().getType(sFQuestDefinition$SFRewards.ResourceName);
                        boolean bl4 = hsj.bvJ().isDescendant(n5, lft.laD);
                        if (bl4) continue;
                        if ((double)sFQuestDefinition$SFRewards.Probability == 1.0) {
                            arrayList.add(new gms(n5, sFQuestDefinition$SFRewards.Amount));
                            continue;
                        }
                        bl3 = true;
                    }
                }
                if (bl3) {
                    arrayList.add(new gms(lft.laE, 1));
                }
                int n6 = 0;
                int[] nArray2 = new int[arrayList.size()];
                int[] nArray3 = new int[arrayList.size()];
                for (Comparable comparable : arrayList) {
                    nArray2[n6] = (Integer)((gms)comparable).fGI;
                    nArray3[n6] = (Integer)((gms)comparable).fGJ;
                    ++n6;
                }
                ffu2.y(nArray2);
                ffu2.z(nArray3);
                lns2 = new lns(this.dHx.cew().a(sFComplexQuestDefinitionNew, eew2));
                ffu2.i(lns2);
                lns2 = new lns(sFComplexQuestDefinitionNew2.Name);
                ffu2.g(lns2);
                ffu2.sZ(n2);
                ++n2;
                ffu2.setType(1);
                map2.put(sFComplexQuestDefinitionNew2.ID, new gms(ffu2, SFQuestAcceptVerifyResults.SUCCESSFULL.ordinal()));
                continue;
            }
            map2.put(sFComplexQuestDefinitionNew2.ID, new gms(null, hir2.fGJ));
        }
        return map2;
    }

    private boolean a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n2) {
        String string = igs.Cq(n2);
        String[] stringArray = sFComplexQuestDefinitionNew.RaceRequirement;
        if (stringArray.length == 0) {
            return true;
        }
        for (String string2 : stringArray) {
            if (!string2.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private boolean a(int n2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        return (float)n2 >= sFComplexQuestDefinitionNew.MinGloryRequirement;
    }

    private boolean b(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n2) {
        float f2 = sFComplexQuestDefinitionNew.MinAlignmentRequirement;
        float f3 = sFComplexQuestDefinitionNew.MaxAlignmentRequirement;
        if (f2 == 0.0f && f3 == 0.0f) {
            return true;
        }
        return (float)n2 >= f2 && (float)n2 <= f3;
    }

    private boolean a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, jol[] jolArray) {
        if (jolArray == null || jolArray.length == 0) {
            return true;
        }
        dux dux2 = hsj.bvK();
        Map map2 = kvs.cgz();
        Object[] objectArray = jolArray;
        int n2 = objectArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            jol jol2 = objectArray[i2];
            int n3 = jol2.SkillType;
            float f2 = jol2.SkillLevel;
            String string = dux2.getName(n3);
            map2.put(string, new Float(f2));
        }
        for (Object object : objectArray = sFComplexQuestDefinitionNew.SkillRequirement) {
            String string = ((SFComplexQuestDefinitionNew$SFSkillRequirement)object).SkillName;
            float f3 = ((SFComplexQuestDefinitionNew$SFSkillRequirement)object).MinLevel;
            if (!map2.containsKey(string)) {
                return false;
            }
            float f4 = ((Float)map2.get(string)).floatValue();
            if (!(f4 > f3)) continue;
            return false;
        }
        return true;
    }

    public void a(SFGUID sFGUID, ipz ipz2) {
        this.dHt.put(sFGUID, ipz2);
    }

    public Map afK() {
        return this.dHt;
    }

    public void a(SFGUID sFGUID, ho ho2) {
        this.dHu.put(sFGUID, ho2);
    }

    public MultiMap afL() {
        return this.dHu;
    }

    public void g(Map map2) {
        this.dHs = map2;
    }

    public Map afM() {
        return this.dHv;
    }

    public Map afN() {
        return this.dHw;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public ckg(kqj kqj2) {
        this.dHx = kqj2;
    }
}

