// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;

public class egi {
    private Map fjQ = kvs.cgJ();
    private Map fjR = kvs.cgJ();

    public SFQuestDefinition qk(int n2) {
        SFQuestDefinition sFQuestDefinition = this.ql(n2);
        if (sFQuestDefinition == null) {
            sFQuestDefinition = this.qm(n2);
        }
        return sFQuestDefinition;
    }

    public SFComplexQuestDefinitionNew ql(int n2) {
        return (SFComplexQuestDefinitionNew)this.fjQ.get(n2);
    }

    public SFSimpleQuestDefinitionNew qm(int n2) {
        return (SFSimpleQuestDefinitionNew)this.fjR.get(n2);
    }

    public SFSimpleQuestDefinitionNew aG(int n2, int n3) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.fjQ.get(n2);
        if (sFComplexQuestDefinitionNew == null || n3 >= sFComplexQuestDefinitionNew.SubQuestIDs.length) {
            return null;
        }
        int n4 = sFComplexQuestDefinitionNew.SubQuestIDs[n3];
        return (SFSimpleQuestDefinitionNew)this.fjR.get(n4);
    }

    public void c(SFQuestDefinition sFQuestDefinition) {
        SFQuestDefinition sFQuestDefinition2 = this.qk(sFQuestDefinition.ID);
        if (sFQuestDefinition2 != null) assert (false) : "Dublicate Quest IDS in files [" + sFQuestDefinition.Filename + "] And [" + sFQuestDefinition2.Filename + "]";
        if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            assert (sFQuestDefinition instanceof SFComplexQuestDefinitionNew);
            this.fjQ.put(sFQuestDefinition.ID, (SFComplexQuestDefinitionNew)sFQuestDefinition);
        } else {
            assert (sFQuestDefinition instanceof SFSimpleQuestDefinitionNew);
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)sFQuestDefinition;
            this.fjR.put(sFQuestDefinition.ID, sFSimpleQuestDefinitionNew);
        }
    }

    public List qn(int n2) {
        ArrayList arrayList = kvs.cgy();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.fjQ.get(n2);
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.fjR.get(nArray[i2]);
            arrayList.add(sFSimpleQuestDefinitionNew);
        }
        return arrayList;
    }

    public String qo(int n2) {
        if (this.fjQ.containsKey(n2)) {
            return ((SFComplexQuestDefinitionNew)this.fjQ.get((Object)Integer.valueOf((int)n2))).Name;
        }
        return null;
    }

    public String qp(int n2) {
        if (this.fjR.containsKey(n2)) {
            return ((SFSimpleQuestDefinitionNew)this.fjR.get((Object)Integer.valueOf((int)n2))).Name;
        }
        return null;
    }

    public int hU(String string) {
        if (this.fjQ.isEmpty()) {
            return -1;
        }
        Iterator iterator = this.fjQ.keySet().iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.fjQ.get(n2);
            if (!sFComplexQuestDefinitionNew.Name.equalsIgnoreCase(string)) continue;
            return n2;
        }
        if (this.fjR.isEmpty()) {
            return -1;
        }
        Iterator iterator2 = this.fjR.keySet().iterator();
        while (iterator2.hasNext()) {
            int n3 = (Integer)iterator2.next();
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.fjR.get(n3);
            if (!sFSimpleQuestDefinitionNew.Name.equalsIgnoreCase(string)) continue;
            return n3;
        }
        return -1;
    }

    public boolean qq(int n2) {
        if (this.fjR.isEmpty()) {
            return false;
        }
        return this.fjR.containsKey(n2);
    }

    public int qr(int n2) {
        Iterator iterator = this.fjQ.keySet().iterator();
        while (iterator.hasNext()) {
            int n3 = (Integer)iterator.next();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.fjQ.get(n3);
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (nArray[i2] != n2) continue;
                return n3;
            }
        }
        return -1;
    }

    public void qs(int n2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.fjQ.remove(n2);
        if (sFComplexQuestDefinitionNew != null) {
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.fjR.remove(nArray[i2]);
                if (sFSimpleQuestDefinitionNew == null) continue;
            }
        }
    }

    public void aCj() {
        fbr fbr2 = new fbr();
        Iterator iterator = this.fjQ.keySet().iterator();
        while (iterator.hasNext()) {
            Integer n2 = (Integer)iterator.next();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.fjQ.get(n2);
            if (fbr2.a(sFComplexQuestDefinitionNew)) continue;
            iterator.remove();
            dkh.c(5, "SFQuestDefinitionManager", "validateQuests() Complex Quest [" + sFComplexQuestDefinitionNew.Name + "] With ID [" + n2 + "] Removed From System");
            dkh.c(5, "SFQuestDefinitionManager", "validateQuests() Now Will Remove Sub Quests");
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                int n3 = nArray[i2];
                Iterator iterator2 = this.fjR.keySet().iterator();
                while (iterator2.hasNext()) {
                    Integer n4 = (Integer)iterator2.next();
                    SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.fjR.get(n4);
                    if (n3 != n4) continue;
                    iterator2.remove();
                    dkh.c(5, "SFQuestDefinitionManager", "validateQuests() Simple Quest [" + sFSimpleQuestDefinitionNew.Name + "] Removed From System");
                }
            }
        }
        dkh.c(5, "SFQuestDefinitionManager", "validateQuests() ***************************************************************************************************");
    }

    public Map aCk() {
        return this.fjR;
    }

    public Map aCl() {
        return this.fjQ;
    }
}

