// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskStage;
import spenefett.gamelogic.framework.task.SFTaskStage$SFTitleRewards;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class eat
extends cgf {
    private final aiq aawp;
    private final Map aawq = ner.rzk();
    private final eas aawr;
    private int nzn = 0;

    public eat(eas eas2, aiq aiq2) {
        this.aawr = eas2;
        this.aawp = aiq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 27396: {
                this.aab((gjy)sFMessageBase);
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aab(gjy gjy2) {
        if (gjy2.agn == 18 && this.aawp != null) {
            this.aawp.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TRIAL_ACCOUNT_MEDITATION_POINTS_CAPPED);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void aaa(cck cck2, SFSimpleTaskDefinition sFSimpleTaskDefinition, int n, SFGUID sFGUID) {
        void var13_40;
        void var13_38;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        int n2;
        int n4 = cck2.fla();
        SFTaskStage.SFRewards[] sFRewardsArray = sFSimpleTaskDefinition.Stages[n].Rewards;
        if (sFRewardsArray == null || sFRewardsArray.length == 0) {
            return;
        }
        Map map2 = ner.rzk();
        Map map3 = ner.rzk();
        boolean bl = false;
        Map map4 = sFSimpleTaskDefinition.getRewards(n);
        if (sFSimpleTaskDefinition.Stages[n].RareRewards != null) {
            for (Map.Entry object62 : sFSimpleTaskDefinition.getRareRewards(n).entrySet()) {
                int n3 = (Integer)object62.getKey();
                n2 = (Integer)object62.getValue();
                if (map4.containsKey(n3)) {
                    if (this.aawp != null) {
                        this.aawp.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TASK_TAB_TASK_RARE_REWARD);
                    }
                    int n5 = (Integer)map4.get(n3) + n2;
                    map4.put(n3, n5);
                } else {
                    map4.put(n3, n2);
                }
                bl = true;
            }
        }
        for (Map.Entry entry : map4.entrySet()) {
            int n6 = (Integer)entry.getKey();
            n2 = (Integer)entry.getValue();
            ngx ngx2 = SFGamelogicInfo.sby().dxj(n6);
            if (ngx2 == null || !(ngx2 instanceof njb)) continue;
            object5 = (njb)ngx2;
            if (!((njb)object5).fnz() && n2 > 1) {
                map2.put(n6, n2);
            }
            if (n6 != SFResourceConstants.umj) continue;
            map3.put(n6, n2);
        }
        map4.keySet().removeAll(map3.keySet());
        map4.keySet().removeAll(map2.keySet());
        SFTaskStage$SFTitleRewards[] sFTaskStage$SFTitleRewardsArray = ner.rzj();
        for (Map.Entry entry : map4.entrySet()) {
            n2 = (Integer)entry.getKey();
            int n7 = (Integer)entry.getValue();
            object5 = new dea();
            object4 = SFResourceConstants.bsp(n2);
            if (object4 == null) continue;
            ((dea)object5).caq = ((dem)object4).bpj();
            ((dea)object5).gjm = n7;
            ((dea)object5).ResourceType = n2;
            dds.aaa((dea)object5, (List)sFTaskStage$SFTitleRewardsArray);
        }
        ddr[] ddrArray = new ddr[sFTaskStage$SFTitleRewardsArray.size()];
        sFTaskStage$SFTitleRewardsArray.toArray(ddrArray);
        SFSessionObjectPlayer sFSessionObjectPlayer = this.aawp.axi().hgs();
        if (sFSessionObjectPlayer == null) {
            return;
        }
        Object object6 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        ((fnr)object6).hig = SFFunctionConstants.nin;
        ((fnr)object6).SourceObjectGUID = this.aawp.aek();
        ((fnr)object6).TargetObjectGUID = sFSessionObjectPlayer.bet().getGUID();
        ((fnr)object6).nra = ddrArray;
        ((fnr)object6).ahuw = true;
        this.MessageDelegator.abd((SFMessageBase)object6);
        this.aawr.aab(this.aawp.aek(), ddrArray);
        if (!map3.isEmpty()) {
            void var13_29;
            sFTaskStage$SFTitleRewardsArray = (SFTaskStage$SFTitleRewards[])new int[map3.size()];
            int[] nArray = new int[map3.size()];
            boolean bl2 = false;
            for (Map.Entry entry : map3.entrySet()) {
                void var13_27;
                sFTaskStage$SFTitleRewardsArray[var13_27] = (SFTaskStage$SFTitleRewards)((Object)((Integer)entry.getKey()));
                nArray[var13_27] = (Integer)entry.getValue();
                ++var13_27;
            }
            boolean bl3 = false;
            while (var13_29 < sFTaskStage$SFTitleRewardsArray.length) {
                if (sFTaskStage$SFTitleRewardsArray[var13_29] == SFResourceConstants.umj) {
                    object6 = (gjx)this.MessageDelegator.aap(27395, this.getGUID(), this.aawp.getGUID());
                    ((gjx)object6).aft = 5;
                    ((gjx)object6).MeditationPoints = nArray[var13_29];
                    this.MessageDelegator.abd((SFMessageBase)object6);
                }
                ++var13_29;
            }
            this.aawr.aaa(this.aawp.aek(), (int[])sFTaskStage$SFTitleRewardsArray, nArray);
        }
        if (!map2.isEmpty()) {
            for (Map.Entry entry : map2.entrySet()) {
                int n8 = (Integer)entry.getKey();
                int n9 = (Integer)entry.getValue();
                for (int i = 0; i < n9; ++i) {
                    object5 = new dea();
                    object4 = SFResourceConstants.bsp(n8);
                    if (object4 == null) continue;
                    ((dea)object5).caq = ((dem)object4).bpj();
                    ((dea)object5).gjm = 1;
                    ((dea)object5).ResourceType = n8;
                    object3 = ner.rzj();
                    dds.aaa((dea)object5, (List)object3);
                    object2 = new ddr[object3.size()];
                    object3.toArray((T[])object2);
                    SFSessionObjectPlayer sFSessionObjectPlayer2 = this.aawp.axi().hgs();
                    if (sFSessionObjectPlayer2 == null) {
                        return;
                    }
                    object = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
                    ((fnr)object).hig = SFFunctionConstants.nin;
                    ((fnr)object).SourceObjectGUID = this.aawp.aek();
                    ((fnr)object).TargetObjectGUID = sFSessionObjectPlayer2.bet().getGUID();
                    ((fnr)object).nra = object2;
                    ((fnr)object).ahuw = true;
                    this.MessageDelegator.abd((SFMessageBase)object);
                }
            }
        }
        sFTaskStage$SFTitleRewardsArray = sFSimpleTaskDefinition.Stages[n].TitleRewards;
        StringBuilder stringBuilder = new StringBuilder();
        for (Map.Entry entry : map4.entrySet()) {
            int n10 = (Integer)entry.getKey();
            int n11 = (Integer)entry.getValue();
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n10).append(":").append(n11);
                continue;
            }
            stringBuilder.append(",").append(n10).append(":").append(n11);
        }
        for (Map.Entry entry : map3.entrySet()) {
            int n12 = (Integer)entry.getKey();
            int n13 = (Integer)entry.getValue();
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n12).append(":").append(n13);
                continue;
            }
            stringBuilder.append(",").append(n12).append(":").append(n13);
        }
        for (Map.Entry entry : map2.entrySet()) {
            int n14 = (Integer)entry.getKey();
            int n15 = (Integer)entry.getValue();
            if (stringBuilder.length() == 0) {
                stringBuilder.append(n14).append(":").append(n15);
                continue;
            }
            stringBuilder.append(",").append(n14).append(":").append(n15);
        }
        if (sFTaskStage$SFTitleRewardsArray != null && sFTaskStage$SFTitleRewardsArray.length > 0) {
            void var15_58;
            SFTaskStage$SFTitleRewards[] sFTaskStage$SFTitleRewardsArray2 = sFTaskStage$SFTitleRewardsArray;
            int n16 = sFTaskStage$SFTitleRewardsArray2.length;
            boolean bl4 = false;
            while (var15_58 < n16) {
                SFTaskStage$SFTitleRewards sFTaskStage$SFTitleRewards = sFTaskStage$SFTitleRewardsArray2[var15_58];
                if (stringBuilder.length() != 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append(sFTaskStage$SFTitleRewards.TitleName).append(":").append("1");
                ++var15_58;
            }
        }
        Object var13_36 = null;
        if (this.aawp.axi() != null && this.aawp.axi().gdz() != null) {
            SFVector3 sFVector3 = this.aawp.axi().gdz().gaw();
        }
        if (var13_38 == null) {
            SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        }
        int n17 = cck2.flb() + 1;
        String string = "INSERT INTO task_completion_log (`AccountID`,`CharacterID`,`Position`,`TaskID`, `TaskStage`, `Rewards`, `Lucky`) Values(" + this.aawp.aei() + "," + this.aawp.aek().getObjectSpaceGUID() + "," + SFStatsDatabaseObject.aoj(var13_40.toString()) + "," + cck2.fla() + "," + n17 + "," + SFStatsDatabaseObject.aoj(stringBuilder.toString()) + "," + (bl ? 1 : 0) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
        if (sFTaskStage$SFTitleRewardsArray == null || sFTaskStage$SFTitleRewardsArray.length == 0) {
            return;
        }
        object4 = sFSimpleTaskDefinition.getTitleRewards(n);
        if (object4.size() > 0) {
            object3 = object4.iterator();
            while (object3.hasNext()) {
                object2 = (String)object3.next();
                int n18 = SFGamelogicInfo.sby().arm("r_title scroll");
                object = SFResourceConstants.bsp(n18);
                if (object == null) {
                    nhv.aav(5, "SFTaskRewarder", "rewardSimpleTask() attribute info is null");
                    continue;
                }
                agi agi2 = (agi)((dem)object).acx(3079);
                if (agi2 == null) {
                    nhv.aav(5, "SFTaskRewarder", "rewardSimpleTask() secondaryString attribute is null");
                    return;
                }
                agi2.ach((String)object2);
                dea dea2 = new dea();
                dea2.caq = ((dem)object).bpj();
                dea2.gjm = 1;
                dea2.ResourceType = n18;
                ArrayList arrayList = ner.rzj();
                dds.aaa(dea2, arrayList);
                ddr[] ddrArray2 = new ddr[arrayList.size()];
                arrayList.toArray(ddrArray2);
                SFSessionObjectPlayer sFSessionObjectPlayer3 = this.aawp.axi().hgs();
                if (sFSessionObjectPlayer3 == null) {
                    return;
                }
                fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
                fnr2.hig = SFFunctionConstants.nin;
                fnr2.SourceObjectGUID = this.aawp.aek();
                fnr2.TargetObjectGUID = sFSessionObjectPlayer3.bet().getGUID();
                fnr2.nra = ddrArray2;
                fnr2.ahuw = true;
                this.MessageDelegator.abd(fnr2);
            }
        }
    }
}

