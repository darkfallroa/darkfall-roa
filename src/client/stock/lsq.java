// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition;

public class lsq {
    private final nmk bhsy = new nmk(0, 1);

    public List qnr() {
        Object object;
        Object object2;
        Object object3;
        Document document;
        ArrayList arrayList = ner.rzj();
        lsp lsp2 = new lsp();
        String string = "xml-files/server/quests/questindex.xml";
        try {
            document = lrq.bfw("xml-files/server/quests/questindex.xml");
        }
        catch (acn acn2) {
            return arrayList;
        }
        if (document == null) {
            return arrayList;
        }
        Node node = lrq.aaa("QuestIndex", (Node)document);
        if (node == null) {
            assert (false);
            return arrayList;
        }
        nmk nmk2 = lrq.aab(document);
        if (!nmk2.equals(this.bhsy)) {
            assert (false);
            return arrayList;
        }
        Node node2 = lrq.aaa("ComplexQuests", node);
        List list = lrq.aac("ComplexQuest", node2);
        for (Object object4 : list) {
            Object object5 = object4.getAttributes();
            object3 = object5.getNamedItem("Filename");
            if (object3 != null) {
                object2 = object3.getNodeValue();
                try {
                    object = lsp2.bgs((String)object2);
                    arrayList.add(object);
                }
                catch (Exception exception) {
                    nhv.aad(this.getClass().getSimpleName(), exception);
                }
                continue;
            }
            assert (false);
        }
        Node node3 = lrq.aaa("SimpleQuests", node);
        list = lrq.aac("SimpleQuest", node3);
        for (Object object5 : list) {
            object3 = object5.getAttributes();
            object2 = object3.getNamedItem("Filename");
            if (object2 != null) {
                object = object2.getNodeValue();
                try {
                    SFQuestDefinition sFQuestDefinition = lsp2.bgt((String)object);
                    arrayList.add(sFQuestDefinition);
                }
                catch (Exception exception) {
                    nhv.aav(5, this.getClass().getSimpleName(), "getAllQuests() Could not load Simple Quest [" + (String)object + "]");
                    nhv.aad(this.getClass().getSimpleName(), exception);
                }
                continue;
            }
            assert (false);
        }
        return arrayList;
    }
}

