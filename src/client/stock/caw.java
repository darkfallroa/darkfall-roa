// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$MonsterCategories;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class caw
extends cgf {
    private static final Random nzk = new Random(System.nanoTime());
    private final cav nzl;
    private final Map nzm = ner.rzk();
    private int nzn = 0;

    public caw(cav cav2) {
        this.nzl = cav2;
    }

    public void aab(cae cae2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        gmi gmi2 = (gmi)this.MessageDelegator.aap(10247, this.getGUID(), cae2.fgz());
        gmi2.agh(sFComplexQuestDefinitionNew.GloryPointsReward);
        gmi2.ajq(sFComplexQuestDefinitionNew.RumourLevelReward);
        this.MessageDelegator.abd(gmi2);
    }

    public void aaa(cae cae2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID, boolean bl, int n) {
        int n2;
        if (sFComplexQuestDefinitionNew == null || !sFComplexQuestDefinitionNew.hasStartRewards()) {
            return;
        }
        nlc nlc2 = sFComplexQuestDefinitionNew.getStartRewards();
        Set set2 = bl ? sFComplexQuestDefinitionNew.getStartRewardCargo(n).keySet() : Collections.emptySet();
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (int i = 0; i < ((int[])nlc2.bszv).length; ++i) {
            int n3 = ((int[])nlc2.bszv)[i];
            int n4 = ((int[])nlc2.bszw)[i];
            if (n4 <= 0 || bl && !set2.contains(n3)) continue;
            n2 = 1;
            ngx ngx2 = SFGamelogicInfo.sby().dxj(n3);
            if (ngx2 != null && ngx2 instanceof njb) {
                n2 = ((njb)ngx2).fnz() ? 1 : 0;
            }
            nlc nlc3 = new nlc(n3, n4, Boolean.FALSE);
            if (n2 == 0 && n4 > 1) {
                arrayList2.add(nlc3);
                continue;
            }
            arrayList.add(nlc3);
        }
        if (!arrayList.isEmpty()) {
            int[] nArray = new int[arrayList.size()];
            int[] nArray2 = new int[arrayList.size()];
            boolean[] blArray = new boolean[arrayList.size()];
            for (n2 = 0; n2 < arrayList.size(); ++n2) {
                nArray[n2] = (Integer)((nlc)arrayList.get((int)n2)).bszv;
                nArray2[n2] = (Integer)((nlc)arrayList.get((int)n2)).bszw;
                blArray[n2] = false;
            }
            this.aaa(cae2, nArray, nArray2);
            this.nzl.aaa(sFGUID, nArray, nArray2, blArray);
        }
        for (nlc nlc4 : arrayList2) {
            int n5 = (Integer)nlc4.bszv;
            n2 = (Integer)nlc4.bszw;
            for (int i = 0; i < n2; ++i) {
                this.aaa(cae2, new int[]{n5}, new int[]{1});
            }
            this.nzl.aaa(sFGUID, new int[]{n5}, new int[]{n2}, new boolean[]{false});
        }
    }

    private void aaa(cae cae2, int[] nArray, int[] nArray2) {
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), cae2.fgz());
        fww2.ResourceTypes = nArray;
        fww2.ahtg = nArray2;
        fww2.nhn = this.nzn;
        this.MessageDelegator.abd(fww2);
        this.nzm.put(this.nzn, cae2);
        ++this.nzn;
    }

    public void aaa(cae cae2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n, SFGUID sFGUID) {
        Object object;
        Object object2;
        int n2;
        int n3;
        int n4;
        int n5 = cae2.fgy();
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n5);
        if (sFSimpleQuestDefinitionNew == null) {
            nhv.aav(5, "SFQuestRewarder", "rewardSubQuest() SFSimpleQuestDefinition for number " + n5 + " For SFComplexQuestDefinition " + sFComplexQuestDefinitionNew.Name + " is NULL");
            assert (false);
            return;
        }
        SFQuestDefinition.SFRewards[] sFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        if (sFRewardsArray == null || sFRewardsArray.length == 0) {
            nhv.aav(5, "SFQuestRewarder", "rewardSubQuest() NO Rewards here : " + sFSimpleQuestDefinitionNew.Name);
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        nlc nlc2 = sFSimpleQuestDefinitionNew.getRewards();
        for (int i = 0; i < ((int[])nlc2.bszv).length; ++i) {
            int n6 = ((int[])nlc2.bszv)[i];
            int n7 = ((int[])nlc2.bszw)[i];
            float f = ((float[])nlc2.bszx)[i];
            if (SFGamelogicInfo.sby().adz(n6, SFResourceConstants.uca)) {
                glq glq2 = (glq)this.MessageDelegator.aap(10267, this.getGUID(), cae2.fgz());
                glq2.clt(0);
                glq2.crs(n6);
                this.MessageDelegator.abd(glq2);
                continue;
            }
            if (f != 1.0f) {
                arrayList.add(new nlc(n6, n7, Float.valueOf(f)));
                continue;
            }
            if (cae2.fhg() && SFGamelogicInfo.sby().adz(n6, SFResourceConstants.ukv)) {
                int n8 = sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity();
                n4 = sFSimpleQuestDefinitionNew.getTargetResourceType();
                n3 = n - n8;
                n7 = sFComplexQuestDefinitionNew.HighScoreGoldPerExtraKill > 0 ? (n7 += n3 > 0 ? Math.min(sFComplexQuestDefinitionNew.HighScoreGoldPerExtraKill * n3, 1000) : 0) : (n7 += SFResourceConstants$MonsterCategories.getGoldRewardPieces(n4, n3));
            }
            arrayList2.add(new nlc(n6, n7, Boolean.FALSE));
        }
        float f = nzk.nextFloat();
        float f2 = 0.0f;
        for (nlc nlc3 : arrayList) {
            float f3 = ((Float)nlc3.bszx).floatValue();
            if (!(f < (f2 += f3))) continue;
            arrayList2.add(new nlc((Integer)nlc3.bszv, (Integer)nlc3.bszw, Boolean.TRUE));
            break;
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (nlc nlc4 : arrayList2) {
            n4 = (Integer)nlc4.bszv;
            n3 = (Integer)nlc4.bszw;
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n4).append(":").append(n3);
                continue;
            }
            stringBuilder.append(",").append(n4).append(":").append(n3);
        }
        String string = "INSERT INTO quest_completion_rewards_log (`CharacterID`,`QuestID`, `Rewards`) Values(" + sFGUID.getObjectSpaceGUID() + "," + sFSimpleQuestDefinitionNew.ID + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
        for (n4 = 0; n4 < arrayList2.size(); ++n4) {
            nlc nlc5 = (nlc)arrayList2.get(n4);
            int n9 = (Integer)nlc5.bszv;
            n2 = (Integer)nlc5.bszw;
            object2 = SFGamelogicInfo.sby().dxj(n9);
            if (object2 == null || !(object2 instanceof njb) || ((njb)(object = (njb)object2)).fnz() || n2 <= 1) continue;
            arrayList3.add(nlc5);
        }
        arrayList2.removeAll(arrayList3);
        int[] nArray = new int[arrayList2.size()];
        int[] nArray2 = new int[arrayList2.size()];
        boolean[] blArray = new boolean[arrayList2.size()];
        for (n2 = 0; n2 < arrayList2.size(); ++n2) {
            object2 = (nlc)arrayList2.get(n2);
            nArray[n2] = (Integer)((nlc)object2).bszv;
            nArray2[n2] = (Integer)((nlc)object2).bszw;
            blArray[n2] = (Boolean)((nlc)object2).bszx;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), cae2.fgz());
        fww2.ResourceTypes = nArray;
        fww2.ahtg = nArray2;
        fww2.nhn = this.nzn;
        this.MessageDelegator.abd(fww2);
        this.nzm.put(this.nzn, cae2);
        ++this.nzn;
        this.nzl.aaa(sFGUID, nArray, nArray2, blArray);
        for (int i = 0; i < arrayList3.size(); ++i) {
            object = (nlc)arrayList3.get(i);
            int n10 = (Integer)((nlc)object).bszv;
            int n11 = (Integer)((nlc)object).bszw;
            for (int j = 0; j < n11; ++j) {
                fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), cae2.fgz());
                fww2.ResourceTypes = new int[]{n10};
                fww2.ahtg = new int[]{1};
                fww2.nhn = this.nzn;
                this.MessageDelegator.abd(fww2);
                this.nzm.put(this.nzn, cae2);
                ++this.nzn;
            }
            this.nzl.aaa(sFGUID, new int[]{n10}, new int[]{n11}, new boolean[]{(Boolean)((nlc)object).bszx});
        }
        if (sFSimpleQuestDefinitionNew.MeditationPoints > 0) {
            gjx gjx2 = (gjx)this.MessageDelegator.aap(27395, this.getGUID(), cae2.fgz());
            gjx2.aft = 5;
            gjx2.MeditationPoints = sFSimpleQuestDefinitionNew.MeditationPoints;
            this.MessageDelegator.abd(gjx2);
            this.nzl.abj(sFGUID, sFSimpleQuestDefinitionNew.MeditationPoints);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7956: {
                fwx fwx2 = (fwx)sFMessageBase;
                int n = fwx2.nhn;
                if (!this.nzm.containsKey(n)) {
                    nhv.aav(5, "SFQuestRewarder", "receiveMessage() Could not find the entry in the CreateResourceRequestMap for this message. Can not happen!");
                    assert (false);
                    return;
                }
                if (fwx2.aikq) break;
                this.nzm.remove(n);
                nhv.aav(5, "SFQuestRewarder", "receiveMessage Resource Creation Failed.Probably someone will complain for this prety soon");
                assert (false);
                return;
            }
            default: {
                nhv.aav(5, "SFQuestRewarder", "receiveMessage() Unknown message: " + sFMessageBase.getClass().getName());
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

