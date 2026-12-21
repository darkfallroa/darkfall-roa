// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGUID;

public class dbg
extends cgf {
    public static final String tdw = "SFRaceAllianceGlobalServerAttributeBonusManager";
    private dbf tdx;
    private Map ljf = ner.rzk();

    public dbg(dbf dbf2) {
        this.tdx = dbf2;
    }

    public void akf(SFGUID sFGUID) {
        List list = this.azv(sFGUID);
        this.tdx.act(list);
    }

    public void aaa(SFGUID sFGUID, int[] nArray, float[] fArray) {
        List list = this.aaf(sFGUID, nArray);
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (int i = 0; i < nArray.length; ++i) {
            SFGUID sFGUID2;
            int n = nArray[i];
            float f = fArray[i];
            nhz nhz2 = this.aav(sFGUID, n);
            if (nhz2 == null) {
                sFGUID2 = this.aag(sFGUID, n, f);
                if (sFGUID2 == null) continue;
                arrayList.add(new dbe(sFGUID2, n, f));
                continue;
            }
            if (((Float)nhz2.bszw).floatValue() == f || (sFGUID2 = this.aaf(sFGUID, n, f)) == null) continue;
            arrayList2.add(new dbe(sFGUID2, n, f));
        }
        if (list.size() > 0 || arrayList.size() > 0 || arrayList2.size() > 0) {
            this.tdx.aaa(list, arrayList, arrayList2);
        }
    }

    private List aaf(SFGUID sFGUID, int[] nArray) {
        Set set2 = ner.rzl();
        for (int n : nArray) {
            set2.add(n);
        }
        Object object = this.alh(sFGUID);
        if (object == null) {
            return ner.dwb(0);
        }
        ArrayList arrayList = ner.rzj();
        for (Integer n : object.keySet()) {
            if (set2.contains(n)) continue;
            arrayList.add(n);
        }
        ArrayList arrayList2 = ner.dwb(arrayList.size());
        for (Integer n : arrayList) {
            SFGUID sFGUID2 = this.acb(sFGUID, n);
            if (sFGUID2 == null) continue;
            arrayList2.add(sFGUID2);
        }
        return arrayList2;
    }

    private List azv(SFGUID sFGUID) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null || map2.isEmpty()) {
            return ner.dwb(0);
        }
        ArrayList arrayList = ner.dwb(map2.size());
        for (Integer n : map2.keySet()) {
            SFGUID sFGUID2 = this.acb(sFGUID, n);
            if (sFGUID2 == null) continue;
            arrayList.add(sFGUID2);
        }
        return arrayList;
    }

    private SFGUID acb(SFGUID sFGUID, int n) {
        nhz nhz2 = this.aaw(sFGUID, n);
        if (nhz2 == null) {
            nhv.acz(tdw, String.format("removeGlobalAttributeModifierFromMapAndPlayers: Failed to find a modifier for sourceObjectGUID %s, attributeType %s", sFGUID, SFAttributeTypes.adx(n)));
            return null;
        }
        return (SFGUID)nhz2.bszv;
    }

    private SFGUID aaf(SFGUID sFGUID, int n, float f) {
        nhz nhz2 = this.aav(sFGUID, n);
        if (nhz2 == null) {
            nhv.acz(tdw, String.format("updateGlobalAttributeModifierInMapAndPlayers: Failed to find a modifier for sourceObjectGUID %s, attributeType %s", sFGUID, SFAttributeTypes.adx(n)));
            return null;
        }
        nhz2.abv(Float.valueOf(f));
        return (SFGUID)nhz2.bszv;
    }

    private nhz aav(SFGUID sFGUID, int n) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (nhz)map2.get(n);
    }

    private nhz aaw(SFGUID sFGUID, int n) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null) {
            return null;
        }
        return (nhz)map2.remove(n);
    }

    private SFGUID aag(SFGUID sFGUID, int n, float f) {
        Map map2 = this.alh(sFGUID);
        if (map2 == null) {
            map2 = ner.rzk();
            this.ljf.put(sFGUID, map2);
        }
        if (map2.containsKey(n)) {
            nhv.acz(tdw, String.format("registerNewModifierInMap: Modifier already exists for sourceObjectGUID %s, attributeType %s", sFGUID, SFAttributeTypes.adx(n)));
            return null;
        }
        SFGUID sFGUID2 = this.tdx.getMessageDelegator().kbu();
        nhz nhz2 = new nhz(sFGUID2, Float.valueOf(f));
        map2.put(n, nhz2);
        return sFGUID2;
    }

    private Map alh(SFGUID sFGUID) {
        return (Map)this.ljf.get(sFGUID);
    }
}

