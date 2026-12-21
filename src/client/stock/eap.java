// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.task.SFComplexTaskDefinition;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.gamelogic.framework.task.SFTaskStage;
import spenefett.gamelogic.framework.task.SFTaskStage$SFResourceAndQuantity;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class eap
extends eam {
    private final ana aawf = new ana();
    private final aiq aawg;
    private final eao aawh = new eao(this);
    private final ccc aawi = new ccc();
    private final eas aawj = new eas();
    private final eat aawk;
    private final ara aawl;
    private boolean nwy = false;
    private double fqg = 0.0;
    private Map aavu = ner.rzk();
    private Map aavv = ner.rzk();
    private Set ccoh = ner.rzl();
    private Set cctn = ner.rzl();
    private long ccwp = 0L;
    private long ccwq = 0L;
    private static final Comparator ccwr = new eaq();

    public eap(aiq aiq2) {
        super(true);
        this.aawg = aiq2;
        this.aawl = this.aawg.ayp();
        this.aawk = new eat(this.aawj, this.aawg);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 28164: {
                this.aaa((hap)sFMessageBase);
                break;
            }
            case 28166: {
                this.aaa((hau)sFMessageBase);
                break;
            }
            case 28167: {
                this.aaf(((hao)sFMessageBase).nra);
                if (this.xrg()) break;
                this.aag(((hao)sFMessageBase).nra);
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aag(ddr[] ddrArray) {
        if (ddrArray == null) {
            return;
        }
        SFGUID sFGUID = this.aawg.auz();
        if (sFGUID == null || sFGUID == SFGUID.RESERVED_GUID) {
            return;
        }
        SFGUID sFGUID2 = net.acu(net.cday, sFGUID.getNodeID());
        for (ddr ddr2 : ddrArray) {
            if (ddr2 == null || ddr2.gjm <= 0) continue;
            int n = Math.min(ddr2.gjm, 100);
            for (int i = 0; i < n; ++i) {
                qak qak2 = (qak)this.MessageDelegator.aap(34561, this.aawg.getGUID(), sFGUID2);
                qak2.anq = ddr2.ResourceType;
                qak2.esz = sFGUID;
                this.MessageDelegator.abc(qak2);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.aawh.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.aawh);
        this.aawj.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.aawj);
        this.aawk.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.aawk);
    }

    public boolean xrg() {
        return this.aawg.umg();
    }

    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.fqg >= 60.0) {
            this.fqg = sFGameTime.TotalTime;
            if (this.nwy && !this.xrg()) {
                long l;
                long l2 = l = this.MessageDelegator != null ? this.MessageDelegator.kbz().getTimeInMillis() : 0L;
                if (l > 0L) {
                    long l3;
                    long l4 = eak.aab(l, 86400000L);
                    if (l4 != this.ccwp) {
                        this.ccwp = l4;
                        this.aae(86400000L, l4);
                    }
                    if ((l3 = eak.aab(l, 604800000L)) != this.ccwq) {
                        this.ccwq = l3;
                        this.aae(604800000L, l3);
                    }
                }
                ArrayList arrayList = ner.rzj();
                arrayList.addAll(this.aavv.keySet());
                for (SFComplexTaskDefinition sFComplexTaskDefinition : arrayList) {
                    long l5;
                    long l6;
                    long l7;
                    if (this.MessageDelegator == null || this.aawl == null || this.aawl.ajz(sFComplexTaskDefinition.SubTaskID) == null || sFComplexTaskDefinition == null || (l7 = this.MessageDelegator.kbz().getTimeInMillis()) - (l6 = eak.aab(l5 = this.aawl.ajz(sFComplexTaskDefinition.SubTaskID).qtb(), sFComplexTaskDefinition.getAvailabilityTimeWindow())) < sFComplexTaskDefinition.getAvailabilityTimeWindow()) continue;
                    SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(sFComplexTaskDefinition.SubTaskID);
                    this.aawl.aac(sFComplexTaskDefinition.SubTaskID, sFComplexTaskDefinition.AvailabilityTimeWindow);
                    this.aab(sFSimpleTaskDefinition);
                }
            }
        }
    }

    public void kik() {
    }

    public void bfn(SFGUID sFGUID) {
    }

    public void aab(int n, SFVector3 sFVector3, SFGUID sFGUID) {
    }

    public void erd(int n) {
        String string = SFGamelogicInfo.sby().dww(n);
        this.aawl.aep(string);
    }

    public void aaa(int n, SFVector3 sFVector3, int n2, int n3) {
        if (this.xrg()) {
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        Map map2 = this.aawh.kij();
        Iterator iterator = map2.values().iterator();
        while (iterator.hasNext()) {
            ccj ccj2;
            cck cck2 = (cck)iterator.next();
            if (cck2.fkq() != SFTaskDefinition$TaskTypes.KILL_TASK.ordinal() || !(ccj2 = (ccj)cck2).bae(n) || ccj2.fkv() && !sFListItemTree.adz(n2, ccj2.getSkillResourceType())) continue;
            SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(ccj2.fla());
            if (!qzy.amc(n3, sFSimpleTaskDefinition.PartyKillSharers)) continue;
            int n4 = SFGamelogicInfo.sby().arm(sFSimpleTaskDefinition.Stages[ccj2.flb()].TargetedResources[0].ResourceName);
            if (!SFGamelogicInfo.sby().adz(n, n4)) continue;
            int n5 = sFSimpleTaskDefinition.getResourceTypeRequiredQuantity(n, ccj2.flb());
            int n6 = ccj2.baf(n);
            if (n6 < n5) {
                ccj2.bad(n);
                n6 = ccj2.baf(n);
            }
            int n7 = sFSimpleTaskDefinition.getFinalStage();
            int n8 = ccj2.flb();
            boolean bl = false;
            if (n6 >= n5) {
                this.aawk.aaa(ccj2, sFSimpleTaskDefinition, ccj2.flb(), this.aawg.aek());
                if (n8 < n7) {
                    n8 = ccj2.bbi(n8 + 1);
                    ccj2.fkw();
                    ccj2.aaa(sFSimpleTaskDefinition.Stages[n8].TargetedResources, 0);
                    this.aawj.aaa(sFSimpleTaskDefinition, ccj2.flb(), this.aawg.aek());
                } else {
                    bl = true;
                }
            }
            this.aaa(sFSimpleTaskDefinition, cck2, bl);
            if (bl) {
                this.aawj.aac(sFSimpleTaskDefinition, this.aawg.aek());
                for (SFComplexTaskDefinition sFComplexTaskDefinition : this.aavv.keySet()) {
                    if (sFComplexTaskDefinition.SubTaskID != ccj2.fla()) continue;
                    ccj2.fkw();
                    this.aawl.aac(sFComplexTaskDefinition.SubTaskID, sFComplexTaskDefinition.AvailabilityTimeWindow);
                }
                this.kin();
                this.aavu.remove(sFSimpleTaskDefinition);
                this.aavu.put(sFSimpleTaskDefinition, new nhz(cck2, bl));
                iterator.remove();
            }
            this.aawl.aaa(ccj2.fla(), n8, bl, ccj2.fhs(), false, 0L);
        }
        this.afr(n, SFTaskDefinition$TaskTypes.KILL_TASK.ordinal());
    }

    public void aab(int n, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, int n2, int n3) {
    }

    public void aaa(int n, int n2, SFVector3 sFVector3) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        SFListItemTree sFListItemTree2 = SFGamelogicInfo.sbz();
        String string = sFListItemTree.dww(n2);
        String string2 = sFListItemTree2.dww(n);
        this.aawl.aaj(string2, string);
        if (this.xrg()) {
            return;
        }
        Map map2 = this.aawh.kij();
        Iterator iterator = map2.values().iterator();
        while (iterator.hasNext()) {
            ccl ccl2;
            cck cck2 = (cck)iterator.next();
            if (cck2.fkq() != SFTaskDefinition$TaskTypes.USE_SKILL_ON_OBJECT_TASK.ordinal() || !(ccl2 = (ccl)cck2).bbj(n2) || !sFListItemTree2.adz(n, ccl2.getSkillResourceType())) continue;
            SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(ccl2.fla());
            int n3 = SFGamelogicInfo.sby().arm(sFSimpleTaskDefinition.Stages[ccl2.flb()].TargetedResources[0].ResourceName);
            if (!SFGamelogicInfo.sby().adz(n2, n3)) continue;
            int n4 = sFSimpleTaskDefinition.getResourceTypeRequiredQuantity(n2, ccl2.flb());
            int n5 = ccl2.als(string);
            if (n5 < n4) {
                ccl2.bad(n2);
                n5 = ccl2.als(string);
            }
            int n6 = sFSimpleTaskDefinition.getFinalStage();
            int n7 = ccl2.flb();
            boolean bl = false;
            if (n5 >= n4) {
                this.aawk.aaa(ccl2, sFSimpleTaskDefinition, ccl2.flb(), this.aawg.aek());
                if (n7 < n6) {
                    n7 = ccl2.bbi(n7 + 1);
                    ccl2.fkw();
                    ccl2.aaa(sFSimpleTaskDefinition.Stages[n7].TargetedResources, 0);
                    this.aawj.aaa(sFSimpleTaskDefinition, ccl2.flb(), this.aawg.aek());
                } else {
                    bl = true;
                    this.aawj.aac(sFSimpleTaskDefinition, this.aawg.aek());
                }
            }
            if (bl) {
                for (SFComplexTaskDefinition sFComplexTaskDefinition : this.aavv.keySet()) {
                    if (sFComplexTaskDefinition.SubTaskID != ccl2.fla()) continue;
                    ccl2.fkw();
                    this.aawl.aac(sFComplexTaskDefinition.SubTaskID, sFComplexTaskDefinition.AvailabilityTimeWindow);
                }
                this.kin();
                this.aavu.remove(sFSimpleTaskDefinition);
                this.aavu.put(sFSimpleTaskDefinition, new nhz(cck2, bl));
                iterator.remove();
            }
            this.aawl.aaa(ccl2.fla(), n7, bl, ccl2.fhs(), false, 0L);
            this.aaa(sFSimpleTaskDefinition, cck2, bl);
        }
        this.afr(n2, SFTaskDefinition$TaskTypes.USE_SKILL_ON_OBJECT_TASK.ordinal());
    }

    public void aaf(ddr[] ddrArray) {
        boolean bl = this.xrg();
        for (ddr ddr2 : ddrArray) {
            int n = ddr2.ResourceType;
            int n2 = ddr2.gjm;
            String string = SFGamelogicInfo.sby().dww(n);
            this.aawl.aaf(string, n2);
            if (bl) continue;
            Map map2 = this.aawh.kij();
            Iterator iterator = map2.values().iterator();
            while (iterator.hasNext()) {
                cci cci2;
                cck cck2 = (cck)iterator.next();
                if (cck2.fkq() != SFTaskDefinition$TaskTypes.GATHER_TASK.ordinal() || !(cci2 = (cci)cck2).bbg(n)) continue;
                SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(cci2.fla());
                int n3 = SFGamelogicInfo.sby().arm(sFSimpleTaskDefinition.Stages[cci2.flb()].TargetedResources[0].ResourceName);
                if (!SFGamelogicInfo.sby().adz(n, n3)) continue;
                int n4 = sFSimpleTaskDefinition.getResourceTypeRequiredQuantity(n, cci2.flb());
                int n5 = cci2.baf(n);
                if (n5 < n4) {
                    cci2.acu(n, n2);
                    n5 = cci2.baf(n);
                }
                int n6 = sFSimpleTaskDefinition.getFinalStage();
                int n7 = cci2.flb();
                boolean bl2 = false;
                if (n5 >= n4) {
                    this.aawk.aaa(cci2, sFSimpleTaskDefinition, cci2.flb(), this.aawg.aek());
                    if (n7 < n6) {
                        n7 = cci2.bbi(n7 + 1);
                        cci2.fkw();
                        cci2.aaa(sFSimpleTaskDefinition.Stages[n7].TargetedResources, 0);
                        this.aawj.aaa(sFSimpleTaskDefinition, cci2.flb(), this.aawg.aek());
                    } else {
                        bl2 = true;
                        this.aawj.aac(sFSimpleTaskDefinition, this.aawg.aek());
                    }
                }
                if (bl2) {
                    for (SFComplexTaskDefinition sFComplexTaskDefinition : this.aavv.keySet()) {
                        if (sFComplexTaskDefinition.SubTaskID != cci2.fla()) continue;
                        cci2.fkw();
                        this.aawl.aac(sFComplexTaskDefinition.SubTaskID, sFComplexTaskDefinition.AvailabilityTimeWindow);
                    }
                    this.kin();
                    this.aavu.remove(sFSimpleTaskDefinition);
                    this.aavu.put(sFSimpleTaskDefinition, new nhz(cck2, bl2));
                    iterator.remove();
                }
                this.aawl.aaa(cci2.fla(), n7, bl2, cci2.fhs(), false, 0L);
                this.aaa(sFSimpleTaskDefinition, cck2, bl2);
            }
            this.afr(n, SFTaskDefinition$TaskTypes.GATHER_TASK.ordinal());
        }
    }

    public void aaa(int n, int n2, int n3, SFVector3 sFVector3) {
    }

    private boolean aaa(SFComplexTaskDefinition sFComplexTaskDefinition) {
        if (sFComplexTaskDefinition == null) {
            return false;
        }
        long l = sFComplexTaskDefinition.getAvailabilityTimeWindow();
        if (!qbc.acq(l) && !qbc.acv(l)) {
            return false;
        }
        SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(sFComplexTaskDefinition.SubTaskID);
        if (sFSimpleTaskDefinition == null) {
            return false;
        }
        for (int i = 0; i < sFSimpleTaskDefinition.Stages.length; ++i) {
            SFTaskStage sFTaskStage = sFSimpleTaskDefinition.Stages[i];
            if (sFTaskStage == null || sFTaskStage.TitleRewards == null || sFTaskStage.TitleRewards.length <= 0) continue;
            return false;
        }
        return true;
    }

    private int aac(SFSimpleTaskDefinition sFSimpleTaskDefinition) {
        int[] nArray = new int[]{};
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree != null && sFSimpleTaskDefinition.Stages.length > 0 && sFSimpleTaskDefinition.Stages[0] != null && sFSimpleTaskDefinition.Stages[0].TargetedResources != null) {
            SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray = sFSimpleTaskDefinition.Stages[0].TargetedResources;
            nArray = new int[sFTaskStage$SFResourceAndQuantityArray.length];
            for (int i = 0; i < sFTaskStage$SFResourceAndQuantityArray.length; ++i) {
                nArray[i] = sFTaskStage$SFResourceAndQuantityArray[i] != null ? sFListItemTree.arm(sFTaskStage$SFResourceAndQuantityArray[i].ResourceName) : -1;
            }
        }
        return qbc.aai(sFSimpleTaskDefinition.ID, nArray);
    }

    private long aag(long l, int n) {
        long l2 = this.aawg.getGUID() != null ? (long)this.aawg.getGUID().toString().hashCode() : 0L;
        return l2 * 31L + (long)n * 131L + l;
    }

    private SFComplexTaskDefinition aaa(List list, long l, long l2, int n) {
        Collections.sort(list, ccwr);
        return (SFComplexTaskDefinition)list.get(rsf.aaa(this.aag(l, n), Math.floorDiv(l2, l), list.size()));
    }

    private Set aad(long l, long l2) {
        Object object;
        ArrayList arrayList = ner.dwb(5);
        for (int i = 0; i < 5; ++i) {
            arrayList.add(ner.rzj());
        }
        ArrayList arrayList2 = ner.rzj();
        boolean bl = qbc.acv(l);
        for (SFComplexTaskDefinition sFComplexTaskDefinition : SFGamelogicInfo.sed().kie()) {
            if (!this.aaa(sFComplexTaskDefinition) || sFComplexTaskDefinition.getAvailabilityTimeWindow() != l) continue;
            object = SFGamelogicInfo.sed().cgy(sFComplexTaskDefinition.SubTaskID);
            if (((SFSimpleTaskDefinition)object).Type == SFTaskDefinition$TaskTypes.GATHER_TASK) {
                arrayList2.add(sFComplexTaskDefinition);
                continue;
            }
            int n = this.aac((SFSimpleTaskDefinition)object);
            if (n < 0 || n >= 5) continue;
            ((List)arrayList.get(n)).add(sFComplexTaskDefinition);
        }
        Set set2 = ner.rzl();
        if (!arrayList2.isEmpty()) {
            set2.add(this.aaa((List)arrayList2, (long)l, (long)l2, (int)5).SubTaskID);
        }
        if (bl) {
            for (int i = 4; i >= 0; --i) {
                object = (List)arrayList.get(i);
                if (object.isEmpty()) continue;
                set2.add(this.aaa((List)object, (long)l, (long)l2, (int)i).SubTaskID);
                break;
            }
            return set2;
        }
        for (int i = 0; i <= 2; ++i) {
            object = (List)arrayList.get(i);
            if (object.isEmpty()) continue;
            set2.add(this.aaa((List)object, (long)l, (long)l2, (int)i).SubTaskID);
        }
        return set2;
    }

    private boolean aab(SFComplexTaskDefinition sFComplexTaskDefinition) {
        if (qbc.acq(sFComplexTaskDefinition.getAvailabilityTimeWindow())) {
            return this.ccoh.contains(sFComplexTaskDefinition.SubTaskID);
        }
        return this.cctn.contains(sFComplexTaskDefinition.SubTaskID);
    }

    private void aae(long l, long l2) {
        SFTaskDefinition sFTaskDefinition;
        Set set2 = this.aad(l, l2);
        if (qbc.acq(l)) {
            this.ccoh = set2;
        } else {
            this.cctn = set2;
        }
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(this.aavv.keySet());
        for (Comparable comparable : arrayList) {
            if (!this.aaa((SFComplexTaskDefinition)comparable) || ((SFComplexTaskDefinition)comparable).getAvailabilityTimeWindow() != l || set2.contains(((SFComplexTaskDefinition)comparable).SubTaskID)) continue;
            sFTaskDefinition = SFGamelogicInfo.sed().cgy(((SFComplexTaskDefinition)comparable).SubTaskID);
            this.aavv.remove(comparable);
            if (sFTaskDefinition == null) continue;
            this.aavu.remove(sFTaskDefinition);
            this.aawh.kij().remove(sFTaskDefinition.getTaskDefinitionGUID());
        }
        for (Comparable comparable : set2) {
            long l3;
            sFTaskDefinition = SFGamelogicInfo.sed().cha((Integer)comparable);
            SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy((Integer)comparable);
            if (sFTaskDefinition == null || sFSimpleTaskDefinition == null || this.aawh.kij().containsKey(sFSimpleTaskDefinition.getTaskDefinitionGUID())) continue;
            mcx mcx2 = this.aawl.ajz((Integer)comparable);
            if (mcx2 != null && (l3 = eak.aab(mcx2.qtb(), l)) != l2) {
                this.aawl.aac((Integer)comparable, l);
                this.aawl.aab((Integer)comparable, l);
            }
            this.aaa((SFComplexTaskDefinition)sFTaskDefinition, false);
            this.aaa(sFSimpleTaskDefinition, true, l);
        }
    }

    public void kil() {
        Object object;
        if (rep.wmp()) {
            return;
        }
        Map map2 = this.aawl.bwg();
        Set set2 = this.aawl.bwi();
        long l = this.MessageDelegator.kbz().getTimeInMillis();
        this.ccwp = eak.aab(l, 86400000L);
        this.ccwq = eak.aab(l, 604800000L);
        this.ccoh = this.aad(86400000L, this.ccwp);
        this.cctn = this.aad(604800000L, this.ccwq);
        for (Map.Entry iterator : map2.entrySet()) {
            SFComplexTaskDefinition sFComplexTaskDefinition;
            int sFComplexTaskDefinition2 = (Integer)iterator.getKey();
            object = (mcx)iterator.getValue();
            int n = ((mcx)object).flb();
            SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(sFComplexTaskDefinition2);
            if (sFSimpleTaskDefinition == null) {
                nhv.aav(5, "SFTaskManagerServer", "reactivateTaskSystem() taskDefinition is null!!");
                continue;
            }
            if (set2.contains(sFComplexTaskDefinition2) && !sFSimpleTaskDefinition.Repeatable || (sFComplexTaskDefinition = SFGamelogicInfo.sed().cha(sFComplexTaskDefinition2)) != null && this.aaa(sFComplexTaskDefinition) && !this.aab(sFComplexTaskDefinition)) continue;
            Arrays.sort(sFSimpleTaskDefinition.Stages, new ear(this));
            if (n < 0 || n >= sFSimpleTaskDefinition.Stages.length) continue;
            int n2 = this.aaa(sFSimpleTaskDefinition, n, ((mcx)object).fhs());
            cck cck2 = this.aawi.aaa(sFSimpleTaskDefinition, n, n2);
            this.aavu.put(sFSimpleTaskDefinition, new nhz(cck2, false));
            this.aawh.aaa(cck2);
            this.aaa(sFSimpleTaskDefinition, cck2, false);
        }
        Map map3 = SFGamelogicInfo.sed().kig();
        for (SFSimpleTaskDefinition sFSimpleTaskDefinition : map3.values()) {
            if (this.aawh.acq(sFSimpleTaskDefinition.getTaskDefinitionGUID(), sFSimpleTaskDefinition.Type.ordinal()) || this.aawl.bwi().contains(sFSimpleTaskDefinition.ID) || (object = SFGamelogicInfo.sed().cha(sFSimpleTaskDefinition.ID)) != null && this.aaa((SFComplexTaskDefinition)object) && !this.aab((SFComplexTaskDefinition)object)) continue;
            this.aaa(sFSimpleTaskDefinition, false, 0L);
        }
        for (SFComplexTaskDefinition sFComplexTaskDefinition : SFGamelogicInfo.sed().kie()) {
            cck cck3;
            if (sFComplexTaskDefinition == null || this.aaa(sFComplexTaskDefinition) && !this.aab(sFComplexTaskDefinition)) continue;
            int n = sFComplexTaskDefinition.SubTaskID;
            this.aaa(sFComplexTaskDefinition, false);
            mcx mcx2 = this.aawl.ajz(n);
            if (mcx2 == null) continue;
            long l2 = mcx2.qtb();
            mcx2.aby(l2);
            long l3 = sFComplexTaskDefinition.getAvailabilityTimeWindow();
            long l4 = eak.aab(l2, l3);
            SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(n);
            long l5 = this.MessageDelegator.kbz().getTimeInMillis();
            this.aaa(sFSimpleTaskDefinition, false, l3);
            if (l5 - l4 >= l3 || l4 == 0L) {
                this.aawl.aac(n, l3);
                this.aawl.aab(n, l3);
                this.aad(sFSimpleTaskDefinition);
                continue;
            }
            if (mcx2.qta() <= mcx2.qtb() || (cck3 = (cck)this.aawh.kij().get(sFSimpleTaskDefinition.getTaskDefinitionGUID())) == null) continue;
            this.aawh.bfm(sFSimpleTaskDefinition.getTaskDefinitionGUID());
            this.aavu.remove(sFSimpleTaskDefinition);
            this.aavu.put(sFSimpleTaskDefinition, new nhz(cck3, true));
        }
        this.ulv();
        this.nwy = true;
        this.kin();
    }

    private void ulv() {
        for (Integer n : this.aawl.bwi()) {
            int n2;
            cck cck2;
            SFTaskStage sFTaskStage;
            int n3;
            int n4 = n;
            SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(n4);
            if (sFSimpleTaskDefinition == null || sFSimpleTaskDefinition.Repeatable || sFSimpleTaskDefinition.Stages.length == 0) continue;
            boolean bl = false;
            for (n3 = 0; n3 < sFSimpleTaskDefinition.Stages.length && !bl; ++n3) {
                sFTaskStage = sFSimpleTaskDefinition.Stages[n3];
                bl = sFTaskStage != null && sFTaskStage.TitleRewards != null && sFTaskStage.TitleRewards.length > 0;
            }
            if (!bl || sFSimpleTaskDefinition.Type != SFTaskDefinition$TaskTypes.KILL_TASK && sFSimpleTaskDefinition.Type != SFTaskDefinition$TaskTypes.GATHER_TASK && sFSimpleTaskDefinition.Type != SFTaskDefinition$TaskTypes.USE_SKILL_ON_OBJECT_TASK || this.aawl.ajz(n4) == null || (cck2 = this.aawi.aaa(sFSimpleTaskDefinition, n3, n2 = (sFTaskStage = sFSimpleTaskDefinition.Stages[n3 = sFSimpleTaskDefinition.getFinalStage()]) != null && sFTaskStage.TargetedResources != null && sFTaskStage.TargetedResources.length > 0 ? sFTaskStage.TargetedResources[0].Amount : 0)) == null) continue;
            this.aaa(sFSimpleTaskDefinition, cck2, true);
        }
    }

    public ara ayp() {
        return this.aawl;
    }

    public ccc kim() {
        return this.aawi;
    }

    public void bko() {
        for (Map.Entry entry : this.aavu.entrySet()) {
            this.aaa((SFSimpleTaskDefinition)entry.getKey(), (cck)((nhz)entry.getValue()).bszv, (boolean)((Boolean)((nhz)entry.getValue()).bszw));
        }
        this.ulv();
    }

    public void aaa(SFSimpleTaskDefinition sFSimpleTaskDefinition, cck cck2, boolean bl) {
        cce cce2;
        Object object;
        SFGUID sFGUID = new SFGUID(this.aawg.axt(), net.bpez.getObjectSpaceGUID(), net.bpez.getObjectGUID());
        SFTaskDefinition$TaskTypes sFTaskDefinition$TaskTypes = sFSimpleTaskDefinition.Type;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        switch (sFTaskDefinition$TaskTypes) {
            case KILL_TASK: {
                SFComplexTaskDefinition sFComplexTaskDefinition;
                eaj[] eajArray;
                assert (cck2 instanceof ccj);
                cck cck3 = (ccj)cck2;
                Map map2 = sFSimpleTaskDefinition.getRewards(cck3.flb());
                object = new int[map2.size()];
                int[] nArray = new int[map2.size()];
                int n = 0;
                for (Map.Entry stringArray222 : map2.entrySet()) {
                    object[n] = (Integer)stringArray222.getKey();
                    nArray[n] = (Integer)stringArray222.getValue();
                    ++n;
                }
                Object object2 = sFSimpleTaskDefinition.getTitleRewards(cck3.flb());
                String[] stringArray = new String[object2.size()];
                if (object2.size() > 0) {
                    n = 0;
                    eajArray = object2.iterator();
                    while (eajArray.hasNext()) {
                        String string;
                        stringArray[n] = string = (String)eajArray.next();
                        ++n;
                    }
                }
                eajArray = sFSimpleTaskDefinition.getRareRewardsAll(cck3.flb());
                long l = 0L;
                if (sFSimpleTaskDefinition.Repeatable && (sFComplexTaskDefinition = SFGamelogicInfo.sed().cha(cck2.fla())) != null) {
                    l = sFComplexTaskDefinition.AvailabilityTimeWindow;
                }
                long l2 = 0L;
                if (bl) {
                    l2 = this.aawl.ajz(cck3.fla()).qta();
                }
                long l3 = this.aawl.ajz(cck3.fla()).qtb();
                cce2 = new cce(cck3.fla(), cck3.flb(), sFSimpleTaskDefinition.getStageCount(), cck3.fky(), sFSimpleTaskDefinition.ShortDescription, sFSimpleTaskDefinition.Stages[cck3.flb()].Description, sFSimpleTaskDefinition.Stages[cck3.flb()].ShortDescription, (int[])object, nArray, stringArray, bl, cck2.flc(), eajArray, l2, l, l3);
                SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray = sFSimpleTaskDefinition.Stages[cck2.flb()].TargetedResources;
                int n2 = sFListItemTree.arm(sFTaskStage$SFResourceAndQuantityArray[0].ResourceName);
                int n3 = ((ccj)cck3).baf(n2);
                int n4 = sFTaskStage$SFResourceAndQuantityArray[0].Amount;
                cce2.aae(n2, n3, n4);
                break;
            }
            case USE_SKILL_ON_OBJECT_TASK: {
                SFComplexTaskDefinition sFComplexTaskDefinition;
                assert (cck2 instanceof ccl);
                cck cck3 = (ccl)cck2;
                Map map2 = sFSimpleTaskDefinition.getRewards(cck3.flb());
                object = new int[map2.size()];
                int[] nArray = new int[map2.size()];
                int n = 0;
                for (Map.Entry entry : map2.entrySet()) {
                    object[n] = (Integer)entry.getKey();
                    nArray[n] = (Integer)entry.getValue();
                    ++n;
                }
                Object object2 = sFSimpleTaskDefinition.getTitleRewards(cck3.flb());
                String[] stringArray = new String[object2.size()];
                n = 0;
                eaj[] eajArray = object2.iterator();
                while (eajArray.hasNext()) {
                    String string;
                    stringArray[n] = string = (String)eajArray.next();
                    ++n;
                }
                eajArray = sFSimpleTaskDefinition.getRareRewardsAll(cck3.flb());
                long l = 0L;
                if (bl) {
                    l = this.aawl.ajz(cck3.fla()).qta();
                }
                long l2 = 0L;
                if (sFSimpleTaskDefinition.Repeatable && (sFComplexTaskDefinition = SFGamelogicInfo.sed().cha(cck2.fla())) != null) {
                    l2 = sFComplexTaskDefinition.AvailabilityTimeWindow;
                }
                long l3 = this.aawl.ajz(cck3.fla()).qtb();
                cce2 = new cce(cck3.fla(), cck3.flb(), sFSimpleTaskDefinition.getStageCount(), cck3.fky(), sFSimpleTaskDefinition.ShortDescription, sFSimpleTaskDefinition.Stages[cck3.flb()].Description, sFSimpleTaskDefinition.Stages[cck3.flb()].ShortDescription, (int[])object, nArray, stringArray, bl, cck2.flc(), eajArray, l, l2, l3);
                SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray = sFSimpleTaskDefinition.Stages[cck2.flb()].TargetedResources;
                int n2 = sFListItemTree.arm(sFTaskStage$SFResourceAndQuantityArray[0].ResourceName);
                int n3 = ((ccl)cck3).als(sFTaskStage$SFResourceAndQuantityArray[0].ResourceName);
                int n4 = sFTaskStage$SFResourceAndQuantityArray[0].Amount;
                cce2.aae(n2, n3, n4);
                break;
            }
            case GATHER_TASK: {
                SFTaskStage$SFResourceAndQuantity[] sFTaskStage$SFResourceAndQuantityArray;
                assert (cck2 instanceof cci);
                cck cck3 = (cci)cck2;
                Map map2 = sFSimpleTaskDefinition.getRewards(cck3.flb());
                object = new int[map2.size()];
                int[] nArray = new int[map2.size()];
                int n = 0;
                for (Map.Entry entry : map2.entrySet()) {
                    object[n] = (Integer)entry.getKey();
                    nArray[n] = (Integer)entry.getValue();
                    ++n;
                }
                Object object2 = sFSimpleTaskDefinition.getTitleRewards(cck3.flb());
                String[] stringArray = new String[object2.size()];
                n = 0;
                eaj[] eajArray = object2.iterator();
                while (eajArray.hasNext()) {
                    String string;
                    stringArray[n] = string = (String)eajArray.next();
                    ++n;
                }
                eajArray = sFSimpleTaskDefinition.getRareRewardsAll(cck3.flb());
                long l = 0L;
                if (bl) {
                    l = this.aawl.ajz(cck3.fla()).qta();
                }
                long l2 = this.aawl.ajz(cck3.fla()).qtb();
                long l3 = 0L;
                if (sFSimpleTaskDefinition.Repeatable && (sFTaskStage$SFResourceAndQuantityArray = SFGamelogicInfo.sed().cha(cck2.fla())) != null) {
                    l3 = sFTaskStage$SFResourceAndQuantityArray.AvailabilityTimeWindow;
                }
                cce2 = new cce(cck3.fla(), cck3.flb(), sFSimpleTaskDefinition.getStageCount(), cck3.fky(), sFSimpleTaskDefinition.ShortDescription, sFSimpleTaskDefinition.Stages[cck3.flb()].Description, sFSimpleTaskDefinition.Stages[cck3.flb()].ShortDescription, (int[])object, nArray, stringArray, bl, cck2.flc(), eajArray, l, l3, l2);
                sFTaskStage$SFResourceAndQuantityArray = sFSimpleTaskDefinition.Stages[cck2.flb()].TargetedResources;
                int n2 = sFListItemTree.arm(sFTaskStage$SFResourceAndQuantityArray[0].ResourceName);
                int n3 = ((cci)cck3).baf(n2);
                int n4 = sFTaskStage$SFResourceAndQuantityArray[0].Amount;
                cce2.aae(n2, n3, n4);
                break;
            }
            default: {
                cce2 = new cce();
            }
        }
        boolean bl2 = false;
        for (int i = 0; i < sFSimpleTaskDefinition.Stages.length && !bl2; ++i) {
            object = sFSimpleTaskDefinition.Stages[i];
            bl2 = object != null && object.TitleRewards != null && object.TitleRewards.length > 0;
        }
        if (bl2) {
            cce2.ofu = new int[]{1};
        }
        hat hat2 = (hat)this.MessageDelegator.aap(28161, this.GUID, sFGUID);
        hat2.akfj = cce2;
        this.MessageDelegator.abd(hat2);
    }

    public void aaa(SFComplexTaskDefinition sFComplexTaskDefinition, cck cck2, boolean bl) {
        SFGUID sFGUID = new SFGUID(this.aawg.axt(), net.bpez.getObjectSpaceGUID(), net.bpez.getObjectGUID());
        SFTaskDefinition$TaskTypes sFTaskDefinition$TaskTypes = sFComplexTaskDefinition.Type;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        switch (sFTaskDefinition$TaskTypes) {
            case COMPLEX_TASK: {
                assert (cck2 instanceof ccf);
                ccf ccf2 = (ccf)cck2;
                break;
            }
            default: {
                cce cce2 = new cce();
            }
        }
    }

    private void afr(int n, int n2) {
        List list = SFGamelogicInfo.sed().chd(n2);
        for (SFSimpleTaskDefinition sFSimpleTaskDefinition : list) {
            if (sFSimpleTaskDefinition.getResourceTypeRequiredQuantity(n, 0) <= 0 || this.aawh.acq(sFSimpleTaskDefinition.getTaskDefinitionGUID(), sFSimpleTaskDefinition.Type.ordinal()) || this.aawl.bwi().contains(sFSimpleTaskDefinition.ID)) continue;
            boolean bl = true;
            for (int n3 : sFSimpleTaskDefinition.RequiredTasks) {
                if (this.aawl.bwi().contains(n3)) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            this.aaa(sFSimpleTaskDefinition, true, 0L);
        }
    }

    private void kin() {
        Map map2 = this.aawh.kij();
        Set set2 = this.aawl.bwi();
        List list = SFGamelogicInfo.sed().kid();
        for (SFSimpleTaskDefinition sFSimpleTaskDefinition : list) {
            if (sFSimpleTaskDefinition.Active || sFSimpleTaskDefinition.RequiredTasks.length <= 0 || map2.get(sFSimpleTaskDefinition.getTaskDefinitionGUID()) != null || set2.contains(sFSimpleTaskDefinition.ID)) continue;
            boolean bl = true;
            for (int n : sFSimpleTaskDefinition.RequiredTasks) {
                if (set2.contains(n)) continue;
                bl = false;
            }
            if (!bl) continue;
            this.aaa(sFSimpleTaskDefinition, true, 0L);
        }
    }

    private void aaa(SFSimpleTaskDefinition sFSimpleTaskDefinition, boolean bl, long l) {
        int n;
        if (this.aawh.kij().containsKey(sFSimpleTaskDefinition.getTaskDefinitionGUID())) {
            return;
        }
        if (this.aawl.bwi().contains(sFSimpleTaskDefinition.ID) && !sFSimpleTaskDefinition.Repeatable) {
            return;
        }
        SFComplexTaskDefinition sFComplexTaskDefinition = SFGamelogicInfo.sed().cha(sFSimpleTaskDefinition.ID);
        if (sFComplexTaskDefinition != null && this.aaa(sFComplexTaskDefinition) && !this.aab(sFComplexTaskDefinition)) {
            return;
        }
        cck cck2 = this.aawi.aaa(sFSimpleTaskDefinition, 0, 0);
        if (sFSimpleTaskDefinition.Repeatable && this.aawl.ajz(sFSimpleTaskDefinition.ID) != null && this.aawl.ajz(sFSimpleTaskDefinition.ID).fhs() != null && (n = this.aaa(sFSimpleTaskDefinition, 0, this.aawl.ajz(sFSimpleTaskDefinition.ID).fhs())) < sFSimpleTaskDefinition.getResourceTypeRequiredQuantity(sFSimpleTaskDefinition.getTargetResourceType(), 0)) {
            cck2 = this.aawi.aaa(sFSimpleTaskDefinition, 0, n);
        }
        if (cck2 == null) {
            return;
        }
        this.aawh.aaa(cck2);
        this.aawl.aaa(cck2.fla(), l);
        this.aavu.put(sFSimpleTaskDefinition, new nhz(cck2, false));
        this.aaa(sFSimpleTaskDefinition, cck2, false);
        if (bl) {
            this.aawj.aaa(sFSimpleTaskDefinition, this.aawg.aek());
        }
    }

    private void aad(SFSimpleTaskDefinition sFSimpleTaskDefinition) {
        if (sFSimpleTaskDefinition == null) {
            return;
        }
        cck cck2 = this.aawi.aaa(sFSimpleTaskDefinition, 0, 0);
        if (cck2 == null) {
            return;
        }
        this.aaa(sFSimpleTaskDefinition, cck2, false);
        this.aavu.put(sFSimpleTaskDefinition, new nhz(cck2, false));
        this.aawh.aaa(cck2);
    }

    private void aab(SFSimpleTaskDefinition sFSimpleTaskDefinition) {
        cck cck2 = this.aawi.aaa(sFSimpleTaskDefinition, 0, 0);
        this.aaa(sFSimpleTaskDefinition, cck2, false);
        if (!this.aavu.containsKey(sFSimpleTaskDefinition)) {
            this.aavu.remove(sFSimpleTaskDefinition);
        }
        this.aavu.put(sFSimpleTaskDefinition, new nhz(cck2, false));
        this.aawh.aaa(cck2);
        this.aawj.aab(sFSimpleTaskDefinition, this.aawg.aek());
    }

    private void aaa(SFComplexTaskDefinition sFComplexTaskDefinition, boolean bl) {
        if (this.aawh.kij().containsKey(sFComplexTaskDefinition.getTaskDefinitionGUID())) {
            return;
        }
        if (this.aawl.bwi().contains(sFComplexTaskDefinition.ID)) {
            return;
        }
        SFSimpleTaskDefinition sFSimpleTaskDefinition = SFGamelogicInfo.sed().cgy(sFComplexTaskDefinition.SubTaskID);
        cck cck2 = this.aawi.aaa(sFSimpleTaskDefinition, 0, 0);
        if (cck2 == null) {
            return;
        }
        this.aavv.put(sFComplexTaskDefinition, new nhz(cck2, false));
    }

    private void aaa(hap hap2) {
        int[] nArray;
        this.aawg.uld();
        List list = this.aawf.ahg(this.aawg.getGUID());
        if (list == null) {
            nArray = null;
        } else {
            nArray = new int[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                nArray[i] = (Integer)list.get(i);
            }
        }
        haq haq2 = (haq)this.getMessageDelegator().aap(28165, this.getGUID(), hap2.aej());
        haq2.akfh = nArray;
        this.getMessageDelegator().abd(haq2);
    }

    private void aaa(hau hau2) {
        if (hau2.akfh == null) {
            return;
        }
        this.aawf.aaa(hau2.akfh, this.aawg.getGUID());
    }

    private int aaa(SFSimpleTaskDefinition sFSimpleTaskDefinition, int n, Map map2) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (map2 == null) {
            return 0;
        }
        int n2 = 0;
        for (SFTaskStage$SFResourceAndQuantity sFTaskStage$SFResourceAndQuantity : sFSimpleTaskDefinition.Stages[n].TargetedResources) {
            int n3 = sFListItemTree.arm(sFTaskStage$SFResourceAndQuantity.ResourceName);
            for (Map.Entry entry : map2.entrySet()) {
                int n4 = sFListItemTree.arm((String)entry.getKey());
                if (!sFListItemTree.adz(n4, n3)) continue;
                n2 += ((Integer)entry.getValue()).intValue();
            }
        }
        return n2;
    }
}

