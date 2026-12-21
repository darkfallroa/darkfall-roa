// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementAttribute;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementInfo;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class aqw
extends aqs {
    private final Map fyp = ner.rzk();
    private final List fyq = ner.rzj();
    private final Map fyr = ner.rzk();
    private final Map fys = ner.rzk();
    private final Map fyt = ner.rzk();
    private final arb fyu = new arb();
    private final arc fyv = new arc(this);
    private int fyw = -1;
    private int fyx = 0;
    private List fyy = ner.rzj();
    private int fyz = -1;
    private static final long fza = 86400000L;
    private long fzb = 0L;
    private aqy fzc = null;
    private boolean fzd = false;
    private final nea fze = ner.rzp();
    private final Map fzf = ner.rzk();
    private final Map fzg = ner.rzk();
    private final Map fzh = ner.rzk();
    private final nea fzi = ner.rzp();
    private final nea fzj = ner.rzp();
    private final nea fzk = ner.rzp();
    private final nea fzl = ner.rzp();
    private final Map fzm = ner.rzk();
    private final Map fzn = ner.rzk();
    private boolean fzo = false;

    public void btl() {
        this.fzc = new aqy(this.fxz, this.fyp, this.fyt, this.fyu);
        this.fzc.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.fzc);
        this.fzc.bux();
    }

    public void btm() {
        Map map2 = ner.rzk();
        for (Map.Entry entry : this.fzg.entrySet()) {
            Integer n = (Integer)entry.getValue();
            nhz nhz2 = (nhz)this.fyp.get(n);
            int n2 = (Integer)nhz2.bszw;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
            if (sFComplexQuestDefinitionNew == null) {
                nhv.aav(5, "SFQuestPersistentInfo", "validateQuestItems() Complex Definition for QuestID :" + n);
                assert (false);
                continue;
            }
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
            if (sFSimpleQuestDefinitionNew == null) {
                nhv.aav(5, "SFQuestPersistentInfo", "validateQuestItems() Complex Definition for QuestID :" + n + " And SubIndex :" + n2);
                assert (false);
                continue;
            }
            if (sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.DELIVERY_QUEST) continue;
            SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
            for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
                String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
                int n3 = SFGamelogicInfo.sby().arm(string);
                if (map2.containsKey(n3)) {
                    int n4 = (Integer)map2.get(n3);
                    map2.put(n3, ++n4);
                    continue;
                }
                map2.put(n3, 1);
            }
        }
        if (this.fxz.awu() && this.fxz.aek() != null && this.fxz.axi() != null && this.fxz.axi().hag() != null && this.fxz.axi().hag().fgb() != null && this.fxz.axi().hag().fgb().fmk() != null) {
            cea cea2 = this.fxz.axi().hag().fgb().fmk();
            assert (cea2 != null);
            if (cea2 != null) {
                cea2.aao(map2);
            }
        } else {
            nhv.aav(5, "SFQuestPersistentInfo", "validateQuestItems() PSO Object not ready!!!");
            return;
        }
        this.fzo = true;
    }

    public void btn() {
        if (!this.fzg.isEmpty()) {
            for (SFGUID sFGUID : this.fzg.keySet()) {
                SFGUID sFGUID2 = (SFGUID)this.fzf.get(sFGUID);
                ens ens2 = (ens)this.MessageDelegator.aap(22789, this.fxz.getGUID(), sFGUID2);
                this.MessageDelegator.abd(ens2);
            }
        }
    }

    /*
     * Could not resolve type clashes
     */
    public Map aah(int[] nArray) {
        Map map2 = ner.rzk();
        if (!this.fzd) {
            for (int i = 0; i < nArray.length; ++i) {
                int n = nArray[i];
                nlc nlc2 = new nlc(0, 3, 0L);
                map2.put(n, nlc2);
            }
            return map2;
        }
        for (int i = 0; i < nArray.length; ++i) {
            Object object;
            Object object2;
            Object object32;
            int n = nArray[i];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
            String[] stringArray = null;
            int n2 = 0;
            if (sFComplexQuestDefinitionNew != null) {
                stringArray = sFComplexQuestDefinitionNew.FactionsRequired;
                n2 = sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber;
            }
            int n3 = 0;
            int n4 = -1;
            if (stringArray != null && stringArray.length > 0) {
                n4 = 8;
                for (Object object32 : stringArray) {
                    for (Integer n5 : this.fyq) {
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = SFGamelogicInfo.sec().cgc(n5);
                        if (sFComplexQuestDefinitionNew2 == null || !((String)object32).equalsIgnoreCase((String)(object2 = sFComplexQuestDefinitionNew2.FactionAvatar))) continue;
                        ++n3;
                    }
                }
            } else {
                n3 = this.fyq.size();
                n4 = 7;
            }
            if (n2 > n3) {
                object = new nlc(0, n4, 0L);
                map2.put(n, object);
                continue;
            }
            if (this.fyq.contains(n)) {
                long l;
                long l2;
                long l3;
                Long l4;
                object = SFGamelogicInfo.sec().cgc(n);
                if (((SFComplexQuestDefinitionNew)object).OneTimeOnly) {
                    nlc nlc3 = new nlc(0, 3, 0L);
                    map2.put(n, nlc3);
                    continue;
                }
                if (((SFComplexQuestDefinitionNew)object).isAvailableEveryXTime() && (l4 = (Long)this.fzm.get(((SFComplexQuestDefinitionNew)object).ID)) != null && (l3 = (l2 = ((SFComplexQuestDefinitionNew)object).getAvailabilityTimeWindow()) - (l = this.MessageDelegator.kbz().getTimeInMillis() - l4)) > 0L) {
                    nlc nlc4 = new nlc(0, 11, l3);
                    map2.put(n, nlc4);
                    continue;
                }
            }
            if (this.fzg.containsValue(n)) {
                object = new nlc(0, 4, 0L);
                map2.put(n, object);
                continue;
            }
            if (this.fyr.containsKey(n)) {
                object = new nlc(0, 0, 0L);
                map2.put(n, object);
                continue;
            }
            if (this.fys.containsKey(n)) {
                object = new nlc(0, 1, 0L);
                map2.put(n, object);
                continue;
            }
            if (sFComplexQuestDefinitionNew != null) {
                boolean bl = sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective;
                int[] nArray2 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
                if (nArray2 != null && nArray2.length != 0) {
                    int n6 = 0;
                    object32 = nArray2;
                    int n7 = ((Object)object32).length;
                    for (int j = 0; j < n7; ++j) {
                        Object object4 = object32[j];
                        if (!this.fyq.contains((int)object4)) continue;
                        ++n6;
                    }
                    if (!bl && n6 != nArray2.length) {
                        object32 = new nlc(0, 5, 0L);
                        map2.put(n, object32);
                        continue;
                    }
                    if (bl && n6 == 0 && nArray2.length != 0) {
                        object32 = new nlc(0, 5, 0L);
                        map2.put(n, object32);
                        continue;
                    }
                }
            }
            boolean bl = false;
            if (sFComplexQuestDefinitionNew != null && sFComplexQuestDefinitionNew.TrainingQuest) {
                for (Integer n8 : this.fzg.values()) {
                    object32 = SFGamelogicInfo.sec().cgc(n8);
                    if (object32 == null || !((SFComplexQuestDefinitionNew)object32).TrainingQuest) continue;
                    nlc nlc5 = new nlc(0, 9, 0L);
                    map2.put(n, nlc5);
                    bl = true;
                    break;
                }
                if (bl) continue;
            }
            int n9 = 0;
            if (sFComplexQuestDefinitionNew != null && sFComplexQuestDefinitionNew.TrainingQuest) {
                Iterator iterator = this.fyq.iterator();
                while (iterator.hasNext()) {
                    int n10 = (Integer)iterator.next();
                    SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew3 = SFGamelogicInfo.sec().cgc(n10);
                    if (sFComplexQuestDefinitionNew3 == null || !sFComplexQuestDefinitionNew3.TrainingQuest) continue;
                    String string = sFComplexQuestDefinitionNew3.TileLocation;
                    String string2 = sFComplexQuestDefinitionNew.TileLocation;
                    if (string == null || string2 == null || string.equalsIgnoreCase(string2)) continue;
                    object2 = new nlc(0, 9, 0L);
                    map2.put(n, object2);
                    n9 = 1;
                    break;
                }
                if (n9 != 0) continue;
            }
            if (!this.fyu.bwn() && this.aba(n, -1)) {
                nlc nlc6 = new nlc(0, 6, 0L);
                map2.put(n, nlc6);
                continue;
            }
            nlc nlc7 = new nlc(0, 2, 0L);
            map2.put(n, nlc7);
        }
        return map2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        block0 : switch (n) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                int n2 = gxy2.akci;
                int n3 = gxy2.ahrv;
                switch (n2) {
                    case 10244: {
                        break block0;
                    }
                }
                break;
            }
            case 10272: {
                this.fyv.receiveMessage(sFMessageBase);
                break;
            }
            case 10262: 
            case 11786: 
            case 11791: {
                nhv.aav(5, "SFQuestPersistenceInfo", "quest-journal-debug accept response received. QuestSystemInitialized=" + this.fzd + " Message=" + String.valueOf(sFMessageBase));
                if (!this.fzd) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "quest-journal-debug forwarding accept response to QuestReactivationManager");
                    this.fzc.receiveMessage(sFMessageBase);
                    break;
                }
                nhv.aav(5, "SFQuestPersistenceInfo", "quest-journal-debug accept response ignored because QuestSystemInitialized=true");
                break;
            }
            case 10264: {
                this.aaa((gmc)sFMessageBase);
                break;
            }
            case 10269: {
                this.aaa((glw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gmc gmc2) {
        gmd gmd2 = (gmd)this.MessageDelegator.aap(10265, this.fxz.getGUID(), gmc2.aej());
        this.MessageDelegator.aab(gmc2, gmd2);
        switch (gmc2.lkw()) {
            case 1: {
                gmd2.abl(this.bty());
                this.MessageDelegator.abd(gmd2);
                break;
            }
            case 2: {
                gmd2.abl(this.btw());
                this.MessageDelegator.abd(gmd2);
                break;
            }
            case 3: {
                gmd2.abl(this.bua());
                this.MessageDelegator.abd(gmd2);
                break;
            }
            case 4: {
                gmd2.abl(this.aen(gmc2.lkx()));
                this.MessageDelegator.abd(gmd2);
                break;
            }
            case 5: {
                int n = SFGamelogicInfo.sec().ast(gmc2.lkx());
                if (this.fyp.containsKey(n)) {
                    nhz nhz2 = (nhz)this.fyp.get(n);
                    gmd2.alg((String)nhz2.bszv);
                    gmd2.cga((Integer)nhz2.bszw);
                }
                this.MessageDelegator.abd(gmd2);
                break;
            }
            case 10: {
                int n = SFGamelogicInfo.sec().ast(gmc2.lkx());
                if (this.fyp.containsKey(n) || this.fyq.contains(n)) {
                    gmd2.ajju = new int[]{n};
                }
                this.MessageDelegator.abd(gmd2);
                break;
            }
            case 6: {
                boolean bl;
                cbb.nzy = bl = Boolean.parseBoolean(gmc2.lkx());
                gmd2.abl(new String[]{String.valueOf(cbb.nzy)});
                this.MessageDelegator.abd(gmd2);
                break;
            }
            case 8: 
            case 9: {
                this.aaa(gmc2, gmd2);
                break;
            }
            case 7: {
                this.aab(gmc2, gmd2);
                break;
            }
            default: {
                assert (false) : "Unknown questinfomethod";
                break;
            }
        }
    }

    private void aaa(gmc gmc2, gmd gmd2) {
        int n;
        Object object22;
        this.MessageDelegator.aab(gmc2, gmd2);
        if (this.fyq.isEmpty() && this.fzg.isEmpty()) {
            this.MessageDelegator.abd(gmd2);
            return;
        }
        ArrayList arrayList = ner.rzj();
        int n2 = gmc2.lkw();
        switch (n2) {
            case 8: {
                if (this.fzg.isEmpty()) {
                    this.MessageDelegator.abd(gmd2);
                    return;
                }
                arrayList.addAll(this.fzg.values());
                break;
            }
            case 9: {
                if (this.fyq.isEmpty()) {
                    this.MessageDelegator.abd(gmd2);
                    return;
                }
                arrayList.addAll(this.fyq);
            }
        }
        Map map2 = ner.dwc(10);
        for (Object object22 : arrayList) {
            int n3;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc((Integer)object22);
            Object object3 = null;
            if (sFComplexQuestDefinitionNew != null) {
                object3 = sFComplexQuestDefinitionNew.FactionAvatar;
            }
            if (object3 == null || !SFGamelogicInfo.sep().containsKey(((String)object3).replace("r_", "")) || (n3 = SFGamelogicInfo.sby().arm((String)object3)) == -1) continue;
            if (!map2.containsKey(n3)) {
                map2.put(n3, 1);
                continue;
            }
            n = (Integer)map2.get(n3);
            map2.put(n3, ++n);
        }
        Object object4 = new int[map2.size()];
        object22 = new int[map2.size()];
        int n4 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            n = (Integer)entry.getKey();
            int n5 = (Integer)entry.getValue();
            object4[n4] = n;
            object22[n4] = n5;
            ++n4;
        }
        gmd2.ajjt = (int[])object4;
        gmd2.ajju = (int[])object22;
        this.MessageDelegator.abd(gmd2);
    }

    private void aaa(glw glw2) {
        Object object;
        int n;
        glx glx2 = (glx)this.MessageDelegator.aap(10270, this.fxz.getGUID(), glw2.aej());
        this.MessageDelegator.aab(glw2, glx2);
        if (this.fyq.isEmpty()) {
            this.MessageDelegator.abd(glx2);
            return;
        }
        Object object2 = glw2.ajia;
        if (object2 == null) {
            this.MessageDelegator.abd(glx2);
            return;
        }
        object2 = "r_" + (String)object2;
        ArrayList arrayList = ner.dwb(0);
        int n2 = 0;
        for (int i = 0; i < this.fyq.size(); ++i) {
            n = (Integer)this.fyq.get(i);
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
            object = "";
            if (sFComplexQuestDefinitionNew != null) {
                object = sFComplexQuestDefinitionNew.FactionAvatar;
            }
            if (!((String)object2).equalsIgnoreCase((String)object)) continue;
            arrayList.add(n);
            ++n2;
        }
        if (arrayList.isEmpty()) {
            this.MessageDelegator.abd(glx2);
            return;
        }
        int[] nArray = new int[arrayList.size()];
        for (n = 0; n < arrayList.size(); ++n) {
            nArray[n] = (Integer)arrayList.get(n);
        }
        n = glw2.afxe;
        if (n > n2 || n < 0) {
            n = 0;
        }
        int n3 = 0;
        n3 = glw2.afxf + n <= n2 ? glw2.afxf : glw2.afxf - (glw2.afxf - (n2 - n));
        object = new int[n3];
        try {
            System.arraycopy(nArray, n, object, 0, n3);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            nhv.aav(5, "SFQuestPersistenceInfo", "handleQuestFactionQuestsRequestMessage() Out of Range StartFromIndex [" + n + "] Counter [" + n2 + "] ArraySize [" + n3 + "]");
            assert (false);
            object = null;
        }
        glx2.ajit = (int[])object;
        glx2.ajis = n2;
        this.MessageDelegator.abd(glx2);
    }

    private void aab(gmc gmc2, gmd gmd2) {
        int n;
        Object object;
        Serializable serializable2;
        ArrayList arrayList;
        if (this.fzg.isEmpty()) {
            this.MessageDelegator.abd(gmd2);
            return;
        }
        String string = gmc2.ljz();
        boolean bl = string != null && SFGamelogicInfo.sep().containsKey(string);
        int n2 = this.aem(string);
        int[] nArray = null;
        if (bl) {
            arrayList = ner.rzj();
            for (Serializable serializable2 : this.fzg.values()) {
                object = SFGamelogicInfo.sec().cgc((Integer)serializable2);
                if (object == null || !((SFComplexQuestDefinitionNew)object).FactionAvatar.contains(string)) continue;
                arrayList.add(serializable2);
            }
            nArray = new int[arrayList.size()];
            this.btx();
            for (int i = 0; i < arrayList.size(); ++i) {
                nArray[i] = (Integer)arrayList.get(i);
            }
        } else {
            nArray = this.btx();
        }
        arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        serializable2 = ner.rzj();
        object = ner.rzj();
        block6: for (int i = 0; i < nArray.length; ++i) {
            n = nArray[i];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
            if (sFComplexQuestDefinitionNew == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "handleQuestInfoRequestMessageDetails() SFComplexQuestDefinition null for QuestID :" + n + " for player :" + String.valueOf(this.fxz.getGUID()));
                assert (false);
                continue;
            }
            nhz nhz2 = (nhz)this.fyp.get(n);
            if (nhz2 == null) {
                assert (false);
                continue;
            }
            object.add(nArray[i]);
            int n3 = (Integer)nhz2.bszw;
            arrayList.add(n3);
            arrayList2.add((String)nhz2.bszv);
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
            if (sFSimpleQuestDefinitionNew == null) {
                assert (false);
                continue;
            }
            switch (sFSimpleQuestDefinitionNew.Type) {
                case CREATE_OBJECT_QUEST: 
                case USE_SKILL_ON_OBJECT_QUEST: 
                case KILL_QUEST: {
                    int n4;
                    int n5;
                    Object object2 = (List)this.fyt.get(n);
                    if (object2 == null) continue block6;
                    nit nit2 = new nit();
                    nit2.ResourceTypes = new int[object2.size()];
                    nit2.btny = new int[object2.size()];
                    nit2.ajkl = n;
                    for (n5 = 0; n5 < object2.size(); ++n5) {
                        nhz nhz3 = (nhz)object2.get(n5);
                        n4 = (Integer)nhz3.bszv;
                        int n6 = (Integer)nhz3.bszw;
                        nit2.ResourceTypes[n5] = n4;
                        nit2.btny[n5] = n6;
                    }
                    serializable2.add(nit2);
                    continue block6;
                }
                case GATHER_QUEST: {
                    int n4;
                    int n5;
                    Object object2 = sFSimpleQuestDefinitionNew.getTargetedTypes();
                    nit nit2 = new nit();
                    nit2.ResourceTypes = new int[((int[])object2).length];
                    nit2.btny = new int[((int[])object2).length];
                    nit2.ajkl = n;
                    for (n5 = 0; n5 < ((Object)object2).length; ++n5) {
                        Object object3 = object2[n5];
                        n4 = 0;
                        if (this.fxz.axi() != null && this.fxz.axi().hag() != null && this.fxz.axi().hag().fgb() != null && this.fxz.axi().hag().fgb().fmk() != null) {
                            n4 = this.fxz.axi().hag().fgb().fmk().aai((int)object3, true);
                        }
                        nit2.ResourceTypes[n5] = (int)object3;
                        nit2.btny[n5] = n4;
                    }
                    serializable2.add(nit2);
                    continue block6;
                }
            }
        }
        int[] nArray2 = new int[arrayList.size()];
        for (n = 0; n < arrayList.size(); ++n) {
            nArray2[n] = (Integer)arrayList.get(n);
        }
        int[] nArray3 = new int[object.size()];
        for (int i = 0; i < object.size(); ++i) {
            nArray3[i] = (Integer)object.get(i);
        }
        gmd2.ajjo = nArray3;
        gmd2.ajjp = nArray2;
        gmd2.ajjq = arrayList2.toArray(new String[arrayList2.size()]);
        gmd2.ajjr = serializable2.toArray(new nit[serializable2.size()]);
        gmd2.ajjs = n2;
        this.MessageDelegator.abd(gmd2);
    }

    private int aem(String string) {
        int n = 0;
        if (string == null || string.trim().equals("")) {
            return this.fyq.size();
        }
        for (int i = 0; i < this.fyq.size(); ++i) {
            int n2 = (Integer)this.fyq.get(i);
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n2);
            String string2 = "";
            if (sFComplexQuestDefinitionNew != null) {
                string2 = sFComplexQuestDefinitionNew.FactionAvatar;
            }
            if (!string2.contains(string)) continue;
            ++n;
        }
        return n;
    }

    public SFGUID aji(int n) {
        if (this.fzg.isEmpty()) {
            nhv.aav(5, "SFQuestPersistenceInfo", "getActiveComplexQuestGUID() Quest [" + n + "] Doesn't Exist In Active Quest Map.");
            nhv.aav(5, "SFQuestPersistenceInfo", "getActiveComplexQuestGUID() Active Quest Map is empty.");
            return null;
        }
        for (SFGUID sFGUID : this.fzg.keySet()) {
            Integer n2 = (Integer)this.fzg.get(sFGUID);
            if (n2 != n) continue;
            return sFGUID;
        }
        nhv.aav(5, "SFQuestPersistenceInfo", "getActiveComplexQuestGUID() Quest [" + n + "] Doesn't Exist In Active Quest Map");
        return null;
    }

    public SFGUID ajj(int n) {
        if (this.fzg.isEmpty()) {
            nhv.aav(5, "SFQuestPersistenceInfo", "getComplexQuestVendorGUID() Quest [" + n + "] Doesn't Exist In Active Quest Map.");
            nhv.aav(5, "SFQuestPersistenceInfo", "getComplexQuestVendorGUID() Active Quest Map is empty.");
            return null;
        }
        for (SFGUID sFGUID : this.fzg.keySet()) {
            Integer n2 = (Integer)this.fzg.get(sFGUID);
            if (n2 != n) continue;
            return (SFGUID)this.fzf.get(sFGUID);
        }
        nhv.aav(5, "SFQuestPersistenceInfo", "getComplexQuestVendorGUID() Quest [" + n + "] Is Not Registered With Any Vendor");
        return null;
    }

    public void aab(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        if (!this.fzg.containsKey(sFGUID2)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addTargetQuest() there is no active quest with GUID " + String.valueOf(sFGUID2) + " For Player " + String.valueOf(this.fxz.getGUID()) + " From Vendor " + String.valueOf(sFGUID3));
            return;
        }
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        nhz nhz2 = new nhz(sFGUID2, sFGUID3);
        this.fze.put(sFGUID, nhz2);
    }

    public boolean aac(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        if (this.fze.isEmpty()) {
            return false;
        }
        nhz nhz2 = new nhz(sFGUID2, sFGUID3);
        if (this.fze.aag(sFGUID, nhz2) == null) {
            nhv.aav(0, "SFQuestPersistenceInfo", "removeTargetQuest() Target Vendor " + String.valueOf(sFGUID) + " is not registered as a target quest vendor for player " + String.valueOf(this.fxz.getGUID()));
            return false;
        }
        return true;
    }

    public boolean adt(SFGUID sFGUID) {
        return this.fze.containsKey(sFGUID);
    }

    public Collection ahq(SFGUID sFGUID) {
        if (!this.fze.containsKey(sFGUID)) {
            return null;
        }
        return this.fze.abq(sFGUID);
    }

    public SFGUID buf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (SFGUID sFGUID2 : this.fze.keySet()) {
            Collection collection = this.fze.abq(sFGUID2);
            if (collection == null) continue;
            for (nhz nhz2 : collection) {
                if (nhz2 == null || !sFGUID.equals(nhz2.bszv)) continue;
                return sFGUID2;
            }
        }
        return null;
    }

    public int euz(int n) {
        nhz nhz2 = (nhz)this.fyp.get(n);
        if (nhz2 == null || nhz2.bszw == null) {
            return -1;
        }
        return (Integer)nhz2.bszw;
    }

    public boolean eva(int n) {
        return this.fyq.contains(n);
    }

    public void aac(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        Integer n2 = (Integer)this.fzg.get(sFGUID);
        if (n2 == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addKillTargetQuest() there is no active quest with GUID " + String.valueOf(sFGUID) + " For Player " + String.valueOf(this.fxz.getGUID()) + " From Vendor " + String.valueOf(sFGUID2));
            return;
        }
        nhz nhz2 = new nhz(sFGUID, sFGUID2);
        this.fzi.put(n, nhz2);
        this.aaa(n2, n, SFQuestDefinition$QuestTypes.KILL_QUEST);
    }

    public boolean aad(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        nhz nhz2 = new nhz(sFGUID, sFGUID2);
        if (this.fzi.aag(n, nhz2) != null) {
            return true;
        }
        nhv.aav(5, "SFQuestPersistenceInfo", "removeKillTargetQuest()  TargetResourceType :" + n + " Exist As An Entry But QuestGUID " + String.valueOf(sFGUID) + " And QuestGiverGuid " + String.valueOf(sFGUID2) + " Are Not Binded With It For Player " + String.valueOf(this.fxz.getGUID()));
        return false;
    }

    public List aac(int n, SFVector3 sFVector3, int n2) {
        if (this.fzi.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.fzi.ryr()) {
            Integer n3 = (Integer)entry.getKey();
            ArrayList arrayList2 = (ArrayList)entry.getValue();
            if (!SFGamelogicInfo.sby().adz(n, n3)) continue;
            block1: for (nhz nhz2 : arrayList2) {
                SFGUID sFGUID = (SFGUID)nhz2.bszv;
                Integer n4 = (Integer)this.fzg.get(sFGUID);
                nhz nhz3 = (nhz)this.fyp.get(n4);
                if (nhz3 == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "isAKillTarget() There is no entry for : " + n4 + " for player :" + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    return arrayList;
                }
                Integer n5 = (Integer)nhz3.bszw;
                if (n5 == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "isAKillTarget() can not happen.Player :" + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    return arrayList;
                }
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n4);
                if (sFComplexQuestDefinitionNew == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "isAKillTarget() Invalid quest with id:" + n4 + " for Player :" + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    return arrayList;
                }
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n5);
                if (sFSimpleQuestDefinitionNew == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "isAKillTarget() Invalid sub quest index : " + n5 + " for quest with id:" + n4 + " for Player :" + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    return arrayList;
                }
                if (!qzy.amc(n2, sFSimpleQuestDefinitionNew.PartyKillSharers)) continue;
                if (sFSimpleQuestDefinitionNew.LinkedSpawnpoints) {
                    List list = sFSimpleQuestDefinitionNew.getSpawnPointMarkers();
                    assert (list != null && !list.isEmpty());
                    if (list == null) continue;
                    for (dyj dyj2 : list) {
                        if (!SFVector3.isWithinAreaOfInterest(sFVector3, dyj2.Radius, dyj2.Position)) continue;
                        arrayList.add(new nlc((SFGUID)nhz2.bszv, (SFGUID)nhz2.bszw, 0));
                        this.aaa(n, (int)n4, SFQuestDefinition$QuestTypes.KILL_QUEST, 1);
                        continue block1;
                    }
                    continue;
                }
                arrayList.add(new nlc((SFGUID)nhz2.bszv, (SFGUID)nhz2.bszw, 0));
                this.aaa(n, (int)n4, SFQuestDefinition$QuestTypes.KILL_QUEST, 1);
            }
        }
        return arrayList;
    }

    public void aaa(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        Integer n3 = (Integer)this.fzg.get(sFGUID);
        if (n3 == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addSourceObjectAndTargetObject() there is no active quest with GUID " + String.valueOf(sFGUID) + " For Player " + String.valueOf(this.fxz.getGUID()) + " From Vendor " + String.valueOf(sFGUID2));
            return;
        }
        nlc nlc2 = new nlc(n2, sFGUID, sFGUID2);
        this.fzj.put(n, nlc2);
        this.aaa(n3, n2, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST);
    }

    public void aad(int n, int n2, SFGUID sFGUID) {
        if (n2 != SFResourceConstants.ucs) {
            return;
        }
        Integer n3 = (Integer)this.fzg.get(sFGUID);
        if (n3 == null) {
            return;
        }
        nhz nhz2 = (nhz)this.fyp.get(n3);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n3);
        if (nhz2 == null || nhz2.bszw == null || sFComplexQuestDefinitionNew == null) {
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition((Integer)nhz2.bszw);
        if (sFSimpleQuestDefinitionNew == null || !sFSimpleQuestDefinitionNew.CreditIfUpgradeOwned) {
            return;
        }
        cux cux2 = this.fxz.axi();
        if (cux2 == null || cux2.had() == null) {
            return;
        }
        for (SFSkillExtension sFSkillExtension : cux2.had().itr().values()) {
            if (sFSkillExtension == null || sFSkillExtension.xqw == null || sFSkillExtension.xqw.length == 0 || !SFGamelogicInfo.sbz().adz(sFSkillExtension.xqv, n)) continue;
            this.fxz.amm(n, n2);
            return;
        }
    }

    public void adj(SFGUID sFGUID, int n) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew;
        Integer n2 = (Integer)this.fzg.get(sFGUID);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew2 = sFSimpleQuestDefinitionNew = n2 != null ? this.evc(n2) : null;
        if (sFSimpleQuestDefinitionNew == null) {
            return;
        }
        for (int n3 : sFSimpleQuestDefinitionNew.getTargetedTypes()) {
            if (n3 != n) continue;
            this.aaa((int)n2, sFSimpleQuestDefinitionNew, n3);
        }
    }

    public void wmd() {
        int[] nArray = this.btx();
        for (int i = 0; nArray != null && i < nArray.length; ++i) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = this.evc(nArray[i]);
            if (sFSimpleQuestDefinitionNew == null) continue;
            for (int n : sFSimpleQuestDefinitionNew.getTargetedTypes()) {
                this.aaa(nArray[i], sFSimpleQuestDefinitionNew, n);
            }
        }
    }

    public void evb(int n) {
        if (this.fzl.isEmpty()) {
            return;
        }
        int[] nArray = this.btx();
        for (int i = 0; nArray != null && i < nArray.length; ++i) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = this.evc(nArray[i]);
            if (sFSimpleQuestDefinitionNew == null) continue;
            for (int n2 : sFSimpleQuestDefinitionNew.getTargetedTypes()) {
                if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
                this.aaa(nArray[i], sFSimpleQuestDefinitionNew, n2);
            }
        }
    }

    private SFSimpleQuestDefinitionNew evc(int n) {
        nhz nhz2 = (nhz)this.fyp.get(n);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        if (nhz2 == null || nhz2.bszw == null || sFComplexQuestDefinitionNew == null) {
            return null;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition((Integer)nhz2.bszw);
        if (sFSimpleQuestDefinitionNew == null || !sFSimpleQuestDefinitionNew.CreditIfCarried || sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST) {
            return null;
        }
        return sFSimpleQuestDefinitionNew;
    }

    private void aaa(int n, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, int n2) {
        SFGUID sFGUID = this.aji(n);
        SFGUID sFGUID2 = this.ajj(n);
        cux cux2 = this.fxz.axi();
        if (sFGUID == null || sFGUID2 == null || cux2 == null || cux2.hag() == null || !(cux2.hag().fgb() instanceof cec)) {
            return;
        }
        cec cec2 = (cec)cux2.hag().fgb();
        int n3 = Math.min(cec2.eys(n2), sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2));
        int n4 = n3 - this.amr(n, n2);
        if (n4 <= 0) {
            return;
        }
        this.aaa(n2, n, SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST, n4);
        this.fxz.aab(sFGUID, sFGUID2, n2, n4);
    }

    private int amr(int n, int n2) {
        List list = (List)this.fyt.get(n);
        for (int i = 0; list != null && i < list.size(); ++i) {
            nhz nhz2 = (nhz)list.get(i);
            if (nhz2 == null || nhz2.bszv == null || nhz2.bszw == null || !SFGamelogicInfo.sby().adz(n2, (Integer)nhz2.bszv)) continue;
            return (Integer)nhz2.bszw;
        }
        return 0;
    }

    public void abl(int n, SFGUID sFGUID) {
        Integer n2 = (Integer)this.fzg.get(sFGUID);
        if (n2 == null) {
            return;
        }
        nhz nhz2 = (nhz)this.fyp.get(n2);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n2);
        if (nhz2 == null || nhz2.bszw == null || sFComplexQuestDefinitionNew == null) {
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition((Integer)nhz2.bszw);
        if (sFSimpleQuestDefinitionNew == null || !sFSimpleQuestDefinitionNew.ResetSkillCooldown || sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST || sFSimpleQuestDefinitionNew.SkillName == null || sFSimpleQuestDefinitionNew.SkillName.isEmpty()) {
            return;
        }
        int n3 = SFGamelogicInfo.sbz().arm(sFSimpleQuestDefinitionNew.SkillName);
        if (n3 <= 0 || n3 != n) {
            return;
        }
        this.fxz.abo(n3, n2, sFSimpleQuestDefinitionNew.ID);
    }

    public boolean aab(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n > 0);
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        nlc nlc2 = new nlc(n2, sFGUID, sFGUID2);
        if (this.fzj.aag(n, nlc2) != null) {
            return true;
        }
        nhv.aav(5, "SFQuestPersistenceInfo", "removeSourceObjectAndTargetObject() COULD NOT Removed RsType : " + n2 + " QuestGUID " + String.valueOf(sFGUID) + " QuestGiverGuid " + String.valueOf(sFGUID2) + " For Player " + String.valueOf(this.fxz.getGUID()));
        return false;
    }

    private boolean aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, int n, int n2, boolean bl, boolean bl2) {
        if (bl != aqw.aao(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        if (bl2 != aqw.aap(sFSimpleQuestDefinitionNew)) {
            return false;
        }
        boolean bl3 = sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.RequiredWeaponName != null && sFSimpleQuestDefinitionNew.RequiredWeaponName.trim().length() > 0;
        boolean bl4 = SFGamelogicInfo.sbz().adz(n, SFSkillConstants.vyd);
        if (n2 >= 0) {
            return bl3 && bl4 && this.aaa(sFSimpleQuestDefinitionNew, n2);
        }
        if (bl3 && bl4) {
            return false;
        }
        return this.aaq(sFSimpleQuestDefinitionNew);
    }

    private static boolean aao(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        return sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.HotbarResourceName != null && sFSimpleQuestDefinitionNew.HotbarResourceName.trim().length() > 0;
    }

    private static boolean aap(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        return sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.CreditOnInterrupt;
    }

    private boolean aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, int n) {
        int n2 = SFGamelogicInfo.sby().arm(sFSimpleQuestDefinitionNew.RequiredWeaponName.trim());
        if (n2 <= 0) {
            return true;
        }
        return SFGamelogicInfo.sby().adz(n, n2);
    }

    private boolean aaq(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew) {
        if (sFSimpleQuestDefinitionNew == null || sFSimpleQuestDefinitionNew.RequiredWeaponName == null || sFSimpleQuestDefinitionNew.RequiredWeaponName.trim().length() == 0) {
            return true;
        }
        int n = SFGamelogicInfo.sby().arm(sFSimpleQuestDefinitionNew.RequiredWeaponName.trim());
        if (n <= 0) {
            nhv.aav(5, "SFQuestPersistenceInfo", "isWieldingRequiredWeapon() Unknown weapon '" + sFSimpleQuestDefinitionNew.RequiredWeaponName + "' on quest " + sFSimpleQuestDefinitionNew.Name + "; not constraining.");
            return true;
        }
        if (this.fxz == null || this.fxz.axi() == null) {
            return false;
        }
        doj doj2 = this.fxz.axi().hbj();
        if (doj2 == null) {
            return false;
        }
        return SFGamelogicInfo.sby().adz(doj2.gdu, n);
    }

    public List aab(int n, int n2, SFVector3 sFVector3) {
        return this.aaa(n, n2, sFVector3, -1, false);
    }

    public List aaa(int n, int n2, SFVector3 sFVector3, int n3) {
        return this.aaa(n, n2, sFVector3, n3, false);
    }

    public List aaa(int n, int n2, SFVector3 sFVector3, int n3, boolean bl) {
        return this.aaa(n, n2, sFVector3, n3, bl, false);
    }

    public List aaa(int n, int n2, SFVector3 sFVector3, int n3, boolean bl, boolean bl2) {
        if (this.fzj.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.fzj.ryr()) {
            Integer n4 = (Integer)entry.getKey();
            if (!SFGamelogicInfo.sbz().adz(n, n4)) continue;
            ArrayList arrayList2 = (ArrayList)entry.getValue();
            for (nlc nlc2 : arrayList2) {
                Integer n5 = (Integer)nlc2.bszv;
                if (!SFGamelogicInfo.sby().adz(n2, n5)) continue;
                SFGUID sFGUID = (SFGUID)nlc2.bszw;
                Integer n6 = (Integer)this.fzg.get(sFGUID);
                nhz nhz2 = (nhz)this.fyp.get(n6);
                if (nhz2 == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() There is no entry for quest id : " + n6 + " and for Player " + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    continue;
                }
                Integer n7 = (Integer)nhz2.bszw;
                if (n7 == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() Invalid entry for : " + n6 + " and for Player " + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    continue;
                }
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n6);
                if (sFComplexQuestDefinitionNew == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() There is no quest Definition for : " + n6 + " and for Player " + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    continue;
                }
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n7);
                if (sFComplexQuestDefinitionNew == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() There is no sub quest Definition for index :" + n7 + " and for quest id :" + n6 + " and for Player " + String.valueOf(this.fxz.getGUID()));
                    assert (false);
                    continue;
                }
                if (!this.aaa(sFSimpleQuestDefinitionNew, n, n3, bl, bl2)) continue;
                if (sFSimpleQuestDefinitionNew.LinkedSpawnpoints) {
                    List list = sFSimpleQuestDefinitionNew.getSpawnPointMarkers();
                    assert (list != null && !list.isEmpty());
                    if (list == null) continue;
                    for (dyj dyj2 : list) {
                        if (SFVector3.isWithinAreaOfInterest(sFVector3, dyj2.Radius, dyj2.Position)) {
                            this.aaa(n2, (int)n6, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST, 1);
                            arrayList.add(new nlc((SFGUID)nlc2.bszw, (SFGUID)nlc2.bszx, 0));
                            continue;
                        }
                        nhv.aav(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() Target Position : " + String.valueOf(sFVector3) + " Marker Position " + String.valueOf(dyj2.Position) + " Marker Radius " + dyj2.Radius);
                    }
                    continue;
                }
                this.aaa(n2, (int)n6, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST, 1);
                arrayList.add(new nlc((SFGUID)nlc2.bszw, (SFGUID)nlc2.bszx, 0));
            }
        }
        return arrayList;
    }

    public void aae(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        Integer n2 = (Integer)this.fzg.get(sFGUID);
        if (n2 == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addCreateObject() there is no active quest with GUID " + String.valueOf(sFGUID) + " For Player " + String.valueOf(this.fxz.getGUID()) + " From Vendor " + String.valueOf(sFGUID2));
            return;
        }
        nhz nhz2 = new nhz(sFGUID, sFGUID2);
        this.fzl.put(n, nhz2);
        this.aaa(n2, n, SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST);
    }

    public boolean aaf(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        nhz nhz2 = new nhz(sFGUID, sFGUID2);
        if (this.fzl.aag(n, nhz2) != null) {
            return true;
        }
        nhv.aav(5, "SFQuestPersistenceInfo", "removeCreateObject() COULD NOT REMOVED RSType " + n + " QuestGUID  " + String.valueOf(sFGUID) + " QuestGiverGuid " + String.valueOf(sFGUID2) + " For Player " + String.valueOf(this.fxz.getGUID()));
        return false;
    }

    public List aaz(int n, int n2) {
        if (this.fzl.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.fzl.ryr()) {
            Integer n3 = (Integer)entry.getKey();
            ArrayList arrayList2 = (ArrayList)entry.getValue();
            if (!SFGamelogicInfo.sby().adz(n, n3)) continue;
            for (nhz nhz2 : arrayList2) {
                SFGUID sFGUID = (SFGUID)nhz2.bszv;
                Integer n4 = (Integer)this.fzg.get(sFGUID);
                if (n4 == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "getCreateObjects() There is no entry for quest guid :" + String.valueOf(sFGUID));
                    assert (false);
                    return arrayList;
                }
                this.aaa(n, (int)n4, SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST, n2);
                Collection collection = this.fzl.abq(n3);
                for (nhz nhz3 : collection) {
                    arrayList.add(new nlc((SFGUID)nhz3.bszv, (SFGUID)nhz3.bszw, 0));
                }
            }
        }
        return arrayList;
    }

    public void aag(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (!this.fzg.containsKey(sFGUID)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addGatherObject() there is no active quest with GUID " + String.valueOf(sFGUID) + " For Player " + String.valueOf(this.fxz.getGUID()) + " From Vendor " + String.valueOf(sFGUID2));
            return;
        }
        nhz nhz2 = new nhz(sFGUID, sFGUID2);
        this.fzk.put(n, nhz2);
    }

    public boolean aah(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        nhz nhz2 = new nhz(sFGUID, sFGUID2);
        if (this.fzk.aag(n, nhz2) != null) {
            return true;
        }
        nhv.aav(5, "SFQuestPersistenceInfo", "removeGatherObject()  TargetResourceType :" + n + " QuestGUID " + String.valueOf(sFGUID) + " QuestGiverGuid " + String.valueOf(sFGUID2) + " For Player " + String.valueOf(this.fxz.getGUID()));
        return false;
    }

    public List ajk(int n) {
        if (this.fzk.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        Iterator iterator = this.fzk.keySet().iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (!SFGamelogicInfo.sby().adz(n, n2)) continue;
            Collection collection = this.fzk.abq(n2);
            for (nhz nhz2 : collection) {
                arrayList.add(new nlc((SFGUID)nhz2.bszv, (SFGUID)nhz2.bszw, n2));
            }
        }
        return arrayList;
    }

    private void aaa(int n, int n2, SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes, int n3) {
        if (!this.fyt.containsKey(n2)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "increaseTargerCounter() Checking Target ResourceType: " + n + " for player :" + String.valueOf(this.fxz.getGUID()) + " QUEST NOT IN TARGETS LIST");
            nhv.aav(5, "SFQuestPersistenceInfo", "increaseTargerCounter() RECREATE THE ENTRY");
            ArrayList arrayList = ner.rzj();
            this.fyt.put(n2, arrayList);
        }
        for (Integer n4 : this.fyt.keySet()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew;
            if (n2 != n4) continue;
            List list = (List)this.fyt.get(n4);
            if (list == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "increaseTargerCounter() No REGISTERED TARGETS For QUEST :" + n2 + " AND PLAYER " + String.valueOf(this.fxz.getGUID()) + " RECREATE TARGET LIST.");
                list = ner.rzj();
            }
            if ((sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n4)) == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "increaseTargerCounter()  Player " + String.valueOf(this.fxz.getGUID()) + " Quest " + n4 + " Quest Removed!!!??? CAN NOT HAPPEN.");
                assert (false);
                return;
            }
            nhz nhz2 = (nhz)this.fyp.get(n4);
            if (nhz2 == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "increaseTargerCounter()  There is no entry for quest id :" + n4 + " and for player:" + String.valueOf(this.fxz.getGUID()));
                assert (false);
                return;
            }
            int n5 = (Integer)nhz2.bszw;
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n5);
            if (sFSimpleQuestDefinitionNew == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "increaseTargerCounter()   Player " + String.valueOf(this.fxz.getGUID()) + " Quest " + n4 + " SubIndex " + n5);
                assert (false);
                return;
            }
            boolean bl = false;
            for (int i = 0; i < list.size(); ++i) {
                nhz nhz3 = (nhz)list.get(i);
                if (!SFGamelogicInfo.sby().adz(n, (Integer)nhz3.bszv)) continue;
                nhz3.bszw = (Integer)nhz3.bszw + n3;
                bl = true;
                break;
            }
            if (bl) continue;
            nhv.aav(5, "SFQuestPersistenceInfo", "increaseTargerCounter() Target Resource Type COULDN'T FOUND : " + n + " For QUEST :" + n2 + " AND PLAYER " + String.valueOf(this.fxz.getGUID()));
            list.add(new nhz(n, 1));
        }
    }

    private void aaa(Integer n, int n2, SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes) {
        if (this.fyt.containsKey(n)) {
            List list = (List)this.fyt.get(n);
            for (int i = 0; i < list.size(); ++i) {
                nhz nhz2 = (nhz)list.get(i);
                int n3 = (Integer)nhz2.bszv;
                if (n3 != n2) continue;
                return;
            }
            list.add(new nhz(n2, 0));
            return;
        }
        ArrayList arrayList = ner.rzj();
        arrayList.add(new nhz(n2, 0));
        this.fyt.put(n, arrayList);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void aaa(SFGUID sFGUID, int n, SFGUID sFGUID2, String string, boolean bl, int n2) {
        block13: {
            block14: {
                long l;
                long l2;
                long l3;
                Object object;
                assert (!this.fzg.containsKey(sFGUID));
                assert (!this.fzg.containsValue(n));
                assert (!this.fzf.containsKey(sFGUID));
                assert (!this.fzh.containsKey(sFGUID));
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
                if (sFComplexQuestDefinitionNew == null) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n + " is a not a valid quest.");
                    nhv.aav(5, "SFQuestPersistenceInfo", "addActiveQuest() PSOGUID :" + String.valueOf(this.fxz.getGUID()));
                    gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.fxz.getGUID(), sFGUID2);
                    gmk2.bij(sFGUID);
                    gmk2.csn(n);
                    gmk2.cso(n2);
                    gmk2.bik(sFGUID2);
                    gmk2.csm(9);
                    gmk2.alg(string);
                    this.MessageDelegator.abd(gmk2);
                    return;
                }
                if (sFComplexQuestDefinitionNew.AvailabilityTimeWindow > 0L && (object = (Long)this.fzm.get(n)) != null && (l3 = (l2 = sFComplexQuestDefinitionNew.getAvailabilityTimeWindow()) - (l = this.MessageDelegator.kbz().getTimeInMillis() - (Long)object)) > 0L) {
                    nhv.aav(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n + " is a quest with time window availability. It will be available again in :" + l3 + " milliseconds");
                    nhv.aav(5, "SFQuestPersistenceInfo", "addActiveQuest() PSOGUID :" + String.valueOf(this.fxz.getGUID()));
                    gmk gmk3 = (gmk)this.MessageDelegator.aap(10244, this.fxz.getGUID(), sFGUID2);
                    gmk3.bij(sFGUID);
                    gmk3.csn(n);
                    gmk3.cso(n2);
                    gmk3.bik(sFGUID2);
                    gmk3.csm(9);
                    gmk3.alg(string);
                    this.MessageDelegator.abd(gmk3);
                    return;
                }
                if (!this.aba(n, 0)) break block13;
                if (this.fyu.bwn()) break block14;
                if (this.fyu.akc(n)) {
                    if (this.fyu.isActive()) {
                        this.bts();
                    }
                    break block13;
                } else {
                    nhv.aav(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n + " is a time limit quest but we have already one.");
                    nhv.aav(5, "SFQuestPersistenceInfo", "addActiveQuest() PSOGUID :" + String.valueOf(this.fxz.getGUID()));
                    if (this.fyp.remove(n) != null) {
                        nhv.aav(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n + " removed from persistence.");
                        if (SFGamelogicServerStatus.atr().ats()) {
                            this.fxz.dqj.aab(this);
                        }
                    }
                    object = (gmk)this.MessageDelegator.aap(10244, this.fxz.getGUID(), sFGUID2);
                    ((gmk)object).bij(sFGUID);
                    ((gmk)object).csn(n);
                    ((gmk)object).cso(n2);
                    ((gmk)object).bik(sFGUID2);
                    ((gmk)object).csm(9);
                    ((gmk)object).alg(string);
                    this.MessageDelegator.abd((SFMessageBase)object);
                    return;
                }
            }
            this.fyu.abe(n, 0);
            this.bts();
        }
        this.fzg.put(sFGUID, n);
        nhv.aav(5, "SFQuestPersistenceInfo", "quest-journal-debug active quest added QuestID=" + n + " QuestGUID=" + String.valueOf(sFGUID) + " InteractionQuestGUID=" + String.valueOf(sFGUID2) + " VendorName=" + string + " ActiveQuestCount=" + this.fzg.size() + " ActiveQuestsContainsGUID=" + this.fzg.containsKey(sFGUID) + " ActiveQuestsContainsID=" + this.fzg.containsValue(n));
        this.fyp.put(n, new nhz(string, n2));
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aab(this);
        }
        this.fzf.put(sFGUID, sFGUID2);
        if (bl) {
            this.fzh.put(sFGUID, sFGUID2);
        }
    }

    public void ajl(int n) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew;
        this.fyw = n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.act(this.btz());
        }
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.dmm(this.fyw);
        }
        if (!this.fyq.contains(n)) {
            this.fyq.add(n);
        }
        if ((sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n)) != null && sFComplexQuestDefinitionNew.AvailabilityTimeWindow > 0L) {
            if (this.fzm.containsKey(n)) {
                // empty if block
            }
            this.fzm.put(n, this.MessageDelegator.kbz().getTimeInMillis());
        }
    }

    private boolean aba(int n, int n2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
        if (sFComplexQuestDefinitionNew == null) {
            return false;
        }
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        if (n2 != -1) {
            return ((SFSimpleQuestDefinitionNew)list.get(n2)).isATimeLimitQuest();
        }
        for (int i = 0; i < list.size(); ++i) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(i);
            if (!sFSimpleQuestDefinitionNew.isATimeLimitQuest()) continue;
            return true;
        }
        return false;
    }

    public void abb(int n, int n2) {
        nhz nhz2 = (nhz)this.fyp.get(n);
        if (nhz2 == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "setComplexQuestSubQuestActiveIndex() Quest [" + n + "] Doesn't Exist In Quest Map");
            assert (false) : "setComplexQuestSubQuestActiveIndex() Quest [" + n + "] Doesn't Exist In Quest Map";
            return;
        }
        nhz2.bszw = n2;
        if (this.fyu.akc(n)) {
            this.fyu.reset();
        }
        if (this.fyt.remove(n) != null) {
            // empty if block
        }
        if (this.aba(n, n2)) {
            assert (this.fyu.bwn());
            this.fyu.abe(n, n2);
            this.bts();
        }
        this.wmf();
    }

    private void bto() {
        this.fzf.clear();
        this.fyp.clear();
        this.fyt.clear();
        this.fzl.clear();
        this.fzk.clear();
        this.fzi.clear();
        this.fzj.clear();
        this.fyu.reset();
    }

    public boolean ajm(int n) {
        if (this.fzg.isEmpty()) {
            this.bto();
            return false;
        }
        Iterator iterator = this.fzg.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID;
            SFGUID sFGUID2;
            Object object;
            int n2;
            Cloneable cloneable;
            Integer n3;
            Object object2;
            SFGUID sFGUID3 = (SFGUID)iterator.next();
            int n4 = (Integer)this.fzg.get(sFGUID3);
            if (n4 != n) continue;
            iterator.remove();
            if (this.fyu.akc(n)) {
                if (this.fyu.isActive()) {
                    this.btt();
                }
                this.fyu.reset();
            }
            if (!this.fzh.isEmpty()) {
                Iterator iterator2 = this.fzh.keySet().iterator();
                while (iterator2.hasNext()) {
                    object2 = (SFGUID)iterator2.next();
                    if (!((SFGUID)object2).equals(sFGUID3)) continue;
                    iterator2.remove();
                }
            }
            boolean bl = false;
            if (!this.fzk.isEmpty()) {
                object2 = this.fzk.keySet().iterator();
                block2: while (object2.hasNext()) {
                    n3 = (Integer)object2.next();
                    cloneable = this.fzk.abp(n3);
                    if (cloneable == null) continue;
                    for (n2 = 0; n2 < cloneable.size(); ++n2) {
                        object = (nhz)cloneable.get(n2);
                        sFGUID2 = (SFGUID)((nhz)object).bszv;
                        sFGUID = (SFGUID)((nhz)object).bszw;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl = true;
                        if (cloneable.size() == 1) {
                            object2.remove();
                            continue block2;
                        }
                        cloneable.remove(n2);
                        continue block2;
                    }
                }
            }
            if (!this.fzi.isEmpty() && !bl) {
                object2 = this.fzi.keySet().iterator();
                block4: while (object2.hasNext()) {
                    n3 = (Integer)object2.next();
                    cloneable = this.fzi.abp(n3);
                    if (cloneable == null) continue;
                    for (n2 = 0; n2 < cloneable.size(); ++n2) {
                        object = (nhz)cloneable.get(n2);
                        sFGUID2 = (SFGUID)((nhz)object).bszv;
                        sFGUID = (SFGUID)((nhz)object).bszw;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl = true;
                        if (cloneable.size() == 1) {
                            object2.remove();
                            continue block4;
                        }
                        cloneable.remove(n2);
                        continue block4;
                    }
                }
            }
            if (!this.fyt.isEmpty()) {
                object2 = this.fyt.keySet().iterator();
                while (object2.hasNext()) {
                    n3 = (Integer)object2.next();
                    if (n3 != n) continue;
                    object2.remove();
                    break;
                }
            }
            if (!this.fzl.isEmpty() && !bl) {
                object2 = this.fzl.keySet().iterator();
                block7: while (object2.hasNext()) {
                    n3 = (Integer)object2.next();
                    cloneable = this.fzl.abp(n3);
                    if (cloneable == null) continue;
                    for (n2 = 0; n2 < cloneable.size(); ++n2) {
                        object = (nhz)cloneable.get(n2);
                        sFGUID2 = (SFGUID)((nhz)object).bszv;
                        sFGUID = (SFGUID)((nhz)object).bszw;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl = true;
                        if (cloneable.size() == 1) {
                            object2.remove();
                            continue block7;
                        }
                        cloneable.remove(n2);
                        continue block7;
                    }
                }
            }
            if (!this.fzj.isEmpty() && !bl) {
                object2 = this.fzj.keySet().iterator();
                block9: while (object2.hasNext()) {
                    n3 = (Integer)object2.next();
                    cloneable = this.fzj.abp(n3);
                    if (cloneable == null) continue;
                    for (n2 = 0; n2 < cloneable.size(); ++n2) {
                        object = (nlc)cloneable.get(n2);
                        sFGUID2 = (SFGUID)((nlc)object).bszw;
                        sFGUID = (SFGUID)((nlc)object).bszx;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl = true;
                        if (cloneable.size() == 1) {
                            object2.remove();
                            continue block9;
                        }
                        cloneable.remove(n2);
                        continue block9;
                    }
                }
            }
            object2 = this.fyp.keySet().iterator();
            while (object2.hasNext()) {
                int n5 = (Integer)object2.next();
                if (n5 != n) continue;
                object2.remove();
                break;
            }
            Iterator iterator3 = this.fzf.keySet().iterator();
            while (iterator3.hasNext()) {
                cloneable = (SFGUID)iterator3.next();
                if (!((SFGUID)cloneable).equals(sFGUID3)) continue;
                iterator3.remove();
                break;
            }
            if (this.fzg.isEmpty()) {
                this.bto();
            }
            return true;
        }
        nhv.aav(5, "SFQuestPersistenceInfo", "removeActiveQuest() Tried to remove this activequest, but could not find it: " + n);
        return false;
    }

    private void ajn(int n) {
        Serializable serializable;
        if (this.fzg.isEmpty()) {
            return;
        }
        SFGUID sFGUID = null;
        for (Comparable comparable : this.fzg.keySet()) {
            serializable = (Integer)this.fzg.get(comparable);
            if (n != (Integer)serializable) continue;
            sFGUID = comparable;
            break;
        }
        if (sFGUID == null) {
            assert (false);
            return;
        }
        if (!this.fzi.isEmpty()) {
            Iterator<Object> iterator = this.fzi.keySet().iterator();
            block1: while (iterator.hasNext()) {
                Comparable comparable;
                comparable = (Integer)iterator.next();
                serializable = this.fzi.abp(comparable);
                if (serializable == null) continue;
                for (int i = 0; i < serializable.size(); ++i) {
                    nhz nhz2 = (nhz)serializable.get(i);
                    SFGUID sFGUID2 = (SFGUID)nhz2.bszv;
                    SFGUID sFGUID3 = (SFGUID)nhz2.bszw;
                    if (!sFGUID2.equals(sFGUID)) continue;
                    if (serializable.size() == 1) {
                        iterator.remove();
                        continue block1;
                    }
                    serializable.remove(i);
                    continue block1;
                }
            }
        }
    }

    public void btp() {
        if (!this.bul()) {
            return;
        }
        if (!this.fyu.isActive()) {
            return;
        }
        if (!this.fzg.containsValue(this.fyu.bwp())) {
            this.fyt.remove(this.fyu.bwp());
            this.fyp.remove(this.fyu.bwp());
            this.fyu.reset();
            return;
        }
        if (this.fyu.aaw(this.MessageDelegator.fcs().TotalTime)) {
            return;
        }
        if (!this.fxz.awu() || this.fxz.aek() == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "checkTimeLimitQuest() Time Quest [" + this.fyu.getName() + "] Ended but player " + String.valueOf(this.fxz.getGUID()) + " is not logged in.");
            this.fyu.aer(true);
            return;
        }
        this.btt();
        this.btr();
    }

    public void btq() {
        if (this.fyu.bwq()) {
            this.fyu.aer(false);
            this.btr();
        }
    }

    private void btr() {
        Comparable comparable;
        if (this.fyu == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage()  There is no time limit quest for player :" + String.valueOf(this.fxz.getGUID()));
            assert (false);
            return;
        }
        SFGUID sFGUID = null;
        Iterator iterator = this.fzg.keySet().iterator();
        while (iterator.hasNext() && !((Integer)(comparable = (Integer)this.fzg.get(sFGUID = (SFGUID)iterator.next()))).equals(this.fyu.bwp())) {
        }
        if (sFGUID == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage()  Quest GUID == null for Player " + String.valueOf(this.fxz.getGUID()));
            this.fyu.reset();
            return;
        }
        comparable = (SFGUID)this.fzf.get(sFGUID);
        if (comparable == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage() Persistence problem for ComplexQuestGUID " + String.valueOf(sFGUID) + " And Player " + String.valueOf(this.fxz.getGUID()));
            assert (false);
            return;
        }
        nhz nhz2 = (nhz)this.fyp.get(this.fyu.bwp());
        if (nhz2 == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage() Persistence problem for ComplexQuestGUID " + String.valueOf(sFGUID) + " And Player " + String.valueOf(this.fxz.getGUID()) + " and for quest id :" + this.fyu.bwp() + " and for target vendor :" + String.valueOf(comparable));
            assert (false);
            return;
        }
        int n = (Integer)nhz2.bszw;
        this.aaa(n, sFGUID, (String)nhz2.bszv, (SFGUID)comparable);
        if (!this.fyu.isHighscoreEnabled()) {
            boolean bl = this.fyu.bws() || n == 0;
            this.ajm(this.fyu.bwp());
            if (!bl) {
                this.abd(this.fyu.bwp(), n);
            }
        } else {
            this.ajn(this.fyu.bwp());
        }
    }

    private void aaa(int n, SFGUID sFGUID, String string, SFGUID sFGUID2) {
        gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.fxz.getGUID(), sFGUID2);
        gmk2.bij(sFGUID);
        gmk2.cso(n);
        gmk2.csn(this.fyu.bwp());
        gmk2.alg(string);
        gmk2.csm(8);
        gmk2.ayf(this.fyu.bwr());
        this.MessageDelegator.abd(gmk2);
    }

    public void bts() {
        if (this.fyu.isActive()) {
            double d = this.MessageDelegator.fcs().TotalTime;
            this.fyu.setStartTime(d);
            SFGUID sFGUID = new SFGUID(this.fxz.axt(), net.bpeu.getObjectSpaceGUID(), net.bpeu.getObjectGUID());
            gmq gmq2 = (gmq)this.MessageDelegator.aap(10266, this.getGUID(), sFGUID);
            gmq2.ajlf = true;
            gmq2.khc = this.fyu.getName();
            gmq2.ajlg = this.fyu.bwo();
            gmq2.StartTime = d;
            gmq2.pkz = this.fyu.isHighscoreEnabled();
            this.MessageDelegator.abd(gmq2);
        }
    }

    public void btt() {
        SFGUID sFGUID = new SFGUID(this.fxz.axt(), net.bpeu.getObjectSpaceGUID(), net.bpeu.getObjectGUID());
        gmq gmq2 = (gmq)this.MessageDelegator.aap(10266, this.getGUID(), sFGUID);
        gmq2.ajlf = false;
        this.MessageDelegator.abd(gmq2);
    }

    public arb btu() {
        return this.fyu;
    }

    public Map btv() {
        return this.fyt;
    }

    public void aaa(int n, int n2, int n3) {
        if (this.fyt.containsKey(n)) {
            List list = (List)this.fyt.get(n);
            for (nhz nhz2 : list) {
                if ((Integer)nhz2.bszv != n2) continue;
                return;
            }
            list.add(new nhz(n2, n3));
            return;
        }
        ArrayList arrayList = ner.rzj();
        arrayList.add(new nhz(n2, n3));
        this.fyt.put(n, arrayList);
    }

    public String[] btw() {
        String[] stringArray = new String[this.fzg.size()];
        int n = 0;
        for (Integer n2 : this.fzg.values()) {
            String string;
            int n3 = n2;
            stringArray[n] = string = SFGamelogicInfo.sec().cgf(n3);
            ++n;
        }
        return stringArray;
    }

    public int[] btx() {
        int[] nArray = new int[this.fzg.size()];
        int n = 0;
        for (Integer n2 : this.fzg.values()) {
            int n3;
            nArray[n] = n3 = n2.intValue();
            ++n;
        }
        return nArray;
    }

    public String[] bty() {
        String[] stringArray = new String[this.fyq.size()];
        for (int i = 0; i < this.fyq.size(); ++i) {
            String string;
            int n = (Integer)this.fyq.get(i);
            stringArray[i] = string = SFGamelogicInfo.sec().cgf(n);
        }
        return stringArray;
    }

    public int[] btz() {
        int[] nArray = new int[this.fyq.size()];
        for (int i = 0; i < this.fyq.size(); ++i) {
            nArray[i] = (Integer)this.fyq.get(i);
        }
        return nArray;
    }

    public String[] bua() {
        Set set2 = ner.rzl();
        for (nhz nhz2 : this.fyp.values()) {
            set2.add((String)nhz2.bszv);
        }
        return set2.toArray(new String[set2.size()]);
    }

    public String[] aen(String string) {
        if (string == null) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.fyp.entrySet()) {
            Integer n = (Integer)entry.getKey();
            nhz nhz2 = (nhz)entry.getValue();
            String string2 = (String)nhz2.bszv;
            if (!string2.equals(string)) continue;
            String string3 = SFGamelogicInfo.sec().cgf(n);
            arrayList.add(string3);
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public void abc(int n, int n2) {
        if (this.fyr.containsKey(n)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addCanceledQuest() Quest [" + n + "] Already In Canceled List");
            return;
        }
        this.fyr.put(n, n2);
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aac(this);
        }
    }

    public void ajo(int n) {
        if (this.fyr.remove(n) == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "removeCanceledQuest() Quest [" + n + "] Doesn't Exist");
            return;
        }
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aac(this);
        }
    }

    public Map bub() {
        return this.fyr;
    }

    public boolean evd(int n) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew;
        for (Map.Entry object : this.fyp.entrySet()) {
            Integer n2;
            sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc((Integer)object.getKey());
            Integer n3 = n2 = object.getValue() == null ? null : (Integer)((nhz)object.getValue()).bszw;
            if (sFComplexQuestDefinitionNew == null || n2 == null || !aqw.aab(sFComplexQuestDefinitionNew, n2, n)) continue;
            return true;
        }
        for (Integer n4 : this.fyq) {
            sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n4);
            if (sFComplexQuestDefinitionNew == null || !aqw.aab(sFComplexQuestDefinitionNew, Integer.MAX_VALUE, n)) continue;
            return true;
        }
        return false;
    }

    private static boolean aab(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n, int n2) {
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        for (int i = 0; i < list.size() && i <= n; ++i) {
            int n3;
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(i);
            if (sFSimpleQuestDefinitionNew == null || sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST || sFSimpleQuestDefinitionNew.SkillName == null || sFSimpleQuestDefinitionNew.SkillName.isEmpty() || (n3 = SFGamelogicInfo.sbz().arm(sFSimpleQuestDefinitionNew.SkillName)) <= 0 || !SFGamelogicInfo.sbz().adz(n3, n2)) continue;
            return true;
        }
        return false;
    }

    public void abd(int n, int n2) {
        if (this.fys.containsKey(n)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addFailedQuest() Quest [" + n + "] Already In Failed List");
            return;
        }
        this.fys.put(n, n2);
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aad(this);
        }
    }

    public void ajp(int n) {
        if (this.fys.remove(n) == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "removeFailedQuest() Quest [" + n + "] Doesn't Exist");
            return;
        }
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.aad(this);
        }
    }

    public Map buc() {
        return this.fys;
    }

    public void aao(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null) : "ComplexQuestGUID IS NULL";
        assert (sFGUID2 != null) : "InteractionLogicQuestServerGUID IS NULL";
        if (!this.fzg.containsKey(sFGUID)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addQuestWithSurvivalModeEnabled() there is no active quest with GUID " + String.valueOf(sFGUID) + " For Player " + String.valueOf(this.fxz.getGUID()) + " From Vendor " + String.valueOf(sFGUID2));
            return;
        }
        if (this.fzh.containsKey(sFGUID)) {
            return;
        }
        this.fzh.put(sFGUID, sFGUID2);
    }

    public void ahr(SFGUID sFGUID) {
        if (this.fzh.remove(sFGUID) == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() Quest Is Not In SurvivalModeList [" + String.valueOf(sFGUID) + "]");
        }
    }

    public void bud() {
        if (this.fzh.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : this.fzh.keySet()) {
            SFGUID sFGUID2 = (SFGUID)this.fzh.get(sFGUID);
            Integer n = (Integer)this.fzg.get(sFGUID);
            if (n == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() There is no active quest for ComplexQuestGUID" + String.valueOf(sFGUID) + " for Player " + String.valueOf(this.fxz.getGUID()));
                return;
            }
            nhz nhz2 = (nhz)this.fyp.get(n);
            if (nhz2 == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() Persistence problem for player " + String.valueOf(this.fxz.getGUID()) + " and ComplexQuestID " + n);
                assert (false);
                return;
            }
            int n2 = (Integer)nhz2.shb();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
            if (sFComplexQuestDefinitionNew == null) {
                nhv.aav(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() There is no quest with id :" + n + " for player :" + String.valueOf(this.fxz.getGUID()));
                assert (false);
                return;
            }
            if (!sFComplexQuestDefinitionNew.RestartIfCancelled) {
                this.fxz.ayo().abc(n, n2);
            }
            this.ajm(n);
            gmk gmk2 = (gmk)this.MessageDelegator.aap(10244, this.fxz.getGUID(), sFGUID2);
            gmk2.csm(7);
            gmk2.bij(sFGUID);
            gmk2.bik(sFGUID2);
            gmk2.ayf(true);
            gmk2.csn(n);
            gmk2.cso(n2);
            this.MessageDelegator.abd(gmk2);
        }
        if (this.fzh.size() != 0) {
            // empty if block
        }
    }

    public aqw(aiq aiq2) {
        super(aiq2);
    }

    public Map bue() {
        return this.fyp;
    }

    public Integer buf() {
        return this.fyw;
    }

    public void aah(Integer n) {
        this.fyw = n;
    }

    public List bug() {
        return this.fyq;
    }

    public int buh() {
        return this.fyx;
    }

    public void ajq(int n) {
        this.fyx = n;
    }

    public void ajr(int n) {
        this.fyx += n;
        if (SFGamelogicServerStatus.atr().ats()) {
            this.fxz.dqj.ajq(this.fyx);
        }
    }

    public Map bui() {
        return this.fyr;
    }

    public Map buj() {
        return this.fys;
    }

    public int buk() {
        return this.fzg.size();
    }

    public boolean bul() {
        return this.fzd;
    }

    public void aeo(boolean bl) {
        this.fzd = bl;
    }

    public void wme() {
        this.fzd = true;
        if (this.fxz == null || !this.fxz.awu()) {
            return;
        }
        this.btn();
        this.btq();
        this.bts();
        this.fyv.wmh();
        nhv.aav(3, "SFQuestPersistenceInfo", "questSystemReactivated() re-activation finished with the client logged in - annotations rebuilt and client nudged for character " + this.fxz.getGUID().getObjectSpaceGUID());
    }

    public void wmf() {
        this.eve(-1);
    }

    public void eve(int n) {
        if (this.fxz == null || !this.fxz.awu()) {
            return;
        }
        this.fyv.evg(n);
    }

    public boolean bum() {
        return this.fzo;
    }

    public List bun() {
        return this.fyy;
    }

    public void aau(List list) {
        this.fyy = list;
    }

    public boolean ajs(int n) {
        if (n == -1) {
            assert (false);
            return false;
        }
        Integer n2 = n;
        if (this.fyy.contains(n2)) {
            assert (false);
            return false;
        }
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            assert (false);
            return false;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)SFGamelogicInfo.sem().get(string);
        if (sFAchievementInfo == null) {
            nhv.aav(5, "SFQuestPersistenceInfoNew", "addAchievement(): No achievement with type " + n + " Name " + string);
            return false;
        }
        this.fyy.add(n2);
        return true;
    }

    public int buo() {
        return this.fyz;
    }

    public void ajt(int n) {
        if (n == -1) {
            this.fyz = n;
            return;
        }
        if (!this.fyy.contains(n)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "setActiveAchievement() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " Tried to set as active achievement " + n + " which is not in the achievements list.");
            assert (false);
            return;
        }
        this.fyz = n;
    }

    public nhz aaf(int n, boolean bl) {
        List list;
        SFAchievementInfo sFAchievementInfo;
        nhz nhz2 = new nhz(Boolean.FALSE, -1);
        boolean bl2 = false;
        if (n == -1) {
            if (this.fyz == -1) {
                nhv.aav(5, "SFQuestPersistenceInfo", "setActiveAchievement() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " Tried to deactivate an achievement although doesn't have one as active.");
                nhz2.bszv = Boolean.FALSE;
                nhz2.bszw = 6;
                return nhz2;
            }
            bl2 = this.bup();
            if (bl2) {
                this.fyz = -1;
                nhz2.bszv = Boolean.TRUE;
                nhz2.bszw = 5;
            } else {
                nhz2.bszv = Boolean.FALSE;
                nhz2.bszw = 7;
            }
            return nhz2;
        }
        if (!this.fyy.contains(n)) {
            nhv.aav(5, "SFQuestPersistenceInfo", "setActiveAchievement() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " tried to activate Achievement " + n + " With name " + SFGamelogicInfo.sby().dww(n));
            assert (false);
            nhz2.bszv = Boolean.FALSE;
            nhz2.bszw = 2;
            return nhz2;
        }
        String string = SFGamelogicInfo.sby().dww(n);
        if (string != null && (sFAchievementInfo = (SFAchievementInfo)SFGamelogicInfo.sem().get(string)) != null && (list = sFAchievementInfo.getReqAchievements()) != null) {
            for (String string2 : list) {
                int n2 = SFGamelogicInfo.sby().arm(string2);
                if (n2 == -1 || this.fyy.contains(n2)) continue;
                nhz2.bszv = Boolean.FALSE;
                nhz2.bszw = 1;
                return nhz2;
            }
        }
        if (!bl) {
            long l = this.MessageDelegator.kbz().getTimeInMillis();
            if (l - this.fzb < 86400000L) {
                nhz2.bszv = Boolean.FALSE;
                nhz2.bszw = 3;
                return nhz2;
            }
            bl2 = this.aju(n);
            if (bl2) {
                this.fzb = l;
                this.fyz = n;
                nhz2.bszv = Boolean.TRUE;
                nhz2.bszw = 0;
                return nhz2;
            }
            nhz2.bszv = Boolean.FALSE;
            nhz2.bszw = 4;
            return nhz2;
        }
        bl2 = this.aju(n);
        if (bl2) {
            nhz2.bszv = Boolean.FALSE;
            nhz2.bszw = 0;
            return nhz2;
        }
        nhz2.bszv = Boolean.FALSE;
        nhz2.bszw = 4;
        return nhz2;
    }

    private boolean bup() {
        List list;
        if (this.fyz == -1) {
            nhv.aav(5, "SFQuestPersistenceInfo", "removeBonusModifiers() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " Tried to deactivate an achievement although doesn't have one as active.");
            assert (false);
            return false;
        }
        if (this.buq() && (list = this.bur()) != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); ++i) {
                SFAchievementAttribute sFAchievementAttribute = (SFAchievementAttribute)list.get(i);
                String string = sFAchievementAttribute.getAttributeName();
                int n = SFAttributeTypes.ace(string);
                this.ajw(n);
            }
            return true;
        }
        return false;
    }

    private boolean aju(int n) {
        List list;
        if (this.fyz != -1 && !this.bup()) {
            nhv.aav(5, "SFQuestPersistenceInfo", "addBonusModifiers() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " Achievement " + this.bus() + " failed to remove modifiers.");
            return false;
        }
        int n2 = this.fyz;
        this.fyz = n;
        if (this.buq() && (list = this.bur()) != null && !list.isEmpty()) {
            for (int i = 0; i < list.size(); ++i) {
                SFAchievementAttribute sFAchievementAttribute = (SFAchievementAttribute)list.get(i);
                String string = sFAchievementAttribute.getAttributeName();
                float f = sFAchievementAttribute.getStaticAffect();
                int n3 = SFAttributeTypes.ace(string);
                this.aae(n3, f);
            }
            return true;
        }
        this.fyz = n2;
        return false;
    }

    private boolean buq() {
        String string = this.bus();
        if (string == null) {
            nhv.aav(5, "SFQuestPersistenceInfo", "checkActiveAchievement() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " Achievement DisplayName is null for achievement resource type " + this.fyz);
            assert (false);
            return false;
        }
        List list = this.bur();
        if (list == null || list.isEmpty()) {
            nhv.aav(5, "SFQuestPersistenceInfo", "checkActiveAchievement() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " Achievement " + string + " doesn't affect any attributes.");
            assert (false);
            return false;
        }
        for (int i = 0; i < list.size(); ++i) {
            SFAchievementAttribute sFAchievementAttribute = (SFAchievementAttribute)list.get(i);
            String string2 = sFAchievementAttribute.getAttributeName();
            int n = SFAttributeTypes.ace(string2);
            if (n != -1) continue;
            nhv.aav(5, "SFQuestPersistenceInfo", "checkActiveAchievement() Player " + String.valueOf(this.getGUID()) + " With Name " + this.fxz.awb() + " AttributeName " + string2 + " doesn't have a valid attribute type.");
            assert (false);
            return false;
        }
        return true;
    }

    public List bur() {
        if (this.fyz == -1) {
            return null;
        }
        String string = SFGamelogicInfo.sby().dww(this.fyz);
        if (string == null) {
            assert (false);
            return null;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)SFGamelogicInfo.sem().get(string);
        if (sFAchievementInfo == null) {
            assert (false);
            return null;
        }
        return sFAchievementInfo.getAttributesList();
    }

    public String bus() {
        if (this.fyz == -1) {
            return null;
        }
        String string = SFGamelogicInfo.sby().dww(this.fyz);
        if (string == null) {
            assert (false);
            return null;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)SFGamelogicInfo.sem().get(string);
        if (sFAchievementInfo == null) {
            assert (false);
            return null;
        }
        return sFAchievementInfo.getDisplayName();
    }

    public String ajv(int n) {
        if (n == -1) {
            return null;
        }
        String string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            assert (false);
            return null;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)SFGamelogicInfo.sem().get(string);
        if (sFAchievementInfo == null) {
            assert (false);
            return null;
        }
        return sFAchievementInfo.getDisplayName();
    }

    public long but() {
        return this.fzb;
    }

    public long buu() {
        return 86400000L - (this.MessageDelegator.kbz().getTimeInMillis() - this.fzb);
    }

    public void aap(long l) {
        this.fzb = l;
    }

    private void aae(int n, float f) {
        SFGUID sFGUID = this.ajx(n);
        azz[] azzArray = new azz[]{new azz()};
        azz azz2 = azzArray[0];
        azz2.aiu(sFGUID);
        azz2.abc(-2.0);
        azz2.aou(6);
        azz2.aiv(this.fxz.getGUID());
        azz2.aox(this.fxz.axs());
        azz2.apa(n);
        azz2.aov(2);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(n);
        assert (nfl2 != null);
        assert (nfl2.sau() != null);
        assert (nfl2.sau().length == 1);
        azz2.aot(nfl2.sau()[0].AttributeType);
        azz2.ack(f);
        azz2.acm(f);
        azz2.aoz(nfl2.getType());
        azz2.aoy(SFSkillConstants.whc);
        if (this.fxz.awu()) {
            gbd gbd2 = (gbd)this.fxz.getMessageDelegator().aap(5377, this.fxz.getGUID(), this.fxz.getGUID());
            gbd2.airo = true;
            gbd2.airp = azzArray;
            this.MessageDelegator.abd(gbd2);
        }
    }

    private void ajw(int n) {
        SFGUID[] sFGUIDArray = new SFGUID[]{this.ajx(n)};
        gbh gbh2 = (gbh)this.fxz.getMessageDelegator().aap(5379, this.fxz.getGUID(), this.fxz.getGUID());
        gbh2.nlw = sFGUIDArray;
        gbh2.airo = true;
        gbh2.xqc = null;
        this.MessageDelegator.abd(gbh2);
    }

    private SFGUID ajx(int n) {
        if (this.fzn.containsKey(n)) {
            return (SFGUID)this.fzn.get(n);
        }
        SFGUID sFGUID = this.fxz.getMessageDelegator().kbu();
        this.fzn.put(n, sFGUID);
        return sFGUID;
    }

    public boolean buv() {
        return !this.fzg.isEmpty() || !this.fyr.isEmpty() || !this.fys.isEmpty() || !this.fyq.isEmpty();
    }

    public Map buw() {
        return this.fzm;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fyv.setGUID(this.MessageDelegator.kbu());
        this.fyv.setMessageDelegator(this.MessageDelegator);
        this.MessageDelegator.aaa(this.fyv);
    }
}

