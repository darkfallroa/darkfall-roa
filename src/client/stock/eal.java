// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.task.SFComplexTaskDefinition;
import spenefett.gamelogic.framework.task.SFSimpleTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition;
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;
import spenefett.util.SFGUID;

public class eal {
    private static Map aavu = ner.rzt();
    private static Map aavv = ner.rzt();
    private static Map aavw = ner.rzt();

    public SFSimpleTaskDefinition cgy(int n) {
        return (SFSimpleTaskDefinition)aavu.get(n);
    }

    public SFSimpleTaskDefinition bfk(SFGUID sFGUID) {
        for (SFSimpleTaskDefinition sFSimpleTaskDefinition : aavu.values()) {
            if (!sFSimpleTaskDefinition.getTaskDefinitionGUID().equals(sFGUID)) continue;
            return sFSimpleTaskDefinition;
        }
        return null;
    }

    public SFComplexTaskDefinition cgz(int n) {
        return (SFComplexTaskDefinition)aavv.get(n);
    }

    public SFComplexTaskDefinition cha(int n) {
        for (SFComplexTaskDefinition sFComplexTaskDefinition : aavv.values()) {
            if (sFComplexTaskDefinition.SubTaskID != n) continue;
            return sFComplexTaskDefinition;
        }
        return null;
    }

    public SFComplexTaskDefinition bfl(SFGUID sFGUID) {
        for (SFComplexTaskDefinition sFComplexTaskDefinition : aavv.values()) {
            if (!sFComplexTaskDefinition.getTaskDefinitionGUID().equals(sFGUID)) continue;
            return sFComplexTaskDefinition;
        }
        return null;
    }

    public void aaa(SFTaskDefinition sFTaskDefinition) {
        if (sFTaskDefinition.Type == SFTaskDefinition$TaskTypes.COMPLEX_TASK) {
            SFComplexTaskDefinition sFComplexTaskDefinition = this.cgz(sFTaskDefinition.ID);
            if (sFComplexTaskDefinition != null) assert (false) : "Duplicate Task IDs in files [" + sFTaskDefinition.Filename + "] and [" + sFComplexTaskDefinition.Filename + "]";
            int n = sFTaskDefinition.ID;
            SFComplexTaskDefinition sFComplexTaskDefinition2 = (SFComplexTaskDefinition)sFTaskDefinition;
            aavv.put(n, sFComplexTaskDefinition2);
        } else {
            SFSimpleTaskDefinition sFSimpleTaskDefinition = this.cgy(sFTaskDefinition.ID);
            if (sFSimpleTaskDefinition != null) assert (false) : "Duplicate Task IDs in files [" + sFTaskDefinition.Filename + "] and [" + sFSimpleTaskDefinition.Filename + "]";
            int n = sFTaskDefinition.ID;
            SFSimpleTaskDefinition sFSimpleTaskDefinition2 = (SFSimpleTaskDefinition)sFTaskDefinition;
            aavu.put(n, sFSimpleTaskDefinition2);
            if (sFSimpleTaskDefinition2.Active) {
                aavw.put(n, sFSimpleTaskDefinition2);
            }
        }
    }

    public String chb(int n) {
        if (aavu.containsKey(n)) {
            return ((SFSimpleTaskDefinition)aavu.get(n)).getUtterName();
        }
        return null;
    }

    public List chc(int n) {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : aavu.entrySet()) {
            if (((SFSimpleTaskDefinition)entry.getValue()).Type.ordinal() != n) continue;
            arrayList.add(((SFSimpleTaskDefinition)entry.getValue()).ID);
        }
        return arrayList;
    }

    public List chd(int n) {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : aavu.entrySet()) {
            if (((SFSimpleTaskDefinition)entry.getValue()).Type.ordinal() != n) continue;
            arrayList.add((SFSimpleTaskDefinition)entry.getValue());
        }
        return arrayList;
    }

    public List kid() {
        ArrayList arrayList = ner.rzj();
        for (SFSimpleTaskDefinition sFSimpleTaskDefinition : aavu.values()) {
            arrayList.add(sFSimpleTaskDefinition);
        }
        return arrayList;
    }

    public List che(int n) {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : aavv.entrySet()) {
            if (((SFComplexTaskDefinition)entry.getValue()).Type.ordinal() != n) continue;
            arrayList.add((SFComplexTaskDefinition)entry.getValue());
        }
        return arrayList;
    }

    public List kie() {
        ArrayList arrayList = ner.rzj();
        for (SFComplexTaskDefinition sFComplexTaskDefinition : aavv.values()) {
            arrayList.add(sFComplexTaskDefinition);
        }
        return arrayList;
    }

    public static Map kif() {
        return aavu;
    }

    public Map kig() {
        return aavw;
    }

    public static Map kih() {
        return aavv;
    }
}

