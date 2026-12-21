// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$MonsterCategories;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class han
extends esw {
    private static final Random hQr = new Random(System.nanoTime());
    private final jli hQs;
    private final Map hQt = kvs.cgz();
    private int hQu = 0;

    public han(jli jli2) {
        this.hQs = jli2;
    }

    public void a(fkx fkx2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        gga gga2 = (gga)this.MessageDelegator.a(10247, this.getGUID(), fkx2.aQD());
        gga2.dq(sFComplexQuestDefinitionNew.GloryPointsReward);
        gga2.tq(sFComplexQuestDefinitionNew.RumourLevelReward);
        this.MessageDelegator.w(gga2);
    }

    public void a(fkx fkx2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n2, SFGUID sFGUID) {
        Object object;
        Object object2;
        int n3;
        int n4 = fkx2.aQC();
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n4);
        if (sFSimpleQuestDefinitionNew == null) {
            dkh.c(5, "SFQuestRewarder", "rewardSubQuest() SFSimpleQuestDefinition for number " + n4 + " For SFComplexQuestDefinition " + sFComplexQuestDefinitionNew.Name + " is NULL");
            assert (false);
            return;
        }
        SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray = sFSimpleQuestDefinitionNew.Rewards;
        if (sFQuestDefinition$SFRewardsArray == null || sFQuestDefinition$SFRewardsArray.length == 0) {
            dkh.c(5, "SFQuestRewarder", "rewardSubQuest() NO Rewards here : " + sFSimpleQuestDefinitionNew.Name);
            return;
        }
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        hir hir2 = sFSimpleQuestDefinitionNew.getRewards();
        for (int i2 = 0; i2 < ((int[])hir2.fGI).length; ++i2) {
            int n5 = ((int[])hir2.fGI)[i2];
            int n6 = ((int[])hir2.fGJ)[i2];
            float f2 = ((float[])hir2.fGK)[i2];
            if (hsj.bvJ().isDescendant(n5, lft.kXQ)) {
                jvf jvf2 = (jvf)this.MessageDelegator.a(10267, this.getGUID(), fkx2.aQD());
                jvf2.cd(0);
                jvf2.FT(n5);
                this.MessageDelegator.w(jvf2);
                continue;
            }
            if (f2 != 1.0f) {
                arrayList.add(new hir(n5, n6, Float.valueOf(f2)));
                continue;
            }
            if (fkx2.aQK() && hsj.bvJ().isDescendant(n5, lft.las)) {
                int n7 = sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity();
                n3 = sFSimpleQuestDefinitionNew.getTargetResourceType();
                n6 += SFResourceConstants$MonsterCategories.getGoldRewardPieces(n3, n2 - n7);
            }
            arrayList2.add(new hir(n5, n6, Boolean.FALSE));
        }
        float f3 = hQr.nextFloat();
        float f4 = 0.0f;
        for (hir hir3 : arrayList) {
            float f5 = ((Float)hir3.fGK).floatValue();
            if (!(f3 < (f4 += f5))) continue;
            arrayList2.add(new hir(hir3.fGI, hir3.fGJ, Boolean.TRUE));
            break;
        }
        for (int i3 = 0; i3 < arrayList2.size(); ++i3) {
            hir hir4 = (hir)arrayList2.get(i3);
            int n8 = (Integer)hir4.fGI;
            n3 = (Integer)hir4.fGJ;
            object2 = hsj.bvJ().pi(n8);
            if (object2 == null || !(object2 instanceof cex) || ((cex)(object = (cex)object2)).zu() || n3 <= 1) continue;
            arrayList3.add(hir4);
        }
        arrayList2.removeAll(arrayList3);
        int[] nArray = new int[arrayList2.size()];
        int[] nArray2 = new int[arrayList2.size()];
        boolean[] blArray = new boolean[arrayList2.size()];
        for (n3 = 0; n3 < arrayList2.size(); ++n3) {
            object2 = (hir)arrayList2.get(n3);
            nArray[n3] = (Integer)((hir)object2).fGI;
            nArray2[n3] = (Integer)((hir)object2).fGJ;
            blArray[n3] = (Boolean)((hir)object2).fGK;
        }
        ceu ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), fkx2.aQD());
        ceu2.ResourceTypes = nArray;
        ceu2.aMt = nArray2;
        ceu2.bu = this.hQu;
        this.MessageDelegator.w(ceu2);
        this.hQt.put(this.hQu, fkx2);
        ++this.hQu;
        this.hQs.a(sFGUID, nArray, nArray2, blArray);
        for (int i4 = 0; i4 < arrayList3.size(); ++i4) {
            object = (hir)arrayList3.get(i4);
            int n9 = (Integer)((hir)object).fGI;
            int n10 = (Integer)((hir)object).fGJ;
            for (int i5 = 0; i5 < n10; ++i5) {
                ceu2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), fkx2.aQD());
                ceu2.ResourceTypes = new int[]{n9};
                ceu2.aMt = new int[]{1};
                ceu2.bu = this.hQu;
                this.MessageDelegator.w(ceu2);
                this.hQt.put(this.hQu, fkx2);
                ++this.hQu;
            }
            this.hQs.a(sFGUID, new int[]{n9}, new int[]{n10}, new boolean[]{(Boolean)((hir)object).fGK});
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7956: {
                lmd lmd2 = (lmd)sFMessageBase;
                int n2 = lmd2.bu;
                if (!this.hQt.containsKey(n2)) {
                    dkh.c(5, "SFQuestRewarder", "receiveMessage() Could not find the entry in the CreateResourceRequestMap for this message. Can not happen!");
                    assert (false);
                    return;
                }
                if (lmd2.lny) break;
                this.hQt.remove(n2);
                dkh.c(5, "SFQuestRewarder", "receiveMessage Resource Creation Failed.Probably someone will complain for this prety soon");
                assert (false);
                return;
            }
            default: {
                dkh.c(5, "SFQuestRewarder", "receiveMessage() Unknown message: " + sFMessageBase.getClass().getName());
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

