// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;

public class pxj {
    private nmk hlo = new nmk(0, 1);

    public List aco(lqo lqo2) {
        nmk nmk2;
        ArrayList arrayList = ner.rzj();
        Document document = null;
        try {
            document = lrq.aan(lqo2);
        }
        catch (acn acn2) {
            return null;
        }
        Node node = lrq.aaa("SFFileDumpList", (Node)document);
        if (node != null && (nmk2 = lrq.aab(document)).equals(this.hlo)) {
            List list = lrq.aac("SFFile", node);
            for (int i = 0; i < list.size(); ++i) {
                Node node2 = (Node)list.get(i);
                lqo lqo3 = new lqo(SFDarkfallConfig.bprh + lrq.aay(node2));
                if (!lqo3.exists()) continue;
                arrayList.add(lqo3);
            }
        }
        return arrayList;
    }
}

