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
import org.apache.commons.collections.MultiHashMap;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementAttribute;
import spenefett.gamelogic.framework.object.interaction.quest.utils.SFAchievementInfo;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fiu
extends dun {
    private final Map gei = kvs.cgz();
    private final List fhf = kvs.cgy();
    private final Map gej = kvs.cgz();
    private final Map gek = kvs.cgz();
    private final Map gel = kvs.cgz();
    private final avt gem = new avt();
    private int gen = -1;
    private int geo = 0;
    private List gep = kvs.cgy();
    private int fmS = -1;
    private static final long geq = 86400000L;
    private long ger = 0L;
    private ixh ges = null;
    private boolean get = false;
    private final MultiHashMap geu = (MultiHashMap)kvs.cgE();
    private final Map gev = kvs.cgz();
    private final Map gew = kvs.cgz();
    private final Map gex = kvs.cgz();
    private final MultiHashMap gey = (MultiHashMap)kvs.cgE();
    private final MultiHashMap gez = (MultiHashMap)kvs.cgE();
    private final MultiHashMap geA = (MultiHashMap)kvs.cgE();
    private final MultiHashMap geB = (MultiHashMap)kvs.cgE();
    private final Map geC = kvs.cgz();
    private final Map bwp = kvs.cgz();
    private boolean geD = false;

    public void aPv() {
        this.ges = new ixh(this.gT, this.gei, this.gel, this.gem);
        this.ges.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.ges);
        this.ges.bLk();
    }

    public void aPw() {
        Map map2 = kvs.cgz();
        for (Map.Entry entry : this.gew.entrySet()) {
            Integer n2 = (Integer)entry.getValue();
            gms gms2 = (gms)this.gei.get(n2);
            int n3 = (Integer)gms2.fGJ;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
            if (sFComplexQuestDefinitionNew == null) {
                dkh.c(5, "SFQuestPersistentInfo", "validateQuestItems() Complex Definition for QuestID :" + n2);
                assert (false);
                continue;
            }
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
            if (sFSimpleQuestDefinitionNew == null) {
                dkh.c(5, "SFQuestPersistentInfo", "validateQuestItems() Complex Definition for QuestID :" + n2 + " And SubIndex :" + n3);
                assert (false);
                continue;
            }
            if (sFSimpleQuestDefinitionNew.Type != SFQuestDefinition$QuestTypes.DELIVERY_QUEST) continue;
            SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources;
            for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
                SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
                String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
                int n4 = hsj.bvJ().getType(string);
                if (map2.containsKey(n4)) {
                    int n5 = (Integer)map2.get(n4);
                    map2.put(n4, ++n5);
                    continue;
                }
                map2.put(n4, 1);
            }
        }
        if (this.gT.bQJ() && this.gT.cD() != null && this.gT.bQR() != null && this.gT.bQR().eR() != null && this.gT.bQR().eR().rK() != null && this.gT.bQR().eR().rK().ccY() != null) {
            fec fec2 = this.gT.bQR().eR().rK().ccY();
            assert (fec2 != null);
            if (fec2 != null) {
                fec2.l(map2);
            }
        } else {
            dkh.c(5, "SFQuestPersistentInfo", "validateQuestItems() PSO Object not ready!!!");
            return;
        }
        this.geD = true;
    }

    public void aPx() {
        if (!this.gew.isEmpty()) {
            for (SFGUID sFGUID : this.gew.keySet()) {
                SFGUID sFGUID2 = (SFGUID)this.gev.get(sFGUID);
                kgz kgz2 = (kgz)this.MessageDelegator.a(22789, this.gT.getGUID(), sFGUID2);
                this.MessageDelegator.w(kgz2);
            }
        }
    }

    /*
     * Could not resolve type clashes
     */
    public Map A(int[] nArray) {
        Map map2 = kvs.cgz();
        if (!this.get) {
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                int n2 = nArray[i2];
                hir hir2 = new hir(0, 3, 0L);
                map2.put(n2, hir2);
            }
            return map2;
        }
        for (int i3 = 0; i3 < nArray.length; ++i3) {
            Object object;
            Object object2;
            Object object32;
            int n3 = nArray[i3];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n3);
            String[] stringArray = null;
            int n4 = 0;
            if (sFComplexQuestDefinitionNew != null) {
                stringArray = sFComplexQuestDefinitionNew.FactionsRequired;
                n4 = sFComplexQuestDefinitionNew.RequiredSolvedQuestsNumber;
            }
            int n5 = 0;
            int n6 = -1;
            if (stringArray != null && stringArray.length > 0) {
                n6 = 8;
                for (Object object32 : stringArray) {
                    for (Integer n7 : this.fhf) {
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew2 = hsj.bwE().ql(n7);
                        if (sFComplexQuestDefinitionNew2 == null || !((String)object32).equalsIgnoreCase((String)(object2 = sFComplexQuestDefinitionNew2.FactionAvatar))) continue;
                        ++n5;
                    }
                }
            } else {
                n5 = this.fhf.size();
                n6 = 7;
            }
            if (n4 > n5) {
                object = new hir(0, n6, 0L);
                map2.put(n3, object);
                continue;
            }
            if (this.fhf.contains(n3)) {
                long l2;
                long l3;
                long l4;
                Long l5;
                object = hsj.bwE().ql(n3);
                if (((SFComplexQuestDefinitionNew)object).OneTimeOnly) {
                    hir hir3 = new hir(0, 3, 0L);
                    map2.put(n3, hir3);
                    continue;
                }
                if (((SFComplexQuestDefinitionNew)object).isAvailableEveryXTime() && (l5 = (Long)this.geC.get(((SFComplexQuestDefinitionNew)object).ID)) != null && (l4 = (l3 = ((SFComplexQuestDefinitionNew)object).getAvailabilityTimeWindow()) - (l2 = this.MessageDelegator.aKo().getTimeInMillis() - l5)) > 0L) {
                    hir hir4 = new hir(0, 11, l4);
                    map2.put(n3, hir4);
                    continue;
                }
            }
            if (this.gew.containsValue(n3)) {
                object = new hir(0, 4, 0L);
                map2.put(n3, object);
                continue;
            }
            if (this.gej.containsKey(n3)) {
                object = new hir(0, 0, 0L);
                map2.put(n3, object);
                continue;
            }
            if (this.gek.containsKey(n3)) {
                object = new hir(0, 1, 0L);
                map2.put(n3, object);
                continue;
            }
            if (sFComplexQuestDefinitionNew != null) {
                boolean bl2 = sFComplexQuestDefinitionNew.SolvedQuestsRequirementSelective;
                int[] nArray2 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
                if (nArray2 != null && nArray2.length != 0) {
                    int n8 = 0;
                    object32 = nArray2;
                    int n9 = ((Object)object32).length;
                    for (int i4 = 0; i4 < n9; ++i4) {
                        Object object4 = object32[i4];
                        if (!this.fhf.contains((int)object4)) continue;
                        ++n8;
                    }
                    if (!bl2 && n8 != nArray2.length) {
                        object32 = new hir(0, 5, 0L);
                        map2.put(n3, object32);
                        continue;
                    }
                    if (bl2 && n8 == 0 && nArray2.length != 0) {
                        object32 = new hir(0, 5, 0L);
                        map2.put(n3, object32);
                        continue;
                    }
                }
            }
            boolean bl3 = false;
            if (sFComplexQuestDefinitionNew != null && sFComplexQuestDefinitionNew.TrainingQuest) {
                for (Integer n10 : this.gew.values()) {
                    object32 = hsj.bwE().ql(n10);
                    if (object32 == null || !((SFComplexQuestDefinitionNew)object32).TrainingQuest) continue;
                    hir hir5 = new hir(0, 9, 0L);
                    map2.put(n3, hir5);
                    bl3 = true;
                    break;
                }
                if (bl3) continue;
            }
            int n11 = 0;
            if (sFComplexQuestDefinitionNew != null && sFComplexQuestDefinitionNew.TrainingQuest) {
                Iterator iterator = this.fhf.iterator();
                while (iterator.hasNext()) {
                    int n12 = (Integer)iterator.next();
                    SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew3 = hsj.bwE().ql(n12);
                    if (sFComplexQuestDefinitionNew3 == null || !sFComplexQuestDefinitionNew3.TrainingQuest) continue;
                    String string = sFComplexQuestDefinitionNew3.TileLocation;
                    String string2 = sFComplexQuestDefinitionNew.TileLocation;
                    if (string == null || string2 == null || string.equalsIgnoreCase(string2)) continue;
                    object2 = new hir(0, 9, 0L);
                    map2.put(n3, object2);
                    n11 = 1;
                    break;
                }
                if (n11 != 0) continue;
            }
            if (!this.gem.Fw() && this.aX(n3, -1)) {
                hir hir6 = new hir(0, 6, 0L);
                map2.put(n3, hir6);
                continue;
            }
            hir hir7 = new hir(0, 2, 0L);
            map2.put(n3, hir7);
        }
        return map2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        block0 : switch (n2) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n3 = lpv2.lqO;
                int n4 = lpv2.aXI;
                switch (n3) {
                    case 10244: {
                        break block0;
                    }
                }
                break;
            }
            case 10262: 
            case 11786: 
            case 11791: {
                if (this.get) break;
                this.ges.receiveMessage(sFMessageBase);
                break;
            }
            case 10264: {
                this.a((dlt)sFMessageBase);
                break;
            }
            case 10269: {
                this.a((iqz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(dlt dlt2) {
        lhi lhi2 = (lhi)this.MessageDelegator.a(10265, this.gT.getGUID(), dlt2.cC());
        this.MessageDelegator.a(dlt2, lhi2);
        switch (dlt2.aqZ()) {
            case 1: {
                lhi2.F(this.aPI());
                this.MessageDelegator.w(lhi2);
                break;
            }
            case 2: {
                lhi2.F(this.aPG());
                this.MessageDelegator.w(lhi2);
                break;
            }
            case 3: {
                lhi2.F(this.aPK());
                this.MessageDelegator.w(lhi2);
                break;
            }
            case 4: {
                lhi2.F(this.je(dlt2.ara()));
                this.MessageDelegator.w(lhi2);
                break;
            }
            case 5: {
                int n2 = hsj.bwE().hU(dlt2.ara());
                if (this.gei.containsKey(n2)) {
                    gms gms2 = (gms)this.gei.get(n2);
                    lhi2.fM((String)gms2.fGI);
                    lhi2.setLevel((Integer)gms2.fGJ);
                }
                this.MessageDelegator.w(lhi2);
                break;
            }
            case 10: {
                int n3 = hsj.bwE().hU(dlt2.ara());
                if (this.gei.containsKey(n3) || this.fhf.contains(n3)) {
                    lhi2.ljj = new int[]{n3};
                }
                this.MessageDelegator.w(lhi2);
                break;
            }
            case 6: {
                boolean bl2;
                ckg.dHr = bl2 = Boolean.parseBoolean(dlt2.ara());
                lhi2.F(new String[]{String.valueOf(ckg.dHr)});
                this.MessageDelegator.w(lhi2);
                break;
            }
            case 8: 
            case 9: {
                this.a(dlt2, lhi2);
                break;
            }
            case 7: {
                this.b(dlt2, lhi2);
                break;
            }
            default: {
                assert (false) : "Unknown questinfomethod";
                break;
            }
        }
    }

    private void a(dlt dlt2, lhi lhi2) {
        int n2;
        Object object22;
        this.MessageDelegator.a(dlt2, lhi2);
        if (this.fhf.isEmpty() && this.gew.isEmpty()) {
            this.MessageDelegator.w(lhi2);
            return;
        }
        ArrayList arrayList = kvs.cgy();
        int n3 = dlt2.aqZ();
        switch (n3) {
            case 8: {
                if (this.gew.isEmpty()) {
                    this.MessageDelegator.w(lhi2);
                    return;
                }
                arrayList.addAll(this.gew.values());
                break;
            }
            case 9: {
                if (this.fhf.isEmpty()) {
                    this.MessageDelegator.w(lhi2);
                    return;
                }
                arrayList.addAll(this.fhf);
            }
        }
        Map map2 = kvs.Im(10);
        for (Object object22 : arrayList) {
            int n4;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql((Integer)object22);
            Object object3 = null;
            if (sFComplexQuestDefinitionNew != null) {
                object3 = sFComplexQuestDefinitionNew.FactionAvatar;
            }
            if (object3 == null || !hsj.bwN().containsKey(((String)object3).replace("r_", "")) || (n4 = hsj.bvJ().getType((String)object3)) == -1) continue;
            if (!map2.containsKey(n4)) {
                map2.put(n4, 1);
                continue;
            }
            n2 = (Integer)map2.get(n4);
            map2.put(n4, ++n2);
        }
        Object object4 = new int[map2.size()];
        object22 = new int[map2.size()];
        int n5 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            n2 = (Integer)entry.getKey();
            int n6 = (Integer)entry.getValue();
            object4[n5] = n2;
            object22[n5] = n6;
            ++n5;
        }
        lhi2.lji = (int[])object4;
        lhi2.ljj = (int[])object22;
        this.MessageDelegator.w(lhi2);
    }

    private void a(iqz iqz2) {
        Object object;
        int n2;
        ltt ltt2 = (ltt)this.MessageDelegator.a(10270, this.gT.getGUID(), iqz2.cC());
        this.MessageDelegator.a(iqz2, ltt2);
        if (this.fhf.isEmpty()) {
            this.MessageDelegator.w(ltt2);
            return;
        }
        String string = iqz2.evy;
        if (string == null) {
            this.MessageDelegator.w(ltt2);
            return;
        }
        string = "r_" + string;
        ArrayList arrayList = kvs.Il(0);
        int n3 = 0;
        for (int i2 = 0; i2 < this.fhf.size(); ++i2) {
            n2 = (Integer)this.fhf.get(i2);
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
            object = "";
            if (sFComplexQuestDefinitionNew != null) {
                object = sFComplexQuestDefinitionNew.FactionAvatar;
            }
            if (!string.equalsIgnoreCase((String)object)) continue;
            arrayList.add(n2);
            ++n3;
        }
        if (arrayList.isEmpty()) {
            this.MessageDelegator.w(ltt2);
            return;
        }
        int[] nArray = new int[arrayList.size()];
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            nArray[n2] = (Integer)arrayList.get(n2);
        }
        n2 = iqz2.SU;
        if (n2 > n3 || n2 < 0) {
            n2 = 0;
        }
        int n4 = 0;
        n4 = iqz2.SV + n2 <= n3 ? iqz2.SV : iqz2.SV - (iqz2.SV - (n3 - n2));
        object = new int[n4];
        try {
            System.arraycopy(nArray, n2, object, 0, n4);
        }
        catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            dkh.c(5, "SFQuestPersistenceInfo", "handleQuestFactionQuestsRequestMessage() Out of Range StartFromIndex [" + n2 + "] Counter [" + n3 + "] ArraySize [" + n4 + "]");
            assert (false);
            object = null;
        }
        ltt2.lup = (int[])object;
        ltt2.luo = n3;
        this.MessageDelegator.w(ltt2);
    }

    private void b(dlt dlt2, lhi lhi2) {
        int n2;
        Object object;
        Serializable serializable2;
        ArrayList arrayList;
        if (this.gew.isEmpty()) {
            this.MessageDelegator.w(lhi2);
            return;
        }
        String string = dlt2.arb();
        boolean bl2 = string != null && hsj.bwN().containsKey(string);
        int n3 = this.jd(string);
        int[] nArray = null;
        if (bl2) {
            arrayList = kvs.cgy();
            for (Serializable serializable2 : this.gew.values()) {
                object = hsj.bwE().ql((Integer)serializable2);
                if (object == null || !((SFComplexQuestDefinitionNew)object).FactionAvatar.contains(string)) continue;
                arrayList.add(serializable2);
            }
            nArray = new int[arrayList.size()];
            this.aPH();
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                nArray[i2] = (Integer)arrayList.get(i2);
            }
        } else {
            nArray = this.aPH();
        }
        arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        serializable2 = kvs.cgy();
        object = kvs.cgy();
        block6: for (int i3 = 0; i3 < nArray.length; ++i3) {
            n2 = nArray[i3];
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
            if (sFComplexQuestDefinitionNew == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "handleQuestInfoRequestMessageDetails() SFComplexQuestDefinition null for QuestID :" + n2 + " for player :" + this.gT.getGUID());
                assert (false);
                continue;
            }
            gms gms2 = (gms)this.gei.get(n2);
            if (gms2 == null) {
                assert (false);
                continue;
            }
            object.add(nArray[i3]);
            int n4 = (Integer)gms2.fGJ;
            arrayList.add(n4);
            arrayList2.add(gms2.fGI);
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n4);
            if (sFSimpleQuestDefinitionNew == null) {
                assert (false);
                continue;
            }
            switch (sFSimpleQuestDefinitionNew.Type) {
                case CREATE_OBJECT_QUEST: 
                case USE_SKILL_ON_OBJECT_QUEST: 
                case KILL_QUEST: {
                    int n5;
                    int n6;
                    Object object2 = (List)this.gel.get(n2);
                    if (object2 == null) continue block6;
                    la la2 = new la();
                    la2.ResourceTypes = new int[object2.size()];
                    la2.rl = new int[object2.size()];
                    la2.rk = n2;
                    for (n6 = 0; n6 < object2.size(); ++n6) {
                        gms gms3 = (gms)object2.get(n6);
                        n5 = (Integer)gms3.fGI;
                        int n7 = (Integer)gms3.fGJ;
                        la2.ResourceTypes[n6] = n5;
                        la2.rl[n6] = n7;
                    }
                    serializable2.add(la2);
                    continue block6;
                }
                case GATHER_QUEST: {
                    int n5;
                    int n6;
                    Object object2 = sFSimpleQuestDefinitionNew.getTargetedTypes();
                    la la2 = new la();
                    la2.ResourceTypes = new int[((int[])object2).length];
                    la2.rl = new int[((int[])object2).length];
                    la2.rk = n2;
                    for (n6 = 0; n6 < ((Object)object2).length; ++n6) {
                        Object object3 = object2[n6];
                        n5 = 0;
                        if (this.gT.bQR() != null && this.gT.bQR().eR() != null && this.gT.bQR().eR().rK() != null && this.gT.bQR().eR().rK().ccY() != null) {
                            n5 = this.gT.bQR().eR().rK().ccY().u((int)object3, true);
                        }
                        la2.ResourceTypes[n6] = (int)object3;
                        la2.rl[n6] = n5;
                    }
                    serializable2.add(la2);
                    continue block6;
                }
            }
        }
        int[] nArray2 = new int[arrayList.size()];
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            nArray2[n2] = (Integer)arrayList.get(n2);
        }
        int[] nArray3 = new int[object.size()];
        for (int i4 = 0; i4 < object.size(); ++i4) {
            nArray3[i4] = (Integer)object.get(i4);
        }
        lhi2.ljd = nArray3;
        lhi2.lje = nArray2;
        lhi2.ljf = arrayList2.toArray(new String[arrayList2.size()]);
        lhi2.ljg = serializable2.toArray(new la[serializable2.size()]);
        lhi2.ljh = n3;
        this.MessageDelegator.w(lhi2);
    }

    private int jd(String string) {
        int n2 = 0;
        if (string == null || string.trim().equals("")) {
            return this.fhf.size();
        }
        for (int i2 = 0; i2 < this.fhf.size(); ++i2) {
            int n3 = (Integer)this.fhf.get(i2);
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n3);
            String string2 = "";
            if (sFComplexQuestDefinitionNew != null) {
                string2 = sFComplexQuestDefinitionNew.FactionAvatar;
            }
            if (!string2.contains(string)) continue;
            ++n2;
        }
        return n2;
    }

    public SFGUID ti(int n2) {
        if (this.gew.isEmpty()) {
            dkh.c(5, "SFQuestPersistenceInfo", "getActiveComplexQuestGUID() Quest [" + n2 + "] Doesn't Exist In Active Quest Map.");
            dkh.c(5, "SFQuestPersistenceInfo", "getActiveComplexQuestGUID() Active Quest Map is empty.");
            return null;
        }
        for (SFGUID sFGUID : this.gew.keySet()) {
            Integer n3 = (Integer)this.gew.get(sFGUID);
            if (n3 != n2) continue;
            return sFGUID;
        }
        dkh.c(5, "SFQuestPersistenceInfo", "getActiveComplexQuestGUID() Quest [" + n2 + "] Doesn't Exist In Active Quest Map");
        return null;
    }

    public SFGUID tj(int n2) {
        if (this.gew.isEmpty()) {
            dkh.c(5, "SFQuestPersistenceInfo", "getComplexQuestVendorGUID() Quest [" + n2 + "] Doesn't Exist In Active Quest Map.");
            dkh.c(5, "SFQuestPersistenceInfo", "getComplexQuestVendorGUID() Active Quest Map is empty.");
            return null;
        }
        for (SFGUID sFGUID : this.gew.keySet()) {
            Integer n3 = (Integer)this.gew.get(sFGUID);
            if (n3 != n2) continue;
            return (SFGUID)this.gev.get(sFGUID);
        }
        dkh.c(5, "SFQuestPersistenceInfo", "getComplexQuestVendorGUID() Quest [" + n2 + "] Is Not Registered With Any Vendor");
        return null;
    }

    public void a(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        if (!this.gew.containsKey(sFGUID2)) {
            dkh.c(5, "SFQuestPersistenceInfo", "addTargetQuest() there is no active quest with GUID " + sFGUID2 + " For Player " + this.gT.getGUID() + " From Vendor " + sFGUID3);
            return;
        }
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (sFGUID3 != null);
        gms gms2 = new gms(sFGUID2, sFGUID3);
        this.geu.put(sFGUID, gms2);
    }

    public boolean b(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        if (this.geu.isEmpty()) {
            return false;
        }
        gms gms2 = new gms(sFGUID2, sFGUID3);
        if (this.geu.remove(sFGUID, gms2) == null) {
            dkh.c(0, "SFQuestPersistenceInfo", "removeTargetQuest() Target Vendor " + sFGUID + " is not registered as a target quest vendor for player " + this.gT.getGUID());
            return false;
        }
        return true;
    }

    public boolean gU(SFGUID sFGUID) {
        return this.geu.containsKey(sFGUID);
    }

    public Collection gV(SFGUID sFGUID) {
        if (!this.geu.containsKey(sFGUID)) {
            return null;
        }
        return this.geu.getCollection(sFGUID);
    }

    public void d(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        Integer n3 = (Integer)this.gew.get(sFGUID);
        if (n3 == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "addKillTargetQuest() there is no active quest with GUID " + sFGUID + " For Player " + this.gT.getGUID() + " From Vendor " + sFGUID2);
            return;
        }
        gms gms2 = new gms(sFGUID, sFGUID2);
        this.gey.put((Object)n2, gms2);
        this.a(n3, n2, SFQuestDefinition$QuestTypes.KILL_QUEST);
    }

    public boolean e(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        gms gms2 = new gms(sFGUID, sFGUID2);
        if (this.gey.remove(n2, gms2) != null) {
            return true;
        }
        dkh.c(5, "SFQuestPersistenceInfo", "removeKillTargetQuest()  TargetResourceType :" + n2 + " Exist As An Entry But QuestGUID " + sFGUID + " And QuestGiverGuid " + sFGUID2 + " Are Not Binded With It For Player " + this.gT.getGUID());
        return false;
    }

    public List b(int n2, SFVector3 sFVector3) {
        if (this.gey.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry entry : this.gey.entrySet()) {
            Integer n3 = (Integer)entry.getKey();
            ArrayList arrayList2 = (ArrayList)entry.getValue();
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            block1: for (gms gms2 : arrayList2) {
                SFGUID sFGUID = (SFGUID)gms2.fGI;
                Integer n4 = (Integer)this.gew.get(sFGUID);
                gms gms3 = (gms)this.gei.get(n4);
                if (gms3 == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "isAKillTarget() There is no entry for : " + n4 + " for player :" + this.gT.getGUID());
                    assert (false);
                    return arrayList;
                }
                Integer n5 = (Integer)gms3.fGJ;
                if (n5 == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "isAKillTarget() can not happen.Player :" + this.gT.getGUID());
                    assert (false);
                    return arrayList;
                }
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n4);
                if (sFComplexQuestDefinitionNew == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "isAKillTarget() Invalid quest with id:" + n4 + " for Player :" + this.gT.getGUID());
                    assert (false);
                    return arrayList;
                }
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n5);
                if (sFSimpleQuestDefinitionNew == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "isAKillTarget() Invalid sub quest index : " + n5 + " for quest with id:" + n4 + " for Player :" + this.gT.getGUID());
                    assert (false);
                    return arrayList;
                }
                if (sFSimpleQuestDefinitionNew.LinkedSpawnpoints) {
                    List list = sFSimpleQuestDefinitionNew.getSpawnPointMarkers();
                    assert (list != null && !list.isEmpty());
                    if (list == null) continue;
                    for (fbw fbw2 : list) {
                        if (!SFVector3.isWithinAreaOfInterest(sFVector3, fbw2.Radius, fbw2.Position)) continue;
                        arrayList.add(new hir(gms2.fGI, gms2.fGJ, 0));
                        this.a(n2, n4, SFQuestDefinition$QuestTypes.KILL_QUEST, 1);
                        continue block1;
                    }
                    continue;
                }
                arrayList.add(new hir(gms2.fGI, gms2.fGJ, 0));
                this.a(n2, n4, SFQuestDefinition$QuestTypes.KILL_QUEST, 1);
            }
        }
        return arrayList;
    }

    public void c(int n2, int n3, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n3 > 0);
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        Integer n4 = (Integer)this.gew.get(sFGUID);
        if (n4 == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "addSourceObjectAndTargetObject() there is no active quest with GUID " + sFGUID + " For Player " + this.gT.getGUID() + " From Vendor " + sFGUID2);
            return;
        }
        hir hir2 = new hir(n3, sFGUID, sFGUID2);
        this.gez.put((Object)n2, hir2);
        this.a(n4, n3, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST);
    }

    public boolean d(int n2, int n3, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (n3 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        hir hir2 = new hir(n3, sFGUID, sFGUID2);
        if (this.gez.remove(n2, hir2) != null) {
            return true;
        }
        dkh.c(5, "SFQuestPersistenceInfo", "removeSourceObjectAndTargetObject() COULD NOT Removed RsType : " + n3 + " QuestGUID " + sFGUID + " QuestGiverGuid " + sFGUID2 + " For Player " + this.gT.getGUID());
        return false;
    }

    public List a(int n2, int n3, SFVector3 sFVector3) {
        if (this.gez.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry entry : this.gez.entrySet()) {
            Integer n4 = (Integer)entry.getKey();
            if (!hsj.bvK().isDescendant(n2, n4)) continue;
            ArrayList arrayList2 = (ArrayList)entry.getValue();
            for (hir hir2 : arrayList2) {
                Integer n5 = (Integer)hir2.fGI;
                if (!hsj.bvJ().isDescendant(n3, n5)) continue;
                SFGUID sFGUID = (SFGUID)hir2.fGJ;
                Integer n6 = (Integer)this.gew.get(sFGUID);
                gms gms2 = (gms)this.gei.get(n6);
                if (gms2 == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() There is no entry for quest id : " + n6 + " and for Player " + this.gT.getGUID());
                    assert (false);
                    continue;
                }
                Integer n7 = (Integer)gms2.fGJ;
                if (n7 == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() Invalid entry for : " + n6 + " and for Player " + this.gT.getGUID());
                    assert (false);
                    continue;
                }
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n6);
                if (sFComplexQuestDefinitionNew == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() There is no quest Definition for : " + n6 + " and for Player " + this.gT.getGUID());
                    assert (false);
                    continue;
                }
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n7);
                if (sFComplexQuestDefinitionNew == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() There is no sub quest Definition for index :" + n7 + " and for quest id :" + n6 + " and for Player " + this.gT.getGUID());
                    assert (false);
                    continue;
                }
                if (sFSimpleQuestDefinitionNew.LinkedSpawnpoints) {
                    List list = sFSimpleQuestDefinitionNew.getSpawnPointMarkers();
                    assert (list != null && !list.isEmpty());
                    if (list == null) continue;
                    for (fbw fbw2 : list) {
                        if (SFVector3.isWithinAreaOfInterest(sFVector3, fbw2.Radius, fbw2.Position)) {
                            this.a(n3, n6, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST, 1);
                            arrayList.add(new hir(hir2.fGJ, hir2.fGK, 0));
                            continue;
                        }
                        dkh.c(5, "SFQuestPersistenceInfo", "getSkillTargetObjects() Target Position : " + sFVector3 + " Marker Position " + fbw2.Position + " Marker Radius " + fbw2.Radius);
                    }
                    continue;
                }
                this.a(n3, n6, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST, 1);
                arrayList.add(new hir(hir2.fGJ, hir2.fGK, 0));
            }
        }
        return arrayList;
    }

    public void f(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        Integer n3 = (Integer)this.gew.get(sFGUID);
        if (n3 == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "addCreateObject() there is no active quest with GUID " + sFGUID + " For Player " + this.gT.getGUID() + " From Vendor " + sFGUID2);
            return;
        }
        gms gms2 = new gms(sFGUID, sFGUID2);
        this.geB.put((Object)n2, gms2);
        this.a(n3, n2, SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST);
    }

    public boolean g(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        gms gms2 = new gms(sFGUID, sFGUID2);
        if (this.geB.remove(n2, gms2) != null) {
            return true;
        }
        dkh.c(5, "SFQuestPersistenceInfo", "removeCreateObject() COULD NOT REMOVED RSType " + n2 + " QuestGUID  " + sFGUID + " QuestGiverGuid " + sFGUID2 + " For Player " + this.gT.getGUID());
        return false;
    }

    public List aW(int n2, int n3) {
        if (this.geB.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry entry : this.geB.entrySet()) {
            Integer n4 = (Integer)entry.getKey();
            ArrayList arrayList2 = (ArrayList)entry.getValue();
            if (!hsj.bvJ().isDescendant(n2, n4)) continue;
            for (gms gms2 : arrayList2) {
                SFGUID sFGUID = (SFGUID)gms2.fGI;
                Integer n5 = (Integer)this.gew.get(sFGUID);
                if (n5 == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "getCreateObjects() There is no entry for quest guid :" + sFGUID);
                    assert (false);
                    return arrayList;
                }
                this.a(n2, n5, SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST, n3);
                Collection collection = this.geB.getCollection(n4);
                for (gms gms3 : collection) {
                    arrayList.add(new hir(gms3.fGI, gms3.fGJ, 0));
                }
            }
        }
        return arrayList;
    }

    public void h(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        if (!this.gew.containsKey(sFGUID)) {
            dkh.c(5, "SFQuestPersistenceInfo", "addGatherObject() there is no active quest with GUID " + sFGUID + " For Player " + this.gT.getGUID() + " From Vendor " + sFGUID2);
            return;
        }
        gms gms2 = new gms(sFGUID, sFGUID2);
        this.geA.put((Object)n2, gms2);
    }

    public boolean i(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        gms gms2 = new gms(sFGUID, sFGUID2);
        if (this.geA.remove(n2, gms2) != null) {
            return true;
        }
        dkh.c(5, "SFQuestPersistenceInfo", "removeGatherObject()  TargetResourceType :" + n2 + " QuestGUID " + sFGUID + " QuestGiverGuid " + sFGUID2 + " For Player " + this.gT.getGUID());
        return false;
    }

    public List tk(int n2) {
        if (this.geA.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        Iterator iterator = this.geA.keySet().iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            if (!hsj.bvJ().isDescendant(n2, n3)) continue;
            Collection collection = this.geA.getCollection(n3);
            for (gms gms2 : collection) {
                arrayList.add(new hir(gms2.fGI, gms2.fGJ, n3));
            }
        }
        return arrayList;
    }

    private void a(int n2, int n3, SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes, int n4) {
        if (!this.gel.containsKey(n3)) {
            dkh.c(5, "SFQuestPersistenceInfo", "increaseTargerCounter() Checking Target ResourceType: " + n2 + " for player :" + this.gT.getGUID() + " QUEST NOT IN TARGETS LIST");
            dkh.c(5, "SFQuestPersistenceInfo", "increaseTargerCounter() RECREATE THE ENTRY");
            ArrayList arrayList = kvs.cgy();
            this.gel.put(n3, arrayList);
        }
        for (Integer n5 : this.gel.keySet()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew;
            if (n3 != n5) continue;
            List list = (List)this.gel.get(n5);
            if (list == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "increaseTargerCounter() No REGISTERED TARGETS For QUEST :" + n3 + " AND PLAYER " + this.gT.getGUID() + " RECREATE TARGET LIST.");
                list = kvs.cgy();
            }
            if ((sFComplexQuestDefinitionNew = hsj.bwE().ql(n5)) == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "increaseTargerCounter()  Player " + this.gT.getGUID() + " Quest " + n5 + " Quest Removed!!!??? CAN NOT HAPPEN.");
                assert (false);
                return;
            }
            gms gms2 = (gms)this.gei.get(n5);
            if (gms2 == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "increaseTargerCounter()  There is no entry for quest id :" + n5 + " and for player:" + this.gT.getGUID());
                assert (false);
                return;
            }
            int n6 = (Integer)gms2.fGJ;
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n6);
            if (sFSimpleQuestDefinitionNew == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "increaseTargerCounter()   Player " + this.gT.getGUID() + " Quest " + n5 + " SubIndex " + n6);
                assert (false);
                return;
            }
            boolean bl2 = false;
            for (int i2 = 0; i2 < list.size(); ++i2) {
                gms gms3 = (gms)list.get(i2);
                if (!hsj.bvJ().isDescendant(n2, (Integer)gms3.fGI)) continue;
                gms3.fGJ = (Integer)gms3.fGJ + n4;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            dkh.c(5, "SFQuestPersistenceInfo", "increaseTargerCounter() Target Resource Type COULDN'T FOUND : " + n2 + " For QUEST :" + n3 + " AND PLAYER " + this.gT.getGUID());
            list.add(new gms(n2, 1));
        }
    }

    private void a(Integer n2, int n3, SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes) {
        if (this.gel.containsKey(n2)) {
            List list = (List)this.gel.get(n2);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                gms gms2 = (gms)list.get(i2);
                int n4 = (Integer)gms2.fGI;
                if (n4 != n3) continue;
                return;
            }
            list.add(new gms(n3, 0));
            return;
        }
        ArrayList arrayList = kvs.cgy();
        arrayList.add(new gms(n3, 0));
        this.gel.put(n2, arrayList);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void a(SFGUID sFGUID, int n2, SFGUID sFGUID2, String string, boolean bl2, int n3) {
        block11: {
            block12: {
                long l2;
                long l3;
                long l4;
                Object object;
                assert (!this.gew.containsKey(sFGUID));
                assert (!this.gew.containsValue(n2));
                assert (!this.gev.containsKey(sFGUID));
                assert (!this.gex.containsKey(sFGUID));
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
                if (sFComplexQuestDefinitionNew == null) {
                    dkh.c(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n2 + " is a not a valid quest.");
                    dkh.c(5, "SFQuestPersistenceInfo", "addActiveQuest() PSOGUID :" + this.gT.getGUID());
                    cuu cuu2 = (cuu)this.MessageDelegator.a(10244, this.gT.getGUID(), sFGUID2);
                    cuu2.eQ(sFGUID);
                    cuu2.gX(n2);
                    cuu2.mw(n3);
                    cuu2.eR(sFGUID2);
                    cuu2.mv(9);
                    cuu2.fM(string);
                    this.MessageDelegator.w(cuu2);
                    return;
                }
                if (sFComplexQuestDefinitionNew.AvailabilityTimeWindow > 0L && (object = (Long)this.geC.get(n2)) != null && (l4 = (l3 = sFComplexQuestDefinitionNew.getAvailabilityTimeWindow()) - (l2 = this.MessageDelegator.aKo().getTimeInMillis() - (Long)object)) > 0L) {
                    dkh.c(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n2 + " is a quest with time window availability. It will be available again in :" + l4 + " milliseconds");
                    dkh.c(5, "SFQuestPersistenceInfo", "addActiveQuest() PSOGUID :" + this.gT.getGUID());
                    cuu cuu3 = (cuu)this.MessageDelegator.a(10244, this.gT.getGUID(), sFGUID2);
                    cuu3.eQ(sFGUID);
                    cuu3.gX(n2);
                    cuu3.mw(n3);
                    cuu3.eR(sFGUID2);
                    cuu3.mv(9);
                    cuu3.fM(string);
                    this.MessageDelegator.w(cuu3);
                    return;
                }
                if (!this.aX(n2, 0)) break block11;
                if (this.gem.Fw()) break block12;
                if (this.gem.gh(n2)) {
                    if (this.gem.isActive()) {
                        this.aPC();
                    }
                    break block11;
                } else {
                    dkh.c(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n2 + " is a time limit quest but we have already one.");
                    dkh.c(5, "SFQuestPersistenceInfo", "addActiveQuest() PSOGUID :" + this.gT.getGUID());
                    if (this.gei.remove(n2) != null) {
                        dkh.c(5, "SFQuestPersistenceInfo", "addActiveQuest() Quest   :" + n2 + " removed from persistence.");
                    }
                    object = (cuu)this.MessageDelegator.a(10244, this.gT.getGUID(), sFGUID2);
                    ((cuu)object).eQ(sFGUID);
                    ((cuu)object).gX(n2);
                    ((cuu)object).mw(n3);
                    ((cuu)object).eR(sFGUID2);
                    ((cuu)object).mv(9);
                    ((cuu)object).fM(string);
                    this.MessageDelegator.w((SFMessageBase)object);
                    return;
                }
            }
            this.gem.D(n2, 0);
            this.aPC();
        }
        this.gew.put(sFGUID, n2);
        this.gei.put(n2, new gms(string, n3));
        this.gev.put(sFGUID, sFGUID2);
        if (bl2) {
            this.gex.put(sFGUID, sFGUID2);
        }
    }

    public void tl(int n2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew;
        this.gen = n2;
        if (!this.fhf.contains(n2)) {
            this.fhf.add(n2);
        }
        if ((sFComplexQuestDefinitionNew = hsj.bwE().ql(n2)) != null && sFComplexQuestDefinitionNew.AvailabilityTimeWindow > 0L) {
            if (this.geC.containsKey(n2)) {
                // empty if block
            }
            this.geC.put(n2, this.MessageDelegator.aKo().getTimeInMillis());
        }
    }

    private boolean aX(int n2, int n3) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
        if (sFComplexQuestDefinitionNew == null) {
            return false;
        }
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        if (n3 != -1) {
            return ((SFSimpleQuestDefinitionNew)list.get(n3)).isATimeLimitQuest();
        }
        for (int i2 = 0; i2 < list.size(); ++i2) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)list.get(i2);
            if (!sFSimpleQuestDefinitionNew.isATimeLimitQuest()) continue;
            return true;
        }
        return false;
    }

    public void aY(int n2, int n3) {
        gms gms2 = (gms)this.gei.get(n2);
        if (gms2 == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "setComplexQuestSubQuestActiveIndex() Quest [" + n2 + "] Doesn't Exist In Quest Map");
            assert (false) : "setComplexQuestSubQuestActiveIndex() Quest [" + n2 + "] Doesn't Exist In Quest Map";
            return;
        }
        gms2.fGJ = n3;
        if (this.gem.gh(n2)) {
            this.gem.reset();
        }
        if (this.gel.remove(n2) != null) {
            // empty if block
        }
        if (this.aX(n2, n3)) {
            assert (this.gem.Fw());
            this.gem.D(n2, n3);
            this.aPC();
        }
    }

    private void aPy() {
        this.gev.clear();
        this.gei.clear();
        this.gel.clear();
        this.geB.clear();
        this.geA.clear();
        this.gey.clear();
        this.gez.clear();
        this.gem.reset();
    }

    public boolean tm(int n2) {
        if (this.gew.isEmpty()) {
            this.aPy();
            return false;
        }
        Iterator iterator = this.gew.keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID;
            SFGUID sFGUID2;
            Object object;
            int n3;
            Object object2;
            Integer n4;
            Object object3;
            SFGUID sFGUID3 = (SFGUID)iterator.next();
            int n5 = (Integer)this.gew.get(sFGUID3);
            if (n5 != n2) continue;
            iterator.remove();
            if (this.gem.gh(n2)) {
                if (this.gem.isActive()) {
                    this.aPD();
                }
                this.gem.reset();
            }
            if (!this.gex.isEmpty()) {
                Iterator iterator2 = this.gex.keySet().iterator();
                while (iterator2.hasNext()) {
                    object3 = (SFGUID)iterator2.next();
                    if (!((SFGUID)object3).equals(sFGUID3)) continue;
                    iterator2.remove();
                }
            }
            boolean bl2 = false;
            if (!this.geA.isEmpty()) {
                object3 = this.geA.keySet().iterator();
                block2: while (object3.hasNext()) {
                    n4 = (Integer)object3.next();
                    object2 = (List)this.geA.get(n4);
                    if (object2 == null) continue;
                    for (n3 = 0; n3 < object2.size(); ++n3) {
                        object = (gms)object2.get(n3);
                        sFGUID2 = (SFGUID)((gms)object).fGI;
                        sFGUID = (SFGUID)((gms)object).fGJ;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl2 = true;
                        if (object2.size() == 1) {
                            object3.remove();
                            continue block2;
                        }
                        object2.remove(n3);
                        continue block2;
                    }
                }
            }
            if (!this.gey.isEmpty() && !bl2) {
                object3 = this.gey.keySet().iterator();
                block4: while (object3.hasNext()) {
                    n4 = (Integer)object3.next();
                    object2 = (List)this.gey.get(n4);
                    if (object2 == null) continue;
                    for (n3 = 0; n3 < object2.size(); ++n3) {
                        object = (gms)object2.get(n3);
                        sFGUID2 = (SFGUID)((gms)object).fGI;
                        sFGUID = (SFGUID)((gms)object).fGJ;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl2 = true;
                        if (object2.size() == 1) {
                            object3.remove();
                            continue block4;
                        }
                        object2.remove(n3);
                        continue block4;
                    }
                }
            }
            if (!this.gel.isEmpty()) {
                object3 = this.gel.keySet().iterator();
                while (object3.hasNext()) {
                    n4 = (Integer)object3.next();
                    if (n4 != n2) continue;
                    object3.remove();
                    break;
                }
            }
            if (!this.geB.isEmpty() && !bl2) {
                object3 = this.geB.keySet().iterator();
                block7: while (object3.hasNext()) {
                    n4 = (Integer)object3.next();
                    object2 = (List)this.geB.get(n4);
                    if (object2 == null) continue;
                    for (n3 = 0; n3 < object2.size(); ++n3) {
                        object = (gms)object2.get(n3);
                        sFGUID2 = (SFGUID)((gms)object).fGI;
                        sFGUID = (SFGUID)((gms)object).fGJ;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl2 = true;
                        if (object2.size() == 1) {
                            object3.remove();
                            continue block7;
                        }
                        object2.remove(n3);
                        continue block7;
                    }
                }
            }
            if (!this.gez.isEmpty() && !bl2) {
                object3 = this.gez.keySet().iterator();
                block9: while (object3.hasNext()) {
                    n4 = (Integer)object3.next();
                    object2 = (List)this.gez.get(n4);
                    if (object2 == null) continue;
                    for (n3 = 0; n3 < object2.size(); ++n3) {
                        object = (hir)object2.get(n3);
                        sFGUID2 = (SFGUID)((hir)object).fGJ;
                        sFGUID = (SFGUID)((hir)object).fGK;
                        if (!sFGUID2.equals(sFGUID3)) continue;
                        bl2 = true;
                        if (object2.size() == 1) {
                            object3.remove();
                            continue block9;
                        }
                        object2.remove(n3);
                        continue block9;
                    }
                }
            }
            object3 = this.gei.keySet().iterator();
            while (object3.hasNext()) {
                int n6 = (Integer)object3.next();
                if (n6 != n2) continue;
                object3.remove();
                break;
            }
            Iterator iterator3 = this.gev.keySet().iterator();
            while (iterator3.hasNext()) {
                object2 = (SFGUID)iterator3.next();
                if (!((SFGUID)object2).equals(sFGUID3)) continue;
                iterator3.remove();
                break;
            }
            if (this.gew.isEmpty()) {
                this.aPy();
            }
            return true;
        }
        dkh.c(5, "SFQuestPersistenceInfo", "removeActiveQuest() Tried to remove this activequest, but could not find it: " + n2);
        return false;
    }

    private void tn(int n2) {
        Object object;
        if (this.gew.isEmpty()) {
            return;
        }
        SFGUID sFGUID = null;
        for (Comparable comparable : this.gew.keySet()) {
            object = (Integer)this.gew.get(comparable);
            if (n2 != (Integer)object) continue;
            sFGUID = comparable;
            break;
        }
        if (sFGUID == null) {
            assert (false);
            return;
        }
        if (!this.gey.isEmpty()) {
            Iterator iterator = this.gey.keySet().iterator();
            block1: while (iterator.hasNext()) {
                Comparable comparable;
                comparable = (Integer)iterator.next();
                object = (List)this.gey.get(comparable);
                if (object == null) continue;
                for (int i2 = 0; i2 < object.size(); ++i2) {
                    gms gms2 = (gms)object.get(i2);
                    SFGUID sFGUID2 = (SFGUID)gms2.fGI;
                    SFGUID sFGUID3 = (SFGUID)gms2.fGJ;
                    if (!sFGUID2.equals(sFGUID)) continue;
                    if (object.size() == 1) {
                        iterator.remove();
                        continue block1;
                    }
                    object.remove(i2);
                    continue block1;
                }
            }
        }
    }

    public void aPz() {
        if (!this.aPV()) {
            return;
        }
        if (!this.gem.isActive()) {
            return;
        }
        if (!this.gew.containsValue(this.gem.Fy())) {
            this.gel.remove(this.gem.Fy());
            this.gei.remove(this.gem.Fy());
            this.gem.reset();
            return;
        }
        if (this.gem.E(this.MessageDelegator.yx().TotalTime)) {
            return;
        }
        if (!this.gT.bQJ() || this.gT.cD() == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "checkTimeLimitQuest() Time Quest [" + this.gem.getName() + "] Ended but player " + this.gT.getGUID() + " is not logged in.");
            this.gem.bQ(true);
            return;
        }
        this.aPD();
        this.aPB();
    }

    public void aPA() {
        if (this.gem.Fz()) {
            this.gem.bQ(false);
            this.aPB();
        }
    }

    private void aPB() {
        Comparable comparable;
        if (this.gem == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage()  There is no time limit quest for player :" + this.gT.getGUID());
            assert (false);
            return;
        }
        SFGUID sFGUID = null;
        Iterator iterator = this.gew.keySet().iterator();
        while (iterator.hasNext() && !((Integer)(comparable = (Integer)this.gew.get(sFGUID = (SFGUID)iterator.next()))).equals(this.gem.Fy())) {
        }
        if (sFGUID == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage()  Quest GUID == null for Player " + this.gT.getGUID());
            this.gem.reset();
            return;
        }
        comparable = (SFGUID)this.gev.get(sFGUID);
        if (comparable == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage() Persistence problem for ComplexQuestGUID " + sFGUID + " And Player " + this.gT.getGUID());
            assert (false);
            return;
        }
        gms gms2 = (gms)this.gei.get(this.gem.Fy());
        if (gms2 == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "sendTimeLimitQuestEndedMessage() Persistence problem for ComplexQuestGUID " + sFGUID + " And Player " + this.gT.getGUID() + " and for quest id :" + this.gem.Fy() + " and for target vendor :" + comparable);
            assert (false);
            return;
        }
        int n2 = (Integer)gms2.fGJ;
        this.a(n2, sFGUID, (String)gms2.fGI, (SFGUID)comparable);
        if (!this.gem.isHighscoreEnabled()) {
            boolean bl2 = this.gem.FB() || n2 == 0;
            this.tm(this.gem.Fy());
            if (!bl2) {
                this.ba(this.gem.Fy(), n2);
            }
        } else {
            this.tn(this.gem.Fy());
        }
    }

    private void a(int n2, SFGUID sFGUID, String string, SFGUID sFGUID2) {
        cuu cuu2 = (cuu)this.MessageDelegator.a(10244, this.gT.getGUID(), sFGUID2);
        cuu2.eQ(sFGUID);
        cuu2.mw(n2);
        cuu2.gX(this.gem.Fy());
        cuu2.fM(string);
        cuu2.mv(8);
        cuu2.eS(this.gem.FA());
        this.MessageDelegator.w(cuu2);
    }

    public void aPC() {
        if (this.gem.isActive()) {
            double d2 = this.MessageDelegator.yx().TotalTime;
            this.gem.setStartTime(d2);
            SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYC.getObjectSpaceGUID(), bvd.cYC.getObjectGUID());
            aii aii2 = (aii)this.MessageDelegator.a(10266, this.getGUID(), sFGUID);
            aii2.aAM = true;
            aii2.aAN = this.gem.getName();
            aii2.aAO = this.gem.Fx();
            aii2.StartTime = d2;
            aii2.aAP = this.gem.isHighscoreEnabled();
            this.MessageDelegator.w(aii2);
        }
    }

    public void aPD() {
        SFGUID sFGUID = new SFGUID(this.gT.uD(), bvd.cYC.getObjectSpaceGUID(), bvd.cYC.getObjectGUID());
        aii aii2 = (aii)this.MessageDelegator.a(10266, this.getGUID(), sFGUID);
        aii2.aAM = false;
        this.MessageDelegator.w(aii2);
    }

    public avt aPE() {
        return this.gem;
    }

    public Map aPF() {
        return this.gel;
    }

    public void o(int n2, int n3, int n4) {
        if (this.gel.containsKey(n2)) {
            List list = (List)this.gel.get(n2);
            for (gms gms2 : list) {
                if ((Integer)gms2.fGI != n3) continue;
                return;
            }
            list.add(new gms(n3, n4));
            return;
        }
        ArrayList arrayList = kvs.cgy();
        arrayList.add(new gms(n3, n4));
        this.gel.put(n2, arrayList);
    }

    public String[] aPG() {
        String[] stringArray = new String[this.gew.size()];
        int n2 = 0;
        for (Integer n3 : this.gew.values()) {
            String string;
            int n4 = n3;
            stringArray[n2] = string = hsj.bwE().qo(n4);
            ++n2;
        }
        return stringArray;
    }

    public int[] aPH() {
        int[] nArray = new int[this.gew.size()];
        int n2 = 0;
        for (Integer n3 : this.gew.values()) {
            int n4;
            nArray[n2] = n4 = n3.intValue();
            ++n2;
        }
        return nArray;
    }

    public String[] aPI() {
        String[] stringArray = new String[this.fhf.size()];
        for (int i2 = 0; i2 < this.fhf.size(); ++i2) {
            String string;
            int n2 = (Integer)this.fhf.get(i2);
            stringArray[i2] = string = hsj.bwE().qo(n2);
        }
        return stringArray;
    }

    public int[] aPJ() {
        int[] nArray = new int[this.fhf.size()];
        for (int i2 = 0; i2 < this.fhf.size(); ++i2) {
            nArray[i2] = (Integer)this.fhf.get(i2);
        }
        return nArray;
    }

    public String[] aPK() {
        Set set = kvs.cgA();
        for (gms gms2 : this.gei.values()) {
            set.add(gms2.fGI);
        }
        return set.toArray(new String[set.size()]);
    }

    public String[] je(String string) {
        if (string == null) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry entry : this.gei.entrySet()) {
            Integer n2 = (Integer)entry.getKey();
            gms gms2 = (gms)entry.getValue();
            String string2 = (String)gms2.fGI;
            if (!string2.equals(string)) continue;
            String string3 = hsj.bwE().qo(n2);
            arrayList.add(string3);
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public void aZ(int n2, int n3) {
        if (this.gej.containsKey(n2)) {
            dkh.c(5, "SFQuestPersistenceInfo", "addCanceledQuest() Quest [" + n2 + "] Already In Canceled List");
            return;
        }
        this.gej.put(n2, n3);
    }

    public void to(int n2) {
        if (this.gej.remove(n2) == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "removeCanceledQuest() Quest [" + n2 + "] Doesn't Exist");
            return;
        }
    }

    public Map aPL() {
        return this.gej;
    }

    public void ba(int n2, int n3) {
        if (this.gek.containsKey(n2)) {
            dkh.c(5, "SFQuestPersistenceInfo", "addFailedQuest() Quest [" + n2 + "] Already In Failed List");
            return;
        }
        this.gek.put(n2, n3);
    }

    public void tp(int n2) {
        if (this.gek.remove(n2) == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "removeFailedQuest() Quest [" + n2 + "] Doesn't Exist");
            return;
        }
    }

    public Map aPM() {
        return this.gek;
    }

    public void H(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null) : "ComplexQuestGUID IS NULL";
        assert (sFGUID2 != null) : "InteractionLogicQuestServerGUID IS NULL";
        if (!this.gew.containsKey(sFGUID)) {
            dkh.c(5, "SFQuestPersistenceInfo", "addQuestWithSurvivalModeEnabled() there is no active quest with GUID " + sFGUID + " For Player " + this.gT.getGUID() + " From Vendor " + sFGUID2);
            return;
        }
        if (this.gex.containsKey(sFGUID)) {
            return;
        }
        this.gex.put(sFGUID, sFGUID2);
    }

    public void gW(SFGUID sFGUID) {
        if (this.gex.remove(sFGUID) == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() Quest Is Not In SurvivalModeList [" + sFGUID + "]");
        }
    }

    public void aPN() {
        if (this.gex.isEmpty()) {
            return;
        }
        for (SFGUID sFGUID : this.gex.keySet()) {
            SFGUID sFGUID2 = (SFGUID)this.gex.get(sFGUID);
            Integer n2 = (Integer)this.gew.get(sFGUID);
            if (n2 == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() There is no active quest for ComplexQuestGUID" + sFGUID + " for Player " + this.gT.getGUID());
                return;
            }
            gms gms2 = (gms)this.gei.get(n2);
            if (gms2 == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() Persistence problem for player " + this.gT.getGUID() + " and ComplexQuestID " + n2);
                assert (false);
                return;
            }
            int n3 = (Integer)gms2.bfS();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
            if (sFComplexQuestDefinitionNew == null) {
                dkh.c(5, "SFQuestPersistenceInfo", "removeQuestWithSurvivalModeEnabled() There is no quest with id :" + n2 + " for player :" + this.gT.getGUID());
                assert (false);
                return;
            }
            if (!sFComplexQuestDefinitionNew.RestartIfCancelled) {
                this.gT.bRg().aZ(n2, n3);
            }
            this.tm(n2);
            cuu cuu2 = (cuu)this.MessageDelegator.a(10244, this.gT.getGUID(), sFGUID2);
            cuu2.mv(7);
            cuu2.eQ(sFGUID);
            cuu2.eR(sFGUID2);
            cuu2.eS(true);
            cuu2.gX(n2);
            cuu2.mw(n3);
            this.MessageDelegator.w(cuu2);
        }
        if (this.gex.size() != 0) {
            // empty if block
        }
    }

    public fiu(jis jis2) {
        super(jis2);
    }

    public Map aPO() {
        return this.gei;
    }

    public Integer aPP() {
        return this.gen;
    }

    public void c(Integer n2) {
        this.gen = n2;
    }

    public List aPQ() {
        return this.fhf;
    }

    public int aPR() {
        return this.geo;
    }

    public void tq(int n2) {
        this.geo = n2;
    }

    public void tr(int n2) {
        this.geo += n2;
    }

    public Map aPS() {
        return this.gej;
    }

    public Map aPT() {
        return this.gek;
    }

    public int aPU() {
        return this.gew.size();
    }

    public boolean aPV() {
        return this.get;
    }

    public void iJ(boolean bl2) {
        this.get = bl2;
    }

    public boolean aPW() {
        return this.geD;
    }

    public List aPX() {
        return this.gep;
    }

    public void ap(List list) {
        this.gep = list;
    }

    public boolean ts(int n2) {
        if (n2 == -1) {
            assert (false);
            return false;
        }
        Integer n3 = n2;
        if (this.gep.contains(n3)) {
            assert (false);
            return false;
        }
        String string = hsj.bvJ().getName(n2);
        if (string == null) {
            assert (false);
            return false;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)hsj.bwL().get(string);
        if (sFAchievementInfo == null) {
            dkh.c(5, "SFQuestPersistenceInfoNew", "addAchievement(): No achievement with type " + n2 + " Name " + string);
            return false;
        }
        this.gep.add(n3);
        return true;
    }

    public int aPY() {
        return this.fmS;
    }

    public void tt(int n2) {
        if (n2 == -1) {
            this.fmS = n2;
            return;
        }
        if (!this.gep.contains(n2)) {
            dkh.c(5, "SFQuestPersistenceInfo", "setActiveAchievement() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " Tried to set as active achievement " + n2 + " which is not in the achievements list.");
            assert (false);
            return;
        }
        this.fmS = n2;
    }

    public gms v(int n2, boolean bl2) {
        List list;
        SFAchievementInfo sFAchievementInfo;
        gms gms2 = new gms(Boolean.FALSE, -1);
        boolean bl3 = false;
        if (n2 == -1) {
            if (this.fmS == -1) {
                dkh.c(5, "SFQuestPersistenceInfo", "setActiveAchievement() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " Tried to deactivate an achievement although doesn't have one as active.");
                gms2.fGI = Boolean.FALSE;
                gms2.fGJ = 6;
                return gms2;
            }
            bl3 = this.aPZ();
            if (bl3) {
                this.fmS = -1;
                gms2.fGI = Boolean.TRUE;
                gms2.fGJ = 5;
            } else {
                gms2.fGI = Boolean.FALSE;
                gms2.fGJ = 7;
            }
            return gms2;
        }
        if (!this.gep.contains(n2)) {
            dkh.c(5, "SFQuestPersistenceInfo", "setActiveAchievement() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " tried to activate Achievement " + n2 + " With name " + hsj.bvJ().getName(n2));
            assert (false);
            gms2.fGI = Boolean.FALSE;
            gms2.fGJ = 2;
            return gms2;
        }
        String string = hsj.bvJ().getName(n2);
        if (string != null && (sFAchievementInfo = (SFAchievementInfo)hsj.bwL().get(string)) != null && (list = sFAchievementInfo.getReqAchievements()) != null) {
            for (String string2 : list) {
                int n3 = hsj.bvJ().getType(string2);
                if (n3 == -1 || this.gep.contains(n3)) continue;
                gms2.fGI = Boolean.FALSE;
                gms2.fGJ = 1;
                return gms2;
            }
        }
        if (!bl2) {
            long l2 = this.MessageDelegator.aKo().getTimeInMillis();
            if (l2 - this.ger < 86400000L) {
                gms2.fGI = Boolean.FALSE;
                gms2.fGJ = 3;
                return gms2;
            }
            bl3 = this.tu(n2);
            if (bl3) {
                this.ger = l2;
                this.fmS = n2;
                gms2.fGI = Boolean.TRUE;
                gms2.fGJ = 0;
                return gms2;
            }
            gms2.fGI = Boolean.FALSE;
            gms2.fGJ = 4;
            return gms2;
        }
        bl3 = this.tu(n2);
        if (bl3) {
            gms2.fGI = Boolean.FALSE;
            gms2.fGJ = 0;
            return gms2;
        }
        gms2.fGI = Boolean.FALSE;
        gms2.fGJ = 4;
        return gms2;
    }

    private boolean aPZ() {
        List list;
        if (this.fmS == -1) {
            dkh.c(5, "SFQuestPersistenceInfo", "removeBonusModifiers() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " Tried to deactivate an achievement although doesn't have one as active.");
            assert (false);
            return false;
        }
        if (this.aQa() && (list = this.aQb()) != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < list.size(); ++i2) {
                SFAchievementAttribute sFAchievementAttribute = (SFAchievementAttribute)list.get(i2);
                String string = sFAchievementAttribute.getAttributeName();
                int n2 = nc.ai(string);
                this.tw(n2);
            }
            return true;
        }
        return false;
    }

    private boolean tu(int n2) {
        List list;
        if (this.fmS != -1 && !this.aPZ()) {
            dkh.c(5, "SFQuestPersistenceInfo", "addBonusModifiers() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " Achievement " + this.aQc() + " failed to remove modifiers.");
            return false;
        }
        int n3 = this.fmS;
        this.fmS = n2;
        if (this.aQa() && (list = this.aQb()) != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < list.size(); ++i2) {
                SFAchievementAttribute sFAchievementAttribute = (SFAchievementAttribute)list.get(i2);
                String string = sFAchievementAttribute.getAttributeName();
                float f2 = sFAchievementAttribute.getStaticAffect();
                int n4 = nc.ai(string);
                this.p(n4, f2);
            }
            return true;
        }
        this.fmS = n3;
        return false;
    }

    private boolean aQa() {
        String string = this.aQc();
        if (string == null) {
            dkh.c(5, "SFQuestPersistenceInfo", "checkActiveAchievement() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " Achievement DisplayName is null for achievement resource type " + this.fmS);
            assert (false);
            return false;
        }
        List list = this.aQb();
        if (list == null || list.isEmpty()) {
            dkh.c(5, "SFQuestPersistenceInfo", "checkActiveAchievement() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " Achievement " + string + " doesn't affect any attributes.");
            assert (false);
            return false;
        }
        for (int i2 = 0; i2 < list.size(); ++i2) {
            SFAchievementAttribute sFAchievementAttribute = (SFAchievementAttribute)list.get(i2);
            String string2 = sFAchievementAttribute.getAttributeName();
            int n2 = nc.ai(string2);
            if (n2 != -1) continue;
            dkh.c(5, "SFQuestPersistenceInfo", "checkActiveAchievement() Player " + this.getGUID() + " With Name " + this.gT.kQ() + " AttributeName " + string2 + " doesn't have a valid attribute type.");
            assert (false);
            return false;
        }
        return true;
    }

    public List aQb() {
        if (this.fmS == -1) {
            return null;
        }
        String string = hsj.bvJ().getName(this.fmS);
        if (string == null) {
            assert (false);
            return null;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)hsj.bwL().get(string);
        if (sFAchievementInfo == null) {
            assert (false);
            return null;
        }
        return sFAchievementInfo.getAttributesList();
    }

    public String aQc() {
        if (this.fmS == -1) {
            return null;
        }
        String string = hsj.bvJ().getName(this.fmS);
        if (string == null) {
            assert (false);
            return null;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)hsj.bwL().get(string);
        if (sFAchievementInfo == null) {
            assert (false);
            return null;
        }
        return sFAchievementInfo.getDisplayName();
    }

    public String tv(int n2) {
        if (n2 == -1) {
            return null;
        }
        String string = hsj.bvJ().getName(n2);
        if (string == null) {
            assert (false);
            return null;
        }
        SFAchievementInfo sFAchievementInfo = (SFAchievementInfo)hsj.bwL().get(string);
        if (sFAchievementInfo == null) {
            assert (false);
            return null;
        }
        return sFAchievementInfo.getDisplayName();
    }

    public long aQd() {
        return this.ger;
    }

    public long aQe() {
        return 86400000L - (this.MessageDelegator.aKo().getTimeInMillis() - this.ger);
    }

    public void n(long l2) {
        this.ger = l2;
    }

    private void p(int n2, float f2) {
        SFGUID sFGUID = this.gT(n2);
        dsr[] dsrArray = new dsr[]{new dsr()};
        dsr dsr2 = dsrArray[0];
        dsr2.setGUID(sFGUID);
        dsr2.bm(-2.0);
        dsr2.Cb(6);
        dsr2.jU(this.gT.getGUID());
        dsr2.Cd(this.gT.bQU());
        dsr2.lR(n2);
        dsr2.kF(2);
        bei bei2 = (bei)hsj.bvG().pi(n2);
        assert (bei2 != null);
        assert (bei2.Kl() != null);
        assert (bei2.Kl().length == 1);
        dsr2.fU(bei2.Kl()[0].AttributeType);
        dsr2.fd(f2);
        dsr2.ff(f2);
        dsr2.ab(bei2.getType());
        dsr2.Ce(arc.aUe);
        if (this.gT.bQJ()) {
            knr knr2 = (knr)this.gT.getMessageDelegator().a(5377, this.gT.getGUID(), this.gT.getGUID());
            knr2.hXf = true;
            knr2.kCX = dsrArray;
            this.MessageDelegator.w(knr2);
        }
    }

    private void tw(int n2) {
        SFGUID[] sFGUIDArray = new SFGUID[]{this.gT(n2)};
        hgs hgs2 = (hgs)this.gT.getMessageDelegator().a(5379, this.gT.getGUID(), this.gT.getGUID());
        hgs2.apW = sFGUIDArray;
        hgs2.hXf = true;
        hgs2.aCq = null;
        this.MessageDelegator.w(hgs2);
    }

    private SFGUID gT(int n2) {
        if (this.bwp.containsKey(n2)) {
            return (SFGUID)this.bwp.get(n2);
        }
        SFGUID sFGUID = this.gT.getMessageDelegator().DT();
        this.bwp.put(n2, sFGUID);
        return sFGUID;
    }

    public boolean aQf() {
        return !this.gew.isEmpty() || !this.gej.isEmpty() || !this.gek.isEmpty() || !this.fhf.isEmpty();
    }

    public Map aQg() {
        return this.geC;
    }
}

