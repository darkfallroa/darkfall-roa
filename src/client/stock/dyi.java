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

public class dyi {
    private Map aanq = ner.rzt();
    private Map aanr = ner.rzt();

    public SFQuestDefinition cgb(int n) {
        SFQuestDefinition sFQuestDefinition = this.cgc(n);
        if (sFQuestDefinition == null) {
            sFQuestDefinition = this.cgd(n);
        }
        return sFQuestDefinition;
    }

    public SFComplexQuestDefinitionNew cgc(int n) {
        return (SFComplexQuestDefinitionNew)this.aanq.get(n);
    }

    public SFSimpleQuestDefinitionNew cgd(int n) {
        return (SFSimpleQuestDefinitionNew)this.aanr.get(n);
    }

    public SFSimpleQuestDefinitionNew afl(int n, int n2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.aanq.get(n);
        if (sFComplexQuestDefinitionNew == null || n2 >= sFComplexQuestDefinitionNew.SubQuestIDs.length) {
            return null;
        }
        int n3 = sFComplexQuestDefinitionNew.SubQuestIDs[n2];
        return (SFSimpleQuestDefinitionNew)this.aanr.get(n3);
    }

    public void aaa(SFQuestDefinition sFQuestDefinition) {
        SFQuestDefinition sFQuestDefinition2 = this.cgb(sFQuestDefinition.ID);
        if (sFQuestDefinition2 != null) assert (false) : "Dublicate Quest IDS in files [" + sFQuestDefinition.Filename + "] And [" + sFQuestDefinition2.Filename + "]";
        if (sFQuestDefinition.Type == SFQuestDefinition$QuestTypes.COMPLEX_QUEST) {
            assert (sFQuestDefinition instanceof SFComplexQuestDefinitionNew);
            this.aanq.put(sFQuestDefinition.ID, (SFComplexQuestDefinitionNew)sFQuestDefinition);
        } else {
            assert (sFQuestDefinition instanceof SFSimpleQuestDefinitionNew);
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)sFQuestDefinition;
            this.aanr.put(sFQuestDefinition.ID, sFSimpleQuestDefinitionNew);
        }
    }

    public List cge(int n) {
        ArrayList arrayList = ner.rzj();
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.aanq.get(n);
        int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
        for (int i = 0; i < nArray.length; ++i) {
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.aanr.get(nArray[i]);
            arrayList.add(sFSimpleQuestDefinitionNew);
        }
        return arrayList;
    }

    public String cgf(int n) {
        if (this.aanq.containsKey(n)) {
            return ((SFComplexQuestDefinitionNew)this.aanq.get((Object)Integer.valueOf((int)n))).Name;
        }
        return null;
    }

    public String cgg(int n) {
        if (this.aanr.containsKey(n)) {
            return ((SFSimpleQuestDefinitionNew)this.aanr.get((Object)Integer.valueOf((int)n))).Name;
        }
        return null;
    }

    public int ast(String string) {
        if (this.aanq.isEmpty()) {
            return -1;
        }
        Iterator iterator = this.aanq.keySet().iterator();
        while (iterator.hasNext()) {
            int n = (Integer)iterator.next();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.aanq.get(n);
            if (!sFComplexQuestDefinitionNew.Name.equalsIgnoreCase(string)) continue;
            return n;
        }
        if (this.aanr.isEmpty()) {
            return -1;
        }
        Iterator iterator2 = this.aanr.keySet().iterator();
        while (iterator2.hasNext()) {
            int n = (Integer)iterator2.next();
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.aanr.get(n);
            if (!sFSimpleQuestDefinitionNew.Name.equalsIgnoreCase(string)) continue;
            return n;
        }
        return -1;
    }

    public boolean cgh(int n) {
        if (this.aanr.isEmpty()) {
            return false;
        }
        return this.aanr.containsKey(n);
    }

    public int cgi(int n) {
        Iterator iterator = this.aanq.keySet().iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.aanq.get(n2);
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] != n) continue;
                return n2;
            }
        }
        return -1;
    }

    public void cgj(int n) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.aanq.remove(n);
        if (sFComplexQuestDefinitionNew != null) {
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            for (int i = 0; i < nArray.length; ++i) {
                SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.aanr.remove(nArray[i]);
                if (sFSimpleQuestDefinitionNew == null) continue;
            }
        }
    }

    public void keg() {
        put put2 = new put();
        Iterator iterator = this.aanq.keySet().iterator();
        while (iterator.hasNext()) {
            Integer n = (Integer)iterator.next();
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.aanq.get(n);
            if (put2.aab(sFComplexQuestDefinitionNew)) continue;
            iterator.remove();
            nhv.aav(5, "SFQuestDefinitionManager", "validateQuests() Complex Quest [" + sFComplexQuestDefinitionNew.Name + "] With ID [" + n + "] Removed From System");
            nhv.aav(5, "SFQuestDefinitionManager", "validateQuests() Now Will Remove Sub Quests");
            int[] nArray = sFComplexQuestDefinitionNew.SubQuestIDs;
            for (int i = 0; i < nArray.length; ++i) {
                int n2 = nArray[i];
                Iterator iterator2 = this.aanr.keySet().iterator();
                while (iterator2.hasNext()) {
                    Integer n3 = (Integer)iterator2.next();
                    SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = (SFSimpleQuestDefinitionNew)this.aanr.get(n3);
                    if (n2 != n3) continue;
                    iterator2.remove();
                    nhv.aav(5, "SFQuestDefinitionManager", "validateQuests() Simple Quest [" + sFSimpleQuestDefinitionNew.Name + "] Removed From System");
                }
            }
        }
        nhv.aav(5, "SFQuestDefinitionManager", "validateQuests() ***************************************************************************************************");
    }

    public Map keh() {
        return this.aanr;
    }

    public Map kei() {
        return this.aanq;
    }
}

