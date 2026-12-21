// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

final class rii {
    final List cmzj = new ArrayList();
    final List cmzk = new ArrayList();

    private rii() {
    }

    static rii cjz(String string) {
        String string2 = "xml-files/object/spawnpoint/" + string;
        if (!lqq.bey(string2)) {
            return null;
        }
        Document document = lrq.bfx(string2);
        if (document == null) {
            return null;
        }
        Element element = document.getDocumentElement();
        rii rii2 = new rii();
        Element element2 = rih.aaf(element, "ResourceSpawnList");
        Element element3 = rih.aaf(element, "SpawnPointMOBSNumber");
        float f = (float)(rih.aaa(rih.aaf(element3, "SpawnPointMOBSNumberMin"), 0) + rih.aaa(rih.aaf(element3, "SpawnPointMOBSNumberMax"), 0)) / 2.0f;
        if (element2 == null || f <= 0.0f) {
            return rii2;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        int n = 0;
        for (Element element4 : rih.aag(element2, "ResourceSpawn")) {
            String string3 = rih.aaj(rih.aaf(element4, "SFResourceName"));
            int n2 = rih.aaa(rih.aaf(element4, "SpawnPointResourceSpawnProbability"), 0);
            if (string3 == null || n2 <= 0) continue;
            arrayList.add(string3);
            arrayList2.add(n2);
            n += n2;
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            rii2.cmzj.add((String)arrayList.get(i));
            rii2.cmzk.add(Float.valueOf(f * (float)((Integer)arrayList2.get(i)).intValue() / (float)n));
        }
        return rii2;
    }
}

